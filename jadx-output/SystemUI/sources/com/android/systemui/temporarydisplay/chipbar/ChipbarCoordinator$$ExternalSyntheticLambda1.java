package com.android.systemui.temporarydisplay.chipbar;

import com.android.systemui.temporarydisplay.TemporaryViewDisplayController;
import com.android.systemui.temporarydisplay.chipbar.ChipbarCoordinator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ChipbarCoordinator$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ ChipbarCoordinator f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ChipbarCoordinator chipbarCoordinator = this.f$0;
        ChipbarCoordinator.Companion companion = ChipbarCoordinator.Companion;
        TemporaryViewDisplayController.DisplayInfo currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = chipbarCoordinator.getCurrentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        if (currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core == null) {
            ((ChipbarLogger) chipbarCoordinator.getLogger$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()).logSwipeGestureError(null, "No info is being displayed");
        } else if (((ChipbarInfo) currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getInfo()).getAllowSwipeToDismiss()) {
            chipbarCoordinator.getTempViewUiEventLogger$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().logViewManuallyDismissed(((ChipbarInfo) currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getInfo()).getInstanceId());
            chipbarCoordinator.removeView(((ChipbarInfo) currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getInfo()).getId(), "SWIPE_UP_GESTURE_DETECTED");
            chipbarCoordinator.updateGestureListening();
        } else {
            ((ChipbarLogger) chipbarCoordinator.getLogger$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()).logSwipeGestureError(((ChipbarInfo) currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getInfo()).getId(), "This view prohibits swipe-to-dismiss");
        }
        return Unit.INSTANCE;
    }
}
