package com.android.systemui.shade.shared.flag;

import com.android.systemui.flags.FlagToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DualShadeFlag {
    public static final String FLAG_NAME = "com.android.systemui.dual_shade";
    public static final DualShadeFlag INSTANCE = new DualShadeFlag();

    public final FlagToken getToken() {
        INSTANCE.getClass();
        return new FlagToken(FLAG_NAME, false);
    }
}
