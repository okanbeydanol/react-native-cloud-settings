package com.cloudsettings

import android.app.backup.BackupAgentHelper
import android.app.backup.FileBackupHelper
import android.os.ParcelFileDescriptor
import android.app.backup.BackupDataInput
import android.app.backup.BackupDataOutput
import java.io.IOException

class CloudSettingsBackupAgent : BackupAgentHelper() {
    companion object {
        const val FILE_NAME = "cloudsettings.json"
        const val FILES_BACKUP_KEY = "data_file"
    }

    override fun onCreate() {
        val helper = FileBackupHelper(this, FILE_NAME)
        addHelper(FILES_BACKUP_KEY, helper)
    }

    @Throws(IOException::class)
    override fun onBackup(oldState: ParcelFileDescriptor?, data: BackupDataOutput?, newState: ParcelFileDescriptor?) {
        synchronized(this) {
            super.onBackup(oldState, data, newState)
        }
    }

    @Throws(IOException::class)
    override fun onRestore(data: BackupDataInput?, appVersionCode: Int, newState: ParcelFileDescriptor?) {
        synchronized(this) {
            super.onRestore(data, appVersionCode, newState)
        }
    }
}
