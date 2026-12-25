package com.android.systemui.statusbar.data.repository;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.phone.LightBarController;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LightBarControllerStoreImpl extends StatusBarPerDisplayStoreImpl implements LightBarControllerStore {
    private final PerDisplayRepository displayScopeRepository;
    private final PerDisplayRepository displaySubComponentRepository;
    private final LightBarControllerImpl.Factory factory;
    private final Class<LightBarController> instanceClass;

    public LightBarControllerStoreImpl(CoroutineScope coroutineScope, DisplayRepository displayRepository, LightBarControllerImpl.Factory factory, PerDisplayRepository perDisplayRepository, PerDisplayRepository perDisplayRepository2) {
        super(coroutineScope, displayRepository);
        this.factory = factory;
        this.displayScopeRepository = perDisplayRepository;
        this.displaySubComponentRepository = perDisplayRepository2;
        this.instanceClass = LightBarController.class;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public LightBarController createInstanceForDisplay(int i) {
        SystemUIDisplaySubcomponent systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) this.displaySubComponentRepository.get(i);
        if (systemUIDisplaySubcomponent == null) {
            return null;
        }
        DarkIconDispatcher darkIconDispatcher = systemUIDisplaySubcomponent.getDarkIconDispatcher();
        StatusBarModePerDisplayRepository statusBarModeRepo = systemUIDisplaySubcomponent.getStatusBarModeRepo();
        CoroutineScope coroutineScope = (CoroutineScope) this.displayScopeRepository.get(i);
        if (coroutineScope == null) {
            return null;
        }
        LightBarControllerImpl lightBarControllerImplCreate = this.factory.create(i, coroutineScope, darkIconDispatcher, statusBarModeRepo);
        lightBarControllerImplCreate.start();
        return lightBarControllerImplCreate;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public Class<LightBarController> getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStoreImpl
    public Object onDisplayRemovalAction(LightBarController lightBarController, Continuation continuation) {
        LightBarControllerImpl lightBarControllerImpl = (LightBarControllerImpl) lightBarController;
        lightBarControllerImpl.mDumpManager.unregisterDumpable(lightBarControllerImpl.mDumpableName);
        ((BatteryControllerImpl) lightBarControllerImpl.mBatteryController).removeCallback(lightBarControllerImpl);
        lightBarControllerImpl.mNavModeController.removeListener(lightBarControllerImpl);
        return Unit.INSTANCE;
    }
}
