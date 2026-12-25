package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.fullscreen.FullscreenTaskListener;
import com.android.wm.shell.fullscreen.FullscreenTaskTransitionObserver;
import com.android.wm.shell.packageupdate.PackageUpdateController;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideFullscreenTaskListenerFactory implements Factory {
    private final Provider desktopWallpaperActivityTokenProviderOptionalProvider;
    private final Provider fullscreenDecorControllerProvider;
    private final Provider fullscreenTaskListenerProvider;
    private final Provider packageUpdateControllerOptionalProvider;
    private final Provider recentTasksOptionalProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider syncQueueProvider;
    private final Provider transitionObserverProvider;
    private final Provider windowDecorViewModelOptionalProvider;

    private WMShellBaseModule_ProvideFullscreenTaskListenerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        this.fullscreenTaskListenerProvider = provider;
        this.shellInitProvider = provider2;
        this.shellTaskOrganizerProvider = provider3;
        this.syncQueueProvider = provider4;
        this.recentTasksOptionalProvider = provider5;
        this.windowDecorViewModelOptionalProvider = provider6;
        this.desktopWallpaperActivityTokenProviderOptionalProvider = provider7;
        this.packageUpdateControllerOptionalProvider = provider8;
        this.transitionObserverProvider = provider9;
        this.fullscreenDecorControllerProvider = provider10;
    }

    public static WMShellBaseModule_ProvideFullscreenTaskListenerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        return new WMShellBaseModule_ProvideFullscreenTaskListenerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static FullscreenTaskListener provideFullscreenTaskListener(Optional<FullscreenTaskListener> optional, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, SyncTransactionQueue syncTransactionQueue, Optional<RecentTasksController> optional2, Optional<WindowDecorViewModel> optional3, Optional<DesktopWallpaperActivityTokenProvider> optional4, Optional<PackageUpdateController> optional5, FullscreenTaskTransitionObserver fullscreenTaskTransitionObserver, FullscreenTaskWindowDecorController fullscreenTaskWindowDecorController) {
        FullscreenTaskListener fullscreenTaskListenerProvideFullscreenTaskListener = WMShellBaseModule.provideFullscreenTaskListener(optional, shellInit, shellTaskOrganizer, syncTransactionQueue, optional2, optional3, optional4, optional5, fullscreenTaskTransitionObserver, fullscreenTaskWindowDecorController);
        fullscreenTaskListenerProvideFullscreenTaskListener.getClass();
        return fullscreenTaskListenerProvideFullscreenTaskListener;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FullscreenTaskListener get() {
        return provideFullscreenTaskListener((Optional) this.fullscreenTaskListenerProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (SyncTransactionQueue) this.syncQueueProvider.get(), (Optional) this.recentTasksOptionalProvider.get(), (Optional) this.windowDecorViewModelOptionalProvider.get(), (Optional) this.desktopWallpaperActivityTokenProviderOptionalProvider.get(), (Optional) this.packageUpdateControllerOptionalProvider.get(), (FullscreenTaskTransitionObserver) this.transitionObserverProvider.get(), (FullscreenTaskWindowDecorController) this.fullscreenDecorControllerProvider.get());
    }
}
