package com.android.systemui.screenrecord;

import android.annotation.Nullable;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.UserHandle;
import android.util.Log;
import android.widget.Toast;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.recordissue.IssueRecordingService;
import com.android.systemui.recordissue.ScreenRecordingStartTimeStore;
import com.android.systemui.screenrecord.ScreenMediaRecorder;
import com.android.systemui.screenrecord.data.repository.ScreenRecordingPreferenceRepository;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class RecordingService extends Service implements ScreenMediaRecorder.ScreenMediaRecorderListener {
    public static final /* synthetic */ int $r8$clinit = 0;

    @VisibleForTesting
    static final String GROUP_KEY_ERROR_SAVING = "screen_record_error_saving";

    @VisibleForTesting
    static final String GROUP_KEY_SAVED = "screen_record_saved";
    public final ScreenRecordUxController mController;
    public final KeyguardDismissUtil mKeyguardDismissUtil;
    public final Executor mLongExecutor;
    public final Handler mMainHandler;
    public final NotificationManager mNotificationManager;
    public ScreenMediaRecorder mRecorder;
    public final ScreenRecordingStartTimeStore mScreenRecordingStartTimeStore;
    public RecordingServiceStrings mStrings;
    public final UiEventLogger mUiEventLogger;
    public final UserContextProvider mUserContextTracker;
    public ScreenRecordingAudioSource mAudioSource = ScreenRecordingAudioSource.NONE;
    public int mNotificationId = 4273;
    public final ScreenRecordingPreferenceRepository mRecordingPreferenceRepository = new ScreenRecordingPreferenceRepository(this);

    public RecordingService(ScreenRecordUxController screenRecordUxController, Executor executor, Handler handler, UiEventLogger uiEventLogger, NotificationManager notificationManager, UserContextProvider userContextProvider, KeyguardDismissUtil keyguardDismissUtil, ScreenRecordingStartTimeStore screenRecordingStartTimeStore) {
        this.mController = screenRecordUxController;
        this.mLongExecutor = executor;
        this.mMainHandler = handler;
        this.mUiEventLogger = uiEventLogger;
        this.mNotificationManager = notificationManager;
        this.mUserContextTracker = userContextProvider;
        this.mKeyguardDismissUtil = keyguardDismissUtil;
        this.mScreenRecordingStartTimeStore = screenRecordingStartTimeStore;
    }

    public final void createErrorNotification(UserHandle userHandle, String str, String str2, int i) {
        postGroupSummaryNotification(userHandle, str, str2, i);
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", strings().getTitle());
        startForeground(this.mNotificationId, new Notification.Builder(this, getChannelId()).setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(str).setGroup(str2).addExtras(bundle).build());
    }

    @VisibleForTesting
    public void createErrorSavingNotification(UserHandle userHandle) {
        createErrorNotification(userHandle, strings().getSaveError(), GROUP_KEY_ERROR_SAVING, 4275);
    }

    @VisibleForTesting
    public void createErrorStartingNotification(UserHandle userHandle) {
        createErrorNotification(userHandle, strings().getStartError(), "screen_record_error_starting", 4276);
    }

    @VisibleForTesting
    public Notification createProcessingNotification() {
        String ongoingRecording = this.mAudioSource == ScreenRecordingAudioSource.NONE ? strings().getOngoingRecording() : strings().getOngoingRecordingWithAudio();
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", strings().getTitle());
        return new Notification.Builder(this, getChannelId()).setContentTitle(ongoingRecording).setContentText(strings().getBackgroundProcessingLabel()).setSmallIcon(R.drawable.ic_screenrecord).setGroup(GROUP_KEY_SAVED).addExtras(bundle).build();
    }

    @VisibleForTesting
    public void createRecordingNotification() {
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", strings().getTitle());
        startForeground(this.mNotificationId, new Notification.Builder(this, getChannelId()).setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(this.mAudioSource == ScreenRecordingAudioSource.NONE ? strings().getOngoingRecording() : strings().getOngoingRecordingWithAudio()).setUsesChronometer(true).setColorized(true).setColor(getResources().getColor(R.color.GM2_red_700)).setOngoing(true).setForegroundServiceBehavior(1).addAction(new Notification.Action.Builder(Icon.createWithResource(this, R.drawable.ic_android), strings().getStopLabel(), PendingIntent.getService(this, 2, new Intent(this, getClass()).setAction("com.android.systemui.screenrecord.STOP_FROM_NOTIF").putExtra("extra_stopReason", 1), 201326592)).build()).addExtras(bundle).build());
    }

    @VisibleForTesting
    public Notification createSaveNotification(@Nullable ScreenMediaRecorder.SavedRecording savedRecording) {
        Uri uri = savedRecording != null ? savedRecording.getUri() : null;
        Intent dataAndType = new Intent("android.intent.action.VIEW").setFlags(268435457).setDataAndType(uri, "video/mp4");
        Notification.Action actionBuild = new Notification.Action.Builder(Icon.createWithResource(this, R.drawable.ic_screenrecord), strings().getShareLabel(), PendingIntent.getService(this, 2, new Intent(this, getClass()).setAction("com.android.systemui.screenrecord.SHARE").putExtra(IssueRecordingService.EXTRA_PATH, uri).putExtra(IssueRecordingService.EXTRA_NOTIFICATION_ID, this.mNotificationId), 201326592)).build();
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", strings().getTitle());
        Notification.Builder builderAddExtras = new Notification.Builder(this, getChannelId()).setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(strings().getSaveTitle()).setContentText(strings().getSaveText()).setContentIntent(PendingIntent.getActivity(this, 2, dataAndType, 67108864)).addAction(actionBuild).setAutoCancel(true).setGroup(GROUP_KEY_SAVED).addExtras(bundle);
        Icon thumbnail = savedRecording != null ? savedRecording.getThumbnail() : null;
        if (thumbnail != null) {
            builderAddExtras.setStyle(new Notification.BigPictureStyle().bigPicture(thumbnail).showBigPictureWhenCollapsed(true));
        }
        return builderAddExtras.build();
    }

    public String getChannelId() {
        return "screen_record";
    }

    @VisibleForTesting
    @Nullable
    public ScreenMediaRecorder getRecorder() {
        return this.mRecorder;
    }

    public String getTag() {
        return "RecordingService";
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.android.systemui.screenrecord.ScreenMediaRecorder.ScreenMediaRecorderListener
    public final void onInfo(int i) {
        Log.d(getTag(), "Media recorder info: " + i);
        Intent intentPutExtra = new Intent(this, (Class<?>) RecordingService.class).setAction("com.android.systemui.screenrecord.STOP").putExtra("android.intent.extra.user_handle", getUserId());
        intentPutExtra.putExtra("extra_stopReason", 10);
        onStartCommand(intentPutExtra, 0, 0);
    }

    public void onRecordingSaved(ScreenMediaRecorder.SavedRecording savedRecording, UserHandle userHandle) {
        this.mNotificationManager.notifyAsUser(null, this.mNotificationId, createSaveNotification(savedRecording), userHandle);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0062  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int onStartCommand(android.content.Intent r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenrecord.RecordingService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // com.android.systemui.screenrecord.ScreenMediaRecorder.ScreenMediaRecorderListener
    public final void onStarted() throws JSONException {
        this.mScreenRecordingStartTimeStore.markStartTime();
    }

    @Override // com.android.systemui.screenrecord.ScreenMediaRecorder.ScreenMediaRecorderListener
    public final void onStopped(int i) {
        if (((ScreenRecordLegacyUxControllerImpl) this.mController).isRecording()) {
            Log.d(getTag(), "Stopping recording for user " + i + " because the system requested the stop");
            stopService(i, 2);
        }
    }

    public final void postGroupSummaryNotification(UserHandle userHandle, String str, String str2, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", strings().getTitle());
        this.mNotificationManager.notifyAsUser(getTag(), i, new Notification.Builder(this, getChannelId()).setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(str).setGroup(str2).setGroupSummary(true).setExtras(bundle).build(), userHandle);
    }

    public RecordingServiceStrings provideRecordingServiceStrings() {
        return new RecordingServiceStrings(getResources());
    }

    public final void saveRecording(int i) {
        UserHandle userHandle = new UserHandle(i);
        this.mNotificationManager.notifyAsUser(null, this.mNotificationId, createProcessingNotification(), userHandle);
        Executor executor = this.mLongExecutor;
        RecordingService$$ExternalSyntheticLambda1 recordingService$$ExternalSyntheticLambda1 = new RecordingService$$ExternalSyntheticLambda1();
        recordingService$$ExternalSyntheticLambda1.f$0 = this;
        recordingService$$ExternalSyntheticLambda1.f$1 = userHandle;
        VarHandle.storeStoreFence();
        executor.execute(recordingService$$ExternalSyntheticLambda1);
    }

    @VisibleForTesting
    public void showErrorToast(int i) {
        Toast.makeText(this, i, 1).show();
    }

    public final void stopService(int i, int i2) {
        if (i == -1) {
            i = this.mUserContextTracker.getUserContext().getUserId();
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Stopping service without specifying user! ", getTag());
        }
        UserHandle userHandle = new UserHandle(i);
        ExifInterface$$ExternalSyntheticOutline1.m(i, "notifying for user ", getTag());
        this.mRecordingPreferenceRepository.maybeRestoreSetting();
        try {
            if (getRecorder() != null) {
                getRecorder().end(i2);
            }
            saveRecording(i);
        } catch (RuntimeException e) {
            if (getRecorder() != null) {
                getRecorder().release();
            }
            showErrorToast(R.string.screenrecord_save_error);
            Log.e(getTag(), "stopRecording called, but there was an error when ending recording");
            e.printStackTrace();
            createErrorSavingNotification(userHandle);
        } catch (Throwable th) {
            if (getRecorder() != null) {
                getRecorder().release();
            }
            Status$$ExternalSyntheticBUOutline0.m(th);
            return;
        }
        updateState(false);
        stopForeground(2);
        stopSelf();
    }

    public final RecordingServiceStrings strings() {
        if (this.mStrings == null) {
            this.mStrings = provideRecordingServiceStrings();
        }
        return this.mStrings;
    }

    public final void updateState(boolean z) {
        if (this.mUserContextTracker.getUserContext().getUserId() == 0) {
            ((ScreenRecordLegacyUxControllerImpl) this.mController).updateState(z);
            return;
        }
        Intent intent = new Intent("com.android.systemui.screenrecord.UPDATE_STATE");
        intent.putExtra("extra_state", z);
        intent.addFlags(1073741824);
        sendBroadcast(intent, "com.android.systemui.permission.SELF");
    }
}
