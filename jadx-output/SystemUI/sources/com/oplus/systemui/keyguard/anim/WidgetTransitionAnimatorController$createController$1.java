package com.oplus.systemui.keyguard.anim;

import android.content.ComponentName;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.SystemProperties;
import android.util.Log;
import android.util.MathUtils;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewRootImpl;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.window.WindowAnimationState;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.statusbar.notification.LaunchAnimationParameters;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.oplus.graphics.OplusBlurManager;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl;
import com.oplus.systemui.keyguard.anim.WidgetTransitionAnimatorController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WidgetTransitionAnimatorController$createController$1 implements ActivityTransitionAnimator.Controller, OnGoingToSleepListener {
    public /* synthetic */ View $this_createController;
    public float CORNER_RADIUS_PX;
    public PathInterpolator blurInterpolator;
    public boolean isAnimationStarted;
    public boolean isCancelAnimator;
    public boolean isCanceledReplaceByEnded;
    public int middleHeight;
    public int middleWidth;
    public ViewGroup root;
    public int[] rootLocation;
    public WidgetTransitionAnimatorController.ViewSnapshot snapshot;
    public TransitionAnimator.State startState;
    public /* synthetic */ WidgetTransitionAnimatorController this$0;

    private static /* synthetic */ void getBlurInterpolator$annotations() {
    }

    public static /* synthetic */ void getTransitionContainer$annotations() {
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public final TransitionAnimator.State createAnimatorState() {
        int[] locationOnScreen = this.$this_createController.getLocationOnScreen();
        int i = locationOnScreen[1];
        int height = this.$this_createController.getHeight() + i;
        int i2 = locationOnScreen[0];
        int width = this.$this_createController.getWidth() + i2;
        float f = this.CORNER_RADIUS_PX;
        return new LaunchAnimationParameters(f, i, height, f, i2, width);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
        TransitionAnimator.State state2 = this.startState;
        WidgetTransitionAnimatorController widgetTransitionAnimatorController = this.this$0;
        if (f >= 0.3f) {
            this.$this_createController.setAlpha(0.0f);
            float interpolation = ((LinearInterpolator) Interpolators.LINEAR).getInterpolation(WidgetAnimatorUtils.map(f, new PointF(0.3f, 1.0f), new PointF(0.0f, 1.0f)));
            RectF rectF = animatedSurface.endState.bounds;
            float f2 = rectF.right - rectF.left;
            float f3 = rectF.bottom - rectF.top;
            float f4 = this.middleWidth;
            float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f2, f4, interpolation, f4);
            float f5 = this.middleHeight;
            PointF pointF = new PointF(fM, DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f3, f5, interpolation, f5));
            state.setRight((int) (state.getLeft() + pointF.x));
            state.setBottom((int) (state.getTop() + pointF.y));
            state.setAlpha(1.0f);
            return false;
        }
        float interpolation2 = (((LinearInterpolator) Interpolators.LINEAR).getInterpolation(WidgetAnimatorUtils.map(f, new PointF(0.0f, 0.3f), new PointF(0.0f, 1.0f))) * 1.0f) + 0.0f;
        float width = state2.getWidth();
        float height = state2.getHeight();
        float fMin = Math.min(state.getWidth() / width, state.getHeight() / height);
        this.$this_createController.setScaleX(fMin);
        this.$this_createController.setScaleY(fMin);
        float f6 = fMin - 1.0f;
        this.$this_createController.setTranslationX((((width * f6) / 2.0f) + state.getLeft()) - fMin);
        this.$this_createController.setTranslationY((((f6 * height) / 2.0f) + state.getTop()) - fMin);
        this.middleWidth = state.getWidth();
        this.middleHeight = state.getHeight();
        state.setAlpha(interpolation2);
        WidgetAnimatorUtils.setSmoothOutlineRoundCorner(widgetTransitionAnimatorController.view, new Rect(0, (int) ((widgetTransitionAnimatorController.view.getMeasuredHeight() - height) / 2.0f), widgetTransitionAnimatorController.view.getMeasuredWidth(), (int) ((widgetTransitionAnimatorController.view.getMeasuredHeight() + height) / 2.0f)), this.CORNER_RADIUS_PX, widgetTransitionAnimatorController.defaultWeight, fMin);
        return false;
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
    public TransitionAnimator.Interpolators getCustomInterpolators() {
        Interpolator interpolator = Interpolators.LINEAR;
        return new TransitionAnimator.Interpolators(interpolator, interpolator, Interpolators.LINEAR_OUT_SLOW_IN, new PathInterpolator(0.0f, 0.0f, 0.6f, 1.0f));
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
    public TransitionAnimator.Timings getCustomTimings() {
        return new TransitionAnimator.Timings(300L, 0L, 200L, 0L, 200L);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public boolean getForceDrawHole() {
        return true;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getForceUseWindowCorner() {
        return super.getForceUseWindowCorner();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public boolean getManagesLaunchWindowLayerLocally() {
        return true;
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
        return (ViewGroup) this.$this_createController.getRootView();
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

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isCancelAnimator() {
        return this.isCancelAnimator;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final boolean isCanceledReplaceByEnded() {
        return this.isCanceledReplaceByEnded;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ Boolean isFlingToZoomAnimator() {
        return super.isFlingToZoomAnimator();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        return true;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isWidgetAnimator() {
        return Boolean.parseBoolean(SystemProperties.get("debug.widget.animator", "true"));
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
        float interpolation = this.blurInterpolator.getInterpolation(f) * 200.0f;
        float fLerp = MathUtils.lerp(1.0f, 0.95f, f);
        if (!this.this$0.defaultAnimationBlurEnable) {
            return null;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        OplusBlurParam oplusBlurParam = new OplusBlurParam();
        oplusBlurParam.setMirrorParams(2, fLerp);
        oplusBlurParam.setBlurType(5);
        OplusBlurManager.setBackgroundBlurRadius(transaction, animatedSurface.leash, (int) interpolation, oplusBlurParam);
        return transaction;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
        return super.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onTransitionAnimationCancelled(Boolean bool) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "WidgetTransitionAnimatorController-->Click widget animation cancell");
        }
        if (!this.isAnimationStarted) {
            KgdLogUtil.w("WidgetTransitionAnimatorController", "AnimationCancel happen before AnimationStart");
        } else {
            resetState$1();
            this.isAnimationStarted = false;
        }
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "WidgetTransitionAnimatorController-->Click widget animation end");
        }
        if (!this.isAnimationStarted) {
            KgdLogUtil.w("WidgetTransitionAnimatorController", "AnimationEnd happen before AnimationStart");
        } else {
            resetState$1();
            this.isAnimationStarted = false;
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
        super.onTransitionAnimationEndStateCustom(state);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        super.onTransitionAnimationProgress(state, f, f2);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
        super.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
        super.onTransitionAnimationStartQs(z, animatedSurface, function1);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
        int[] iArr = this.rootLocation;
        WidgetTransitionAnimatorController widgetTransitionAnimatorController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "WidgetTransitionAnimatorController-->Click widget animation start");
        }
        WidgetAnimatorUtils.setGoingToSleepListener(this);
        this.$this_createController.setTranslationX(r1.getLocationOnScreen()[0] - iArr[0]);
        this.$this_createController.setTranslationY(r1.getLocationOnScreen()[1] - iArr[1]);
        ViewParent parent = this.$this_createController.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.$this_createController);
        }
        ViewGroup viewGroup2 = this.root;
        viewGroup2.addTransientView(this.$this_createController, viewGroup2.getChildCount());
        WidgetAnimatorUtils.setSmoothOutlineRoundCorner(this.$this_createController, new Rect(0, 0, widgetTransitionAnimatorController.view.getWidth(), widgetTransitionAnimatorController.view.getHeight()), this.CORNER_RADIUS_PX, widgetTransitionAnimatorController.defaultWeight, 1.0f);
        ViewRootImpl viewRootImpl = getTransitionContainer().getViewRootImpl();
        SurfaceControl surfaceControl = viewRootImpl != null ? viewRootImpl.getSurfaceControl() : null;
        if (surfaceControl != null && surfaceControl.isValid()) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            try {
                transaction.setRelativeLayer(animatedSurface.leash, surfaceControl, 1);
                transaction.apply();
                CloseableKt.closeFinally(transaction, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(transaction, th);
                    throw th2;
                }
            }
        }
        this.isAnimationStarted = true;
        setCancelAnimator(false);
        if (widgetTransitionAnimatorController.defaultAnimationBlurEnable) {
            return;
        }
        OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = widgetTransitionAnimatorController.defaultOplusPanelKeyguardAnimControllerImpl;
        if (oplusPanelKeyguardAnimControllerImpl.isPanelKydAnimEnable()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusPanelKeyguardAnimControllerImpl-->triggerKeyguardWidgetAnim");
            }
            oplusPanelKeyguardAnimControllerImpl.sendUiState(OplusPanelKeyguardAnimControllerImpl.PanelUiState.WIDGETS_OPEN, true);
        }
    }

    public final void resetState$1() {
        getTransitionContainer().setAlpha(1.0f);
        View view = this.$this_createController;
        WidgetTransitionAnimatorController.ViewSnapshot viewSnapshot = this.snapshot;
        view.setAlpha(viewSnapshot.getAlpha());
        this.$this_createController.setTranslationX(0.0f);
        this.$this_createController.setTranslationY(0.0f);
        this.$this_createController.setScaleX(1.0f);
        this.$this_createController.setScaleY(1.0f);
        this.root.removeTransientView(this.$this_createController);
        ViewParent parent = this.$this_createController.getParent();
        if (parent != null) {
            View view2 = this.$this_createController;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view2);
            }
        }
        this.$this_createController.setOutlineProvider(null);
        viewSnapshot.getParent().addView(this.$this_createController, viewSnapshot.getIndex(), viewSnapshot.getLp());
    }

    public void setCancelAnimator(boolean z) {
        this.isCancelAnimator = z;
    }

    public void setCanceledReplaceByEnded(boolean z) {
        this.isCanceledReplaceByEnded = z;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void setFlingToZoomAnimator(Boolean bool) {
        super.setFlingToZoomAnimator(bool);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public void setTransitionContainer(ViewGroup viewGroup) {
    }
}
