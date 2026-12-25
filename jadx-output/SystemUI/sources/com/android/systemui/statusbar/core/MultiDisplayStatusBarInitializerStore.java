package com.android.systemui.statusbar.core;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.statusbar.core.StatusBarInitializer;
import com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MultiDisplayStatusBarInitializerStore extends StatusBarPerDisplayStoreImpl implements StatusBarInitializerStore {
    private final PerDisplayRepository displaySubComponentRepository;
    private final StatusBarInitializer.Factory factory;
    private final Class<StatusBarInitializer> instanceClass;
    private final StatusBarWindowControllerStore statusBarWindowControllerStore;

    public MultiDisplayStatusBarInitializerStore(CoroutineScope coroutineScope, DisplayRepository displayRepository, StatusBarInitializer.Factory factory, StatusBarWindowControllerStore statusBarWindowControllerStore, PerDisplayRepository perDisplayRepository) {
        super(coroutineScope, displayRepository);
        this.factory = factory;
        this.statusBarWindowControllerStore = statusBarWindowControllerStore;
        this.displaySubComponentRepository = perDisplayRepository;
        this.instanceClass = StatusBarInitializer.class;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public StatusBarInitializer createInstanceForDisplay(int i) {
        StatusBarWindowController statusBarWindowController;
        ReferenceSysUIDisplaySubcomponent referenceSysUIDisplaySubcomponent = (ReferenceSysUIDisplaySubcomponent) this.displaySubComponentRepository.get(i);
        if (referenceSysUIDisplaySubcomponent == null || (statusBarWindowController = (StatusBarWindowController) this.statusBarWindowControllerStore.forDisplay(i)) == null) {
            return null;
        }
        return this.factory.create(i, statusBarWindowController, referenceSysUIDisplaySubcomponent.getStatusBarModeRepo(), referenceSysUIDisplaySubcomponent.getStatusBarRootFactory(), referenceSysUIDisplaySubcomponent.getHomeStatusBarComponentFactory());
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public Class<StatusBarInitializer> getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public Object onDisplayRemovalAction(StatusBarInitializer statusBarInitializer, Continuation continuation) {
        ((StatusBarInitializerImpl) statusBarInitializer).stop();
        return Unit.INSTANCE;
    }
}
