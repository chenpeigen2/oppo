package com.android.wm.shell.dagger;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.api.DesktopMode;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstListenerManager;
import com.android.wm.shell.desktopmode.homescreenpeeking.DesktopHomeScreenPeekController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellModule_ProvideDesktopModeFactory implements Factory {
    private final Provider desktopFirstListenerManagerProvider;
    private final Provider desktopHomeScreenPeekControllerProvider;
    private final Provider desktopTasksControllerProvider;
    private final Provider mainExecutorProvider;

    private WMShellModule_ProvideDesktopModeFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.desktopTasksControllerProvider = provider;
        this.desktopFirstListenerManagerProvider = provider2;
        this.desktopHomeScreenPeekControllerProvider = provider3;
        this.mainExecutorProvider = provider4;
    }

    public static WMShellModule_ProvideDesktopModeFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WMShellModule_ProvideDesktopModeFactory(provider, provider2, provider3, provider4);
    }

    public static DesktopMode provideDesktopMode(Optional<DesktopTasksController> optional, Optional<DesktopFirstListenerManager> optional2, DesktopHomeScreenPeekController desktopHomeScreenPeekController, ShellExecutor shellExecutor) {
        DesktopMode desktopModeProvideDesktopMode = WMShellModule.provideDesktopMode(optional, optional2, desktopHomeScreenPeekController, shellExecutor);
        desktopModeProvideDesktopMode.getClass();
        return desktopModeProvideDesktopMode;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopMode get() {
        return provideDesktopMode((Optional) this.desktopTasksControllerProvider.get(), (Optional) this.desktopFirstListenerManagerProvider.get(), (DesktopHomeScreenPeekController) this.desktopHomeScreenPeekControllerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
