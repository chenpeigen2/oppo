package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.RemoteAnimationAdapter;
import com.android.systemui.DependencyEx;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.shade.NotificationPanelViewControllerEx;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.NotificationJankUtils;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$$ExternalSyntheticLambda8 implements ActivityTransitionAnimator.LegacyPendingIntentStarter {
    public /* synthetic */ StatusBarNotificationActivityStarter f$0;
    public /* synthetic */ ExpandableNotificationRow f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ NotificationEntry f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ PendingIntent f$6;
    public /* synthetic */ StatusBarTransitionAnimatorController f$7;
    public /* synthetic */ Intent f$8;
    public /* synthetic */ boolean f$9;

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.LegacyPendingIntentStarter
    public final int startPendingIntent(RemoteAnimationAdapter remoteAnimationAdapter) {
        boolean z;
        Bundle bundleCreateActivityOptions;
        NotificationPanelViewControllerEx notificationPanelViewControllerEx;
        KeyguardStateController keyguardStateController;
        int i;
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = this.f$0;
        ExpandableNotificationRow expandableNotificationRow = this.f$1;
        int i2 = this.f$2;
        NotificationEntry notificationEntry = this.f$3;
        boolean z2 = this.f$4;
        boolean z3 = this.f$5;
        PendingIntent pendingIntent = this.f$6;
        StatusBarTransitionAnimatorController statusBarTransitionAnimatorController = this.f$7;
        Intent intent = this.f$8;
        boolean z4 = this.f$9;
        NotificationPanelViewControllerEx notificationPanelViewControllerEx2 = statusBarNotificationActivityStarter.mNotificationPanelViewControllerEx;
        KeyguardStateController keyguardStateController2 = statusBarNotificationActivityStarter.mKeyguardStateController;
        OplusStatusBarNotificationActivityStarterEx oplusStatusBarNotificationActivityStarterEx = statusBarNotificationActivityStarter.mActivityStarterEx;
        long andResetLastActionUpTime = expandableNotificationRow.getAndResetLastActionUpTime();
        if (andResetLastActionUpTime > 0) {
            z = z3;
            bundleCreateActivityOptions = ActivityStarterUtilsKt.createActivityOptions(i2, remoteAnimationAdapter, ((KeyguardStateControllerImpl) keyguardStateController2).mShowing, andResetLastActionUpTime);
        } else {
            z = z3;
            bundleCreateActivityOptions = ActivityStarterUtilsKt.createActivityOptions(i2, remoteAnimationAdapter);
        }
        Bundle bundle = bundleCreateActivityOptions;
        oplusStatusBarNotificationActivityStarterEx.setNotificationTypeStarterLog(bundle, notificationEntry);
        if (z2 && !oplusStatusBarNotificationActivityStarterEx.setZoomParamsForStart(bundle, remoteAnimationAdapter, expandableNotificationRow, notificationPanelViewControllerEx2)) {
            return -96;
        }
        boolean z5 = z;
        boolean zNotificationStartWithTransitionAnim = statusBarNotificationActivityStarter.mActivityStarterEx.notificationStartWithTransitionAnim(ActivityOptions.fromBundle(bundle), bundle, notificationEntry, z5, pendingIntent);
        if (statusBarTransitionAnimatorController != null) {
            statusBarTransitionAnimatorController.setSkipAppWindowFadeIn(zNotificationStartWithTransitionAnim);
        }
        if (z2) {
            statusBarNotificationActivityStarter.mClickNotifier.onNotificationClick(notificationEntry.getKey(), statusBarNotificationActivityStarter.mVisibilityProvider.obtain(notificationEntry, true));
            oplusStatusBarNotificationActivityStarterEx.sendAndReturnResult(notificationEntry, pendingIntent, intent, bundle);
            i = 0;
            notificationPanelViewControllerEx = notificationPanelViewControllerEx2;
            keyguardStateController = keyguardStateController2;
        } else {
            notificationPanelViewControllerEx = notificationPanelViewControllerEx2;
            keyguardStateController = keyguardStateController2;
            int iSendAndReturnResult = pendingIntent.sendAndReturnResult(statusBarNotificationActivityStarter.mContext, 0, intent, null, null, null, bundle);
            oplusStatusBarNotificationActivityStarterEx.checkAndSendResultToMcs(notificationEntry, iSendAndReturnResult, true);
            i = iSendAndReturnResult;
        }
        statusBarNotificationActivityStarter.mLogger.logSendPendingIntent(notificationEntry, pendingIntent, i);
        OplusNotificationLogger.logNotificationClick("jump app result = startNotificationIntent invoked for intent: " + pendingIntent.getIntent() + "--launchResult: " + i);
        if (i == 0 && z4 && z5 && ((KeyguardStateControllerImpl) keyguardStateController).mShowing && notificationPanelViewControllerEx != null) {
            OplusNotificationLogger.logNotificationClick("mNotificationPanelViewControllerEx disableKeyguardElementsBlur");
        }
        StatusBarNotificationActivityStarterEx statusBarNotificationActivityStarterEx = (StatusBarNotificationActivityStarterEx) DependencyEx.sDependency.getDependency(StatusBarNotificationActivityStarterEx.class);
        Handler handler = statusBarNotificationActivityStarter.mMainThreadHandler;
        ShadeController shadeController = statusBarNotificationActivityStarter.mShadeController;
        Objects.requireNonNull(shadeController);
        StatusBarNotificationActivityStarter$$ExternalSyntheticLambda3 statusBarNotificationActivityStarter$$ExternalSyntheticLambda3 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda3(1);
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda3.f$0 = shadeController;
        VarHandle.storeStoreFence();
        statusBarNotificationActivityStarterEx.collapseOnMainThread(z4, handler, statusBarNotificationActivityStarter$$ExternalSyntheticLambda3);
        NotificationJankUtils.latencyClickSceneJudgeEnd(statusBarNotificationActivityStarter.mContext);
        return i;
    }
}
