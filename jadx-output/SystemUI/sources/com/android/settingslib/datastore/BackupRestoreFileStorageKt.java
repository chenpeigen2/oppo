package com.android.settingslib.datastore;

import android.content.Context;
import java.io.File;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BackupRestoreFileStorageKt {
    public static final File getDataDirCompat(Context context) {
        File dataDir = context.getDataDir();
        dataDir.getClass();
        return dataDir;
    }
}
