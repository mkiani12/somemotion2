package live.shahin.data

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

// Auth is attached automatically by RetrofitClient's WebView-cookie interceptor
// (`asm_at` / `asm_rt`, which core-api sets at path `/`), so no Cookie headers are passed here.
interface ApiService {
    @POST("graphql")
    suspend fun getWebsites(
        @Body request: GetProjectsRequest = GetProjectsRequest()
    ): ProjectsResponse

    @POST("graphql")
    suspend fun getStats(
        @Body request: WidgetStatsRequest
    ): WidgetStatsResponse

    // Refresh is a POST; the refresh cookie travels via the interceptor and the
    // server returns new Set-Cookie headers (HTTP 204).
    @POST("auth/refresh")
    suspend fun refreshToken(): Response<Unit>
}
