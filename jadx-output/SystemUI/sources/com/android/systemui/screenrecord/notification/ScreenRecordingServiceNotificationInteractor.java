package com.android.systemui.screenrecord.notification;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import com.android.systemui.R;
import com.android.systemui.screencapture.ScreenCaptureUiReceiver;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity;
import com.android.systemui.screenrecord.RecordingServiceStrings;
import com.android.systemui.screenrecord.ScreenMediaRecorder;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;
import com.android.systemui.screenrecord.service.ScreenRecordingService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordingServiceNotificationInteractor implements NotificationInteractor {
    public static final String CHANNEL_ID = "screen_record";
    public static final Companion Companion = new Companion();
    private final Context context;
    private final NotificationManager notificationManager;
    private final ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor;
    private final RecordingServiceStrings strings;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ScreenRecordingServiceNotificationInteractor(Context context, NotificationManager notificationManager, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor) {
        this.context = context;
        this.notificationManager = notificationManager;
        this.screenCaptureRecordFeaturesInteractor = screenCaptureRecordFeaturesInteractor;
        this.strings = new RecordingServiceStrings(context.getResources());
    }

    public final void cancel(int i) {
        this.notificationManager.cancel(i);
    }

    public final Notification createErrorNotification(String str, String str2) {
        Notification.Builder group = new Notification.Builder(this.context, "screen_record").setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(str).setGroup(str2);
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", this.strings.getTitle());
        return group.addExtras(bundle).build();
    }

    @Override // com.android.systemui.screenrecord.notification.NotificationInteractor
    public Notification createRecordingNotification(ScreenRecordingAudioSource screenRecordingAudioSource) {
        RecordingServiceStrings recordingServiceStrings = this.strings;
        Notification.Builder builderAddAction = new Notification.Builder(this.context, "screen_record").setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(screenRecordingAudioSource == ScreenRecordingAudioSource.NONE ? recordingServiceStrings.getOngoingRecording() : recordingServiceStrings.getOngoingRecordingWithAudio()).setUsesChronometer(true).setColorized(true).setColor(this.context.getColor(R.color.GM2_red_700)).setOngoing(true).setForegroundServiceBehavior(1).setContentIntent(PendingIntent.getBroadcast(this.context, 2, ScreenCaptureUiReceiver.Companion.showScreenCapture(new ScreenCaptureUiParameters.Record((ScreenCaptureUiParameters.Record.LargeScreenCaptureUiParameters) null), null), 67108864)).addAction(new Notification.Action.Builder(Icon.createWithResource(this.context, R.drawable.ic_screenrecord), this.strings.getStopLabel(), PendingIntent.getService(this.context, 2, new Intent(this.context, (Class<?>) ScreenRecordingService.class).setAction(ScreenRecordingService.ACTION_STOP).putExtra(ScreenRecordingService.EXTRA_STOP_REASON, 1), 201326592)).build());
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", this.strings.getTitle());
        return builderAddAction.addExtras(bundle).build();
    }

    public final void notifyErrorSaving(int i) {
        notifyGroupSummary(4275, this.strings.getSaveError(), "screen_record_error_saving");
        this.notificationManager.notify(null, i, createErrorNotification(this.strings.getSaveError(), "screen_record_error_saving"));
    }

    public final void notifyErrorStarting(int i) {
        notifyGroupSummary(4276, this.strings.getStartError(), "screen_record_error_starting");
        this.notificationManager.notify(null, i, createErrorNotification(this.strings.getStartError(), "screen_record_error_starting"));
    }

    public final void notifyGroupSummary(int i, String str, String str2) {
        Notification.Builder groupSummary = new Notification.Builder(this.context, "screen_record").setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(str).setGroup(str2).setGroupSummary(true);
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", this.strings.getTitle());
        this.notificationManager.notify(null, i, groupSummary.setExtras(bundle).build());
    }

    @Override // com.android.systemui.screenrecord.notification.NotificationInteractor
    public void notifyProcessing(int i, ScreenRecordingAudioSource screenRecordingAudioSource) {
        RecordingServiceStrings recordingServiceStrings = this.strings;
        Notification.Builder group = new Notification.Builder(this.context, "screen_record").setContentTitle(screenRecordingAudioSource == ScreenRecordingAudioSource.NONE ? recordingServiceStrings.getOngoingRecording() : recordingServiceStrings.getOngoingRecordingWithAudio()).setContentText(this.strings.getBackgroundProcessingLabel()).setSmallIcon(R.drawable.ic_screenrecord).setGroup("screen_record_saved");
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", this.strings.getTitle());
        this.notificationManager.notify(null, i, group.addExtras(bundle).build());
    }

    @Override // com.android.systemui.screenrecord.notification.NotificationInteractor
    public void notifySaved(int i, ScreenMediaRecorder.SavedRecording savedRecording) {
        Intent dataAndType;
        notifyGroupSummary(4274, this.strings.getSaveTitle(), "screen_record_saved");
        if (this.screenCaptureRecordFeaturesInteractor.isSmallScreenRecordingEnabled()) {
            dataAndType = SmallScreenPostRecordingActivity.Companion.showRecording(this.context, savedRecording.getUri(), i);
        } else {
            dataAndType = new Intent("android.intent.action.VIEW").addFlags(268435457).setDataAndType(savedRecording.getUri(), "video/mp4");
            dataAndType.getClass();
        }
        Notification.Builder group = new Notification.Builder(this.context, "screen_record").setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(this.strings.getSaveTitle()).setContentText(this.strings.getSaveText()).setContentIntent(PendingIntent.getActivity(this.context, 2, dataAndType, 67108864)).addAction(new Notification.Action.Builder(Icon.createWithResource(this.context, R.drawable.ic_screenrecord), this.strings.getShareLabel(), PendingIntent.getActivity(this.context, i, Intent.createChooser(new Intent("android.intent.action.SEND").addFlags(1).putExtra("android.intent.extra.STREAM", savedRecording.getUri()).setDataAndType(savedRecording.getUri(), "video/mp4"), this.context.getString(R.string.screenrecord_share_label)), 67108864)).build()).setAutoCancel(true).setGroup("screen_record_saved");
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", this.strings.getTitle());
        Notification.Builder builderAddExtras = group.addExtras(bundle);
        Icon thumbnail = savedRecording.getThumbnail();
        if (thumbnail != null) {
            builderAddExtras.setStyle(new Notification.BigPictureStyle().bigPicture(thumbnail).showBigPictureWhenCollapsed(true));
        }
        this.notificationManager.notify(null, i, builderAddExtras.build());
    }
}
