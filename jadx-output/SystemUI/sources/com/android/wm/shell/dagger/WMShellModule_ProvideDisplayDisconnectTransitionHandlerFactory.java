package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DisplayDisconnectTransitionHandler;
import com.android.wm.shell.desktopmode.PipDisplayDisconnectHandler;
import com.android.wm.shell.fullscreen.FullscreenDisconnectHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDisplayDisconnectTransitionHandlerFactory implements Factory {
    private final Provider desktopTasksControllerProvider;
    private final Provider fullscreenDisconnectHandlerProvider;
    private final Provider pinnedLayerControllerProvider;
    private final Provider pipDisplayDisconnectHandlerProvider;
    private final Provider shellInitProvider;
    private final Provider splitScreenOptionalProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideDisplayDisconnectTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.shellInitProvider = provider;
        this.transitionsProvider = provider2;
        this.splitScreenOptionalProvider = provider3;
        this.desktopTasksControllerProvider = provider4;
        this.fullscreenDisconnectHandlerProvider = provider5;
        this.pinnedLayerControllerProvider = provider6;
        this.pipDisplayDisconnectHandlerProvider = provider7;
    }

    public static WMShellModule_ProvideDisplayDisconnectTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        return new WMShellModule_ProvideDisplayDisconnectTransitionHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static Optional<DisplayDisconnectTransitionHandler> provideDisplayDisconnectTransitionHandler(ShellInit shellInit, Transitions transitions, Optional<SplitScreenController> optional, Optional<DesktopTasksController> optional2, Optional<FullscreenDisconnectHandler> optional3, Optional<PinnedLayerController> optional4, Optional<PipDisplayDisconnectHandler> optional5) {
        Optional<DisplayDisconnectTransitionHandler> optionalProvideDisplayDisconnectTransitionHandler = WMShellModule.provideDisplayDisconnectTransitionHandler(shellInit, transitions, optional, optional2, optional3, optional4, optional5);
        optionalProvideDisplayDisconnectTransitionHandler.getClass();
        return optionalProvideDisplayDisconnectTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DisplayDisconnectTransitionHandler> get() {
        return provideDisplayDisconnectTransitionHandler((ShellInit) this.shellInitProvider.get(), (Transitions) this.transitionsProvider.get(), (Optional) this.splitScreenOptionalProvider.get(), (Optional) this.desktopTasksControllerProvider.get(), (Optional) this.fullscreenDisconnectHandlerProvider.get(), (Optional) this.pinnedLayerControllerProvider.get(), (Optional) this.pipDisplayDisconnectHandlerProvider.get());
    }
}
