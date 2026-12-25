package com.android.systemui.statusbar.data.repository;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.statusbar.events.PrivacyDotViewController;
import com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MultiDisplayPrivacyDotViewControllerStore extends StatusBarPerDisplayStoreImpl implements PrivacyDotViewControllerStore {
    private final PerDisplayRepository displayScopeRepository;
    private final PrivacyDotViewControllerImpl.Factory factory;
    private final Class<PrivacyDotViewController> instanceClass;
    private final PerDisplayRepository perDisplaySubcomponentRepo;

    public MultiDisplayPrivacyDotViewControllerStore(CoroutineScope coroutineScope, DisplayRepository displayRepository, PrivacyDotViewControllerImpl.Factory factory, PerDisplayRepository perDisplayRepository, PerDisplayRepository perDisplayRepository2) {
        super(coroutineScope, displayRepository);
        this.factory = factory;
        this.displayScopeRepository = perDisplayRepository;
        this.perDisplaySubcomponentRepo = perDisplayRepository2;
        this.instanceClass = PrivacyDotViewController.class;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public PrivacyDotViewController createInstanceForDisplay(int i) {
        CoroutineScope coroutineScope;
        SystemUIDisplaySubcomponent systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) this.perDisplaySubcomponentRepo.get(i);
        if (systemUIDisplaySubcomponent == null || (coroutineScope = (CoroutineScope) this.displayScopeRepository.get(i)) == null) {
            return null;
        }
        return this.factory.create(coroutineScope, systemUIDisplaySubcomponent.getStatusBarConfigurationController(), systemUIDisplaySubcomponent.getStatusBarContentInsetsProvider(), i, systemUIDisplaySubcomponent.getSystemStatusAnimationScheduler(), systemUIDisplaySubcomponent.getAvControlsChipInteractor());
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public Class<PrivacyDotViewController> getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public Object onDisplayRemovalAction(PrivacyDotViewController privacyDotViewController, Continuation continuation) {
        ((PrivacyDotViewControllerImpl) privacyDotViewController).stop();
        return Unit.INSTANCE;
    }
}
