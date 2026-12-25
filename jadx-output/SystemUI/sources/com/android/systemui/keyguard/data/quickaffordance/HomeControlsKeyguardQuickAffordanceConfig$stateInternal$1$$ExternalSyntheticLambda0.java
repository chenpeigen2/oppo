package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ControlsListingController f$0;
    public /* synthetic */ HomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ControlsListingController controlsListingController = this.f$0;
        HomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$callback$1 homeControlsKeyguardQuickAffordanceConfig$stateInternal$1$callback$1 = this.f$1;
        ControlsListingControllerImpl controlsListingControllerImpl = (ControlsListingControllerImpl) controlsListingController;
        controlsListingControllerImpl.getClass();
        controlsListingControllerImpl.removeCallback((ControlsListingController.ControlsListingCallback) homeControlsKeyguardQuickAffordanceConfig$stateInternal$1$callback$1);
        return Unit.INSTANCE;
    }
}
