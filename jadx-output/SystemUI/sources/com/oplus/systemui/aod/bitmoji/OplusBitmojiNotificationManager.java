package com.oplus.systemui.aod.bitmoji;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.heytap.accessory.bean.FlowControlConfig$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiNotificationManager;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloader;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBitmojiNotificationManager {
    private static final String ACTION_AOD_MAIN_ENTRY = "com.oplus.aod.action.AOD_CLOCK_ENTRY";
    public static final String ACTION_CANCEL = "com.oplus.systemui.aod.bitmoji.cancel";
    public static final String ACTION_READY = "com.oplus.systemui.aod.bitmoji.ready";
    public static final String ACTION_REDIRECT = "com.oplus.systemui.aod.bitmoji.redirect";
    private static final String BITMOJI_RECEIVER_ACTION = "com.bitstrips.imoji.provider.action.STATUS_CHANGE";
    public static final Companion Companion = new Companion();
    public static final String KEY_JUMP_AOD_ACTIVITY = "jumpKey";
    private static final String KEY_NOTIFICATION_TAG = "notificationTag";
    private static final String KEY_SHOWN_READY_NOTIFICATION = "shown_ready";
    private static final String TAG = "OplusBitmojiNotificationManager";
    public static final String VALUES_BITMOJI = "bitmoji";
    private final Context context;
    private Intent mCancelIntent;
    private OnDownloadNotificationActionListener mDownloadNotificationListener;
    private OplusBitmojiDownloader mDownloader;
    private NotificationManager mNm;
    private final OplusBitmojiNotificationManager$mReceiver$1 mReceiver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String getACTION_AOD_MAIN_ENTRY() {
            return OplusBitmojiNotificationManager.ACTION_AOD_MAIN_ENTRY;
        }

        public final String getBITMOJI_RECEIVER_ACTION() {
            return OplusBitmojiNotificationManager.BITMOJI_RECEIVER_ACTION;
        }

        public final String getKEY_NOTIFICATION_TAG() {
            return OplusBitmojiNotificationManager.KEY_NOTIFICATION_TAG;
        }

        public final String getKEY_SHOWN_READY_NOTIFICATION() {
            return OplusBitmojiNotificationManager.KEY_SHOWN_READY_NOTIFICATION;
        }

        public final int getNOTI_DOWNLOAD_ID() {
            return 2;
        }

        public final int getNOTI_READY_ID() {
            return 0;
        }

        public final int getNOTI_REVOKE_ID() {
            return 1;
        }

        public final int getNOTI_STICKER_UPDATE_ID() {
            return 3;
        }

        public final String getTAG() {
            return OplusBitmojiNotificationManager.TAG;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnDownloadNotificationActionListener {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.BroadcastReceiver, com.oplus.systemui.aod.bitmoji.OplusBitmojiNotificationManager$mReceiver$1] */
    public OplusBitmojiNotificationManager(Context context) {
        this.context = context;
        ?? r1 = new BroadcastReceiver() { // from class: com.oplus.systemui.aod.bitmoji.OplusBitmojiNotificationManager$mReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                if (Intrinsics.areEqual(action, "android.intent.action.LOCALE_CHANGED")) {
                    OplusBitmojiNotificationManager oplusBitmojiNotificationManager = this.this$0;
                    OplusBitmojiNotificationManager.Companion companion = OplusBitmojiNotificationManager.Companion;
                    if (oplusBitmojiNotificationManager.findNotificationInStatusBar(companion.getTAG(), companion.getNOTI_READY_ID())) {
                        this.this$0.updateNotificationInner(0, R.string.op_bitmoji_ready_to_use, R.string.op_bitmoji_ready_to_use_go_check);
                    }
                    if (this.this$0.findNotificationInStatusBar(companion.getTAG(), companion.getNOTI_REVOKE_ID())) {
                        this.this$0.updateNotificationInner(1, R.string.op_bitmoji_not_working_normally, R.string.op_bitmoji_connect_to_resume);
                    }
                    if (this.this$0.findNotificationInStatusBar(companion.getTAG(), companion.getNOTI_DOWNLOAD_ID())) {
                        this.this$0.updateDownloadNotification();
                    }
                    if (this.this$0.findNotificationInStatusBar(companion.getTAG(), companion.getNOTI_STICKER_UPDATE_ID())) {
                        this.this$0.updateNotificationInner(3, R.string.op_bitmoji_sticker_update_title, R.string.op_bitmoji_sticker_update_msg);
                        return;
                    }
                    return;
                }
                OplusBitmojiNotificationManager.Companion companion2 = OplusBitmojiNotificationManager.Companion;
                if (Intrinsics.areEqual(action, companion2.getBITMOJI_RECEIVER_ACTION())) {
                    String stringExtra = intent.getStringExtra("status");
                    LogUtil.i$default(LogUtil.TAG_AOD, companion2.getTAG(), FileProvider$$ExternalSyntheticOutline0.m("onReceive: status change= ", stringExtra), null, 8);
                    if (Intrinsics.areEqual(stringExtra, "no_access")) {
                        this.this$0.updateNotificationInner(1, R.string.op_bitmoji_not_working_normally, R.string.op_bitmoji_connect_to_resume);
                        OplusBitmojiHelper.getInstance().migrateAvatarPreview();
                        return;
                    } else {
                        if (Intrinsics.areEqual(stringExtra, "ready")) {
                            this.this$0.removeNotification(companion2.getNOTI_REVOKE_ID(), companion2.getTAG());
                            this.this$0.checkNeedToShowReadyNotification();
                            OplusBitmojiNotificationManager.access$checkIfNeedRecoverDownload(this.this$0);
                            OplusBitmojiHelper.getInstance().migrateAvatarPreview();
                            return;
                        }
                        return;
                    }
                }
                if (Intrinsics.areEqual(action, OplusBitmojiNotificationManager.ACTION_CANCEL)) {
                    String tag = companion2.getTAG();
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->click cancel", "SystemUi--Aod");
                    }
                    NotificationManager notificationManager = this.this$0.mNm;
                    if (notificationManager != null) {
                        notificationManager.cancel(companion2.getTAG(), companion2.getNOTI_DOWNLOAD_ID());
                    }
                    MdmLogger.Companion.getInstance(context2).doCounterAndSave(MdmLogger.MDM_CANCEL_DOWNLOAD, null);
                    OplusBitmojiNotificationManager.OnDownloadNotificationActionListener onDownloadNotificationActionListener = this.this$0.mDownloadNotificationListener;
                    if (onDownloadNotificationActionListener != null) {
                        ((OplusBitmojiDownloadManager.AnonymousClass1) onDownloadNotificationActionListener).this$0.stopAllTask();
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(action, OplusBitmojiNotificationManager.ACTION_READY) || Intrinsics.areEqual(action, OplusBitmojiNotificationManager.ACTION_REDIRECT)) {
                    int intExtra = intent.getIntExtra(companion2.getKEY_NOTIFICATION_TAG(), -1);
                    Bundle bundleM = FlowControlConfig$$ExternalSyntheticOutline0.m(OplusBitmojiNotificationManager.KEY_JUMP_AOD_ACTIVITY, OplusBitmojiNotificationManager.VALUES_BITMOJI);
                    Intent intent2 = new Intent(companion2.getACTION_AOD_MAIN_ENTRY());
                    intent2.setFlags(335544320);
                    intent2.putExtras(bundleM);
                    context2.startActivity(intent2);
                    if (intExtra == companion2.getNOTI_READY_ID()) {
                        MdmLogger.Companion.getInstance(context2).doCounterAndSave("notification_ready_click@1", "notification_ready_click@0");
                    }
                }
            }
        };
        this.mReceiver = r1;
        this.mNm = (NotificationManager) context.getSystemService(NotificationManager.class);
        Intent intent = new Intent(ACTION_CANCEL);
        intent.setPackage(context.getPackageName());
        this.mCancelIntent = intent;
        IntentFilter intentFilter = new IntentFilter("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction(BITMOJI_RECEIVER_ACTION);
        intentFilter.addAction(ACTION_CANCEL);
        intentFilter.addAction(ACTION_READY);
        intentFilter.addAction(ACTION_REDIRECT);
        context.registerReceiverAsUser(r1, UserHandle.OWNER, intentFilter, null, null, 2);
    }

    public static final void access$checkIfNeedRecoverDownload(OplusBitmojiNotificationManager oplusBitmojiNotificationManager) {
        if (OplusBitmojiHelper.isClockBitmoji(oplusBitmojiNotificationManager.context)) {
            OplusBitmojiHelper.getInstance().mDownloadManager.startDownloadAll("recover after connect", false);
        }
    }

    public final void checkNeedToShowReadyNotification() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("bitmoji_info_prefs", 0);
        String str = KEY_SHOWN_READY_NOTIFICATION;
        if (sharedPreferences.getBoolean(str, false)) {
            return;
        }
        updateNotificationInner(0, R.string.op_bitmoji_ready_to_use, R.string.op_bitmoji_ready_to_use_go_check);
        MdmLogger companion = MdmLogger.Companion.getInstance(this.context);
        companion.doCounterAndSave(MdmLogger.MDM_NOTIFICATION_READY, null);
        companion.doCounterAndSave("notification_ready_click@0", null);
        sharedPreferences.edit().putBoolean(str, true).apply();
    }

    public final void clearShowReadyNotificationFlag() {
        this.context.getSharedPreferences("bitmoji_info_prefs", 0).edit().remove(KEY_SHOWN_READY_NOTIFICATION).apply();
    }

    public final boolean findNotificationInStatusBar(String str, int i) {
        NotificationManager notificationManager = this.mNm;
        StatusBarNotification[] activeNotifications = notificationManager != null ? notificationManager.getActiveNotifications() : null;
        if (activeNotifications == null || activeNotifications.length == 0) {
            return false;
        }
        Iterator it = ArrayIteratorKt.iterator(activeNotifications);
        while (it.hasNext()) {
            StatusBarNotification statusBarNotification = (StatusBarNotification) it.next();
            if (TextUtils.equals(str, statusBarNotification.getTag()) && statusBarNotification.getId() == i) {
                return true;
            }
        }
        return false;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Notification.Builder makeNotification(int i, int i2) {
        Notification.Builder showWhen = new Notification.Builder(this.context, "HNT").setContentTitle(this.context.getString(i)).setSmallIcon(R.drawable.ic_bitmoji_noti_icon).setWhen(System.currentTimeMillis()).setShowWhen(true);
        if (i2 != -1) {
            String string = this.context.getString(i2);
            showWhen.setContentText(string);
            showWhen.setStyle(new Notification.BigTextStyle().bigText(string));
        }
        return showWhen;
    }

    public final void removeNotification(int i, String str) {
        NotificationManager notificationManager = this.mNm;
        if (notificationManager != null) {
            notificationManager.cancel(str, i);
        }
    }

    public final void removeStickerUpdateNotification() {
        removeNotification(3, TAG);
    }

    public final void setDownloadInfo(OplusBitmojiDownloader oplusBitmojiDownloader, OnDownloadNotificationActionListener onDownloadNotificationActionListener) {
        this.mDownloader = oplusBitmojiDownloader;
        this.mDownloadNotificationListener = onDownloadNotificationActionListener;
    }

    public final void updateDownloadNotification() {
        OplusBitmojiDownloader oplusBitmojiDownloader = this.mDownloader;
        if (oplusBitmojiDownloader != null) {
            int totalCount = oplusBitmojiDownloader.getTotalCount();
            if (totalCount == 0) {
                String str = TAG;
                removeNotification(2, str);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->download totalCount empty", "SystemUi--Aod");
                    return;
                }
                return;
            }
            int runningTaskCount = oplusBitmojiDownloader.getRunningTaskCount();
            String str2 = TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR);
                sbM16m.append("updateDownloadNotification: totalCount= " + totalCount + ", runningCount= " + runningTaskCount);
                Log.d("SystemUi--Aod", sbM16m.toString());
            }
            Notification.Builder onlyAlertOnce = makeNotification(R.string.op_bitmoji_aod_download_stickers_title, -1).setOnlyAlertOnce(true);
            if (totalCount < 0 || runningTaskCount <= 0) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str2, "-->download completed", "SystemUi--Aod");
                }
                NotificationManager notificationManager = this.mNm;
                if (notificationManager != null) {
                    notificationManager.cancel(str2, 2);
                    return;
                }
                return;
            }
            onlyAlertOnce.setProgress(totalCount, totalCount - runningTaskCount, false);
            onlyAlertOnce.setOngoing(true);
            onlyAlertOnce.addAction(0, this.context.getString(R.string.cancel), PendingIntent.getBroadcast(this.context, 0, this.mCancelIntent, 201326592));
            NotificationManager notificationManager2 = this.mNm;
            if (notificationManager2 != null) {
                notificationManager2.notify(str2, 2, onlyAlertOnce.build());
            }
        }
    }

    public final void updateNotificationInner(int i, int i2, int i3) {
        Intent intent = i == 0 ? new Intent(ACTION_READY) : new Intent(ACTION_REDIRECT);
        intent.setPackage(this.context.getPackageName());
        intent.putExtra(KEY_NOTIFICATION_TAG, i);
        Notification.Builder contentIntent = makeNotification(i2, i3).setAutoCancel(true).setContentIntent(PendingIntent.getBroadcast(this.context, 0, intent, 201326592));
        NotificationManager notificationManager = this.mNm;
        if (notificationManager != null) {
            notificationManager.notify(TAG, i, contentIntent.build());
        }
    }
}
