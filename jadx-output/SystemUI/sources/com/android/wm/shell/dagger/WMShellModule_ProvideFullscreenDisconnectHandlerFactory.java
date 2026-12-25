package com.android.wm.shell.dagger;

import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.fullscreen.FullscreenDisconnectHandler;
import com.android.wm.shell.fullscreen.FullscreenReconnectHandler;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideFullscreenDisconnectHandlerFactory implements Factory {
    private final Provider fullscreenReconnectHandlerProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellTaskOrganizerProvider;

    private WMShellModule_ProvideFullscreenDisconnectHandlerFactory(Provider provider, Provider provider2, Provider provider3) {
        this.shellTaskOrganizerProvider = provider;
        this.rootTaskDisplayAreaOrganizerProvider = provider2;
        this.fullscreenReconnectHandlerProvider = provider3;
    }

    public static WMShellModule_ProvideFullscreenDisconnectHandlerFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellModule_ProvideFullscreenDisconnectHandlerFactory(provider, provider2, provider3);
    }

    public static Optional<FullscreenDisconnectHandler> provideFullscreenDisconnectHandler(ShellTaskOrganizer shellTaskOrganizer, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, FullscreenReconnectHandler fullscreenReconnectHandler) {
        Optional<FullscreenDisconnectHandler> optionalProvideFullscreenDisconnectHandler = WMShellModule.provideFullscreenDisconnectHandler(shellTaskOrganizer, rootTaskDisplayAreaOrganizer, fullscreenReconnectHandler);
        optionalProvideFullscreenDisconnectHandler.getClass();
        return optionalProvideFullscreenDisconnectHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<FullscreenDisconnectHandler> get() {
        return provideFullscreenDisconnectHandler((ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (FullscreenReconnectHandler) this.fullscreenReconnectHandlerProvider.get());
    }
}
