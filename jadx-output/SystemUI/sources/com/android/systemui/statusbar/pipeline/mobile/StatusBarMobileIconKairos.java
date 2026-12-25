package com.android.systemui.statusbar.pipeline.mobile;

import com.android.systemui.flags.FlagToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StatusBarMobileIconKairos {
    public static final String FLAG_NAME = "com.android.systemui.status_bar_mobile_icon_kairos";
    public static final StatusBarMobileIconKairos INSTANCE = new StatusBarMobileIconKairos();

    public final FlagToken getToken() {
        return new FlagToken(FLAG_NAME, false);
    }
}
