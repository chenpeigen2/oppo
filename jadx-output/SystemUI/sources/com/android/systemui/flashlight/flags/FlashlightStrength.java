package com.android.systemui.flashlight.flags;

import com.android.systemui.flags.FlagToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashlightStrength {
    public static final String FLAG_NAME = "com.android.systemui.flashlight_strength";
    public static final FlashlightStrength INSTANCE = new FlashlightStrength();

    public final FlagToken getToken() {
        return new FlagToken(FLAG_NAME, true);
    }
}
