package com.android.systemui.statusbar.core;

import com.android.systemui.flags.FlagToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NewStatusBarIcons {
    public static final String FLAG_NAME = "com.android.settingslib.flags.new_status_bar_icons";
    public static final NewStatusBarIcons INSTANCE = new NewStatusBarIcons();

    public final FlagToken getToken() {
        return new FlagToken(FLAG_NAME, true);
    }
}
