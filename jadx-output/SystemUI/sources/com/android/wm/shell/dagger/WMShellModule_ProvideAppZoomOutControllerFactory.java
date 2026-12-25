package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.appzoomout.AppZoomOutController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideAppZoomOutControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider displayControllerProvider;
    private final Provider displayLayoutProvider;
    private final Provider interactionJankMonitorProvider;
    private final Provider mainExecutorProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;

    private WMShellModule_ProvideAppZoomOutControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellTaskOrganizerProvider = provider3;
        this.displayControllerProvider = provider4;
        this.displayLayoutProvider = provider5;
        this.mainExecutorProvider = provider6;
        this.interactionJankMonitorProvider = provider7;
    }

    public static WMShellModule_ProvideAppZoomOutControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        return new WMShellModule_ProvideAppZoomOutControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static AppZoomOutController provideAppZoomOutController(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, DisplayLayout displayLayout, ShellExecutor shellExecutor, InteractionJankMonitor interactionJankMonitor) {
        AppZoomOutController appZoomOutControllerProvideAppZoomOutController = WMShellModule.provideAppZoomOutController(context, shellInit, shellTaskOrganizer, displayController, displayLayout, shellExecutor, interactionJankMonitor);
        appZoomOutControllerProvideAppZoomOutController.getClass();
        return appZoomOutControllerProvideAppZoomOutController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AppZoomOutController get() {
        return provideAppZoomOutController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (DisplayLayout) this.displayLayoutProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (InteractionJankMonitor) this.interactionJankMonitorProvider.get());
    }
}
