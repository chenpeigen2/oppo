package com.android.systemui.statusbar.phone;

import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepository;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl;
import com.android.systemui.statusbar.phone.AutoHideControllerImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MultiDisplayAutoHideControllerStore extends StatusBarPerDisplayStoreImpl implements AutoHideControllerStore {
    private final AutoHideControllerImpl.Factory autoHideControllerFactory;
    private final DisplayWindowPropertiesRepository displayWindowPropertiesRepository;
    private final Class<AutoHideController> instanceClass;

    public MultiDisplayAutoHideControllerStore(CoroutineScope coroutineScope, DisplayRepository displayRepository, DisplayWindowPropertiesRepository displayWindowPropertiesRepository, AutoHideControllerImpl.Factory factory) {
        super(coroutineScope, displayRepository);
        this.displayWindowPropertiesRepository = displayWindowPropertiesRepository;
        this.autoHideControllerFactory = factory;
        this.instanceClass = AutoHideController.class;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public AutoHideController createInstanceForDisplay(int i) {
        DisplayWindowProperties displayWindowProperties = this.displayWindowPropertiesRepository.get(i, 2000);
        if (displayWindowProperties == null) {
            return null;
        }
        return this.autoHideControllerFactory.create(displayWindowProperties.getContext());
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public Class<AutoHideController> getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public Object onDisplayRemovalAction(AutoHideController autoHideController, Continuation continuation) {
        AutoHideControllerImpl autoHideControllerImpl = (AutoHideControllerImpl) autoHideController;
        autoHideControllerImpl.mHandler.removeCallbacks(autoHideControllerImpl.mAutoHide);
        return Unit.INSTANCE;
    }
}
