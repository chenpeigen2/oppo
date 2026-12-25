package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import com.android.wm.shell.freeform.FreeformTaskTransitionHandler;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarterInitializer;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideFreeformTaskTransitionStarterInitializerFactory implements Factory {
    private final Provider desktopMixedTransitionHandlerProvider;
    private final Provider freeformTaskTransitionHandlerProvider;
    private final Provider shellInitProvider;
    private final Provider windowDecorViewModelProvider;

    private WMShellModule_ProvideFreeformTaskTransitionStarterInitializerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.shellInitProvider = provider;
        this.windowDecorViewModelProvider = provider2;
        this.freeformTaskTransitionHandlerProvider = provider3;
        this.desktopMixedTransitionHandlerProvider = provider4;
    }

    public static WMShellModule_ProvideFreeformTaskTransitionStarterInitializerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WMShellModule_ProvideFreeformTaskTransitionStarterInitializerFactory(provider, provider2, provider3, provider4);
    }

    public static FreeformTaskTransitionStarterInitializer provideFreeformTaskTransitionStarterInitializer(ShellInit shellInit, WindowDecorViewModel windowDecorViewModel, FreeformTaskTransitionHandler freeformTaskTransitionHandler, Optional<DesktopMixedTransitionHandler> optional) {
        FreeformTaskTransitionStarterInitializer freeformTaskTransitionStarterInitializerProvideFreeformTaskTransitionStarterInitializer = WMShellModule.provideFreeformTaskTransitionStarterInitializer(shellInit, windowDecorViewModel, freeformTaskTransitionHandler, optional);
        freeformTaskTransitionStarterInitializerProvideFreeformTaskTransitionStarterInitializer.getClass();
        return freeformTaskTransitionStarterInitializerProvideFreeformTaskTransitionStarterInitializer;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FreeformTaskTransitionStarterInitializer get() {
        return provideFreeformTaskTransitionStarterInitializer((ShellInit) this.shellInitProvider.get(), (WindowDecorViewModel) this.windowDecorViewModelProvider.get(), (FreeformTaskTransitionHandler) this.freeformTaskTransitionHandlerProvider.get(), (Optional) this.desktopMixedTransitionHandlerProvider.get());
    }
}
