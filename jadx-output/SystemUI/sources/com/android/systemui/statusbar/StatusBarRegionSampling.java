package com.android.systemui.statusbar;

import com.android.systemui.flags.FlagToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StatusBarRegionSampling {
    public static final String FLAG_NAME = "com.android.systemui.status_bar_region_sampling";
    public static final StatusBarRegionSampling INSTANCE = new StatusBarRegionSampling();

    public final FlagToken getToken() {
        return new FlagToken(FLAG_NAME, true);
    }
}
