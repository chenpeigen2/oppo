package com.android.systemui.statusbar.phone;

import android.content.Intent;
import com.android.systemui.DependencyEx;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ StatusBarNotificationActivityStarter.AnonymousClass2 f$0;
    public /* synthetic */ ExpandableNotificationRow f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Intent f$4;
    public /* synthetic */ int f$5;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarNotificationActivityStarter.AnonymousClass2 anonymousClass2 = this.f$0;
        ExpandableNotificationRow expandableNotificationRow = this.f$1;
        int i = this.f$2;
        boolean z = this.f$3;
        Intent intent = this.f$4;
        int i2 = this.f$5;
        OplusCentralSurfacesEx oplusCentralSurfacesEx = (OplusCentralSurfacesEx) DependencyEx.sDependency.getDependency(OplusCentralSurfacesEx.class);
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = anonymousClass2.this$0;
        StatusBarTransitionAnimatorController statusBarTransitionAnimatorController = new StatusBarTransitionAnimatorController(oplusCentralSurfacesEx.getAnimatorController(expandableNotificationRow, statusBarNotificationActivityStarter.mNotificationAnimationProvider), statusBarNotificationActivityStarter.mShadeAnimationInteractor, statusBarNotificationActivityStarter.mShadeController, statusBarNotificationActivityStarter.mNotificationShadeWindowController, statusBarNotificationActivityStarter.mCommandQueue, i, true, Boolean.FALSE, null);
        ActivityTransitionAnimator.Companion.getClass();
        ActivityTransitionAnimator activityTransitionAnimator = statusBarNotificationActivityStarter.mActivityTransitionAnimator;
        String str = intent.getPackage();
        StatusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1 statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1 = new StatusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1();
        statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1.f$0 = anonymousClass2;
        statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1.f$1 = intent;
        statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1.f$2 = i;
        statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1.f$3 = i2;
        VarHandle.storeStoreFence();
        activityTransitionAnimator.startIntentWithAnimation(statusBarTransitionAnimatorController, z, str, statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1);
    }
}
