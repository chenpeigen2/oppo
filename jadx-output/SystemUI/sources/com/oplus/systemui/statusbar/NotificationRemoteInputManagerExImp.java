package com.oplus.systemui.statusbar;

import android.annotation.SuppressLint;
import android.app.ActivityOptions;
import android.app.OplusActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.util.Pair;
import com.android.systemui.statusbar.NotificationRemoteInputManagerEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.util.SeparateModeHelper;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationRemoteInputManagerExImp extends NotificationRemoteInputManagerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationRemoteInputManagerExImp";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public NotificationRemoteInputManagerExImp(Context context) {
        super(context);
        this.context = context;
    }

    @Override // com.android.systemui.statusbar.NotificationRemoteInputManagerEx
    @SuppressLint({"NewApi", "LongLogTag"})
    public void handleAppForNotification(StatusBarNotification statusBarNotification) {
        if (statusBarNotification == null) {
            return;
        }
        OplusActivityManager oplusActivityManager = OplusActivityManager.getInstance();
        String packageName = statusBarNotification.getPackageName();
        int uid = statusBarNotification.getUid();
        int initialPid = statusBarNotification.getInitialPid();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("handleAppForNotification , uid: ", uid, initialPid, " pid : ", "NotificationRemoteInputManagerExImp-->"));
        }
        try {
            oplusActivityManager.handleAppForNotification(packageName, uid, initialPid);
        } catch (RemoteException e) {
            LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, FileProvider$$ExternalSyntheticOutline0.m("OplusActivityManager handleAppForNotification failed: ", e.getMessage()), null, 8);
        }
    }

    @Override // com.android.systemui.statusbar.NotificationRemoteInputManagerEx
    public Pair<Intent, ActivityOptions> notificationStartWithoutAnim(Pair<Intent, ActivityOptions> pair) {
        if (pair == null) {
            return null;
        }
        Intent intent = (Intent) pair.first;
        Intent intent2 = intent != null ? new Intent(intent) : new Intent();
        intent2.putExtra("notificationStartFrom", "startWithoutAnim");
        ActivityOptions activityOptionsMakeBasic = (ActivityOptions) pair.second;
        if (activityOptionsMakeBasic == null) {
            activityOptionsMakeBasic = ActivityOptions.makeBasic();
        }
        return Pair.create(intent2, activityOptionsMakeBasic);
    }

    @Override // com.android.systemui.statusbar.NotificationRemoteInputManagerEx
    public void resetNSSLAlpha(ExpandableNotificationRow expandableNotificationRow) {
        if (!SeparateModeHelper.INSTANCE.getSeparateMode() && expandableNotificationRow.getParent() != null && (expandableNotificationRow.getParent() instanceof NotificationStackScrollLayout) && ((NotificationStackScrollLayout) expandableNotificationRow.getParent()).getVisibility() == 0 && ((NotificationStackScrollLayout) expandableNotificationRow.getParent()).getAlpha() == 0.0f) {
            ((NotificationStackScrollLayout) expandableNotificationRow.getParent()).setAlpha(1.0f);
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "Set NSSL alpha = 1, in NotificationRemoteInputManagerExImp", null, 8);
        }
    }
}
