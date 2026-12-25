package com.android.systemui.dreams.homecontrols.system.domain.interactor;

import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class HomeControlsComponentInteractor$allAvailableServices$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ HomeControlsComponentInteractor f$0;
    public /* synthetic */ HomeControlsComponentInteractor$allAvailableServices$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HomeControlsComponentInteractor homeControlsComponentInteractor = this.f$0;
        HomeControlsComponentInteractor$allAvailableServices$1$listener$1 homeControlsComponentInteractor$allAvailableServices$1$listener$1 = this.f$1;
        ControlsListingControllerImpl controlsListingControllerImpl = (ControlsListingControllerImpl) homeControlsComponentInteractor.controlsListingController;
        controlsListingControllerImpl.getClass();
        controlsListingControllerImpl.removeCallback((ControlsListingController.ControlsListingCallback) homeControlsComponentInteractor$allAvailableServices$1$listener$1);
        return Unit.INSTANCE;
    }
}
