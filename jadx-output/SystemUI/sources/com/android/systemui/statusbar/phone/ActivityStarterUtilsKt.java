package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.os.Bundle;
import android.os.IBinder;
import android.view.RemoteAnimationAdapter;
import android.window.RemoteTransition;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DelegateTransitionAnimatorController;
import com.android.systemui.animation.OplusQsRemoteAnimationRunnerCompat;
import com.android.systemui.animation.RemoteAnimationRunnerCompat;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ActivityStarterUtilsKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ActivityStarterUtilsKt$addCookieIfNeeded$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 extends DelegateTransitionAnimatorController {
        public ActivityTransitionAnimator.TransitionCookie transitionCookie;

        @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
            return this.transitionCookie;
        }
    }

    public static final ActivityTransitionAnimator.Controller addCookieIfNeeded(ActivityTransitionAnimator.Controller controller, Object obj) {
        AnonymousClass1 anonymousClass1 = null;
        if ((controller != null ? controller.getTransitionCookie() : null) != null) {
            return controller;
        }
        if (controller != null) {
            anonymousClass1 = new AnonymousClass1(controller);
            anonymousClass1.transitionCookie = obj != null ? new ActivityTransitionAnimator.TransitionCookie(String.valueOf(obj)) : new ActivityTransitionAnimator.TransitionCookie(String.valueOf(controller));
            VarHandle.storeStoreFence();
        }
        return anonymousClass1;
    }

    public static final Bundle createActivityOptions(int i, RemoteTransition remoteTransition, IBinder iBinder, boolean z, long j) {
        ActivityOptions activityOptionsMakeRemoteTransition = remoteTransition != null ? ActivityOptions.makeRemoteTransition(remoteTransition) : ActivityOptions.makeBasic();
        activityOptionsMakeRemoteTransition.setLaunchCookie(iBinder);
        activityOptionsMakeRemoteTransition.setSplashScreenStyle(0);
        activityOptionsMakeRemoteTransition.setSourceInfo(z ? 3 : 2, j);
        activityOptionsMakeRemoteTransition.setCallerDisplayId(i);
        activityOptionsMakeRemoteTransition.setPendingIntentBackgroundActivityLaunchAllowed(true);
        return activityOptionsMakeRemoteTransition.toBundle();
    }

    public static final ActivityOptions createDefaultActivityOptions(RemoteAnimationAdapter remoteAnimationAdapter) {
        ActivityOptions activityOptionsMakeRemoteTransition = remoteAnimationAdapter != null ? ActivityOptions.makeRemoteTransition(new RemoteTransition(RemoteAnimationRunnerCompat.wrap(remoteAnimationAdapter.getRunner()), remoteAnimationAdapter.getCallingApplication(), "SysUILaunch")) : ActivityOptions.makeBasic();
        activityOptionsMakeRemoteTransition.setSplashScreenStyle(0);
        return activityOptionsMakeRemoteTransition;
    }

    public static final Bundle getActivityOptions(int i, RemoteAnimationAdapter remoteAnimationAdapter, ActivityTransitionAnimator.Controller controller) {
        ActivityOptions defaultActivityOptions = getDefaultActivityOptions(remoteAnimationAdapter, controller);
        defaultActivityOptions.setLaunchDisplayId(i);
        defaultActivityOptions.setCallerDisplayId(i);
        defaultActivityOptions.setPendingIntentBackgroundActivityLaunchAllowed(true);
        return defaultActivityOptions.toBundle();
    }

    public static final ActivityOptions getDefaultActivityOptions(RemoteAnimationAdapter remoteAnimationAdapter, ActivityTransitionAnimator.Controller controller) {
        ActivityOptions activityOptionsMakeRemoteTransition = remoteAnimationAdapter != null ? (controller == null || !controller.isQsLaunchingAnimator()) ? ActivityOptions.makeRemoteTransition(new RemoteTransition(RemoteAnimationRunnerCompat.wrap(remoteAnimationAdapter.getRunner()), remoteAnimationAdapter.getCallingApplication(), "SysUILaunch")) : ActivityOptions.makeRemoteTransition(new RemoteTransition(OplusQsRemoteAnimationRunnerCompat.wrap(remoteAnimationAdapter.getRunner(), controller), remoteAnimationAdapter.getCallingApplication(), "SysUILaunch")) : ActivityOptions.makeBasic();
        activityOptionsMakeRemoteTransition.setSplashScreenStyle(0);
        return activityOptionsMakeRemoteTransition;
    }

    public static final Bundle createActivityOptions(int i, RemoteTransition remoteTransition, IBinder iBinder) {
        ActivityOptions activityOptionsMakeBasic;
        if (remoteTransition != null) {
            activityOptionsMakeBasic = ActivityOptions.makeRemoteTransition(remoteTransition);
        } else {
            activityOptionsMakeBasic = ActivityOptions.makeBasic();
        }
        activityOptionsMakeBasic.setLaunchCookie(iBinder);
        activityOptionsMakeBasic.setSplashScreenStyle(0);
        activityOptionsMakeBasic.setCallerDisplayId(i);
        activityOptionsMakeBasic.setPendingIntentBackgroundActivityLaunchAllowed(true);
        return activityOptionsMakeBasic.toBundle();
    }

    @Deprecated
    public static final Bundle createActivityOptions(int i, RemoteAnimationAdapter remoteAnimationAdapter) {
        ActivityOptions activityOptionsCreateDefaultActivityOptions = createDefaultActivityOptions(remoteAnimationAdapter);
        activityOptionsCreateDefaultActivityOptions.setCallerDisplayId(i);
        activityOptionsCreateDefaultActivityOptions.setPendingIntentBackgroundActivityLaunchAllowed(true);
        return activityOptionsCreateDefaultActivityOptions.toBundle();
    }

    public static final ActivityTransitionAnimator.Controller addCookieIfNeeded(ActivityTransitionAnimator.Controller controller) {
        return addCookieIfNeeded(controller, null);
    }

    @Deprecated
    public static final Bundle createActivityOptions(int i, RemoteAnimationAdapter remoteAnimationAdapter, boolean z, long j) {
        ActivityOptions activityOptionsCreateDefaultActivityOptions = createDefaultActivityOptions(remoteAnimationAdapter);
        activityOptionsCreateDefaultActivityOptions.setSourceInfo(z ? 3 : 2, j);
        activityOptionsCreateDefaultActivityOptions.setCallerDisplayId(i);
        activityOptionsCreateDefaultActivityOptions.setPendingIntentBackgroundActivityLaunchAllowed(true);
        return activityOptionsCreateDefaultActivityOptions.toBundle();
    }
}
