package live.shahin.helper

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL

object FaviconHelper {
    suspend fun downloadSiteBitmap(website: String?): Bitmap? {
        if (website.isNullOrBlank()) return null
        return withContext(Dispatchers.IO) {
            try {
                val url =
                    URL("https://t3.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=http://$website&size=64")
                val connection = url.openConnection() as HttpURLConnection
                connection.doInput = true
                connection.connect()
                val input = connection.inputStream
                BitmapFactory.decodeStream(input)
            } catch (_: Exception) {
                null
            }
        }
    }

    fun saveBitmapToInternalStorage(context: Context, bitmap: Bitmap, id: String?) {
        if (id.isNullOrBlank()) return
        return try {
            val file = File(context.filesDir, "$id.png")
            val outputStream = FileOutputStream(file)
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream)
            outputStream.flush()
            outputStream.close()

        } catch (_: Exception) {
        }
    }

    fun loadBitmapFromInternalStorage(context: Context, id: String?): Bitmap? {
        if (id.isNullOrBlank()) return null
        return try {
            val file = File(context.filesDir, "$id.png")
            if (!file.exists()) return null
            BitmapFactory.decodeFile(file.absolutePath)
        } catch (_: Exception) {
            null
        }
    }
}