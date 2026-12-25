package com.oplus.systemui.keyguard.anim;

import android.animation.ValueAnimator;
import android.os.Trace;
import android.util.MathUtils;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl;
import com.oplus.systemui.keyguard.anim.OplusKeyguardAppearAnimControllerImpl;
import com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ RemoteAnimationTarget[] $apps;
    public /* synthetic */ boolean $isDarkModeInDesktop;
    public /* synthetic */ boolean $isDesktopScene;
    public /* synthetic */ boolean $isNotInDuration;
    public /* synthetic */ boolean $isThirdLiveWallpaperInOneComponent;
    public /* synthetic */ boolean $isThirdLiveWallpaperOnlyLockscreenScene;
    public /* synthetic */ SurfaceControl $mainLeash;
    public /* synthetic */ RemoteAnimationTarget[] $nonApps;
    public /* synthetic */ boolean $oneShotAnim;
    public /* synthetic */ RemoteAnimationTarget[] $wallpapers;
    public /* synthetic */ OplusKeyguardAppearAnimControllerImpl this$0;
    public /* synthetic */ OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner this$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        SurfaceControl.Transaction alpha;
        if (this.$oneShotAnim || this.$isNotInDuration) {
            return;
        }
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = 1.0f - fFloatValue;
        if (f2 < 0.001f) {
            f2 = 0.0f;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        RemoteAnimationTarget[] remoteAnimationTargetArr = this.$apps;
        RemoteAnimationTarget[] remoteAnimationTargetArr2 = this.$nonApps;
        boolean z = this.$isThirdLiveWallpaperInOneComponent;
        boolean z2 = this.$isDesktopScene;
        RemoteAnimationTarget[] remoteAnimationTargetArr3 = this.$wallpapers;
        boolean z3 = this.$isThirdLiveWallpaperOnlyLockscreenScene;
        OplusKeyguardAppearAnimControllerImpl oplusKeyguardAppearAnimControllerImpl = this.this$0;
        boolean z4 = this.$isDarkModeInDesktop;
        OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner panoramicAodAppearAnimRunner = this.this$1;
        SurfaceControl surfaceControl = this.$mainLeash;
        RemoteAnimationTarget[] remoteAnimationTargetArr4 = (RemoteAnimationTarget[]) ArraysKt___ArraysJvmKt.plus((Object[]) remoteAnimationTargetArr, (Object[]) remoteAnimationTargetArr2);
        int length = remoteAnimationTargetArr4.length;
        float f3 = 1.0f;
        int i = 0;
        while (i < length) {
            RemoteAnimationTarget remoteAnimationTarget = remoteAnimationTargetArr4[i];
            float f4 = animatedFraction;
            if (remoteAnimationTarget.mode == 0) {
                transaction.setAlpha(remoteAnimationTarget.leash, fFloatValue).getClass();
            } else if (!z || z2) {
                transaction.setAlpha(remoteAnimationTarget.leash, f2).getClass();
            }
            i++;
            animatedFraction = f4;
        }
        float f5 = animatedFraction;
        int length2 = remoteAnimationTargetArr3.length;
        int i2 = 0;
        while (i2 < length2) {
            RemoteAnimationTarget remoteAnimationTarget2 = remoteAnimationTargetArr3[i2];
            if (z3) {
                if (remoteAnimationTarget2.mode == 0 || !z2) {
                    transaction.setAlpha(remoteAnimationTarget2.leash, 0.0f);
                }
                f = f3;
            } else if (z2) {
                int i3 = remoteAnimationTarget2.mode;
                if (i3 == 0) {
                    transaction.setAlpha(remoteAnimationTarget2.leash, ((OplusKgdImmersiveController) oplusKeyguardAppearAnimControllerImpl.oplusKgdImmersiveController.get()).isImmersiveSurfaceCovering() ? f3 : fFloatValue);
                    f = f3;
                } else {
                    if (z4 && i3 == 1) {
                        OplusKeyguardUnlockAnimationControllerExImpl.Companion.getClass();
                        float fLerp = MathUtils.lerp(0.0f, 0.76f, fFloatValue);
                        transaction.setAlpha(remoteAnimationTarget2.leash, MathUtils.map(0.0f, 0.76f, 0.0f, f3, (0.76f - fLerp) / (f3 - fLerp)));
                    }
                    f = 1.0f;
                }
            } else {
                int i4 = remoteAnimationTarget2.mode;
                SurfaceControl surfaceControl2 = remoteAnimationTarget2.leash;
                if (i4 == 0) {
                    ((OplusKgdImmersiveController) oplusKeyguardAppearAnimControllerImpl.oplusKgdImmersiveController.get()).isImmersiveSurfaceCovering();
                    f = 1.0f;
                    alpha = transaction.setAlpha(surfaceControl2, 1.0f);
                } else {
                    f = 1.0f;
                    alpha = transaction.setAlpha(surfaceControl2, 0.0f);
                }
                alpha.getClass();
            }
            i2++;
            f3 = f;
        }
        panoramicAodAppearAnimRunner.submitMerged(transaction, surfaceControl);
        Trace.traceCounter(8L, "kgdAppearAnim", (int) (f5 * 100.0f));
    }
}
