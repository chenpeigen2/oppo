package com.android.systemui.screenrecord.data.repository;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.systemui.screenrecord.RecordingService;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingParameters;
import com.android.systemui.settings.UserContextProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LegacyScreenRecordingStartStopRepository implements ScreenRecordingStartStopRepository {
    private final Bundle options = BroadcastOptions.makeBasic().setInteractive(true).toBundle();
    private final UserContextProvider userContextProvider;

    public LegacyScreenRecordingStartStopRepository(UserContextProvider userContextProvider) {
        this.userContextProvider = userContextProvider;
    }

    private final Context getUserContext() {
        return this.userContextProvider.getUserContext();
    }

    @Override // com.android.systemui.screenrecord.data.repository.ScreenRecordingStartStopRepository
    public void startRecording(ScreenRecordingParameters screenRecordingParameters) throws PendingIntent.CanceledException {
        Context userContext = getUserContext();
        Context userContext2 = getUserContext();
        int iOrdinal = screenRecordingParameters.getAudioSource().ordinal();
        boolean shouldShowTaps = screenRecordingParameters.getShouldShowTaps();
        int displayId = screenRecordingParameters.getDisplayId();
        MediaProjectionCaptureTarget captureTarget = screenRecordingParameters.getCaptureTarget();
        int i = RecordingService.$r8$clinit;
        PendingIntent.getForegroundService(userContext, 2, new Intent(userContext2, (Class<?>) RecordingService.class).setAction("com.android.systemui.screenrecord.START").putExtra("extra_resultCode", -1).putExtra("extra_useAudio", iOrdinal).putExtra("extra_showTaps", shouldShowTaps).putExtra("extra_captureTarget", captureTarget).putExtra("extra_displayId", displayId), 201326592).send(this.options);
    }

    @Override // com.android.systemui.screenrecord.data.repository.ScreenRecordingStartStopRepository
    public final void stopRecording(int i) throws PendingIntent.CanceledException {
        Context userContext = getUserContext();
        Context userContext2 = getUserContext();
        int i2 = RecordingService.$r8$clinit;
        PendingIntent.getService(userContext, 2, new Intent(userContext2, (Class<?>) RecordingService.class).setAction("com.android.systemui.screenrecord.STOP").putExtra("android.intent.extra.user_handle", userContext2.getUserId()), 201326592).send(this.options);
    }
}
