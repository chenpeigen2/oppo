package com.oplus.systemui.notification.mediapanel.aon;

import androidx.core.util.Consumer;
import com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController;
import com.oplusos.systemui.aod.mediapanel.AodMediaController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaAonNewController$detectGaze$consumer$1 implements Consumer {
    public /* synthetic */ AodMediaAonNewController this$0;

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        AodMediaController aodMediaController;
        AodMediaAonNewController.GazeState gazeState = (AodMediaAonNewController.GazeState) obj;
        AodMediaAonNewController.GazeState gazeState2 = AodMediaAonNewController.GazeState.Gazing;
        AodMediaAonNewController aodMediaAonNewController = this.this$0;
        if (gazeState == gazeState2) {
            if (AodMediaAonNewController.isCollapseState(aodMediaAonNewController.curModeAndState)) {
                AodMediaAonNewController.access$startCapsuleProgressAnim(aodMediaAonNewController);
            }
        } else {
            if (!AodMediaAonNewController.isCollapseState(aodMediaAonNewController.curModeAndState) || (aodMediaController = aodMediaAonNewController.aodMediaController) == null) {
                return;
            }
            aodMediaController.cancelCapsuleProgressAnim("AodMediaAonNewControllerdetectGaze-noGaze");
        }
    }
}
