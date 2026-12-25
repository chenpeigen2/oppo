package com.android.settingslib.datastore;

import android.content.Context;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BackupRestoreFileStorage extends BackupRestoreStorage {
    private final Context context;
    private final String storageFilePath;

    public BackupRestoreFileStorage(Context context, String str) {
        this.context = context;
        this.storageFilePath = str;
    }

    public final void checkFilePaths() {
        if (this.storageFilePath.length() == 0 || this.storageFilePath.charAt(0) == File.separatorChar) {
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m(this.storageFilePath, " is not valid path"));
        } else if (!getBackupFile().isAbsolute()) {
            Path$$ExternalSyntheticBUOutline0.m("backupFile is not absolute");
        } else {
            if (getRestoreFile().isAbsolute()) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m("restoreFile is not absolute");
        }
    }

    @Override // com.android.settingslib.datastore.BackupRestoreStorage
    public final List<BackupRestoreEntity> createBackupRestoreEntities() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public File getBackupFile() {
        return new File(BackupRestoreFileStorageKt.getDataDirCompat(this.context), this.storageFilePath);
    }

    public final Context getContext() {
        return this.context;
    }

    public File getRestoreFile() {
        return getBackupFile();
    }

    public final String getStorageFilePath() {
        return this.storageFilePath;
    }

    public void onBackupFinished(File file) {
    }

    public void onRestoreFinished(File file) {
    }

    public void prepareBackup(File file) {
    }
}
