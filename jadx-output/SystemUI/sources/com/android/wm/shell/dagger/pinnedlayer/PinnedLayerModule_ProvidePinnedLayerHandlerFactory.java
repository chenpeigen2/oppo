package com.android.wm.shell.dagger.pinnedlayer;

import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.NormalAppLayerController;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerPermissionObserver;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerUiState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PinnedLayerModule_ProvidePinnedLayerHandlerFactory implements Factory {
    private final Provider desktopTasksControllerProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider normalAppLayerControllerProvider;
    private final Provider pinnedLayerControllerProvider;
    private final Provider pinnedLayerPermissionObserverProvider;
    private final Provider pinnedLayerUiStateProvider;
    private final Provider shellInitProvider;
    private final Provider transitionsProvider;

    private PinnedLayerModule_ProvidePinnedLayerHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.shellInitProvider = provider;
        this.transitionsProvider = provider2;
        this.pinnedLayerControllerProvider = provider3;
        this.pinnedLayerUiStateProvider = provider4;
        this.pinnedLayerPermissionObserverProvider = provider5;
        this.normalAppLayerControllerProvider = provider6;
        this.desktopTasksControllerProvider = provider7;
        this.desktopUserRepositoriesProvider = provider8;
    }

    public static PinnedLayerModule_ProvidePinnedLayerHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new PinnedLayerModule_ProvidePinnedLayerHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static Optional<PinnedLayerHandler> providePinnedLayerHandler(ShellInit shellInit, Transitions transitions, Optional<PinnedLayerController> optional, Optional<PinnedLayerUiState> optional2, Optional<PinnedLayerPermissionObserver> optional3, Optional<NormalAppLayerController> optional4, Optional<DesktopTasksController> optional5, Optional<DesktopUserRepositories> optional6) {
        Optional<PinnedLayerHandler> optionalProvidePinnedLayerHandler = PinnedLayerModule.INSTANCE.providePinnedLayerHandler(shellInit, transitions, optional, optional2, optional3, optional4, optional5, optional6);
        optionalProvidePinnedLayerHandler.getClass();
        return optionalProvidePinnedLayerHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<PinnedLayerHandler> get() {
        return providePinnedLayerHandler((ShellInit) this.shellInitProvider.get(), (Transitions) this.transitionsProvider.get(), (Optional) this.pinnedLayerControllerProvider.get(), (Optional) this.pinnedLayerUiStateProvider.get(), (Optional) this.pinnedLayerPermissionObserverProvider.get(), (Optional) this.normalAppLayerControllerProvider.get(), (Optional) this.desktopTasksControllerProvider.get(), (Optional) this.desktopUserRepositoriesProvider.get());
    }
}
