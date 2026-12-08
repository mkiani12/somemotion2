package live.shahin.data

import android.webkit.CookieManager
import live.shahin.BuildConfig
import live.shahin.MODE_DEBUG
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {
    // core-api v2 mounts every route under /api/<version>/ (ASM_API_VERSION=v2).
    private const val BASE_URL = "${BuildConfig.PWA_URL}/api/v2/"

    val apiService: ApiService by lazy {

        val okHttpClient = OkHttpClient.Builder()
            .readTimeout(15, TimeUnit.SECONDS)
            .connectTimeout(5, TimeUnit.SECONDS)
            .addInterceptor(webViewCookieInterceptor())
            .addInterceptor(providesHttpLoggingInterceptor())
            .build()

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
            .create(ApiService::class.java)
    }

    /**
     * Forwards the in-app WebView's live session cookies (including HttpOnly ones,
     * which native code can read) to every API request. This is how the widget
     * authenticates "through the app with the site" — it reuses whatever session the
     * logged-in WebView holds, with no hardcoded cookie names. Cookies are scoped by
     * the request URL's path, so the GraphQL call only gets the access cookie while
     * the refresh call also gets the refresh cookie.
     */
    private fun webViewCookieInterceptor(): Interceptor = Interceptor { chain ->
        val request = chain.request()
        val cookies = CookieManager.getInstance().getCookie(request.url.toString())
        val authedRequest = if (!cookies.isNullOrBlank()) {
            request.newBuilder().header("Cookie", cookies).build()
        } else {
            request
        }
        chain.proceed(authedRequest)
    }

    private fun providesHttpLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().setLevel(
            if (MODE_DEBUG)
                HttpLoggingInterceptor.Level.BODY
            else
                HttpLoggingInterceptor.Level.NONE
        )
    }
}