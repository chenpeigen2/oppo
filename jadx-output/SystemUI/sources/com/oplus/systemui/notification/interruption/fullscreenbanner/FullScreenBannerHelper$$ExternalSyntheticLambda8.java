package com.oplus.systemui.notification.interruption.fullscreenbanner;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.view.RemoteAnimationAdapter;
import android.view.animation.Interpolator;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.phone.ActivityStarterUtilsKt;
import com.android.wm.shell.fullscreen.FullscreenTaskOperations;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.statusbar.phone.OplusStatusBarNotificationActivityStarterExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FullScreenBannerHelper$$ExternalSyntheticLambda8 implements ActivityTransitionAnimator.LegacyPendingIntentStarter {
    public /* synthetic */ FullScreenBannerHelper f$0;
    public /* synthetic */ NotificationEntry f$1;
    public /* synthetic */ PendingIntent f$2;
    public /* synthetic */ Intent f$3;

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.LegacyPendingIntentStarter
    public final int startPendingIntent(RemoteAnimationAdapter remoteAnimationAdapter) {
        FullScreenBannerHelper fullScreenBannerHelper = this.f$0;
        NotificationEntry notificationEntry = this.f$1;
        PendingIntent pendingIntent = this.f$2;
        Intent intent = this.f$3;
        Interpolator interpolator = FullScreenBannerHelper.INTERPOLATOR_BANNER_MOVE;
        fullScreenBannerHelper.getClass();
        Bundle bundleCreateActivityOptions = ActivityStarterUtilsKt.createActivityOptions(0, remoteAnimationAdapter);
        bundleCreateActivityOptions.putInt("extra_window_mode", 100);
        bundleCreateActivityOptions.putInt(FullscreenTaskOperations.KEY_ZOOM_LAUNCH_FLAGS, 5);
        bundleCreateActivityOptions.putInt(FlexibleUtils.KEY_LAUNCH_TASK_SCENARIO, 1);
        ((OplusStatusBarNotificationActivityStarterExImpl) fullScreenBannerHelper.mActivityStarterEx.get()).setNotificationTypeStarterLog(bundleCreateActivityOptions, notificationEntry);
        ((OplusStatusBarNotificationActivityStarterExImpl) fullScreenBannerHelper.mActivityStarterEx.get()).sendAndReturnResult(notificationEntry, pendingIntent, intent, bundleCreateActivityOptions);
        return 0;
    }
}
