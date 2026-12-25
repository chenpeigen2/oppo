package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.HomeTransitionObserver;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideHomeTransitionObserverFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desksOrganizerProvider;
    private final Provider desktopStateProvider;
    private final Provider displayInsetsControllerProvider;
    private final Provider mainExecutorProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;

    private WMShellBaseModule_ProvideHomeTransitionObserverFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.contextProvider = provider;
        this.mainExecutorProvider = provider2;
        this.displayInsetsControllerProvider = provider3;
        this.shellControllerProvider = provider4;
        this.shellInitProvider = provider5;
        this.desktopStateProvider = provider6;
        this.desksOrganizerProvider = provider7;
    }

    public static WMShellBaseModule_ProvideHomeTransitionObserverFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        return new WMShellBaseModule_ProvideHomeTransitionObserverFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static HomeTransitionObserver provideHomeTransitionObserver(Context context, ShellExecutor shellExecutor, DisplayInsetsController displayInsetsController, ShellController shellController, ShellInit shellInit, DesktopState desktopState, Optional<DesksOrganizer> optional) {
        HomeTransitionObserver homeTransitionObserverProvideHomeTransitionObserver = WMShellBaseModule.provideHomeTransitionObserver(context, shellExecutor, displayInsetsController, shellController, shellInit, desktopState, optional);
        homeTransitionObserverProvideHomeTransitionObserver.getClass();
        return homeTransitionObserverProvideHomeTransitionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public HomeTransitionObserver get() {
        return provideHomeTransitionObserver((Context) this.contextProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (DisplayInsetsController) this.displayInsetsControllerProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellInit) this.shellInitProvider.get(), (DesktopState) this.desktopStateProvider.get(), (Optional) this.desksOrganizerProvider.get());
    }
}
