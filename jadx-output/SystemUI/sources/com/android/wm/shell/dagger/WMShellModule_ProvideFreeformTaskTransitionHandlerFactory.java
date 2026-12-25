package com.android.wm.shell.dagger;

import android.os.Handler;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.freeform.FreeformTaskTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideFreeformTaskTransitionHandlerFactory implements Factory {
    private final Provider animExecutorProvider;
    private final Provider animHandlerProvider;
    private final Provider displayControllerProvider;
    private final Provider mainExecutorProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideFreeformTaskTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.transitionsProvider = provider;
        this.displayControllerProvider = provider2;
        this.mainExecutorProvider = provider3;
        this.animExecutorProvider = provider4;
        this.animHandlerProvider = provider5;
    }

    public static WMShellModule_ProvideFreeformTaskTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new WMShellModule_ProvideFreeformTaskTransitionHandlerFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static FreeformTaskTransitionHandler provideFreeformTaskTransitionHandler(Transitions transitions, DisplayController displayController, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, Handler handler) {
        FreeformTaskTransitionHandler freeformTaskTransitionHandlerProvideFreeformTaskTransitionHandler = WMShellModule.provideFreeformTaskTransitionHandler(transitions, displayController, shellExecutor, shellExecutor2, handler);
        freeformTaskTransitionHandlerProvideFreeformTaskTransitionHandler.getClass();
        return freeformTaskTransitionHandlerProvideFreeformTaskTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FreeformTaskTransitionHandler get() {
        return provideFreeformTaskTransitionHandler((Transitions) this.transitionsProvider.get(), (DisplayController) this.displayControllerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (ShellExecutor) this.animExecutorProvider.get(), (Handler) this.animHandlerProvider.get());
    }
}
