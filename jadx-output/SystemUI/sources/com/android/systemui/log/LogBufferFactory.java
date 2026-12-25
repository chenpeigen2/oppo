package com.android.systemui.log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface LogBufferFactory {
    static /* synthetic */ LogBuffer create$default(LogBufferFactory logBufferFactory, String str, int i, boolean z, String str2, int i2) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = (i2 & 8) == 0;
        if ((i2 & 16) != 0) {
            str2 = LogBuffer.DEFAULT_LOGBUFFER_TRACK_NAME;
        }
        return logBufferFactory.create(str, i, z, z2, str2);
    }

    LogBuffer create(String str, int i, boolean z, boolean z2, String str2);

    LogBuffer getOrCreate(String str, int i, boolean z, boolean z2, String str2);
}
