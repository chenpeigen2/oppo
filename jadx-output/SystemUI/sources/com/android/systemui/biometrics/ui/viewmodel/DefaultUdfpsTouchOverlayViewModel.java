package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.phone.SystemUIDialogManager;
import com.android.systemui.statusbar.phone.SystemUIDialogManagerExtKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DefaultUdfpsTouchOverlayViewModel implements UdfpsTouchOverlayViewModel {
    private final Flow shadeExpandedOrExpanding;
    private final Flow shouldHandleTouches;

    public DefaultUdfpsTouchOverlayViewModel(ShadeInteractor shadeInteractor, SystemUIDialogManager systemUIDialogManager) {
        StateFlow stateFlowIsAnyExpanded = shadeInteractor.isAnyExpanded();
        this.shadeExpandedOrExpanding = stateFlowIsAnyExpanded;
        this.shouldHandleTouches = FlowKt.combine(stateFlowIsAnyExpanded, SystemUIDialogManagerExtKt.getHideAffordancesRequest(systemUIDialogManager), new DefaultUdfpsTouchOverlayViewModel$shouldHandleTouches$1(3, null));
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.UdfpsTouchOverlayViewModel
    public Flow getShouldHandleTouches() {
        return this.shouldHandleTouches;
    }
}
