package com.android.wm.shell.dagger;

import android.os.Handler;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellCoroutinesModule_ProvideDesktopDispatcherFactory implements Factory {
    private final Provider desktopHandlerProvider;
    private final WMShellCoroutinesModule module;

    private WMShellCoroutinesModule_ProvideDesktopDispatcherFactory(WMShellCoroutinesModule wMShellCoroutinesModule, Provider provider) {
        this.module = wMShellCoroutinesModule;
        this.desktopHandlerProvider = provider;
    }

    public static WMShellCoroutinesModule_ProvideDesktopDispatcherFactory create(WMShellCoroutinesModule wMShellCoroutinesModule, Provider provider) {
        return new WMShellCoroutinesModule_ProvideDesktopDispatcherFactory(wMShellCoroutinesModule, provider);
    }

    public static MainCoroutineDispatcher provideDesktopDispatcher(WMShellCoroutinesModule wMShellCoroutinesModule, Handler handler) {
        MainCoroutineDispatcher mainCoroutineDispatcherProvideDesktopDispatcher = wMShellCoroutinesModule.provideDesktopDispatcher(handler);
        mainCoroutineDispatcherProvideDesktopDispatcher.getClass();
        return mainCoroutineDispatcherProvideDesktopDispatcher;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public MainCoroutineDispatcher get() {
        return provideDesktopDispatcher(this.module, (Handler) this.desktopHandlerProvider.get());
    }
}
