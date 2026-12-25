package com.android.settingslib.datastore;

import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface BackupRestoreEntity {
    EntityBackupResult backup(BackupContext backupContext, OutputStream outputStream);

    default BackupCodec codec() {
        return null;
    }

    String getKey();

    void restore(RestoreContext restoreContext, InputStream inputStream);
}
