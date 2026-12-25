package com.android.settingslib.datastore;

import android.app.backup.BackupDataOutput;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BackupContext {
    private final BackupDataOutput data;

    public BackupContext(BackupDataOutput backupDataOutput) {
        this.data = backupDataOutput;
    }

    public final long getQuota() {
        return this.data.getQuota();
    }

    public final int getTransportFlags() {
        return this.data.getTransportFlags();
    }
}
