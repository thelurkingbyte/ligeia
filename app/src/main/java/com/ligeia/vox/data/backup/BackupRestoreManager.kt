package com.ligeia.vox.data.backup

import android.content.Context
import android.net.Uri
import android.os.ParcelFileDescriptor
import org.json.JSONArray
import org.json.JSONObject
import java.io.*

object BackupRestoreManager {

    private const val FILE_NAME = "ligeia_backup.json"
    private const val VERSION = 1

    data class BackupData(
        val version: Int = VERSION,
        val trackCount: Int = 0,
        val settings: Map<String, String> = emptyMap()
    )

    fun backupToFile(context: Context, trackCount: Int, settings: Map<String, String>): File {
        val data = JSONObject()
        data.put("version", VERSION)
        data.put("trackCount", trackCount)
        val settingsObj = JSONObject()
        settings.forEach { (k, v) -> settingsObj.put(k, v) }
        data.put("settings", settingsObj)

        val file = File(context.filesDir, FILE_NAME)
        FileOutputStream(file).use { fos ->
            data.write(fos)
            fos.write("\n".toByteArray())
        }
        return file
    }

    fun restoreFromFile(context: Context, file: File): BackupData {
        FileInputStream(file).use { fis ->
            val data = JSONObject(String(fis.readAllBytes()))
            return BackupData(
                version = data.optInt("version", 0),
                trackCount = data.optInt("trackCount", 0),
                settings = data.optJSONObject("settings")?.keys()?.asSequence()?.associate { key ->
                    key to data.optJSONObject("settings")?.optString(key) ?: ""
                } ?: emptyMap()
            )
        }
    }

    fun backupToUri(context: Context, uri: Uri, trackCount: Int, settings: Map<String, String>): Boolean {
        return try {
            context.contentResolver.openFileDescriptor(uri, "w")?.use { pfd ->
                val data = JSONObject()
                data.put("version", VERSION)
                data.put("trackCount", trackCount)
                val settingsObj = JSONObject()
                settings.forEach { (k, v) -> settingsObj.put(k, v) }
                data.put("settings", settingsObj)
                FileOutputStream(pfd.fileDescriptor).use { fos ->
                    fos.write(data.toString(2).toByteArray())
                    fos.write("\n".toByteArray())
                }
                true
            } ?: false
        } catch (e: Exception) {
            false
        }
    }

    fun restoreFromUri(context: Context, uri: Uri): BackupData? {
        return try {
            context.contentResolver.openFileDescriptor(uri, "r")?.use { pfd ->
                val input = FileInputStream(pfd.fileDescriptor)
                val data = JSONObject(String(input.readAllBytes()))
                input.close()
                BackupData(
                    version = data.optInt("version", 0),
                    trackCount = data.optInt("trackCount", 0),
                    settings = data.optJSONObject("settings")?.keys()?.asSequence()?.associate { key ->
                        key to data.optJSONObject("settings")?.optString(key) ?: ""
                    } ?: emptyMap()
                )
            } ?: null
        } catch (e: Exception) {
            null
        }
    }

    fun getDefaultBackupFile(context: Context): File =
        File(context.filesDir, FILE_NAME)
}
