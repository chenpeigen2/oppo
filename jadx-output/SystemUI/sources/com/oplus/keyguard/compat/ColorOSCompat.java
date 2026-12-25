package com.oplus.keyguard.compat;

import com.oplus.os.OplusBuild;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ColorOSCompat {
    public static final ColorOSCompat INSTANCE = new ColorOSCompat();

    public static boolean check(int i, int i2) {
        int i3 = OplusBuild.VERSION.SDK_VERSION;
        if (i3 > i) {
            return true;
        }
        return i3 == i && OplusBuild.VERSION.SDK_SUB_VERSION >= i2;
    }
}
