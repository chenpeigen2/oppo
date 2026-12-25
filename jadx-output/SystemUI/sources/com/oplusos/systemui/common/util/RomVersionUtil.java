package com.oplusos.systemui.common.util;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RomVersionUtil {
    public static final RomVersionUtil INSTANCE = new RomVersionUtil();

    public final int getRomVersionCode() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("com.oplus.os.OplusBuild");
            Class[] clsArr = new Class[0];
            return ((Integer) cls.getDeclaredMethod("getOplusOSVERSION", null).invoke(cls, null)).intValue();
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("getRomVersionCode failed. error = "), "RomVersionUtil");
            return 0;
        }
    }
}
