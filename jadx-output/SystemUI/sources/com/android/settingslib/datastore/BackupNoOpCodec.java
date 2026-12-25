package com.android.settingslib.datastore;

import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BackupNoOpCodec implements BackupCodec {
    @Override // com.android.settingslib.datastore.BackupCodec
    public InputStream decode(InputStream inputStream) {
        return inputStream;
    }

    @Override // com.android.settingslib.datastore.BackupCodec
    public OutputStream encode(OutputStream outputStream) {
        return outputStream;
    }

    @Override // com.android.settingslib.datastore.BackupCodec
    public byte getId() {
        return (byte) 0;
    }

    @Override // com.android.settingslib.datastore.BackupCodec
    public String getName() {
        return "N/A";
    }
}
