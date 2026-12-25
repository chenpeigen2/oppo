package com.android.systemui.statusbar.phone;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.RemoteAnimationAdapter;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.shade.ShadeController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1 implements Runnable {
    public /* synthetic */ boolean $actuallyShowOverLockscreen;
    public /* synthetic */ boolean $animate;
    public /* synthetic */ boolean $collapse;
    public /* synthetic */ ActivityTransitionAnimator.Controller $controller;
    public /* synthetic */ Bundle $extraOptions;
    public /* synthetic */ Intent $fillInIntent;
    public /* synthetic */ PendingIntent $intent;
    public /* synthetic */ Runnable $intentSentUiThreadCallback;
    public /* synthetic */ LegacyActivityStarterInternalImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements ActivityTransitionAnimator.LegacyPendingIntentStarter {
        public /* synthetic */ ActivityTransitionAnimator.Controller $controller;
        public /* synthetic */ LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0 $startIntent;
        public /* synthetic */ LegacyActivityStarterInternalImpl this$0;

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.LegacyPendingIntentStarter
        public final int startPendingIntent(RemoteAnimationAdapter remoteAnimationAdapter) {
            int currentShadeDisplayId = this.this$0.getCurrentShadeDisplayId();
            ActivityTransitionAnimator.Controller controller = this.$controller;
            Bundle activityOptions = ActivityStarterUtilsKt.getActivityOptions(currentShadeDisplayId, remoteAnimationAdapter, controller);
            if (controller != null && controller.isQsLaunchingAnimator()) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("start_from_systemui_qs", true);
                activityOptions.putBundle("androidx.activity.extra", bundle);
            }
            return ((Number) this.$startIntent.invoke(activityOptions)).intValue();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = this.$extraOptions;
        PendingIntent pendingIntent = this.$intent;
        LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl = this.this$0;
        Intent intent = this.$fillInIntent;
        LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0 legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0 = new LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0();
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$0 = bundle;
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$1 = pendingIntent;
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$2 = legacyActivityStarterInternalImpl;
        legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0.f$3 = intent;
        VarHandle.storeStoreFence();
        try {
            ActivityTransitionAnimator.Companion.getClass();
            ActivityTransitionAnimator activityTransitionAnimator = this.this$0.activityTransitionAnimator;
            ActivityTransitionAnimator.Controller controller = this.$controller;
            boolean z = this.$animate;
            String creatorPackage = this.$intent.getCreatorPackage();
            boolean z2 = this.$actuallyShowOverLockscreen;
            LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl2 = this.this$0;
            ActivityTransitionAnimator.Controller controller2 = this.$controller;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = legacyActivityStarterInternalImpl2;
            anonymousClass2.$controller = controller2;
            anonymousClass2.$startIntent = legacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            activityTransitionAnimator.startPendingIntentWithAnimation(controller, z, creatorPackage, z2, false, (ActivityTransitionAnimator.LegacyPendingIntentStarter) anonymousClass2);
        } catch (PendingIntent.CanceledException e) {
            Log.w("LegacyActivityStarterInternalImpl", "Sending intent failed: " + e);
            if (!this.$collapse) {
                ((ShadeController) this.this$0.shadeControllerLazy.get()).collapseOnMainThread();
            }
        }
        if (this.$intent.isActivity()) {
            ((AssistManager) this.this$0.assistManagerLazy.get()).hideAssist();
        }
        Runnable runnable = this.$intentSentUiThreadCallback;
        if (runnable != null) {
            this.this$0.postOnUiThread(runnable);
        }
    }
}
