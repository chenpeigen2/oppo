package com.android.systemui.statusbar.window;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepository;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MultiDisplayStatusBarWindowControllerStore extends StatusBarPerDisplayStoreImpl implements StatusBarWindowControllerStore {
    private final StatusBarWindowController.Factory controllerFactory;
    private final DisplayWindowPropertiesRepository displayWindowPropertiesRepository;
    private final Class<StatusBarWindowController> instanceClass;
    private final PerDisplayRepository perDisplaySubcomponentRepo;

    public MultiDisplayStatusBarWindowControllerStore(CoroutineScope coroutineScope, StatusBarWindowController.Factory factory, DisplayWindowPropertiesRepository displayWindowPropertiesRepository, PerDisplayRepository perDisplayRepository, DisplayRepository displayRepository) {
        super(coroutineScope, displayRepository);
        this.controllerFactory = factory;
        this.displayWindowPropertiesRepository = displayWindowPropertiesRepository;
        this.perDisplaySubcomponentRepo = perDisplayRepository;
        this.instanceClass = StatusBarWindowController.class;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public StatusBarWindowController createInstanceForDisplay(int i) {
        DisplayWindowProperties displayWindowProperties;
        SystemUIDisplaySubcomponent systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) this.perDisplaySubcomponentRepo.get(i);
        if (systemUIDisplaySubcomponent == null || (displayWindowProperties = this.displayWindowPropertiesRepository.get(i, 2000)) == null) {
            return null;
        }
        return this.controllerFactory.create(displayWindowProperties.getContext(), displayWindowProperties.getWindowManager(), systemUIDisplaySubcomponent.getStatusBarConfigurationController(), systemUIDisplaySubcomponent.getStatusBarContentInsetsProvider(), i);
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public Class<StatusBarWindowController> getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public Object onDisplayRemovalAction(StatusBarWindowController statusBarWindowController, Continuation continuation) {
        ((StatusBarWindowControllerImpl) statusBarWindowController).stop();
        return Unit.INSTANCE;
    }
}
