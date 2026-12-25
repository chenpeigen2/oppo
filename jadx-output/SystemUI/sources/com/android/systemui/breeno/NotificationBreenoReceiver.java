package com.android.systemui.breeno;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.DependencyEx;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommon;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationBreenoReceiver extends BroadcastReceiver {
    public static final String ACTION_BREENO_NOTIFICATION_CLEAN_ALL = "ACTION_BREENO_NOTIFICATION_CLEAN_ALL";
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationBreenoRecei";
    private static volatile NotificationBreenoReceiver sInstance;
    private CentralSurfacesImpl mStatusBar;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final NotificationBreenoReceiver getInstance() {
            if (NotificationBreenoReceiver.sInstance == null) {
                synchronized (NotificationBreenoReceiver.class) {
                    if (NotificationBreenoReceiver.sInstance == null) {
                        NotificationBreenoReceiver.sInstance = new NotificationBreenoReceiver();
                    }
                }
            }
            return NotificationBreenoReceiver.sInstance;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        NotificationStackScrollLayoutController notificationStackScrollLayoutController;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotificationBreenoRecei-->receive Breeno Clean All Notification");
        }
        if (this.mStatusBar == null) {
            this.mStatusBar = (CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class);
        }
        CentralSurfacesImpl centralSurfacesImpl = this.mStatusBar;
        if (centralSurfacesImpl == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationBreenoRecei-->exeClearAll error -->initIfNeed: mStatusBar == nulll");
                return;
            }
            return;
        }
        if (centralSurfacesImpl.getShadeViewController() == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationBreenoRecei-->exeClearAll error -->initIfNeed: panelController == nulll");
                return;
            }
            return;
        }
        CentralSurfacesImpl centralSurfacesImpl2 = this.mStatusBar;
        NotificationStackScrollLayout view = (centralSurfacesImpl2 == null || (notificationStackScrollLayoutController = centralSurfacesImpl2.mStackScrollerController) == null) ? null : notificationStackScrollLayoutController.getView();
        if (view == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationBreenoRecei-->exeClearAll error -->initIfNeed: stackScrollLayout == null");
                return;
            }
            return;
        }
        if (((NotificationDependOnCommonImpl) ((NotificationDependOnCommon) DependencyEx.sDependency.getDependency(NotificationDependOnCommon.class))).isFullyCollapsed()) {
            view.clearNotifications(false);
        } else {
            view.clearNotifications(true);
        }
    }

    public final void register(Context context, UserHandle userHandle) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ACTION_BREENO_NOTIFICATION_CLEAN_ALL);
        NotificationBreenoReceiver notificationBreenoReceiver = sInstance;
        if (notificationBreenoReceiver != null) {
            ((BroadcastDispatcher) DependencyEx.sDependency.getDependency(BroadcastDispatcher.class)).registerReceiver(notificationBreenoReceiver, intentFilter, null, UserHandle.SYSTEM, 2, "oplus.permission.OPLUS_COMPONENT_SAFE");
        }
    }
}
