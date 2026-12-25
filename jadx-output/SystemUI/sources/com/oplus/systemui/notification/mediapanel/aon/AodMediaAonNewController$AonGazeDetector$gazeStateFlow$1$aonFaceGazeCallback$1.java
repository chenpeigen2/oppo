package com.oplus.systemui.notification.mediapanel.aon;

import com.oplus.systemui.aon.IAonController;
import com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaAonNewController$AonGazeDetector$gazeStateFlow$1$aonFaceGazeCallback$1 implements IAonController.EventCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ Ref$LongRef $startTime;
    public Integer lastEvent;
    public /* synthetic */ AodMediaAonNewController.AonGazeDetector this$0;
    public /* synthetic */ AodMediaAonNewController this$1;

    @Override // com.oplus.systemui.aon.IAonController.EventCallback
    public final void onAONEvent(int i) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        Integer num = this.lastEvent;
        if (num != null && num.intValue() == i) {
            return;
        }
        this.lastEvent = Integer.valueOf(i);
        AodMediaAonNewController.AonGazeDetector aonGazeDetector = this.this$0;
        if (i == 65537) {
            OplusNotificationLogger.logAodMediaPanel("AodMediaAonNewController", aonGazeDetector.name + ", faceGazeEvent, GAZE_EVENT_YES");
            ChannelsKt.trySendBlocking(producerScope, AodMediaAonNewController.GazeState.Gazing);
            return;
        }
        OplusNotificationLogger.logAodMediaPanel("AodMediaAonNewController", aonGazeDetector.name + ",faceGazeEvent, GAZE_EVENT_NO");
        ChannelsKt.trySendBlocking(producerScope, AodMediaAonNewController.GazeState.HaveNoGaze);
    }

    @Override // com.oplus.systemui.aon.IAonController.EventCallback
    public final void onClearDelay() {
    }

    @Override // com.oplus.systemui.aon.IAonController.EventCallback
    public final void onStarting() {
        this.$startTime.element = System.currentTimeMillis();
    }

    @Override // com.oplus.systemui.aon.IAonController.EventCallback
    public final void onStop() {
        this.$$this$callbackFlow.getChannel().close(null);
        this.this$1.faceGazeTotalDuration.getAndAdd(System.currentTimeMillis() - this.$startTime.element);
    }

    @Override // com.oplus.systemui.aon.IAonController.EventCallback
    public final void onTryStart() {
    }

    @Override // com.oplus.systemui.aon.IAonController.EventCallback
    public final void onTryStop() {
    }
}
