package com.oplus.keyguard.compat.os;

import com.oplus.wrapper.os.SystemProperties;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CompatSystemProperties {
    public static final CompatSystemProperties INSTANCE = new CompatSystemProperties();

    public static final String get(String str, String str2) {
        return SystemProperties.get(str, str2);
    }

    public static final boolean getBoolean(String str, boolean z) {
        return SystemProperties.getBoolean(str, z);
    }

    public static final int getInt(String str, int i) {
        return SystemProperties.getInt(str, i);
    }
}
