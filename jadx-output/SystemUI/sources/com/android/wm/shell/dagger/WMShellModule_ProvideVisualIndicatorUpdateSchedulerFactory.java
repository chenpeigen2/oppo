package com.android.wm.shell.dagger;

import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellModule_ProvideVisualIndicatorUpdateSchedulerFactory implements Factory {
    private final Provider bgScopeProvider;
    private final Provider displayControllerProvider;
    private final Provider mainDispatcherProvider;
    private final Provider shellInitProvider;

    private WMShellModule_ProvideVisualIndicatorUpdateSchedulerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.shellInitProvider = provider;
        this.mainDispatcherProvider = provider2;
        this.bgScopeProvider = provider3;
        this.displayControllerProvider = provider4;
    }

    public static WMShellModule_ProvideVisualIndicatorUpdateSchedulerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WMShellModule_ProvideVisualIndicatorUpdateSchedulerFactory(provider, provider2, provider3, provider4);
    }

    public static VisualIndicatorUpdateScheduler provideVisualIndicatorUpdateScheduler(ShellInit shellInit, MainCoroutineDispatcher mainCoroutineDispatcher, CoroutineScope coroutineScope, DisplayController displayController) {
        VisualIndicatorUpdateScheduler visualIndicatorUpdateSchedulerProvideVisualIndicatorUpdateScheduler = WMShellModule.provideVisualIndicatorUpdateScheduler(shellInit, mainCoroutineDispatcher, coroutineScope, displayController);
        visualIndicatorUpdateSchedulerProvideVisualIndicatorUpdateScheduler.getClass();
        return visualIndicatorUpdateSchedulerProvideVisualIndicatorUpdateScheduler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public VisualIndicatorUpdateScheduler get() {
        return provideVisualIndicatorUpdateScheduler((ShellInit) this.shellInitProvider.get(), (MainCoroutineDispatcher) this.mainDispatcherProvider.get(), (CoroutineScope) this.bgScopeProvider.get(), (DisplayController) this.displayControllerProvider.get());
    }
}
