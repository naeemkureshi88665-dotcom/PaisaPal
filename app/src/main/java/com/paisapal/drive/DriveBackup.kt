package com.paisapal.drive

import android.content.Context
import com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAccountCredential
import com.google.api.client.http.javanet.NetHttpTransport
import com.google.api.client.json.gson.GsonFactory
import com.google.api.services.drive.Drive
import com.google.api.services.drive.DriveScopes
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

// shortcut: manual JSON export only; auto-sync and conflict resolution not implemented, add when users ask
object DriveBackup {
    fun buildDrive(ctx: Context, accountEmail: String): Drive {
        val cred = GoogleAccountCredential.usingOAuth2(ctx, listOf(DriveScopes.DRIVE_FILE))
        cred.selectedAccountName = accountEmail
        return Drive.Builder(NetHttpTransport(), GsonFactory(), cred).setApplicationName("PaisaPal").build()
    }

    suspend fun uploadJson(drive: Drive, file: File, name: String) = withContext(Dispatchers.IO) {
        val meta = com.google.api.services.drive.model.File().setName(name).setMimeType("application/json")
        val content = com.google.api.client.http.FileContent("application/json", file)
        drive.files().create(meta, content).setFields("id").execute()
    }
}