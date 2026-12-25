package com.android.systemui.clock;

import com.android.systemui.flags.FlagToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ClockModernization {
    public static final String FLAG_NAME = "com.android.systemui.clock_modernization";
    public static final ClockModernization INSTANCE = new ClockModernization();

    public final FlagToken getToken() {
        return new FlagToken(FLAG_NAME, false);
    }
}
