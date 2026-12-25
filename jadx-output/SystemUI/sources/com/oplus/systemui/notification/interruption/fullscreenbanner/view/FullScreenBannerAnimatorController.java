package com.oplus.systemui.notification.interruption.fullscreenbanner.view;

import android.content.ComponentName;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.Log;
import android.util.MathUtils;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.window.WindowAnimationState;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.statusbar.notification.LaunchAnimationParameters;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FullScreenBannerAnimatorController implements ActivityTransitionAnimator.Controller {
    public static final Companion Companion = new Companion();
    public static final String TAG = "FullScreenBannerAnimatorController";
    private final FullScreenBannerHelper container;
    private final Runnable onFinishAnimationCallback;
    private final Runnable onStartAnimationCallback;
    private final FullScreenBanner view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public FullScreenBannerAnimatorController(FullScreenBannerHelper fullScreenBannerHelper, FullScreenBanner fullScreenBanner, Runnable runnable, Runnable runnable2) {
        this.container = fullScreenBannerHelper;
        this.view = fullScreenBanner;
        this.onFinishAnimationCallback = runnable;
        this.onStartAnimationCallback = runnable2;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public TransitionAnimator.State createAnimatorState() {
        int height = this.view.getHeight();
        int[] locationOnScreen = this.view.getLocationOnScreen();
        int i = locationOnScreen[1];
        int i2 = i + height;
        int i3 = locationOnScreen[0];
        return new LaunchAnimationParameters(this.view.getResources().getDimension(R.dimen.fullscreen_banner_layout_radius), i, i2, this.view.getResources().getDimension(R.dimen.fullscreen_banner_layout_radius), i3, this.view.getWidth() + i3);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
        return super.customApplyStateToWindow(animatedSurface, state, f, syncRtSurfaceTransactionApplier, matrix, view);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ ComponentName getComponent() {
        return super.getComponent();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCouiInterpolators() {
        return super.getCouiInterpolators();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ float[] getCouiSpringConfig() {
        return super.getCouiSpringConfig();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCustomInterpolators() {
        return super.getCustomInterpolators();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.SpringParams getCustomSpringParams() {
        return super.getCustomSpringParams();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.SpringTimings getCustomSpringTimings() {
        return super.getCustomSpringTimings();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.Timings getCustomTimings() {
        return super.getCustomTimings();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getForceDrawHole() {
        return super.getForceDrawHole();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getForceUseWindowCorner() {
        return super.getForceUseWindowCorner();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getManagesLaunchWindowLayerLocally() {
        return super.getManagesLaunchWindowLayerLocally();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ View getOpeningWindowSyncView() {
        return super.getOpeningWindowSyncView();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ SurfaceControl getShadeSurfaceControl() {
        return super.getShadeSurfaceControl();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getSkipAppWindowFadeIn() {
        return super.getSkipAppWindowFadeIn();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ PointF getStartVelocity() {
        return super.getStartVelocity();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public ViewGroup getTransitionContainer() {
        return this.view;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
        return super.getTransitionCookie();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ WindowAnimationState getWindowAnimatorState() {
        return super.getWindowAnimatorState();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getWindowFadeInAfterDrawable() {
        return super.getWindowFadeInAfterDrawable();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ Bundle getZoomBundle() {
        return super.getZoomBundle();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ Boolean isFlingToZoomAnimator() {
        return super.isFlingToZoomAnimator();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        return true;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
        return super.mergeCustomTransactionToWindowApplied(animatedSurface, state, f);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
        return super.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onIntentStarted(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onIntentStarted: willAnimate = ", "FullScreenBannerAnimatorController-->", "SystemUi--Notification", z);
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public void onTransitionAnimationCancelled(Boolean bool) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "FullScreenBannerAnimatorController-->".concat("onTransitionAnimationCancelled: newKeyguardOccludedState = " + bool));
        }
        this.container.setIsStartFloatWindow(false);
        Runnable runnable = this.onFinishAnimationCallback;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onTransitionAnimationEnd: isExpandingFullyAbove = ", "FullScreenBannerAnimatorController-->", "SystemUi--Notification", z);
        }
        this.container.setIsStartFloatWindow(false);
        Runnable runnable = this.onFinishAnimationCallback;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
        super.onTransitionAnimationEndStateCustom(state);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        LaunchAnimationParameters launchAnimationParameters = (LaunchAnimationParameters) state;
        launchAnimationParameters.setProgress(f);
        launchAnimationParameters.setLinearProgress(f2);
        FullScreenBannerHelper fullScreenBannerHelper = this.container;
        fullScreenBannerHelper.getClass();
        if (launchAnimationParameters.getLinearProgress() == 0.0f || launchAnimationParameters.getProgress() == 0.0f) {
            return;
        }
        FullScreenBanner fullScreenBanner = fullScreenBannerHelper.mFullScreenBanner;
        if (fullScreenBanner != null) {
            fullScreenBanner.setAlpha(launchAnimationParameters.getContentAlpha());
            fullScreenBanner.setTranslationX(launchAnimationParameters.getCenterX() - (((fullScreenBanner.getWidth() / 2.0f) + fullScreenBanner.getLocationOnScreen()[0]) - fullScreenBanner.getTranslationX()));
            fullScreenBanner.setTranslationY(launchAnimationParameters.getTop());
            fullScreenBanner.setScaleX(launchAnimationParameters.getWidth() / MathUtils.max(fullScreenBanner.getWidth(), 1));
        }
        if (fullScreenBannerHelper.mBackgroundNormal == null) {
            return;
        }
        Bundle bundle = fullScreenBannerHelper.mZoomBunld;
        fullScreenBannerHelper.mBackgroundNormal.setCornerRadius(launchAnimationParameters.getBottomCornerRadius() * (bundle != null ? bundle.getFloat(FlexibleUtils.KEY_LAUNCH_TASK_SCALE, 1.0f) : 1.0f));
        fullScreenBannerHelper.mBackgroundNormal.setIconAlpha(launchAnimationParameters.getIconalpha());
        fullScreenBannerHelper.mBackgroundNormal.setAlpha(launchAnimationParameters.getAlpha());
        FullScreenBackgroundView fullScreenBackgroundView = fullScreenBannerHelper.mBackgroundNormal;
        fullScreenBackgroundView.mRectF.set(launchAnimationParameters.getLeft(), launchAnimationParameters.getTop(), r7 + launchAnimationParameters.getWidth(), r0 + launchAnimationParameters.getHeight());
        fullScreenBackgroundView.updateIconRect();
        fullScreenBackgroundView.invalidate();
        fullScreenBackgroundView.setVisibility(0);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
        super.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onTransitionAnimationStart: isExpandingFullyAbove = ", "FullScreenBannerAnimatorController-->", "SystemUi--Notification", z);
        }
        this.container.setIsStartFloatWindow(true);
        Runnable runnable = this.onStartAnimationCallback;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
        super.onTransitionAnimationStartQs(z, animatedSurface, function1);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
        super.onTransitionAnimationStartWithWindow(z, animatedSurface);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void setFlingToZoomAnimator(Boolean bool) {
        super.setFlingToZoomAnimator(bool);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public void setTransitionContainer(ViewGroup viewGroup) {
    }
}
