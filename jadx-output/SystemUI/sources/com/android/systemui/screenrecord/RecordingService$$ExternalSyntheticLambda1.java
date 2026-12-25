package com.android.systemui.screenrecord;

import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.screenrecord.ScreenMediaRecorder;
import java.io.IOException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordingService$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ RecordingService f$0;
    public /* synthetic */ UserHandle f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ScreenMediaRecorder.SavedRecording savedRecordingSave;
        RecordingService recordingService = this.f$0;
        UserHandle userHandle = this.f$1;
        int i = RecordingService.$r8$clinit;
        try {
            Log.d(recordingService.getTag(), "saving recording");
            if (recordingService.getRecorder() != null) {
                ScreenMediaRecorder recorder = recordingService.getRecorder();
                savedRecordingSave = recorder.save(recorder.createRecordingUri());
            } else {
                savedRecordingSave = null;
            }
            recordingService.postGroupSummaryNotification(userHandle, recordingService.strings().getSaveTitle(), "screen_record_saved", 4274);
            recordingService.onRecordingSaved(savedRecordingSave, userHandle);
        } catch (IOException | IllegalStateException e) {
            Log.e(recordingService.getTag(), "Error saving screen recording: " + e.getMessage());
            e.printStackTrace();
            recordingService.showErrorToast(R.string.screenrecord_save_error);
            recordingService.mNotificationManager.cancelAsUser(null, recordingService.mNotificationId, userHandle);
        }
    }
}
