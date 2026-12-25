package com.android.wm.shell.dagger;

import android.view.IWindowManager;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.SystemWindows;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideSystemWindowsFactory implements Factory {
    private final Provider displayControllerProvider;
    private final Provider wmServiceProvider;

    private WMShellBaseModule_ProvideSystemWindowsFactory(Provider provider, Provider provider2) {
        this.displayControllerProvider = provider;
        this.wmServiceProvider = provider2;
    }

    public static WMShellBaseModule_ProvideSystemWindowsFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideSystemWindowsFactory(provider, provider2);
    }

    public static SystemWindows provideSystemWindows(DisplayController displayController, IWindowManager iWindowManager) {
        SystemWindows systemWindowsProvideSystemWindows = WMShellBaseModule.provideSystemWindows(displayController, iWindowManager);
        systemWindowsProvideSystemWindows.getClass();
        return systemWindowsProvideSystemWindows;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SystemWindows get() {
        return provideSystemWindows((DisplayController) this.displayControllerProvider.get(), (IWindowManager) this.wmServiceProvider.get());
    }
}
