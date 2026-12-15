
package ac.cr.utn.campusgo.data.datasource.local

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.util.UUID

class PhotoStorageException(message: String, cause: Throwable? = null) :
    RuntimeException(message, cause)

interface PhotoLocalDataSource {
    fun save(bitmap: Bitmap): Uri
    fun delete(uri: Uri)
}

class InternalPhotoLocalDataSource(
    context: Context
) : PhotoLocalDataSource {

    private val directory = File(context.filesDir, "campusgo_photos").apply {
        if (!exists() && !mkdirs()) {
            throw PhotoStorageException("Unable to create the photo directory.")
        }
    }

    override fun save(bitmap: Bitmap): Uri {
        val file = File(directory, "${UUID.randomUUID()}.jpg")

        try {
            FileOutputStream(file).use { output ->
                if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 90, output)) {
                    throw PhotoStorageException("Unable to encode the photo.")
                }
                output.fd.sync()
            }
            return Uri.fromFile(file)
        } catch (exception: Exception) {
            file.delete()
            if (exception is PhotoStorageException) throw exception
            throw PhotoStorageException("Unable to save the photo.", exception)
        }
    }

    override fun delete(uri: Uri) {
        if (uri.scheme != "file") return

        val file = File(requireNotNull(uri.path)).canonicalFile
        if (file.parentFile != directory.canonicalFile) {
            throw PhotoStorageException("The photo does not belong to CampusGo storage.")
        }

        if (file.exists() && !file.delete()) {
            throw PhotoStorageException("Unable to delete the photo.")
        }
    }
}
