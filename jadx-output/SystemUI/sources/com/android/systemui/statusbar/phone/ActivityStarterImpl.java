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
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActivityStarterImpl implements ActivityStarter {
    private final Lazy activityStarterInternal$delegate;
    private final dagger.Lazy activityStarterInternalLazy;
    private final dagger.Lazy legacyActivityStarterLazy;
    private final DelayableExecutor mainExecutor;
    private final dagger.Lazy separateNotificationAndQSEx;
    private final SysuiStatusBarStateController statusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ActivityStarterImpl$postQSRunnableDismissingKeyguard$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Runnable $runnable;
        public /* synthetic */ ActivityStarterImpl this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    boolean zEnableSeparateNotificationAndQS = ((OplusSeparateNotificationAndQSEx) this.this$0.separateNotificationAndQSEx.get()).enableSeparateNotificationAndQS();
                    ActivityStarterImpl activityStarterImpl = this.this$0;
                    int i = 1;
                    if (zEnableSeparateNotificationAndQS) {
                        activityStarterImpl.statusBarStateController.setLeaveOpenOnKeyguardHideForQS(true);
                    } else {
                        activityStarterImpl.statusBarStateController.setLeaveOpenOnKeyguardHide(true);
                    }
                    ActivityStarterInternal activityStarterInternal = this.this$0.getActivityStarterInternal();
                    Runnable runnable = this.$runnable;
                    ActivityStarterImpl activityStarterImpl2 = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
                    anonymousClass1.$runnable = runnable;
                    anonymousClass1.this$0 = activityStarterImpl2;
                    VarHandle.storeStoreFence();
                    ActivityStarterInternal.executeRunnableDismissingKeyguard$default(activityStarterInternal, anonymousClass1, null, false, false, false, false, null, 126);
                    break;
                default:
                    Runnable runnable2 = this.$runnable;
                    if (runnable2 != null) {
                        this.this$0.postOnUiThread(0, runnable2);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ActivityStarterImpl$postStartActivityDismissingKeyguard$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    public final class RunnableC16491 implements Runnable {
        public /* synthetic */ Object $intent;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ActivityStarterImpl this$0;

        public /* synthetic */ RunnableC16491(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.getActivityStarterInternal().startPendingIntentDismissingKeyguard((PendingIntent) this.$intent, true, (1020 & 4) != 0 ? null : null, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : null, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : null, (1020 & 256) != 0 ? null : null, (1020 & 512) != 0 ? null : null);
                    break;
                default:
                    ActivityStarterInternal.startActivityDismissingKeyguard$default(this.this$0.getActivityStarterInternal(), (Intent) this.$intent, true, true, null, 0, null, null, false, null, null, Transitions.TRANSIT_PIP_BOUNDS_CHANGE);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ActivityStarterImpl$postStartActivityDismissingKeyguard$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ Object $animationController;
        public /* synthetic */ Object $intent;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ActivityStarterImpl this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.getActivityStarterInternal().startPendingIntentDismissingKeyguard((PendingIntent) this.$intent, true, (1020 & 4) != 0 ? null : null, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : (ActivityTransitionAnimator.Controller) this.$animationController, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : null, (1020 & 256) != 0 ? null : null, (1020 & 512) != 0 ? null : null);
                    break;
                case 1:
                    ActivityStarterInternal.startActivityDismissingKeyguard$default(this.this$0.getActivityStarterInternal(), (Intent) this.$intent, true, true, null, 0, null, null, false, null, (ActivityOptions) this.$animationController, 504);
                    break;
                default:
                    ActivityStarterInternal.startActivityDismissingKeyguard$default(this.this$0.getActivityStarterInternal(), (Intent) this.$intent, true, true, null, 0, (ActivityTransitionAnimator.Controller) this.$animationController, null, false, null, null, 984);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ActivityStarterImpl$postStartActivityDismissingKeyguard$6, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass6 implements Runnable {
        public /* synthetic */ ActivityTransitionAnimator.Controller $animationController;
        public /* synthetic */ String $customMessage;
        public /* synthetic */ Intent $intent;
        public /* synthetic */ ActivityStarterImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ActivityStarterInternal.startActivityDismissingKeyguard$default(this.this$0.getActivityStarterInternal(), this.$intent, true, true, null, 0, this.$animationController, this.$customMessage, false, null, null, 920);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ActivityStarterImpl$postStartActivityDismissingKeyguard$7, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass7 implements Runnable {
        public /* synthetic */ ActivityTransitionAnimator.Controller $animationController;
        public /* synthetic */ String $customMessage;
        public /* synthetic */ Intent $intent;
        public /* synthetic */ UserHandle $userHandle;
        public /* synthetic */ ActivityStarterImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ActivityStarterInternal.startActivityDismissingKeyguard$default(this.this$0.getActivityStarterInternal(), this.$intent, true, true, null, 0, this.$animationController, this.$customMessage, false, this.$userHandle, null, 664);
        }
    }

    /* renamed from: $r8$lambda$rbNwg5qzwLMx-HQQ3Ec14cg1GKw, reason: not valid java name */
    public static ActivityStarterInternal m6767$r8$lambda$rbNwg5qzwLMxHQQ3Ec14cg1GKw(ActivityStarterImpl activityStarterImpl) {
        Object obj = activityStarterImpl.legacyActivityStarterLazy.get();
        obj.getClass();
        return (ActivityStarterInternal) obj;
    }

    public ActivityStarterImpl(SysuiStatusBarStateController sysuiStatusBarStateController, DelayableExecutor delayableExecutor, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3) {
        this.statusBarStateController = sysuiStatusBarStateController;
        this.mainExecutor = delayableExecutor;
        this.activityStarterInternalLazy = lazy;
        this.legacyActivityStarterLazy = lazy2;
        this.separateNotificationAndQSEx = lazy3;
        ActivityStarterImpl$$ExternalSyntheticLambda0 activityStarterImpl$$ExternalSyntheticLambda0 = new ActivityStarterImpl$$ExternalSyntheticLambda0();
        activityStarterImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.activityStarterInternal$delegate = LazyKt__LazyJVMKt.lazy(activityStarterImpl$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActivityStarterInternal getActivityStarterInternal() {
        return (ActivityStarterInternal) this.activityStarterInternal$delegate.getValue();
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void dismissKeyguardThenExecute(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable, boolean z) {
        getActivityStarterInternal().dismissKeyguardThenExecute(onDismissAction, runnable, z, null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void executeRunnableDismissingKeyguard(Runnable runnable, Runnable runnable2, boolean z, boolean z2, boolean z3) {
        ActivityStarterInternal.executeRunnableDismissingKeyguard$default(getActivityStarterInternal(), runnable, runnable2, z, z2, z3, false, null, 96);
    }

    public final void postOnUiThread(int i, Runnable runnable) {
        this.mainExecutor.executeDelayed(runnable, i);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void postQSRunnableDismissingKeyguard(Runnable runnable) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$runnable = runnable;
        VarHandle.storeStoreFence();
        postOnUiThread(0, anonymousClass1);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void postStartActivityDismissingKeyguard(Intent intent, int i, ActivityTransitionAnimator.Controller controller, String str, UserHandle userHandle) {
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        anonymousClass7.$intent = intent;
        anonymousClass7.$animationController = controller;
        anonymousClass7.$customMessage = str;
        anonymousClass7.$userHandle = userHandle;
        VarHandle.storeStoreFence();
        postOnUiThread(i, anonymousClass7);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void registerTransition(ActivityTransitionAnimator.TransitionCookie transitionCookie, ActivityTransitionAnimator.ControllerFactory controllerFactory, CoroutineScope coroutineScope) {
        getActivityStarterInternal().registerTransition(transitionCookie, controllerFactory, coroutineScope);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public final boolean shouldAnimateLaunch(boolean z) {
        return getActivityStarterInternal().shouldAnimateLaunch(z);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startActivity(Intent intent, boolean z, boolean z2, int i) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(getActivityStarterInternal(), intent, z2, z, null, i, null, null, false, null, null, 1000);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startActivityDismissingKeyguard(Intent intent, boolean z, boolean z2, boolean z3, ActivityStarter.Callback callback, int i, ActivityTransitionAnimator.Controller controller, UserHandle userHandle) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(getActivityStarterInternal(), intent, z2, z, callback, i, controller, null, z3, userHandle, null, 576);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startPendingIntentDismissingKeyguard(PendingIntent pendingIntent) {
        getActivityStarterInternal().startPendingIntentDismissingKeyguard(pendingIntent, true, (1020 & 4) != 0 ? null : null, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : null, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : null, (1020 & 256) != 0 ? null : null, (1020 & 512) != 0 ? null : null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startPendingIntentMaybeDismissingKeyguard(PendingIntent pendingIntent, boolean z, Runnable runnable, ActivityTransitionAnimator.Controller controller, Intent intent, Bundle bundle, String str) {
        getActivityStarterInternal().startPendingIntentDismissingKeyguard(pendingIntent, z, (1020 & 4) != 0 ? null : runnable, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : controller, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : intent, (1020 & 256) != 0 ? null : bundle, (1020 & 512) != 0 ? null : str);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startPendingIntentWithoutDismissing(PendingIntent pendingIntent, boolean z, Runnable runnable, ActivityTransitionAnimator.Controller controller, Intent intent, Bundle bundle) {
        getActivityStarterInternal().startPendingIntentDismissingKeyguard(pendingIntent, z, (1020 & 4) != 0 ? null : runnable, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : controller, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : intent, (1020 & 256) != 0 ? null : bundle, (1020 & 512) != 0 ? null : null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void unregisterTransition(ActivityTransitionAnimator.TransitionCookie transitionCookie) {
        getActivityStarterInternal().unregisterTransition(transitionCookie);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void dismissKeyguardThenExecute(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable, boolean z, String str) {
        getActivityStarterInternal().dismissKeyguardThenExecute(onDismissAction, runnable, z, str);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startPendingIntentDismissingKeyguard(PendingIntent pendingIntent, Runnable runnable) {
        getActivityStarterInternal().startPendingIntentDismissingKeyguard(pendingIntent, true, (1020 & 4) != 0 ? null : runnable, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : null, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : null, (1020 & 256) != 0 ? null : null, (1020 & 512) != 0 ? null : null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startPendingIntentDismissingKeyguard(PendingIntent pendingIntent, Runnable runnable, View view) {
        getActivityStarterInternal().startPendingIntentDismissingKeyguard(pendingIntent, true, (1020 & 4) != 0 ? null : runnable, (1020 & 8) != 0 ? null : view, (1020 & 16) != 0 ? null : null, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : null, (1020 & 256) != 0 ? null : null, (1020 & 512) != 0 ? null : null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startPendingIntentDismissingKeyguard(PendingIntent pendingIntent, Runnable runnable, ActivityTransitionAnimator.Controller controller) {
        getActivityStarterInternal().startPendingIntentDismissingKeyguard(pendingIntent, true, (1020 & 4) != 0 ? null : runnable, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : controller, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : null, (1020 & 256) != 0 ? null : null, (1020 & 512) != 0 ? null : null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startPendingIntentMaybeDismissingKeyguard(PendingIntent pendingIntent, Runnable runnable, ActivityTransitionAnimator.Controller controller) {
        getActivityStarterInternal().startPendingIntentDismissingKeyguard(pendingIntent, true, (1020 & 4) != 0 ? null : runnable, (1020 & 8) != 0 ? null : null, (1020 & 16) != 0 ? null : controller, (1020 & 32) == 0, (1020 & 64) == 0, (1020 & 128) != 0 ? null : null, (1020 & 256) != 0 ? null : null, (1020 & 512) != 0 ? null : null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startActivity(Intent intent, boolean z, boolean z2) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(getActivityStarterInternal(), intent, z2, z, null, 0, null, null, false, null, null, Transitions.TRANSIT_PIP_BOUNDS_CHANGE);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void postStartActivityDismissingKeyguard(PendingIntent pendingIntent, ActivityTransitionAnimator.Controller controller) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        anonymousClass2.$intent = pendingIntent;
        anonymousClass2.$animationController = controller;
        VarHandle.storeStoreFence();
        postOnUiThread(0, anonymousClass2);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startActivity(Intent intent, boolean z, ActivityStarter.Callback callback) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(getActivityStarterInternal(), intent, z, false, callback, 0, null, null, false, null, null, 1012);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startActivity(Intent intent, boolean z) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(getActivityStarterInternal(), intent, z, false, null, 0, null, null, false, null, null, 1020);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startActivity(Intent intent, boolean z, ActivityTransitionAnimator.Controller controller, boolean z2) {
        getActivityStarterInternal().startActivity(intent, z, controller, z2, null);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startActivityDismissingKeyguard(Intent intent, boolean z, boolean z2, String str) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(getActivityStarterInternal(), intent, z2, z, null, 0, null, str, false, null, null, 952);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void postStartActivityDismissingKeyguard(Intent intent, int i) {
        RunnableC16491 runnableC16491 = new RunnableC16491(1);
        runnableC16491.this$0 = this;
        runnableC16491.$intent = intent;
        VarHandle.storeStoreFence();
        postOnUiThread(i, runnableC16491);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startActivity(Intent intent, boolean z, ActivityTransitionAnimator.Controller controller, boolean z2, UserHandle userHandle) {
        getActivityStarterInternal().startActivity(intent, z, controller, z2, userHandle);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startActivityDismissingKeyguard(Intent intent, boolean z, boolean z2, String str, ActivityStarter.Callback callback) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(getActivityStarterInternal(), intent, z2, z, callback, 0, null, str, false, null, null, 944);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startActivityDismissingKeyguard(Intent intent, boolean z, boolean z2, String str, ActivityOptions activityOptions, ActivityStarter.Callback callback) {
        ActivityStarterInternal.startActivityDismissingKeyguard$default(getActivityStarterInternal(), intent, z2, z, callback, 0, null, str, false, null, activityOptions, 432);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void startActivityDismissingKeyguard(ActivityStartOptions activityStartOptions) {
        getActivityStarterInternal().startActivityDismissingKeyguard(activityStartOptions);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void postStartActivityDismissingKeyguard(Intent intent, int i, ActivityOptions activityOptions) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
        anonymousClass2.this$0 = this;
        anonymousClass2.$intent = intent;
        anonymousClass2.$animationController = activityOptions;
        VarHandle.storeStoreFence();
        postOnUiThread(i, anonymousClass2);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void postStartActivityDismissingKeyguard(Intent intent, int i, ActivityTransitionAnimator.Controller controller) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(2);
        anonymousClass2.this$0 = this;
        anonymousClass2.$intent = intent;
        anonymousClass2.$animationController = controller;
        VarHandle.storeStoreFence();
        postOnUiThread(i, anonymousClass2);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void postStartActivityDismissingKeyguard(Intent intent, int i, ActivityTransitionAnimator.Controller controller, String str) {
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        anonymousClass6.$intent = intent;
        anonymousClass6.$animationController = controller;
        anonymousClass6.$customMessage = str;
        VarHandle.storeStoreFence();
        postOnUiThread(i, anonymousClass6);
    }

    @Override // com.android.systemui.plugins.ActivityStarter
    public void postStartActivityDismissingKeyguard(PendingIntent pendingIntent) {
        RunnableC16491 runnableC16491 = new RunnableC16491(0);
        runnableC16491.this$0 = this;
        runnableC16491.$intent = pendingIntent;
        VarHandle.storeStoreFence();
        postOnUiThread(0, runnableC16491);
    }
}
