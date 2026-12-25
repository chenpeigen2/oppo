package com.android.systemui.screenrecord.service;

import com.android.systemui.screenrecord.ScreenMediaRecorder;
import com.android.systemui.screenrecord.service.ScreenRecordingService;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordingService$screenMediaRecorderListener$1 implements ScreenMediaRecorder.ScreenMediaRecorderListener {
    public /* synthetic */ ScreenRecordingService this$0;

    @Override // com.android.systemui.screenrecord.ScreenMediaRecorder.ScreenMediaRecorderListener
    public final void onInfo(int i) {
        ScreenRecordingService screenRecordingService = this.this$0;
        ScreenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda2 screenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda2 = new ScreenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda2();
        screenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda2.f$0 = screenRecordingService;
        VarHandle.storeStoreFence();
        ScreenRecordingService.Companion companion = ScreenRecordingService.Companion;
        screenRecordingService.launchCallbackAction(screenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda2);
    }

    @Override // com.android.systemui.screenrecord.ScreenMediaRecorder.ScreenMediaRecorderListener
    public final void onStarted() {
        ScreenRecordingService screenRecordingService = this.this$0;
        ScreenRecordingService$$ExternalSyntheticLambda1 screenRecordingService$$ExternalSyntheticLambda1 = new ScreenRecordingService$$ExternalSyntheticLambda1(1);
        ScreenRecordingService.Companion companion = ScreenRecordingService.Companion;
        screenRecordingService.launchCallbackAction(screenRecordingService$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.screenrecord.ScreenMediaRecorder.ScreenMediaRecorderListener
    public final void onStopped(int i) {
        ScreenRecordingService screenRecordingService = this.this$0;
        ScreenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda1 screenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda1 = new ScreenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda1();
        screenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda1.f$0 = i;
        VarHandle.storeStoreFence();
        ScreenRecordingService.Companion companion = ScreenRecordingService.Companion;
        screenRecordingService.launchCallbackAction(screenRecordingService$screenMediaRecorderListener$1$$ExternalSyntheticLambda1);
    }
}
