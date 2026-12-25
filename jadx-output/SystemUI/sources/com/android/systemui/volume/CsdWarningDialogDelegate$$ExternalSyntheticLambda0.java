package com.android.systemui.volume;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.plugins.VolumeDialog;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CsdWarningDialogDelegate$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ CsdWarningDialogDelegate f$0;

    @Override // java.lang.Runnable
    public final void run() {
        CsdWarningDialogDelegate csdWarningDialogDelegate = this.f$0;
        if (csdWarningDialogDelegate.mCsdWarning == 1) {
            csdWarningDialogDelegate.mCachedMediaStreamVolume = csdWarningDialogDelegate.mAudioManager.getStreamVolume(3);
            csdWarningDialogDelegate.mAudioManager.lowerVolumeToRs1();
            PendingIntent activity = PendingIntent.getActivity(csdWarningDialogDelegate.mContext, 0, new Intent("android.settings.SOUND_SETTINGS"), 67108864);
            String string = csdWarningDialogDelegate.mContext.getString(R.string.csd_system_lowered_text);
            Notification.Builder category = new Notification.Builder(csdWarningDialogDelegate.mContext, "ALR").setSmallIcon(R.drawable.hearing).setContentTitle(csdWarningDialogDelegate.mContext.getString(R.string.csd_lowered_title)).setContentText(string).setContentIntent(activity).setStyle(new Notification.BigTextStyle().bigText(string)).setVisibility(1).setLocalOnly(true).setAutoCancel(true).setCategory("sys");
            if (csdWarningDialogDelegate.mActionIntents.isPresent() && !((List) csdWarningDialogDelegate.mActionIntents.get()).isEmpty()) {
                for (CsdWarningAction csdWarningAction : (List) csdWarningDialogDelegate.mActionIntents.get()) {
                    if (csdWarningAction.getLabel() == null || csdWarningAction.getIntent() == null) {
                        Log.w(CsdWarningDialogDelegate.TAG, "Null action intent received. Skipping addition to notification");
                    } else {
                        PendingIntent pendingIntent = csdWarningAction.toPendingIntent(csdWarningDialogDelegate.mContext);
                        if (pendingIntent == null) {
                            Log.w(CsdWarningDialogDelegate.TAG, "Null pending intent received. Skipping addition to notification");
                        } else {
                            category.addAction(0, csdWarningAction.getLabel(), pendingIntent);
                            if (csdWarningAction.getLabel().equals(csdWarningDialogDelegate.mContext.getString(R.string.volume_undo_action))) {
                                csdWarningDialogDelegate.mBroadcastDispatcher.registerReceiver(csdWarningDialogDelegate.mReceiverUndo, new IntentFilter(VolumeDialog.ACTION_VOLUME_UNDO), null, null, 4, null);
                                PendingIntent broadcast = PendingIntent.getBroadcast(csdWarningDialogDelegate.mContext, 0, new Intent("com.android.systemui.volume.DISMISS_CSD_NOTIFICATION").setPackage(csdWarningDialogDelegate.mContext.getPackageName()), 67108864);
                                csdWarningDialogDelegate.mBroadcastDispatcher.registerReceiver(csdWarningDialogDelegate.mReceiverDismissNotification, new IntentFilter("com.android.systemui.volume.DISMISS_CSD_NOTIFICATION"), null, null, 4, null);
                                category.setDeleteIntent(broadcast);
                            }
                        }
                    }
                }
            }
            csdWarningDialogDelegate.mNotificationManager.notify(1007, category.build());
        }
    }
}
