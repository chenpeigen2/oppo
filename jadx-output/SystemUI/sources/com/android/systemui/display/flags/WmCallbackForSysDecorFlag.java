package com.android.systemui.display.flags;

import android.window.DesktopExperienceFlags;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WmCallbackForSysDecorFlag {
    public static final WmCallbackForSysDecorFlag INSTANCE = new WmCallbackForSysDecorFlag();
    public static final String FLAG_NAME = "com.android.window.flags.enable_sys_decors_callbacks_via_wm";
    private static final DesktopExperienceFlags.DesktopExperienceFlag FLAG = new DesktopExperienceFlags.DesktopExperienceFlag(WmCallbackForSysDecorFlag$FLAG$1.INSTANCE, true, FLAG_NAME);

    public static final boolean isEnabled() {
        return FLAG.isTrue() && DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue();
    }
}
