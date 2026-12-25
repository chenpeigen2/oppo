package com.oplus.systemui.statusbar.phone;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.statusbar.phone.StatusBarTransitionAnimatorController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1 implements Runnable {
    public /* synthetic */ boolean $animate;
    public /* synthetic */ int $appUid;
    public /* synthetic */ Intent $intent;
    public /* synthetic */ LaunchableView $view;
    public /* synthetic */ OplusStatusBarNotificationActivityStarterExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarTransitionAnimatorController statusBarTransitionAnimatorController;
        ActivityTransitionAnimator.Controller controllerFromView$default;
        Object obj = this.$view;
        View view = obj instanceof View ? (View) obj : null;
        if (view == null || (controllerFromView$default = ActivityTransitionAnimator.Controller.Companion.fromView$default(ActivityTransitionAnimator.Controller.Companion, view, null, null, null, null, 60)) == null) {
            statusBarTransitionAnimatorController = null;
        } else {
            OplusStatusBarNotificationActivityStarterExImpl oplusStatusBarNotificationActivityStarterExImpl = this.this$0;
            statusBarTransitionAnimatorController = new StatusBarTransitionAnimatorController(controllerFromView$default, oplusStatusBarNotificationActivityStarterExImpl.shadeAnimationInteractor, oplusStatusBarNotificationActivityStarterExImpl.shadeController, oplusStatusBarNotificationActivityStarterExImpl.notificationShadeWindowController, oplusStatusBarNotificationActivityStarterExImpl.commandQueue, oplusStatusBarNotificationActivityStarterExImpl.displayId, true, (Boolean) null, (Bundle) null, (View) null, 1920);
        }
        ActivityTransitionAnimator activityTransitionAnimator = this.this$0.activityLaunchAnimator;
        boolean z = this.$animate;
        String str = this.$intent.getPackage();
        OplusStatusBarNotificationActivityStarterExImpl oplusStatusBarNotificationActivityStarterExImpl2 = this.this$0;
        Intent intent = this.$intent;
        int i = this.$appUid;
        OplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1$$ExternalSyntheticLambda0 oplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1$$ExternalSyntheticLambda0 = new OplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1$$ExternalSyntheticLambda0();
        oplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1$$ExternalSyntheticLambda0.f$0 = oplusStatusBarNotificationActivityStarterExImpl2;
        oplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1$$ExternalSyntheticLambda0.f$1 = intent;
        oplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1$$ExternalSyntheticLambda0.f$2 = i;
        VarHandle.storeStoreFence();
        ActivityTransitionAnimator.startIntentWithAnimation$default(activityTransitionAnimator, statusBarTransitionAnimatorController, z, str, false, oplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1$$ExternalSyntheticLambda0, 24);
    }
}
