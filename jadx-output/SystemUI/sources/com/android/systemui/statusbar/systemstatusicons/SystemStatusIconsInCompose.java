package com.android.systemui.statusbar.systemstatusicons;

import com.android.systemui.flags.FlagToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SystemStatusIconsInCompose {
    public static final String FLAG_NAME = "com.android.systemui.status_bar_system_status_icons_in_compose";
    public static final SystemStatusIconsInCompose INSTANCE = new SystemStatusIconsInCompose();

    public final FlagToken getToken() {
        return new FlagToken(FLAG_NAME, false);
    }
}
