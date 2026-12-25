package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.UserHandle;
import android.view.View;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.plugins.ActivityStartOptions;
import com.android.systemui.plugins.ActivityStarter;
import kotlin.Deprecated;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ActivityStarterInternal {
    static /* synthetic */ void executeRunnableDismissingKeyguard$default(ActivityStarterInternal activityStarterInternal, Runnable runnable, Runnable runnable2, boolean z, boolean z2, boolean z3, boolean z4, String str, int i) {
        if ((i & 2) != 0) {
            runnable2 = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 16) != 0) {
            z3 = false;
        }
        if ((i & 32) != 0) {
            z4 = false;
        }
        if ((i & 64) != 0) {
            str = null;
        }
        activityStarterInternal.executeRunnableDismissingKeyguard(runnable, runnable2, z, z2, z3, z4, str);
    }

    static /* synthetic */ void startActivityDismissingKeyguard$default(ActivityStarterInternal activityStarterInternal, Intent intent, boolean z, boolean z2, ActivityStarter.Callback callback, int i, ActivityTransitionAnimator.Controller controller, String str, boolean z3, UserHandle userHandle, ActivityOptions activityOptions, int i2) {
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        if ((i2 & 8) != 0) {
            callback = null;
        }
        if ((i2 & 16) != 0) {
            i = 0;
        }
        if ((i2 & 32) != 0) {
            controller = null;
        }
        if ((i2 & 64) != 0) {
            str = null;
        }
        if ((i2 & 128) != 0) {
            z3 = false;
        }
        if ((i2 & 256) != 0) {
            userHandle = null;
        }
        if ((i2 & 512) != 0) {
            activityOptions = null;
        }
        activityStarterInternal.startActivityDismissingKeyguard(intent, z, z2, callback, i, controller, str, z3, userHandle, activityOptions);
    }

    void dismissKeyguardThenExecute(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable, boolean z, String str);

    void executeRunnableDismissingKeyguard(Runnable runnable, Runnable runnable2, boolean z, boolean z2, boolean z3, boolean z4, String str);

    void registerTransition(ActivityTransitionAnimator.TransitionCookie transitionCookie, ActivityTransitionAnimator.ControllerFactory controllerFactory, CoroutineScope coroutineScope);

    boolean shouldAnimateLaunch(boolean z);

    void startActivity(Intent intent, boolean z, ActivityTransitionAnimator.Controller controller, boolean z2, UserHandle userHandle);

    @Deprecated
    void startActivityDismissingKeyguard(Intent intent, boolean z, boolean z2, ActivityStarter.Callback callback, int i, ActivityTransitionAnimator.Controller controller, String str, boolean z3, UserHandle userHandle, ActivityOptions activityOptions);

    void startActivityDismissingKeyguard(ActivityStartOptions activityStartOptions);

    void startPendingIntentDismissingKeyguard(PendingIntent pendingIntent, boolean z, Runnable runnable, View view, ActivityTransitionAnimator.Controller controller, boolean z2, boolean z3, Intent intent, Bundle bundle, String str);

    void unregisterTransition(ActivityTransitionAnimator.TransitionCookie transitionCookie);
}
