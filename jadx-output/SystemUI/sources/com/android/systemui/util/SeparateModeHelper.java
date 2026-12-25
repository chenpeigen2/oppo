package com.android.systemui.util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SeparateModeHelper {
    public static final SeparateModeHelper INSTANCE = new SeparateModeHelper();
    public static volatile boolean separateMode;

    public final boolean getSeparateMode() {
        return separateMode;
    }
}
