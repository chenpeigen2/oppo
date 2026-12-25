package com.oplus.systemui.statusbar.notification.helper;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.Handler;
import android.os.UserHandle;
import android.service.notification.ZenModeConfig;
import android.text.TextUtils;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil;
import com.oplusos.systemui.common.multiuser.IMultiUserListener;
import com.oplusos.systemui.common.multiuser.MultiUserManager;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import com.oplusos.systemui.common.utils.DndInfoUtil;
import com.oplusos.systemui.common.utils.Util;
import java.lang.invoke.VarHandle;
import java.util.Calendar;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class DndAlertHelper implements ZenModeController.Callback {
    public ZenModeConfig mConfig;
    public final Context mContext;
    public final AnonymousClass2 mDndReceiver;
    public final Handler mHandler;
    public final AnonymousClass1 mMultiUserListener;
    public final NotificationManager mNotificationManager;
    public int mZenMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.helper.DndAlertHelper$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements IMultiUserListener {
        public /* synthetic */ DndAlertHelper this$0;

        @Override // com.oplusos.systemui.common.multiuser.IMultiUserListener
        public final void onSwitched(int i) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "DndAlertHelper", "on user switched update dnd settings");
            }
            DndAlertHelper dndAlertHelper = this.this$0;
            dndAlertHelper.mConfig = dndAlertHelper.mNotificationManager.getZenModeConfig();
            int zenMode = dndAlertHelper.mNotificationManager.getZenMode();
            dndAlertHelper.mZenMode = zenMode;
            dndAlertHelper.operateNotification(zenMode, dndAlertHelper.getZenEndTime(zenMode, dndAlertHelper.mConfig));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.helper.DndAlertHelper$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ DndAlertHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            DndAlertHelper dndAlertHelper = this.this$0;
            long zenEndTime = dndAlertHelper.getZenEndTime(dndAlertHelper.mZenMode, dndAlertHelper.mConfig);
            DndAlertHelper dndAlertHelper2 = this.this$0;
            dndAlertHelper2.operateNotification(dndAlertHelper2.mZenMode, zenEndTime);
        }
    }

    public DndAlertHelper(Context context, ZenModeController zenModeController) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.statusbar.notification.helper.DndAlertHelper.2
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if (intent != null) {
                    String action = intent.getAction();
                    LogUtil.i(LogUtil.TAG_QS, "DndAlertHelper", "mDndReceiver.onReceive: action is " + action);
                    if ("action_click_close_dnd".equals(action)) {
                        DndAlertHelper.this.mNotificationManager.setZenMode(0, null, "DndAlertHelper");
                    } else if ("action_agree_dnd".equals(action)) {
                        DndAlertHelper.this.mNotificationManager.setZenMode(1, null, "DndAlertHelper");
                    }
                }
            }
        };
        this.mContext = context;
        this.mHandler = new Handler();
        IntentFilter intentFilter = new IntentFilter("action_click_close_dnd");
        intentFilter.addAction("action_agree_dnd");
        ((BroadcastDispatcher) DependencyEx.sDependency.getDependency(BroadcastDispatcher.class)).registerReceiver(broadcastReceiver, intentFilter, null, UserHandle.ALL, 2, "oplus.permission.OPLUS_COMPONENT_SAFE");
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.mNotificationManager = notificationManager;
        ((ZenModeControllerImpl) zenModeController).addCallback(this);
        this.mConfig = notificationManager.getZenModeConfig();
        int zenMode = notificationManager.getZenMode();
        this.mZenMode = zenMode;
        operateNotification(zenMode, getZenEndTime(zenMode, this.mConfig));
        MultiUserManager.getInstance().addListener(anonymousClass1);
    }

    public final String formatRemainingTimeWithCalendar(long j, String str) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j);
        Calendar calendar3 = (Calendar) calendar.clone();
        calendar3.set(11, 0);
        calendar3.set(12, 0);
        calendar3.set(13, 0);
        calendar3.set(14, 0);
        Calendar calendar4 = (Calendar) calendar2.clone();
        calendar4.set(11, 0);
        calendar4.set(12, 0);
        calendar4.set(13, 0);
        calendar4.set(14, 0);
        long timeInMillis = (calendar4.getTimeInMillis() - calendar3.getTimeInMillis()) / 86400000;
        Context context = this.mContext;
        if (timeInMillis == 0) {
            DndInfoUtil dndInfoUtil = DndInfoUtil.getInstance();
            Context context2 = this.mContext;
            long time = calendar2.getTime().getTime();
            dndInfoUtil.getClass();
            return context.getString(R.string.keep_open_until_scheduled, DndInfoUtil.getFormattedTime12or24(context2, time, false), str);
        }
        if (timeInMillis == 1) {
            DndInfoUtil dndInfoUtil2 = DndInfoUtil.getInstance();
            Context context3 = this.mContext;
            long time2 = calendar2.getTime().getTime();
            dndInfoUtil2.getClass();
            return context.getString(R.string.keep_open_until_tomorrow, DndInfoUtil.getFormattedTime12or24(context3, time2, false), str);
        }
        DndInfoUtil dndInfoUtil3 = DndInfoUtil.getInstance();
        Context context4 = this.mContext;
        long time3 = calendar2.getTime().getTime();
        dndInfoUtil3.getClass();
        return context.getString(R.string.keep_open_until_scheduled, DndInfoUtil.getFormattedTime12or24(context4, time3, true), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getNotificationContent() {
        /*
            r6 = this;
            com.oplusos.systemui.common.utils.DndInfoUtil r0 = com.oplusos.systemui.common.utils.DndInfoUtil.getInstance()
            android.content.Context r1 = r6.mContext
            android.service.notification.ZenModeConfig r2 = r6.mConfig
            r0.getClass()
            java.lang.String r3 = ""
            if (r2 == 0) goto L28
            android.service.notification.ZenModeConfig$ZenRule r2 = r2.manualRule
            if (r2 == 0) goto L28
            java.lang.String r2 = r2.enabler
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            if (r4 != 0) goto L28
            java.util.Set r4 = com.oplusos.systemui.common.utils.AppInfoUtil.BLACK_DND_PACKAGES
            boolean r4 = r4.contains(r2)
            if (r4 != 0) goto L28
            java.lang.String r1 = com.oplusos.systemui.common.utils.AppInfoUtil.getAppNameByPkgName(r1, r2)
            goto L29
        L28:
            r1 = r3
        L29:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L3d
            android.content.Context r2 = r6.mContext
            r3 = 2131957496(0x7f1316f8, float:1.9551578E38)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r3 = r2.getString(r3, r1)
            goto L8c
        L3d:
            android.service.notification.ZenModeConfig r1 = r6.mConfig
            if (r1 == 0) goto L8c
            android.service.notification.ZenModeConfig$ZenRule r2 = r1.manualRule
            if (r2 == 0) goto L8c
            android.net.Uri r2 = r2.conditionId
            com.oplusos.systemui.common.utils.ValidRuleInfo r1 = com.oplusos.systemui.common.utils.DndInfoUtil.getValidRule(r1)
            if (r2 == 0) goto L69
            android.net.Uri r3 = android.net.Uri.EMPTY
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L69
            android.content.Context r1 = r6.mContext
            long r2 = r0.mEndTime
            java.lang.String r2 = r0.getFormatEndTime(r1, r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 2131957464(0x7f1316d8, float:1.9551513E38)
            java.lang.String r3 = r1.getString(r3, r2)
            goto L8c
        L69:
            android.service.notification.ZenModeConfig r2 = r6.mConfig
            android.service.notification.ZenModeConfig$ZenRule r2 = r2.manualRule
            java.lang.String r2 = r2.name
            java.lang.String r3 = "zen_mode_manual_duration"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L83
            if (r1 == 0) goto L83
            long r2 = r1.endTime
            java.lang.String r1 = r1.name
            java.lang.String r3 = r6.formatRemainingTimeWithCalendar(r2, r1)
            goto L8c
        L83:
            android.content.Context r1 = r6.mContext
            r2 = 2131953644(0x7f1307ec, float:1.9543765E38)
            java.lang.String r3 = r1.getString(r2)
        L8c:
            android.content.Context r1 = r6.mContext
            long r4 = r0.mEndTime
            java.lang.String r1 = r0.getFormatEndTime(r1, r4)
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto Lb8
            boolean r1 = r0.mIsAutomaticActive
            if (r1 == 0) goto Lb8
            android.content.Context r1 = r6.mContext
            java.lang.String r2 = r0.getAutomaticRuleTitle()
            android.content.Context r6 = r6.mContext
            long r3 = r0.mEndTime
            java.lang.String r6 = r0.getFormatEndTime(r6, r3)
            java.lang.Object[] r6 = new java.lang.Object[]{r2, r6}
            r0 = 2131952112(0x7f1301f0, float:1.9540658E38)
            java.lang.String r6 = r1.getString(r0, r6)
            return r6
        Lb8:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.helper.DndAlertHelper.getNotificationContent():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long getZenEndTime(int r18, android.service.notification.ZenModeConfig r19) {
        /*
            r17 = this;
            r0 = r19
            r1 = 0
            if (r18 == 0) goto L8
            if (r0 != 0) goto Lb
        L8:
            r15 = r1
            goto Lcc
        Lb:
            android.service.notification.ZenModeConfig$ZenRule r3 = r0.manualRule
            r4 = -1
            if (r3 == 0) goto L39
            com.oplusos.systemui.common.utils.DndInfoUtil r3 = com.oplusos.systemui.common.utils.DndInfoUtil.getInstance()
            r6 = 0
            r3.mIsAutomaticActive = r6
            r3.mEndTime = r1
            android.service.notification.ZenModeConfig$ZenRule r3 = r0.manualRule
            android.net.Uri r3 = r3.conditionId
            if (r3 == 0) goto L39
            android.net.Uri r7 = android.net.Uri.EMPTY
            boolean r7 = r7.equals(r3)
            if (r7 != 0) goto L39
            long r7 = android.service.notification.ZenModeConfig.tryParseCountdownConditionId(r3)
            com.oplusos.systemui.common.utils.DndInfoUtil r3 = com.oplusos.systemui.common.utils.DndInfoUtil.getInstance()
            r3.mIsAutomaticActive = r6
            r3.mEndTime = r7
            int r3 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r3 != 0) goto L3a
            return r7
        L39:
            r7 = r4
        L3a:
            android.util.ArrayMap r0 = r0.automaticRules
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L44:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Lc6
            java.lang.Object r3 = r0.next()
            android.service.notification.ZenModeConfig$ZenRule r3 = (android.service.notification.ZenModeConfig.ZenRule) r3
            boolean r6 = r3.isActive()
            if (r6 == 0) goto Lc0
            android.net.Uri r6 = r3.conditionId
            boolean r6 = android.service.notification.ZenModeConfig.isValidScheduleConditionId(r6)
            if (r6 == 0) goto Lc0
            r6 = r17
            android.content.Context r9 = r6.mContext
            android.net.Uri r10 = r3.conditionId
            boolean r11 = android.service.notification.ZenModeConfig.isValidScheduleConditionId(r10)
            if (r11 == 0) goto La7
            android.service.notification.ScheduleCalendar r10 = android.service.notification.ZenModeConfig.toScheduleCalendar(r10)
            long r11 = java.lang.System.currentTimeMillis()
            long r11 = r10.getNextChangeTime(r11)
            boolean r13 = r10.exitAtAlarm()
            if (r13 == 0) goto La5
            java.lang.String r13 = "alarm"
            java.lang.Object r13 = r9.getSystemService(r13)
            android.app.AlarmManager r13 = (android.app.AlarmManager) r13
            int r9 = r9.getUserId()
            android.app.AlarmManager$AlarmClockInfo r9 = r13.getNextAlarmClock(r9)
            if (r9 == 0) goto L94
            long r13 = r9.getTriggerTime()
            r15 = r1
            goto L96
        L94:
            r13 = r1
            r15 = r13
        L96:
            long r1 = java.lang.System.currentTimeMillis()
            r10.maybeSetNextAlarm(r1, r13)
            boolean r1 = r10.shouldExitForAlarm(r11)
            if (r1 == 0) goto La9
            r11 = r13
            goto La9
        La5:
            r15 = r1
            goto La9
        La7:
            r15 = r1
            r11 = r4
        La9:
            int r1 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r1 <= 0) goto Lc3
            java.lang.String r1 = r3.name
            java.lang.String r1 = android.text.TextUtils.emptyIfNull(r1)
            com.oplusos.systemui.common.utils.DndInfoUtil r2 = com.oplusos.systemui.common.utils.DndInfoUtil.getInstance()
            r2.mAutomaticRuleTitle = r1
            r1 = 1
            r2.mIsAutomaticActive = r1
            r2.mEndTime = r11
            r7 = r11
            goto Lc3
        Lc0:
            r6 = r17
            r15 = r1
        Lc3:
            r1 = r15
            goto L44
        Lc6:
            r15 = r1
            int r0 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r0 <= 0) goto Lcc
            return r7
        Lcc:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.helper.DndAlertHelper.getZenEndTime(int, android.service.notification.ZenModeConfig):long");
    }

    public int getZenMode() {
        return this.mZenMode;
    }

    public final boolean isDNDNoticeChannelNotification(NotificationEntry notificationEntry) {
        boolean z = false;
        if (notificationEntry != null && notificationEntry.getSbn() != null && notificationEntry.getSbn().getNotification() != null) {
            if (this.mContext.getPackageName().equals(notificationEntry.getSbn().getPackageName()) && "channel_dnd_notice".equals(notificationEntry.getSbn().getNotification().getChannelId())) {
                z = true;
            }
            if (LogUtil.getNormalDebug()) {
                StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("Notification--isDNDNoticeChannelNotification:", ",notification:", z);
                sbM.append(notificationEntry.getEx().getEncryptionKey());
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "DndAlertHelper", sbM.toString());
            }
        }
        return z;
    }

    @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
    public final void onConfigChanged(ZenModeConfig zenModeConfig) {
        this.mConfig = zenModeConfig;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mHandler.postDelayed(anonymousClass3, 100L);
    }

    @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
    public final void onZenChanged(int i) {
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, " zen = ", LogUtil.TAG_NOTIFICATION, "DndAlertHelper");
        }
        operateNotification(i, getZenEndTime(i, this.mConfig));
        this.mZenMode = i;
        Context context = this.mContext;
        String strValueOf = String.valueOf(i);
        Lock lock = NotificationStatisticUtil.NOTIFICATION_LOCK;
        HashMap map = new HashMap();
        map.put("zen_status", strValueOf);
        OplusTrackProxyUtil.onCommon(context, "20082", "event_zen_mode_status", map);
    }

    public final void operateNotification(int i, long j) {
        if (i == 0 || "com.oplus.engineermode".equals(Util.getCurrentTopAppPackageName())) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "DndAlertHelper", " cancelNotification");
            }
            this.mNotificationManager.cancelAsUser(null, 10001, UserHandle.CURRENT);
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "DndAlertHelper", "sendNotification : endtime = " + j);
        }
        String string = this.mContext.getString(R.string.keep_open_until_manual_close);
        String notificationContent = getNotificationContent();
        if (!TextUtils.isEmpty(notificationContent)) {
            string = notificationContent;
        }
        Intent intent = new Intent("android.settings.ZEN_MODE_SETTINGS");
        intent.setPackage(FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS);
        intent.addFlags(67108864);
        Context context = this.mContext;
        UserHandle userHandle = UserHandle.CURRENT;
        PendingIntent activityAsUser = PendingIntent.getActivityAsUser(context, 101, intent, 201326592, null, userHandle);
        String string2 = this.mContext.getString(R.string.dnd_notification_action_close);
        Intent intent2 = new Intent("action_click_close_dnd");
        intent2.setPackage(this.mContext.getPackageName());
        Notification.Action actionBuild = new Notification.Action.Builder((Icon) null, string2, PendingIntent.getBroadcast(this.mContext, 102, intent2, 201326592)).build();
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", this.mContext.getString(R.string.state_button_holidaymode));
        Notification.Builder contentText = new Notification.Builder(this.mContext, "channel_dnd_notice").addAction(actionBuild).setContentIntent(activityAsUser).setExtras(bundle).setSmallIcon(R.drawable.zen_mode_icon).setContentTitle(this.mContext.getString(R.string.dnd_setting_opened)).setVisibility(1).setStyle(new Notification.BigTextStyle()).setContentText(string);
        NotificationManager notificationManager = this.mNotificationManager;
        if (notificationManager != null) {
            notificationManager.notifyAsUser(null, 10001, contentText.build(), userHandle);
        }
    }
}
