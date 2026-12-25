package com.android.wm.shell.dagger.desktop;

import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.desktopmode.desktoptaskshandlers.DesktopTasksTransitionHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopModule_ProvideDesktopTasksTransitionHandlerFactory implements Factory {
    private final Provider desktopStateProvider;
    private final Provider desktopTasksControllerProvider;
    private final Provider shellInitProvider;
    private final Provider transitionsProvider;

    private DesktopModule_ProvideDesktopTasksTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.transitionsProvider = provider;
        this.shellInitProvider = provider2;
        this.desktopStateProvider = provider3;
        this.desktopTasksControllerProvider = provider4;
    }

    public static DesktopModule_ProvideDesktopTasksTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new DesktopModule_ProvideDesktopTasksTransitionHandlerFactory(provider, provider2, provider3, provider4);
    }

    public static DesktopTasksTransitionHandler provideDesktopTasksTransitionHandler(Transitions transitions, ShellInit shellInit, ShellDesktopState shellDesktopState, Optional<DesktopTasksController> optional) {
        DesktopTasksTransitionHandler desktopTasksTransitionHandlerProvideDesktopTasksTransitionHandler = DesktopModule.provideDesktopTasksTransitionHandler(transitions, shellInit, shellDesktopState, optional);
        desktopTasksTransitionHandlerProvideDesktopTasksTransitionHandler.getClass();
        return desktopTasksTransitionHandlerProvideDesktopTasksTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopTasksTransitionHandler get() {
        return provideDesktopTasksTransitionHandler((Transitions) this.transitionsProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellDesktopState) this.desktopStateProvider.get(), (Optional) this.desktopTasksControllerProvider.get());
    }
}
