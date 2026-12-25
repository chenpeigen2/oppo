package com.android.systemui.statusbar.phone;

import android.app.TaskStackBuilder;
import android.content.Intent;
import android.view.View;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ StatusBarNotificationActivityStarter.AnonymousClass3 f$0;
    public /* synthetic */ NotificationActivityStarter.SettingsIntent f$1;
    public /* synthetic */ View f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ boolean f$4;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarNotificationActivityStarter.AnonymousClass3 anonymousClass3 = this.f$0;
        NotificationActivityStarter.SettingsIntent settingsIntent = this.f$1;
        View view = this.f$2;
        int i = this.f$3;
        boolean z = this.f$4;
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = anonymousClass3.this$0;
        TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(statusBarNotificationActivityStarter.mContext);
        Iterator<Intent> it = settingsIntent.getBackStack().iterator();
        while (it.hasNext()) {
            taskStackBuilderCreate.addNextIntent(it.next());
        }
        taskStackBuilderCreate.addNextIntent(settingsIntent.getTargetIntent());
        ActivityTransitionAnimator.Controller controllerFromView = ActivityTransitionAnimator.Controller.fromView(view, settingsIntent.getCujType());
        StatusBarTransitionAnimatorController statusBarTransitionAnimatorController = controllerFromView == null ? null : new StatusBarTransitionAnimatorController(controllerFromView, statusBarNotificationActivityStarter.mShadeAnimationInteractor, statusBarNotificationActivityStarter.mShadeController, statusBarNotificationActivityStarter.mNotificationShadeWindowController, statusBarNotificationActivityStarter.mCommandQueue, i, true, Boolean.FALSE, null);
        ActivityTransitionAnimator activityTransitionAnimator = statusBarNotificationActivityStarter.mActivityTransitionAnimator;
        String str = settingsIntent.getTargetIntent().getPackage();
        StatusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1 statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1 = new StatusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1();
        statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1.f$0 = anonymousClass3;
        statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1.f$1 = taskStackBuilderCreate;
        statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1.f$2 = i;
        VarHandle.storeStoreFence();
        activityTransitionAnimator.startIntentWithAnimation(statusBarTransitionAnimatorController, z, str, statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1);
    }
}
