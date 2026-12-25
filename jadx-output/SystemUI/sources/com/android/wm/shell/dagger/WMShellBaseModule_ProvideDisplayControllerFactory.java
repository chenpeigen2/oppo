package com.android.wm.shell.dagger;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.IWindowManager;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideDisplayControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopStateProvider;
    private final Provider displayManagerProvider;
    private final Provider mainExecutorProvider;
    private final Provider shellInitProvider;
    private final Provider wmServiceProvider;

    private WMShellBaseModule_ProvideDisplayControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        this.contextProvider = provider;
        this.wmServiceProvider = provider2;
        this.shellInitProvider = provider3;
        this.mainExecutorProvider = provider4;
        this.displayManagerProvider = provider5;
        this.desktopStateProvider = provider6;
    }

    public static WMShellBaseModule_ProvideDisplayControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new WMShellBaseModule_ProvideDisplayControllerFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static DisplayController provideDisplayController(Context context, IWindowManager iWindowManager, ShellInit shellInit, ShellExecutor shellExecutor, DisplayManager displayManager, DesktopState desktopState) {
        DisplayController displayControllerProvideDisplayController = WMShellBaseModule.provideDisplayController(context, iWindowManager, shellInit, shellExecutor, displayManager, desktopState);
        displayControllerProvideDisplayController.getClass();
        return displayControllerProvideDisplayController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DisplayController get() {
        return provideDisplayController((Context) this.contextProvider.get(), (IWindowManager) this.wmServiceProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (DisplayManager) this.displayManagerProvider.get(), (DesktopState) this.desktopStateProvider.get());
    }
}
