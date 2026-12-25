package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver;
import com.android.wm.shell.desktopmode.FreeformFallbackTransitionObserver;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.freeform.FreeformTaskTransitionObserver;
import com.android.wm.shell.freeform.TaskChangeListener;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideFreeformTaskTransitionObserverFactory implements Factory {
    private final Provider desksOrganizerProvider;
    private final Provider desktopInOrderTransitionObserverProvider;
    private final Provider desktopStateProvider;
    private final Provider freeformFallbackTransitionObserverProvider;
    private final Provider shellInitProvider;
    private final Provider taskChangeListenerProvider;
    private final Provider transitionsProvider;
    private final Provider windowDecorViewModelProvider;

    private WMShellModule_ProvideFreeformTaskTransitionObserverFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.shellInitProvider = provider;
        this.transitionsProvider = provider2;
        this.windowDecorViewModelProvider = provider3;
        this.taskChangeListenerProvider = provider4;
        this.desksOrganizerProvider = provider5;
        this.desktopStateProvider = provider6;
        this.desktopInOrderTransitionObserverProvider = provider7;
        this.freeformFallbackTransitionObserverProvider = provider8;
    }

    public static WMShellModule_ProvideFreeformTaskTransitionObserverFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new WMShellModule_ProvideFreeformTaskTransitionObserverFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static FreeformTaskTransitionObserver provideFreeformTaskTransitionObserver(ShellInit shellInit, Transitions transitions, WindowDecorViewModel windowDecorViewModel, Optional<TaskChangeListener> optional, DesksOrganizer desksOrganizer, DesktopState desktopState, Optional<DesktopInOrderTransitionObserver> optional2, Optional<FreeformFallbackTransitionObserver> optional3) {
        FreeformTaskTransitionObserver freeformTaskTransitionObserverProvideFreeformTaskTransitionObserver = WMShellModule.provideFreeformTaskTransitionObserver(shellInit, transitions, windowDecorViewModel, optional, desksOrganizer, desktopState, optional2, optional3);
        freeformTaskTransitionObserverProvideFreeformTaskTransitionObserver.getClass();
        return freeformTaskTransitionObserverProvideFreeformTaskTransitionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FreeformTaskTransitionObserver get() {
        return provideFreeformTaskTransitionObserver((ShellInit) this.shellInitProvider.get(), (Transitions) this.transitionsProvider.get(), (WindowDecorViewModel) this.windowDecorViewModelProvider.get(), (Optional) this.taskChangeListenerProvider.get(), (DesksOrganizer) this.desksOrganizerProvider.get(), (DesktopState) this.desktopStateProvider.get(), (Optional) this.desktopInOrderTransitionObserverProvider.get(), (Optional) this.freeformFallbackTransitionObserverProvider.get());
    }
}
