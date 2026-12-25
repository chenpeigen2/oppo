package com.android.systemui.screenrecord.data.repository;

import com.android.systemui.screenrecord.ScreenRecordLegacyUxControllerImpl;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.screenrecord.data.model.ScreenRecordModel;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordRepositoryImpl$screenRecordState$1$callback$1 implements ScreenRecordUxController.StateChangeCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ ScreenRecordRepositoryImpl this$0;

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
    public final void onCountdown(long j) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(new ScreenRecordModel.Starting(j));
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
    public final void onCountdownEnd() {
        ScreenRecordRepositoryImpl screenRecordRepositoryImpl = this.this$0;
        if (((ScreenRecordLegacyUxControllerImpl) screenRecordRepositoryImpl.screenRecordUxController).isRecording() || ((ScreenRecordLegacyUxControllerImpl) screenRecordRepositoryImpl.screenRecordUxController).isStarting()) {
            return;
        }
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(ScreenRecordModel.DoingNothing.INSTANCE);
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
    public final void onRecordingEnd() {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(ScreenRecordModel.DoingNothing.INSTANCE);
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController.StateChangeCallback
    public final void onRecordingStart() {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(ScreenRecordModel.Recording.INSTANCE);
    }
}
