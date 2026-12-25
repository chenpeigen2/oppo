package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopWallpaperActivityTokenProviderFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final WMShellModule_ProvideDesktopWallpaperActivityTokenProviderFactory INSTANCE = new WMShellModule_ProvideDesktopWallpaperActivityTokenProviderFactory();

        private InstanceHolder() {
        }
    }

    public static WMShellModule_ProvideDesktopWallpaperActivityTokenProviderFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DesktopWallpaperActivityTokenProvider provideDesktopWallpaperActivityTokenProvider() {
        DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProviderProvideDesktopWallpaperActivityTokenProvider = WMShellModule.provideDesktopWallpaperActivityTokenProvider();
        desktopWallpaperActivityTokenProviderProvideDesktopWallpaperActivityTokenProvider.getClass();
        return desktopWallpaperActivityTokenProviderProvideDesktopWallpaperActivityTokenProvider;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopWallpaperActivityTokenProvider get() {
        return provideDesktopWallpaperActivityTokenProvider();
    }
}
