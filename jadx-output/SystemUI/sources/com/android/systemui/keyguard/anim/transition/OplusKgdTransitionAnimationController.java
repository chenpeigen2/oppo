package com.android.systemui.keyguard.anim.transition;

import android.content.ComponentName;
import android.content.Context;
import android.os.IBinder;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.SurfaceControl;
import android.window.IRemoteTransitionFinishedCallback;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.wm.shell.shared.compat.AnimatedSurface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusKgdTransitionAnimationController {
    public void attachPreStartAppLayerBelowRtWindowIfNeeded(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
    }

    public void cachePendingOccludeLaunchComponent(ComponentName componentName) {
    }

    public void cancelCurrentRunningTransitionAnimation(String str) {
    }

    public ActivityTransitionAnimator.Controller getOplusOccludeTransitionControllerWrapper(IRemoteAnimationRunner iRemoteAnimationRunner, Context context, ActivityTransitionAnimator.Controller controller, int i, AnimatedSurface[] animatedSurfaceArr, AnimatedSurface[] animatedSurfaceArr2, AnimatedSurface[] animatedSurfaceArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        return controller;
    }

    public ActivityTransitionAnimator.Controller getOplusUnOccludeTransitionController(Context context, AnimatedSurface[] animatedSurfaceArr, IRemoteAnimationRunner iRemoteAnimationRunner) {
        return null;
    }

    public boolean isRemoteAppOpenAnimRunning() {
        return false;
    }

    public void savePendingPreStartFinishCallback(IBinder iBinder, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
    }

    public boolean shouldDeferHideKeyguardForRemoteAppOpen() {
        return false;
    }

    public IRemoteAnimationFinishedCallback wrapRemoteFinishedCallback(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        return iRemoteAnimationFinishedCallback;
    }
}
