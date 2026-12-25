package com.android.settingslib.datastore;

import android.app.backup.BackupDataInputStream;
import com.google.common.io.ByteStreams;
import java.io.FilterInputStream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LimitedNoCloseInputStream extends FilterInputStream {
    /* JADX WARN: Illegal instructions before constructor call */
    public LimitedNoCloseInputStream(BackupDataInputStream backupDataInputStream) {
        long size = backupDataInputStream.size();
        int i = ByteStreams.$r8$clinit;
        super(new ByteStreams.LimitedInputStream(backupDataInputStream, size));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
