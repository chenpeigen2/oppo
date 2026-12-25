package com.android.systemui.screenrecord.notification;

import android.app.Notification;
import com.android.systemui.screenrecord.ScreenMediaRecorder;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface NotificationInteractor {
    Notification createRecordingNotification(ScreenRecordingAudioSource screenRecordingAudioSource);

    void notifyProcessing(int i, ScreenRecordingAudioSource screenRecordingAudioSource);

    void notifySaved(int i, ScreenMediaRecorder.SavedRecording savedRecording);
}
