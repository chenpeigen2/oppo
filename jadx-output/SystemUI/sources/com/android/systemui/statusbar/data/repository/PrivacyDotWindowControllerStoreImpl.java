package com.android.systemui.statusbar.data.repository;

import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepository;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.statusbar.events.PrivacyDotViewController;
import com.android.systemui.statusbar.events.PrivacyDotWindowController;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacyDotWindowControllerStoreImpl extends StatusBarPerDisplayStoreImpl implements PrivacyDotWindowControllerStore {
    private final DisplayWindowPropertiesRepository displayWindowPropertiesRepository;
    private final Class<PrivacyDotWindowController> instanceClass;
    private final PrivacyDotViewControllerStore privacyDotViewControllerStore;
    private final PrivacyDotWindowController.Factory windowControllerFactory;

    public PrivacyDotWindowControllerStoreImpl(CoroutineScope coroutineScope, DisplayRepository displayRepository, PrivacyDotWindowController.Factory factory, DisplayWindowPropertiesRepository displayWindowPropertiesRepository, PrivacyDotViewControllerStore privacyDotViewControllerStore) {
        super(coroutineScope, displayRepository);
        this.windowControllerFactory = factory;
        this.displayWindowPropertiesRepository = displayWindowPropertiesRepository;
        this.privacyDotViewControllerStore = privacyDotViewControllerStore;
        this.instanceClass = PrivacyDotWindowController.class;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public PrivacyDotWindowController createInstanceForDisplay(int i) {
        PrivacyDotViewController privacyDotViewController;
        if (i == 0) {
            Path$$ExternalSyntheticBUOutline0.m("This class should only be used for connected displays");
            return null;
        }
        DisplayWindowProperties displayWindowProperties = this.displayWindowPropertiesRepository.get(i, 2024);
        if (displayWindowProperties == null || (privacyDotViewController = (PrivacyDotViewController) this.privacyDotViewControllerStore.forDisplay(i)) == null) {
            return null;
        }
        return this.windowControllerFactory.create(i, privacyDotViewController, displayWindowProperties.getWindowManager(), displayWindowProperties.getLayoutInflater());
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public Class<PrivacyDotWindowController> getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public Object onDisplayRemovalAction(PrivacyDotWindowController privacyDotWindowController, Continuation continuation) {
        privacyDotWindowController.stop();
        return Unit.INSTANCE;
    }
}
