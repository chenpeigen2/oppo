package com.android.wm.shell.dagger.desktop;

import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityUtils;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopModule_ProvideDesktopWallpaperActivityUtilsFactory implements Factory {
    private final Provider shellDesktopStateProvider;

    private DesktopModule_ProvideDesktopWallpaperActivityUtilsFactory(Provider provider) {
        this.shellDesktopStateProvider = provider;
    }

    public static DesktopModule_ProvideDesktopWallpaperActivityUtilsFactory create(Provider provider) {
        return new DesktopModule_ProvideDesktopWallpaperActivityUtilsFactory(provider);
    }

    public static DesktopWallpaperActivityUtils provideDesktopWallpaperActivityUtils(ShellDesktopState shellDesktopState) {
        DesktopWallpaperActivityUtils desktopWallpaperActivityUtilsProvideDesktopWallpaperActivityUtils = DesktopModule.provideDesktopWallpaperActivityUtils(shellDesktopState);
        desktopWallpaperActivityUtilsProvideDesktopWallpaperActivityUtils.getClass();
        return desktopWallpaperActivityUtilsProvideDesktopWallpaperActivityUtils;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopWallpaperActivityUtils get() {
        return provideDesktopWallpaperActivityUtils((ShellDesktopState) this.shellDesktopStateProvider.get());
    }
}
