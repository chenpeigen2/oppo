package com.oplus.systemui.statusbar.corner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusCutoutDecorProviderImplKt {
    public static final int access$toLayoutGravity(int i, int i2) {
        if (i2 == 0) {
            if (i == 0) {
                return 19;
            }
            if (i != 1) {
                return i != 2 ? 81 : 21;
            }
            return 49;
        }
        if (i2 == 1) {
            if (i == 0) {
                return 81;
            }
            if (i != 1) {
                return i != 2 ? 21 : 49;
            }
            return 19;
        }
        if (i2 != 3) {
            if (i == 0) {
                return 21;
            }
            if (i != 1) {
                return i != 2 ? 49 : 19;
            }
            return 81;
        }
        if (i == 0) {
            return 49;
        }
        if (i != 1) {
            return i != 2 ? 19 : 81;
        }
        return 21;
    }
}
