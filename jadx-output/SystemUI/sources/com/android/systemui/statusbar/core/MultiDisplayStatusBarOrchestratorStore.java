package com.android.systemui.statusbar.core;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.statusbar.core.StatusBarOrchestrator;
import com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl;
import com.android.systemui.statusbar.domain.interactor.StatusBarIconRefreshInteractor;
import com.android.systemui.statusbar.phone.AutoHideController;
import com.android.systemui.statusbar.phone.AutoHideControllerStore;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MultiDisplayStatusBarOrchestratorStore extends StatusBarPerDisplayStoreImpl {
    private final AutoHideControllerStore autoHideControllerStore;
    private final PerDisplayRepository displayScopeRepository;
    private final PerDisplayRepository displaySubcomponentRepo;
    private final StatusBarOrchestrator.Factory factory;
    private final StatusBarInitializerStore initializerStore;
    private final Class<StatusBarOrchestrator> instanceClass;
    private final PerDisplayRepository statusBarIconRefreshInteractor;
    private final StatusBarWindowControllerStore statusBarWindowControllerStore;

    public MultiDisplayStatusBarOrchestratorStore(CoroutineScope coroutineScope, DisplayRepository displayRepository, StatusBarOrchestrator.Factory factory, StatusBarWindowControllerStore statusBarWindowControllerStore, StatusBarInitializerStore statusBarInitializerStore, AutoHideControllerStore autoHideControllerStore, PerDisplayRepository perDisplayRepository, PerDisplayRepository perDisplayRepository2, PerDisplayRepository perDisplayRepository3) {
        super(coroutineScope, displayRepository);
        this.factory = factory;
        this.statusBarWindowControllerStore = statusBarWindowControllerStore;
        this.initializerStore = statusBarInitializerStore;
        this.autoHideControllerStore = autoHideControllerStore;
        this.displayScopeRepository = perDisplayRepository;
        this.statusBarIconRefreshInteractor = perDisplayRepository2;
        this.displaySubcomponentRepo = perDisplayRepository3;
        this.instanceClass = StatusBarOrchestrator.class;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public StatusBarOrchestrator createInstanceForDisplay(int i) {
        StatusBarInitializer statusBarInitializer;
        StatusBarWindowController statusBarWindowController;
        AutoHideController autoHideController;
        CoroutineScope coroutineScope;
        StatusBarIconRefreshInteractor statusBarIconRefreshInteractor;
        ReferenceSysUIDisplaySubcomponent referenceSysUIDisplaySubcomponent = (ReferenceSysUIDisplaySubcomponent) this.displaySubcomponentRepo.get(i);
        if (referenceSysUIDisplaySubcomponent == null || (statusBarInitializer = (StatusBarInitializer) this.initializerStore.forDisplay(i)) == null || (statusBarWindowController = (StatusBarWindowController) this.statusBarWindowControllerStore.forDisplay(i)) == null || (autoHideController = (AutoHideController) this.autoHideControllerStore.forDisplay(i)) == null || (coroutineScope = (CoroutineScope) this.displayScopeRepository.get(i)) == null || (statusBarIconRefreshInteractor = (StatusBarIconRefreshInteractor) this.statusBarIconRefreshInteractor.get(i)) == null) {
            return null;
        }
        return this.factory.create(i, coroutineScope, referenceSysUIDisplaySubcomponent.getStatusBarWindowStateRepository(), referenceSysUIDisplaySubcomponent.getStatusBarModeRepo(), statusBarInitializer, statusBarWindowController, statusBarIconRefreshInteractor, autoHideController);
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public Class<StatusBarOrchestrator> getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public Object onDisplayRemovalAction(StatusBarOrchestrator statusBarOrchestrator, Continuation continuation) {
        statusBarOrchestrator.stop();
        return Unit.INSTANCE;
    }
}
