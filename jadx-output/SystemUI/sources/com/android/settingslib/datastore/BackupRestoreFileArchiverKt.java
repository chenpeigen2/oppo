package com.android.settingslib.datastore;

import android.util.Log;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BackupRestoreFileArchiverKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.datastore.BackupRestoreFileArchiverKt$toBackupRestoreEntity$1, reason: invalid class name */
    public final class AnonymousClass1 implements BackupRestoreEntity {
        public /* synthetic */ BackupRestoreFileStorage $this_toBackupRestoreEntity;

        @Override // com.android.settingslib.datastore.BackupRestoreEntity
        public final EntityBackupResult backup(BackupContext backupContext, OutputStream outputStream) {
            BackupRestoreFileStorage backupRestoreFileStorage = this.$this_toBackupRestoreEntity;
            if (!backupRestoreFileStorage.enableBackup(backupContext)) {
                Log.i("BackupRestoreStorage", CarZone$$ExternalSyntheticOutline0.m("[", backupRestoreFileStorage.getName(), "] ", getKey(), " backup disabled"));
                return EntityBackupResult.INTACT;
            }
            File backupFile = backupRestoreFileStorage.getBackupFile();
            backupRestoreFileStorage.prepareBackup(backupFile);
            if (!backupFile.exists()) {
                Log.i("BackupRestoreStorage", CarZone$$ExternalSyntheticOutline0.m("[", backupRestoreFileStorage.getName(), "] ", getKey(), " not exist"));
                return EntityBackupResult.DELETE;
            }
            BackupCodec backupCodecDefaultCodec = backupRestoreFileStorage.defaultCodec();
            OutputStream outputStreamWrapBackupOutputStream = backupRestoreFileStorage.wrapBackupOutputStream(backupCodecDefaultCodec, outputStream);
            try {
                FileInputStream fileInputStream = new FileInputStream(backupFile);
                try {
                    long jCopyTo = ByteStreamsKt.copyTo(fileInputStream, outputStreamWrapBackupOutputStream, 8192);
                    CloseableKt.closeFinally(fileInputStream, null);
                    Log.i("BackupRestoreStorage", "[" + backupRestoreFileStorage.getName() + "] " + getKey() + " backup " + jCopyTo + " bytes with " + backupCodecDefaultCodec.getName());
                    CloseableKt.closeFinally(outputStreamWrapBackupOutputStream, null);
                    backupRestoreFileStorage.onBackupFinished(backupFile);
                    return EntityBackupResult.UPDATE;
                } finally {
                }
            } finally {
            }
        }

        @Override // com.android.settingslib.datastore.BackupRestoreEntity
        public /* bridge */ /* synthetic */ BackupCodec codec() {
            return super.codec();
        }

        @Override // com.android.settingslib.datastore.BackupRestoreEntity
        public String getKey() {
            return this.$this_toBackupRestoreEntity.getStorageFilePath();
        }

        @Override // com.android.settingslib.datastore.BackupRestoreEntity
        public final void restore(RestoreContext restoreContext, InputStream inputStream) {
        }
    }

    public static final BackupRestoreEntity toBackupRestoreEntity(BackupRestoreFileStorage backupRestoreFileStorage) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_toBackupRestoreEntity = backupRestoreFileStorage;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
