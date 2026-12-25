package com.android.systemui.screenrecord.service;

import com.android.systemui.screenrecord.ScreenMediaRecorder;
import com.android.systemui.screenrecord.notification.NotificationInteractor;
import com.android.systemui.screenrecord.service.ScreenRecordingService;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenRecordingService$$ExternalSyntheticLambda2 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ScreenRecordingService.RecordingContext recordingContext = (ScreenRecordingService.RecordingContext) obj2;
        ScreenMediaRecorder.SavedRecording savedRecording = (ScreenMediaRecorder.SavedRecording) obj3;
        NotificationInteractor notificationInteractor = ((ScreenRecordingService) obj).notificationInteractor;
        if (notificationInteractor == null) {
            notificationInteractor = null;
        }
        notificationInteractor.notifySaved(recordingContext.getNotificationId(), savedRecording);
        return Unit.INSTANCE;
    }
}
