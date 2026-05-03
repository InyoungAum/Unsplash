package com.bc.unsplash.common.data.image

import android.content.Context
import com.bc.unsplash.core.network.di.PlainOkHttpClient
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.IOException
import javax.inject.Inject

internal class ImageDownloader @Inject constructor(
    @ApplicationContext private val context: Context,
    @PlainOkHttpClient private val okHttpClient: OkHttpClient
) {

    suspend fun download(url: String, photoId: String): String = withContext(Dispatchers.IO) {
        val dir = File(context.filesDir, LIKED_PHOTOS_DIR).apply { if (!exists()) mkdirs() }
        val file = File(dir, "$photoId.jpg")
        try {
            val request = Request.Builder().url(url).build()
            okHttpClient.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    throw IOException("Image download failed: HTTP ${response.code}")
                }
                val body = response.body ?: throw IOException("Image download failed: empty body")
                file.outputStream().use { out -> body.byteStream().copyTo(out) }
            }
            file.absolutePath
        } catch (t: Throwable) {
            file.delete()
            throw t
        }
    }

    fun delete(path: String) {
        runCatching { File(path).takeIf { it.exists() }?.delete() }
    }

    private companion object {
        const val LIKED_PHOTOS_DIR = "liked_photos"
    }
}