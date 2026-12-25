package com.oplus.systemui.statusbar.notification.customcard;

import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacement;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepareKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusCustomRowControllerManager$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ OverlayMenuPlacement f$0;
    public /* synthetic */ OplusCustomRowControllerManager f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OverlayMenuPlacement overlayMenuPlacement = this.f$0;
        OplusCustomRowControllerManager oplusCustomRowControllerManager = this.f$1;
        if (overlayMenuPlacement == OverlayMenuPlacement.SHADE) {
            OverlayMenuPrepareKt.resetExposedMenuView(oplusCustomRowControllerManager.getSwipeHepler());
        }
        return Unit.INSTANCE;
    }
}
