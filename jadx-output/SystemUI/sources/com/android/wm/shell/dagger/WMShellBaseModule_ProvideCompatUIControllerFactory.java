package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.compatui.CompatUIStatusManager;
import com.android.wm.shell.compatui.api.CompatUIComponentFactory;
import com.android.wm.shell.compatui.api.CompatUIComponentIdGenerator;
import com.android.wm.shell.compatui.api.CompatUIComponentRepository;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import com.android.wm.shell.compatui.api.CompatUIRepository;
import com.android.wm.shell.compatui.api.CompatUISharedStateRepository;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideCompatUIControllerFactory implements Factory {
    private final Provider accessibilityManagerProvider;
    private final Provider activityTransitionAnimatorProvider;
    private final Provider compatUIComponentFactoryProvider;
    private final Provider compatUIComponentRepositoryProvider;
    private final Provider compatUIConfigurationProvider;
    private final Provider compatUIRepositoryProvider;
    private final Provider compatUIShellCommandHandlerProvider;
    private final Provider compatUIStatusManagerProvider;
    private final Provider componentIdGeneratorProvider;
    private final Provider contextProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider displayControllerProvider;
    private final Provider displayInsetsControllerProvider;
    private final Provider dockStateReaderProvider;
    private final Provider imeControllerProvider;
    private final Provider mainExecutorProvider;
    private final Provider sharedComponentRepositoryProvider;
    private final Provider sharedStateRepositoryProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider startingWindowControllerProvider;
    private final Provider syncQueueProvider;
    private final Provider transitionsLazyProvider;

    private WMShellBaseModule_ProvideCompatUIControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21, Provider provider22, Provider provider23, Provider provider24) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellControllerProvider = provider3;
        this.displayControllerProvider = provider4;
        this.displayInsetsControllerProvider = provider5;
        this.imeControllerProvider = provider6;
        this.syncQueueProvider = provider7;
        this.mainExecutorProvider = provider8;
        this.transitionsLazyProvider = provider9;
        this.dockStateReaderProvider = provider10;
        this.compatUIConfigurationProvider = provider11;
        this.compatUIShellCommandHandlerProvider = provider12;
        this.accessibilityManagerProvider = provider13;
        this.compatUIRepositoryProvider = provider14;
        this.compatUIComponentRepositoryProvider = provider15;
        this.desktopUserRepositoriesProvider = provider16;
        this.sharedComponentRepositoryProvider = provider17;
        this.componentIdGeneratorProvider = provider18;
        this.compatUIComponentFactoryProvider = provider19;
        this.sharedStateRepositoryProvider = provider20;
        this.compatUIStatusManagerProvider = provider21;
        this.desktopStateProvider = provider22;
        this.activityTransitionAnimatorProvider = provider23;
        this.startingWindowControllerProvider = provider24;
    }

    public static WMShellBaseModule_ProvideCompatUIControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21, Provider provider22, Provider provider23, Provider provider24) {
        return new WMShellBaseModule_ProvideCompatUIControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20, provider21, provider22, provider23, provider24);
    }

    public static Optional<CompatUIHandler> provideCompatUIController(Context context, ShellInit shellInit, ShellController shellController, DisplayController displayController, DisplayInsetsController displayInsetsController, DisplayImeController displayImeController, SyncTransactionQueue syncTransactionQueue, ShellExecutor shellExecutor, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, CompatUIRepository compatUIRepository, CompatUIComponentRepository compatUIComponentRepository, Optional<DesktopUserRepositories> optional, CompatUISharedStateRepository compatUISharedStateRepository, CompatUIComponentIdGenerator compatUIComponentIdGenerator, CompatUIComponentFactory compatUIComponentFactory, CompatUISharedStateRepository compatUISharedStateRepository2, CompatUIStatusManager compatUIStatusManager, DesktopState desktopState, Lazy lazy6, Lazy lazy7) {
        Optional<CompatUIHandler> optionalProvideCompatUIController = WMShellBaseModule.provideCompatUIController(context, shellInit, shellController, displayController, displayInsetsController, displayImeController, syncTransactionQueue, shellExecutor, lazy, lazy2, lazy3, lazy4, lazy5, compatUIRepository, compatUIComponentRepository, optional, compatUISharedStateRepository, compatUIComponentIdGenerator, compatUIComponentFactory, compatUISharedStateRepository2, compatUIStatusManager, desktopState, lazy6, lazy7);
        optionalProvideCompatUIController.getClass();
        return optionalProvideCompatUIController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<CompatUIHandler> get() {
        return provideCompatUIController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellController) this.shellControllerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (DisplayInsetsController) this.displayInsetsControllerProvider.get(), (DisplayImeController) this.imeControllerProvider.get(), (SyncTransactionQueue) this.syncQueueProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), DoubleCheck.lazy(this.transitionsLazyProvider), DoubleCheck.lazy(this.dockStateReaderProvider), DoubleCheck.lazy(this.compatUIConfigurationProvider), DoubleCheck.lazy(this.compatUIShellCommandHandlerProvider), DoubleCheck.lazy(this.accessibilityManagerProvider), (CompatUIRepository) this.compatUIRepositoryProvider.get(), (CompatUIComponentRepository) this.compatUIComponentRepositoryProvider.get(), (Optional) this.desktopUserRepositoriesProvider.get(), (CompatUISharedStateRepository) this.sharedComponentRepositoryProvider.get(), (CompatUIComponentIdGenerator) this.componentIdGeneratorProvider.get(), (CompatUIComponentFactory) this.compatUIComponentFactoryProvider.get(), (CompatUISharedStateRepository) this.sharedStateRepositoryProvider.get(), (CompatUIStatusManager) this.compatUIStatusManagerProvider.get(), (DesktopState) this.desktopStateProvider.get(), DoubleCheck.lazy(this.activityTransitionAnimatorProvider), DoubleCheck.lazy(this.startingWindowControllerProvider));
    }
}
