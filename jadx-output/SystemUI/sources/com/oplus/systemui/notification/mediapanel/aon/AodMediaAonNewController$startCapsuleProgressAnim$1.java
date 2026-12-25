package com.oplus.systemui.notification.mediapanel.aon;

import com.oplusos.systemui.aod.mediapanel.AodMediaController;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaAonNewController$startCapsuleProgressAnim$1 implements Runnable {
    public /* synthetic */ AodMediaAonNewController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (AodMediaAonNewController.isCollapseState(this.this$0.curModeAndState)) {
            OplusNotificationLogger.logAodMediaPanel("AodMediaAonNewController", "startCapsuleProgressAnim, animation end, goto expand");
            this.this$0.stopAon$1("capsuleProgressAnim-end", false);
            AodMediaController aodMediaController = this.this$0.aodMediaController;
            if (aodMediaController != null) {
                aodMediaController.setMediaPanelExpandedState(1, "capsuleProgressAnim-end");
            }
        }
    }
}
