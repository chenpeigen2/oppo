package com.android.wm.shell.desktopmode.desktopwallpaperactivity;

import com.android.wm.shell.desktopmode.ShellDesktopState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopWallpaperActivityUtils {
    private final ShellDesktopState desktopState;

    public DesktopWallpaperActivityUtils(ShellDesktopState shellDesktopState) {
        this.desktopState = shellDesktopState;
    }

    public final boolean hasDesktopWallpaperActivityEnabled(int i) {
        return !this.desktopState.getShouldShowHomeBehindDesktop();
    }
}
