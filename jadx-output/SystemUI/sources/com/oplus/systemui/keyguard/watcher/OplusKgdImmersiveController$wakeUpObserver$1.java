package com.oplus.systemui.keyguard.watcher;

import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKgdImmersiveController$wakeUpObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OplusKgdImmersiveController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        OplusKgdImmersiveController oplusKgdImmersiveController = this.this$0;
        if (oplusKgdImmersiveController.pendingMusicScreenOffEnter) {
            KgdLogUtil.i("OplusKgdImmersiveController", "onFinishedGoingToSleep try deferred music enter");
            oplusKgdImmersiveController.tryRunPendingMusicScreenOffEnter(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFinishedWakingUp() {
        /*
            r7 = this;
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r0 = r7.this$0
            boolean r0 = r0.isImmersiveWallpaper
            if (r0 != 0) goto L7
            goto L66
        L7:
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r0 = r7.this$0
            dagger.Lazy r0 = com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.access$getKeyguardUpdateMonitor$p(r0)
            java.lang.Object r0 = r0.get()
            com.android.keyguard.KeyguardUpdateMonitor r0 = (com.android.keyguard.KeyguardUpdateMonitor) r0
            boolean r0 = r0.mKeyguardGoingAway
            if (r0 == 0) goto L18
            goto L66
        L18:
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r0 = r7.this$0
            int r0 = r0.isImmersiveWallpaperState
            r1 = 4
            if (r0 == r1) goto L20
            goto L66
        L20:
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r0 = r7.this$0
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController$ImmersiveRenderMode r0 = com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.access$getImmersiveRenderMode$p(r0)
            int r0 = r0.ordinal()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L4a
            if (r0 == r1) goto L42
            r3 = 2
            if (r0 != r3) goto L3e
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r0 = r7.this$0
            android.view.SurfaceControlViewHost r0 = com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.access$getMusicSurfaceControlViewHost$p(r0)
            if (r0 != 0) goto L3c
            goto L4a
        L3c:
            r1 = r2
            goto L4a
        L3e:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return
        L42:
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r0 = r7.this$0
            android.view.SurfaceControlViewHost r0 = com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.access$getSurfaceControlViewHost$p(r0)
            if (r0 != 0) goto L3c
        L4a:
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r0 = r7.this$0
            float r3 = r0.surfaceAlpha
            r4 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 < 0) goto L56
            if (r1 == 0) goto L66
        L56:
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController$ImmersiveRenderMode r0 = com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.access$getImmersiveRenderMode$p(r0)
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController$ImmersiveRenderMode r1 = com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.ImmersiveRenderMode.MUSIC_VIEW
            if (r0 != r1) goto L67
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r0 = r7.this$0
            android.view.View r0 = com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.access$getMusicArtBackgroundView$p(r0)
            if (r0 != 0) goto L67
        L66:
            return
        L67:
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r0 = r7.this$0
            int r0 = r0.isImmersiveWallpaperState
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r3 = r7.this$0
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController$ImmersiveRenderMode r3 = com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.access$getImmersiveRenderMode$p(r3)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "onFinishedWakingUp restore immersive, state="
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r0 = ",renderMode="
            r5.append(r0)
            r5.append(r3)
            java.lang.String r0 = r5.toString()
            java.lang.String r3 = "OplusKgdImmersiveController"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r3, r0)
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r0 = r7.this$0
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController$ImmersiveRenderMode r0 = com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.access$getImmersiveRenderMode$p(r0)
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r3 = r7.this$0
            r5 = 3
            if (r0 != r1) goto La5
            android.widget.FrameLayout r0 = com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.access$getMusicArtHostContainer(r3)
            r0.setVisibility(r2)
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r0 = r7.this$0
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.setMusicArtViewToSurface$default(r0, r2, r5)
            goto La8
        La5:
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.setMaskViewToSurface$default(r3, r2, r5)
        La8:
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r0 = r7.this$0
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r0 = com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.access$getImmersiveAlphaAnimation(r0)
            r0.cancel()
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r7 = r7.this$0
            float r0 = r7.surfaceAlpha
            r7.immersiveAnimateTo(r0, r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController$wakeUpObserver$1.onFinishedWakingUp():void");
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        AnimatedSurface[] surfacesBehind;
        OplusKgdImmersiveController.access$abortStaleImmersiveExitForRelock(this.this$0);
        OplusKgdImmersiveController oplusKgdImmersiveController = this.this$0;
        if (oplusKgdImmersiveController.delayHideSurface && oplusKgdImmersiveController.isImmersiveWallpaper) {
            KgdLogUtil.i("OplusKgdImmersiveController", "onStartedGoingToSleep clear delayHideSurface for immersive keep");
            this.this$0.delayHideSurface = false;
        }
        boolean zIsPanoramicAod = SmoothTransitionController.Companion.getInstance(this.this$0.context).isPanoramicAod();
        if (!this.this$0.expectImmersive || !zIsPanoramicAod) {
            this.this$0.lockEnterFromLauncherLatched = false;
            this.this$0.releaseAppSleepScreenshot();
            OplusKgdImmersiveController.access$releaseDesktopWallpaperCache(this.this$0);
            OlockStateUtil$$ExternalSyntheticOutline0.m("onStartedGoingToSleep skip prefetch, panoramic=", " expectImmersive=", "OplusKgdImmersiveController", zIsPanoramicAod, this.this$0.expectImmersive);
            return;
        }
        boolean z = ((KeyguardStateControllerImpl) ((KeyguardStateController) this.this$0.keyguardStateController.get())).mShowing;
        if (z && ((surfacesBehind = ((KeyguardUnlockAnimationController) this.this$0.keyguardUnlockAnimationController.get()).getSurfacesBehind()) == null || surfacesBehind.length == 0)) {
            this.this$0.lockEnterFromLauncherLatched = false;
            KgdLogUtil.i("OplusKgdImmersiveController", "onStartedGoingToSleep skip prefetch on keyguard");
            return;
        }
        OplusKgdImmersiveController oplusKgdImmersiveController2 = this.this$0;
        oplusKgdImmersiveController2.lockEnterFromLauncherLatched = OplusKeyguardUnlockAnimationControllerExImpl.Companion.isUnlockToLauncherByRemoteTarget(((KeyguardUnlockAnimationController) oplusKgdImmersiveController2.keyguardUnlockAnimationController.get()).getSurfacesBehind());
        if (this.this$0.lockEnterFromLauncherLatched) {
            this.this$0.releaseAppSleepScreenshot();
            KgdLogUtil.i("OplusKgdImmersiveController", "onStartedGoingToSleep latch fromLauncher, prefetch desktop wallpaper");
            this.this$0.prefetchDesktopWallpaperBitmap();
        } else {
            if (z) {
                return;
            }
            KgdLogUtil.i("OplusKgdImmersiveController", "onStartedGoingToSleep non-launcher, prefetch app screenshot");
            OplusKgdImmersiveController.access$requestAppSleepScreenshot(this.this$0);
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        if (this.this$0.expectImmersive) {
            OplusKgdImmersiveController oplusKgdImmersiveController = this.this$0;
            oplusKgdImmersiveController.updateExpectImmersive(oplusKgdImmersiveController.currentImmersiveType);
            if (!this.this$0.expectImmersive) {
                this.this$0.releaseAppSleepScreenshot();
                OplusKgdImmersiveController.access$releaseDesktopWallpaperCache(this.this$0);
                return;
            }
        }
        if (!this.this$0.isImmersiveWallpaper || this.this$0.isImmersiveWallpaperState <= 1) {
            this.this$0.releaseAppSleepScreenshot();
        }
    }
}
