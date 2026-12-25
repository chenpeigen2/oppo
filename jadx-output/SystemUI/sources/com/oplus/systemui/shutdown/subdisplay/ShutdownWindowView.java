package com.oplus.systemui.shutdown.subdisplay;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.airbnb.lottie.LottieAnimationView;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.R;
import com.coui.appcompat.slideview.COUISlideDeleteAnimation$$ExternalSyntheticOutline0;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplus.systemui.shutdown.OplusGlobalActionsDialogSubDisplay;
import com.oplus.systemui.shutdown.subdisplay.ShutdownView;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ShutdownWindowView extends FrameLayout {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ShutdownWindowView";
    private LottieAnimationView arrowDownAnimationView;
    private LottieAnimationView arrowUpAnimationView;
    public int barHeight;
    private AnimatorSet handleDownAnimator;
    private final FloatPropertyCompat handleTransition;
    private AnimatorSet handleUpAnimator;
    public boolean isPressDismissArea;
    public boolean isPressEmergency;
    public boolean isPressHandle;
    public float mDownY;
    public float moveRatio;
    private OnCancelListener onCancelListener;
    private OnEmergencyListener onEmergencyListener;
    private final ShutdownView.OnRebootListener onRebootListener;
    private final ShutdownView.OnShutdownListener onShutdownListener;
    private final ShutdownView.OperationListener operationListener;
    private LottieAnimationView rebootAnimationView;
    private ObjectAnimator rebootRatioUpAnimator;
    private ObjectAnimator rebootScaleUpAnimator;
    public int rebootThreshold;
    private SpringAnimation rebootTransitionAnimation;
    private AnimatorSet scaleAndRatioAnimator;
    private LottieAnimationView shutdownAnimationView;
    private AnimatorSet shutdownAnimator;
    private ObjectAnimator shutdownRatioUpAnimator;
    private ObjectAnimator shutdownScaleUpAnimator;
    public int shutdownThreshold;
    private SpringAnimation shutdownTransitionAnimation;
    private ShutdownView shutdownView;
    public boolean slideAnimRunning;
    private final Lazy statusBarService$delegate;
    private AuthenticationListener subDisplayAuthListener;
    private AnimatorSet toBaseScaleAndRatioAnimator;
    private SpringAnimation toBaseSpringAnimation;
    private SpringAnimation toRebootSpringAnimation;
    private final DynamicAnimation.OnAnimationEndListener toRebootSpringListener;
    private SpringAnimation toShutdownSpringAnimation;
    private final DynamicAnimation.OnAnimationEndListener toShutdownSpringListener;
    private final ShutdownView.TouchEventListener touchEventListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AuthenticationListener {
        boolean handleAuthentication(Runnable runnable, Runnable runnable2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnCancelListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnEmergencyListener {
    }

    public ShutdownWindowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.statusBarService$delegate = LazyKt__LazyJVMKt.lazy(new ShutdownWindowView$$ExternalSyntheticLambda0());
        this.handleTransition = new ShutdownWindowView$handleTransition$1("handleTransition");
        ShutdownWindowView$initHandleUpAnimator$1 shutdownWindowView$initHandleUpAnimator$1 = new ShutdownWindowView$initHandleUpAnimator$1(2);
        shutdownWindowView$initHandleUpAnimator$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.toShutdownSpringListener = shutdownWindowView$initHandleUpAnimator$1;
        ShutdownWindowView$initHandleUpAnimator$1 shutdownWindowView$initHandleUpAnimator$12 = new ShutdownWindowView$initHandleUpAnimator$1(1);
        shutdownWindowView$initHandleUpAnimator$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.toRebootSpringListener = shutdownWindowView$initHandleUpAnimator$12;
        ShutdownWindowView$onRebootListener$1 shutdownWindowView$onRebootListener$1 = new ShutdownWindowView$onRebootListener$1();
        shutdownWindowView$onRebootListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.touchEventListener = shutdownWindowView$onRebootListener$1;
        ShutdownWindowView$onRebootListener$1 shutdownWindowView$onRebootListener$12 = new ShutdownWindowView$onRebootListener$1();
        shutdownWindowView$onRebootListener$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.onShutdownListener = shutdownWindowView$onRebootListener$12;
        ShutdownWindowView$onRebootListener$1 shutdownWindowView$onRebootListener$13 = new ShutdownWindowView$onRebootListener$1();
        shutdownWindowView$onRebootListener$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.onRebootListener = shutdownWindowView$onRebootListener$13;
        ShutdownWindowView$onRebootListener$1 shutdownWindowView$onRebootListener$14 = new ShutdownWindowView$onRebootListener$1();
        shutdownWindowView$onRebootListener$14.this$0 = this;
        VarHandle.storeStoreFence();
        this.operationListener = shutdownWindowView$onRebootListener$14;
    }

    public static final void access$animateWhenToBase(ShutdownWindowView shutdownWindowView) {
        AnimatorSet.Builder builderPlay;
        AnimatorSet.Builder builderWith;
        AnimatorSet.Builder builderWith2;
        ObjectAnimator objectAnimator = shutdownWindowView.rebootScaleUpAnimator;
        if (objectAnimator != null) {
            ShutdownView shutdownView = shutdownWindowView.shutdownView;
            objectAnimator.setFloatValues((shutdownView != null ? Float.valueOf(shutdownView.getRebootScale()) : null).floatValue(), 1.0f);
        }
        ObjectAnimator objectAnimator2 = shutdownWindowView.rebootRatioUpAnimator;
        if (objectAnimator2 != null) {
            ShutdownView shutdownView2 = shutdownWindowView.shutdownView;
            objectAnimator2.setFloatValues((shutdownView2 != null ? Float.valueOf(shutdownView2.getRebootRatio()) : null).floatValue(), 1.0f);
        }
        ObjectAnimator objectAnimator3 = shutdownWindowView.shutdownScaleUpAnimator;
        if (objectAnimator3 != null) {
            ShutdownView shutdownView3 = shutdownWindowView.shutdownView;
            objectAnimator3.setFloatValues((shutdownView3 != null ? Float.valueOf(shutdownView3.getShutdownScale()) : null).floatValue(), 1.0f);
        }
        ObjectAnimator objectAnimator4 = shutdownWindowView.shutdownRatioUpAnimator;
        if (objectAnimator4 != null) {
            ShutdownView shutdownView4 = shutdownWindowView.shutdownView;
            objectAnimator4.setFloatValues((shutdownView4 != null ? Float.valueOf(shutdownView4.getShutdownRatio()) : null).floatValue(), 1.0f);
        }
        AnimatorSet animatorSet = shutdownWindowView.toBaseScaleAndRatioAnimator;
        if (animatorSet != null && (builderPlay = animatorSet.play(shutdownWindowView.rebootScaleUpAnimator)) != null && (builderWith = builderPlay.with(shutdownWindowView.rebootRatioUpAnimator)) != null && (builderWith2 = builderWith.with(shutdownWindowView.shutdownScaleUpAnimator)) != null) {
            builderWith2.with(shutdownWindowView.shutdownRatioUpAnimator);
        }
        AnimatorSet animatorSet2 = shutdownWindowView.toBaseScaleAndRatioAnimator;
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IStatusBarService getStatusBarService() {
        return (IStatusBarService) this.statusBarService$delegate.getValue();
    }

    public final void animateBack(float f) {
        SpringAnimation springAnimation = this.toBaseSpringAnimation;
        if (springAnimation != null) {
            springAnimation.animateToFinalPosition(0.0f);
        }
        if (f > 0.0f) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.moveRatio, 0.0f);
            valueAnimatorOfFloat.setDuration(300L);
            ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1 shutdownWindowView$playEnterAnim$beginBarAlpha$1$1 = new ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1(6);
            shutdownWindowView$playEnterAnim$beginBarAlpha$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(shutdownWindowView$playEnterAnim$beginBarAlpha$1$1);
            valueAnimatorOfFloat.start();
        } else if (f < 0.0f) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.moveRatio, 0.0f);
            valueAnimatorOfFloat2.setDuration(300L);
            ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1 shutdownWindowView$playEnterAnim$beginBarAlpha$1$12 = new ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1(5);
            shutdownWindowView$playEnterAnim$beginBarAlpha$1$12.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(shutdownWindowView$playEnterAnim$beginBarAlpha$1$12);
            valueAnimatorOfFloat2.start();
        }
        this.moveRatio = 0.0f;
        LottieAnimationView lottieAnimationView = this.shutdownAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAlpha(255);
        }
        LottieAnimationView lottieAnimationView2 = this.rebootAnimationView;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setAlpha(255);
        }
        LottieAnimationView lottieAnimationView3 = this.arrowDownAnimationView;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.setAlpha(255);
        }
        LottieAnimationView lottieAnimationView4 = this.arrowUpAnimationView;
        if (lottieAnimationView4 != null) {
            lottieAnimationView4.setAlpha(255);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        OnCancelListener onCancelListener = this.onCancelListener;
        if (onCancelListener == null) {
            return true;
        }
        ((OplusGlobalActionsDialogSubDisplay) onCancelListener).dismissDialog();
        return true;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        AnimatorSet.Builder builderPlay;
        super.onFinishInflate();
        this.shutdownView = (ShutdownView) findViewById(R.id.shutdown_view_sub_display);
        this.barHeight = getContext().getResources().getDimensionPixelOffset(R.dimen.shutdown_bar_height);
        this.rebootAnimationView = (LottieAnimationView) findViewById(R.id.reboot_animation_view_sub_display);
        this.shutdownAnimationView = (LottieAnimationView) findViewById(R.id.shutdown_animation_view_sub_display);
        this.arrowUpAnimationView = (LottieAnimationView) findViewById(R.id.actions_arrow_up_view_sub_display);
        this.arrowDownAnimationView = (LottieAnimationView) findViewById(R.id.actions_arrow_down_view_sub_display);
        try {
            LottieAnimationView lottieAnimationView = this.rebootAnimationView;
            if (lottieAnimationView != null) {
                lottieAnimationView.setAnimation("reboot_icon.json");
            }
            LottieAnimationView lottieAnimationView2 = this.shutdownAnimationView;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setAnimation("shutdown_icon.json");
            }
            LottieAnimationView lottieAnimationView3 = this.arrowUpAnimationView;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setAnimation("global_actions_arrow.json");
            }
            LottieAnimationView lottieAnimationView4 = this.arrowUpAnimationView;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.setRepeatCount(-1);
            }
            LottieAnimationView lottieAnimationView5 = this.arrowUpAnimationView;
            if (lottieAnimationView5 != null) {
                lottieAnimationView5.playAnimation();
            }
            LottieAnimationView lottieAnimationView6 = this.arrowDownAnimationView;
            if (lottieAnimationView6 != null) {
                lottieAnimationView6.setAnimation("global_actions_arrow.json");
            }
            LottieAnimationView lottieAnimationView7 = this.arrowDownAnimationView;
            if (lottieAnimationView7 != null) {
                lottieAnimationView7.setRepeatCount(-1);
            }
            LottieAnimationView lottieAnimationView8 = this.arrowDownAnimationView;
            if (lottieAnimationView8 != null) {
                lottieAnimationView8.playAnimation();
            }
        } catch (Resources.NotFoundException e) {
            Log.e(TAG, "setAnimationJsonRes:" + e.getMessage());
        }
        ShutdownView shutdownView = this.shutdownView;
        if (shutdownView != null) {
            shutdownView.setTouchEventListener(this.touchEventListener);
        }
        ShutdownView shutdownView2 = this.shutdownView;
        if (shutdownView2 != null) {
            shutdownView2.setHandleTransition(0.0f, true);
        }
        ShutdownView shutdownView3 = this.shutdownView;
        if (shutdownView3 != null) {
            shutdownView3.setOnShutdownListener(this.onShutdownListener);
        }
        ShutdownView shutdownView4 = this.shutdownView;
        if (shutdownView4 != null) {
            shutdownView4.setOnRebootListener(this.onRebootListener);
        }
        ShutdownView shutdownView5 = this.shutdownView;
        if (shutdownView5 != null) {
            shutdownView5.setOperationListener(this.operationListener);
        }
        ShutdownView shutdownView6 = this.shutdownView;
        this.rebootThreshold = (shutdownView6 != null ? Integer.valueOf(shutdownView6.getRebootTransitionThreshold()) : null).intValue();
        ShutdownView shutdownView7 = this.shutdownView;
        this.shutdownThreshold = (shutdownView7 != null ? Integer.valueOf(shutdownView7.getShutdownTransitionThreshold()) : null).intValue();
        this.handleDownAnimator = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.shutdownView, "handleScale", 1.0f, 1.2f);
        objectAnimatorOfFloat.setDuration(200L);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.5f, 0.0f, 0.5f, 1.0f, objectAnimatorOfFloat);
        AnimatorSet animatorSet = this.handleDownAnimator;
        if (animatorSet != null) {
            animatorSet.play(objectAnimatorOfFloat);
        }
        this.rebootTransitionAnimation = new SpringAnimation(this.handleTransition, this.shutdownView);
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(5000.0f);
        springForce.setDampingRatio(1.0f);
        SpringAnimation springAnimation = this.rebootTransitionAnimation;
        if (springAnimation != null) {
            springAnimation.setSpring(springForce);
        }
        this.shutdownTransitionAnimation = new SpringAnimation(this.handleTransition, this.shutdownView);
        SpringForce springForce2 = new SpringForce();
        springForce2.setStiffness(5000.0f);
        springForce2.setDampingRatio(1.0f);
        SpringAnimation springAnimation2 = this.shutdownTransitionAnimation;
        if (springAnimation2 != null) {
            springAnimation2.setSpring(springForce2);
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.shutdownView, "rebootScale", 1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.shutdownView, "rebootRatio", 1.0f, 0.67f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.shutdownView, "shutdownScale", 1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.shutdownView, "shutdownRatio", 1.0f, 0.75f);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(200L);
        animatorSet2.setInterpolator(new PathInterpolator(0.15f, 0.0f, 0.0f, 1.0f));
        animatorSet2.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat4);
        this.scaleAndRatioAnimator = animatorSet2;
        this.handleUpAnimator = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.shutdownView, "handleScale", 1.2f, 1.0f);
        objectAnimatorOfFloat6.setDuration(200L);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.5f, 0.0f, 0.5f, 1.0f, objectAnimatorOfFloat6);
        AnimatorSet animatorSet3 = this.handleUpAnimator;
        if (animatorSet3 != null) {
            animatorSet3.play(objectAnimatorOfFloat6);
        }
        this.toShutdownSpringAnimation = new SpringAnimation(this.handleTransition, this.shutdownView);
        SpringForce springForce3 = new SpringForce();
        springForce3.setStiffness(10000.0f);
        springForce3.setDampingRatio(0.2f);
        SpringAnimation springAnimation3 = this.toShutdownSpringAnimation;
        if (springAnimation3 != null) {
            springAnimation3.setSpring(springForce3);
        }
        SpringAnimation springAnimation4 = this.toShutdownSpringAnimation;
        if (springAnimation4 != null) {
            springAnimation4.addEndListener(this.toShutdownSpringListener);
        }
        this.toRebootSpringAnimation = new SpringAnimation(this.handleTransition, this.shutdownView);
        SpringForce springForce4 = new SpringForce();
        springForce4.setStiffness(10000.0f);
        springForce4.setDampingRatio(0.2f);
        SpringAnimation springAnimation5 = this.toRebootSpringAnimation;
        if (springAnimation5 != null) {
            springAnimation5.setSpring(springForce4);
        }
        SpringAnimation springAnimation6 = this.toRebootSpringAnimation;
        if (springAnimation6 != null) {
            springAnimation6.addEndListener(this.toRebootSpringListener);
        }
        this.toBaseSpringAnimation = new SpringAnimation(this.handleTransition, this.shutdownView);
        SpringForce springForce5 = new SpringForce();
        springForce5.setStiffness(800.0f);
        springForce5.setDampingRatio(1.0f);
        SpringAnimation springAnimation7 = this.toBaseSpringAnimation;
        if (springAnimation7 != null) {
            springAnimation7.setSpring(springForce5);
        }
        SpringAnimation springAnimation8 = this.toBaseSpringAnimation;
        int i = 0;
        if (springAnimation8 != null) {
            ShutdownWindowView$initHandleUpAnimator$1 shutdownWindowView$initHandleUpAnimator$1 = new ShutdownWindowView$initHandleUpAnimator$1(i);
            shutdownWindowView$initHandleUpAnimator$1.this$0 = this;
            VarHandle.storeStoreFence();
            springAnimation8.addEndListener(shutdownWindowView$initHandleUpAnimator$1);
        }
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.setStartDelay(75L);
        animatorSet4.setDuration(400L);
        animatorSet4.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.66f, 1.0f));
        this.shutdownAnimator = animatorSet4;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.shutdownView, "foregroundAlpha", 1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.shutdownView, SurfaceAnimValueHolder.PROPERTY_SCALE, 1.0f, 0.9f);
        AnimatorSet animatorSet5 = this.shutdownAnimator;
        if (animatorSet5 != null && (builderPlay = animatorSet5.play(objectAnimatorOfFloat7)) != null) {
            builderPlay.with(objectAnimatorOfFloat8);
        }
        this.rebootScaleUpAnimator = ObjectAnimator.ofFloat(this.shutdownView, "rebootScale", 0.0f);
        this.rebootRatioUpAnimator = ObjectAnimator.ofFloat(this.shutdownView, "rebootRatio", 0.0f);
        this.shutdownScaleUpAnimator = ObjectAnimator.ofFloat(this.shutdownView, "shutdownScale", 0.0f);
        this.shutdownRatioUpAnimator = ObjectAnimator.ofFloat(this.shutdownView, "shutdownRatio", 0.0f);
        AnimatorSet animatorSet6 = new AnimatorSet();
        animatorSet6.setDuration(300L);
        animatorSet6.setInterpolator(new PathInterpolator(0.15f, 0.0f, 0.0f, 1.0f));
        this.toBaseScaleAndRatioAnimator = animatorSet6;
    }

    public final void playEnterAnim() {
        PathInterpolator pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.1f, 1.0f);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) (this.barHeight * 0.35d), 0);
        valueAnimatorOfInt.setDuration(400L);
        valueAnimatorOfInt.setInterpolator(pathInterpolator);
        ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1 shutdownWindowView$playEnterAnim$beginBarAlpha$1$1 = new ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1(1);
        shutdownWindowView$playEnterAnim$beginBarAlpha$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(shutdownWindowView$playEnterAnim$beginBarAlpha$1$1);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.2f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1 shutdownWindowView$playEnterAnim$beginBarAlpha$1$12 = new ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1(0);
        shutdownWindowView$playEnterAnim$beginBarAlpha$1$12.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(shutdownWindowView$playEnterAnim$beginBarAlpha$1$12);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat2.setDuration(400L);
        valueAnimatorOfFloat2.setInterpolator(pathInterpolator);
        ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1 shutdownWindowView$playEnterAnim$beginBarAlpha$1$13 = new ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1(4);
        shutdownWindowView$playEnterAnim$beginBarAlpha$1$13.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(shutdownWindowView$playEnterAnim$beginBarAlpha$1$13);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat3.setDuration(400L);
        valueAnimatorOfFloat3.setInterpolator(pathInterpolator);
        ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1 shutdownWindowView$playEnterAnim$beginBarAlpha$1$14 = new ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1(3);
        shutdownWindowView$playEnterAnim$beginBarAlpha$1$14.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat3.addUpdateListener(shutdownWindowView$playEnterAnim$beginBarAlpha$1$14);
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat4.setDuration(400L);
        valueAnimatorOfFloat4.setInterpolator(pathInterpolator);
        ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1 shutdownWindowView$playEnterAnim$beginBarAlpha$1$15 = new ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1(2);
        shutdownWindowView$playEnterAnim$beginBarAlpha$1$15.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat4.addUpdateListener(shutdownWindowView$playEnterAnim$beginBarAlpha$1$15);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this.rebootAnimationView, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, 85);
        objectAnimatorOfInt.setDuration(400L);
        objectAnimatorOfInt.setInterpolator(pathInterpolator);
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(this.shutdownAnimationView, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, 85);
        objectAnimatorOfInt2.setDuration(400L);
        objectAnimatorOfInt2.setInterpolator(pathInterpolator);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfInt).with(valueAnimatorOfFloat).with(valueAnimatorOfFloat2).with(valueAnimatorOfFloat3).with(valueAnimatorOfFloat4).with(objectAnimatorOfInt).with(objectAnimatorOfInt2);
        animatorSet.start();
    }

    public final void setAuthenticationListener(AuthenticationListener authenticationListener) {
        this.subDisplayAuthListener = authenticationListener;
    }

    public final void setOnCancelListener(OnCancelListener onCancelListener) {
        this.onCancelListener = onCancelListener;
    }

    public final void setOnEmergencyListener(OnEmergencyListener onEmergencyListener) {
        this.onEmergencyListener = onEmergencyListener;
    }

    public ShutdownWindowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ ShutdownWindowView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public ShutdownWindowView(Context context) {
        this(context, null, 0, 6, null);
    }
}
