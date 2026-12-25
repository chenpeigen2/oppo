package com.android.wm.shell.dagger;

import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.desktopmode.DesktopBackNavTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopBackNavTransitionObserverFactory implements Factory {
    private final Provider backAnimationControllerProvider;
    private final Provider desksOrganizerProvider;
    private final Provider desktopMixedTransitionHandlerProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider shellInitProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideDesktopBackNavTransitionObserverFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.desktopUserRepositoriesProvider = provider;
        this.desktopMixedTransitionHandlerProvider = provider2;
        this.backAnimationControllerProvider = provider3;
        this.desksOrganizerProvider = provider4;
        this.transitionsProvider = provider5;
        this.desktopStateProvider = provider6;
        this.shellInitProvider = provider7;
    }

    public static WMShellModule_ProvideDesktopBackNavTransitionObserverFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        return new WMShellModule_ProvideDesktopBackNavTransitionObserverFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static Optional<DesktopBackNavTransitionObserver> provideDesktopBackNavTransitionObserver(Optional<DesktopUserRepositories> optional, Optional<DesktopMixedTransitionHandler> optional2, Optional<BackAnimationController> optional3, DesksOrganizer desksOrganizer, Transitions transitions, DesktopState desktopState, ShellInit shellInit) {
        Optional<DesktopBackNavTransitionObserver> optionalProvideDesktopBackNavTransitionObserver = WMShellModule.provideDesktopBackNavTransitionObserver(optional, optional2, optional3, desksOrganizer, transitions, desktopState, shellInit);
        optionalProvideDesktopBackNavTransitionObserver.getClass();
        return optionalProvideDesktopBackNavTransitionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopBackNavTransitionObserver> get() {
        return provideDesktopBackNavTransitionObserver((Optional) this.desktopUserRepositoriesProvider.get(), (Optional) this.desktopMixedTransitionHandlerProvider.get(), (Optional) this.backAnimationControllerProvider.get(), (DesksOrganizer) this.desksOrganizerProvider.get(), (Transitions) this.transitionsProvider.get(), (DesktopState) this.desktopStateProvider.get(), (ShellInit) this.shellInitProvider.get());
    }
}
