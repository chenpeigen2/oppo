package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.view.RemoteAnimationAdapter;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.shade.NotificationPanelViewControllerEx;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusStatusBarNotificationActivityStarterEx {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public boolean afterKeyguardGone(KeyguardStateController keyguardStateController) {
        return false;
    }

    public void checkAndSendResultToMcs(NotificationEntry notificationEntry, int i, boolean z) {
    }

    public Bundle getBundleForZoomIfNeed(ExpandableNotificationRow expandableNotificationRow, NotificationPanelViewControllerEx notificationPanelViewControllerEx) {
        return null;
    }

    public boolean handleUbiquitousClickAfterKeyguardDismissed(Intent intent, Iterator<? extends Intent> it, boolean z, StatusBarNotificationActivityStarter statusBarNotificationActivityStarter) {
        return false;
    }

    public boolean isOplusActivityAnimator(NotificationEntry notificationEntry, boolean z, boolean z2, boolean z3) {
        return false;
    }

    public boolean needInterruptWakeUp(NotificationEntry notificationEntry) {
        return false;
    }

    public boolean notificationStartWithTransitionAnim(ActivityOptions activityOptions, Bundle bundle, NotificationEntry notificationEntry, boolean z, PendingIntent pendingIntent) {
        return false;
    }

    public void onNotiifcationClickEvent(String str, boolean z, String str2) {
    }

    public void onRemoveNotification(int i, ExpandableNotificationRow expandableNotificationRow) {
    }

    public boolean onStartFloatWindow(StatusBarNotificationActivityStarter statusBarNotificationActivityStarter, ExpandableNotificationRow expandableNotificationRow, float f) {
        return false;
    }

    public boolean scheduleAutoCancelDismissal(StatusBarNotificationActivityStarter statusBarNotificationActivityStarter, NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow) {
        return false;
    }

    public void sendAndReturnResult(NotificationEntry notificationEntry, PendingIntent pendingIntent, Intent intent, Bundle bundle) {
    }

    public void setNotificationTypeStarterLog(Bundle bundle, NotificationEntry notificationEntry) {
    }

    public boolean setZoomParamsForStart(Bundle bundle, RemoteAnimationAdapter remoteAnimationAdapter, ExpandableNotificationRow expandableNotificationRow, NotificationPanelViewControllerEx notificationPanelViewControllerEx) {
        return false;
    }

    public boolean shouldAnimateNotificationSeamlessLaunch(PendingIntent pendingIntent, NotificationEntry notificationEntry) {
        return true;
    }

    public void startLaunchableViewIntent(Intent intent, int i, LaunchableView launchableView) {
    }

    public boolean handleUbiquitousClickAfterKeyguardDismissed(UbiquitousClickAfterDismissedParams ubiquitousClickAfterDismissedParams, boolean z, boolean z2) {
        return false;
    }
}
