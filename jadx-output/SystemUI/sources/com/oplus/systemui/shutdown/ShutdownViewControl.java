package com.oplus.systemui.shutdown;

import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.PathInterpolator;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.airbnb.lottie.LottieAnimationView;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.shutdown.ShutDownDependencyEx;
import com.coui.appcompat.slideview.COUISlideDeleteAnimation$$ExternalSyntheticOutline0;
import com.oplus.animation.DynamicAnimation;
import com.oplus.animation.FloatPropertyCompat;
import com.oplus.animation.SpringAnimation;
import com.oplus.animation.SpringForce;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplus.systemui.separate.ColumnWidthUtil;
import com.oplus.systemui.shutdown.OplusGlobalActionsDialog;
import com.oplus.systemui.shutdown.OplusShutdownView;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.ShutdownFeatureOption;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ShutdownViewControl {
    public final AnonymousClass1 HANDLER_TRANSITION;
    public final float initialSosRadius;
    public boolean isRunningAnimation;
    public final LottieAnimationView mArrowDownAnimationView;
    public final LottieAnimationView mArrowUpAnimationView;
    public final int mBarHeight;
    public float mDownX;
    public float mDownY;
    public final FloatEvaluator mFloatEvaluator;
    public final AnimatorSet mHandlerDownAnimator;
    public final AnimatorSet mHandlerUpAnimator;
    public boolean mIsPressDismissArea;
    public boolean mIsPressEmergency;
    public boolean mIsPressHandler;
    public boolean mIsPressManuallyLock;
    public boolean mIsWarningTonePlayingState;
    public final View mLocatePhoneView;
    public float mMoveRatio;
    public OnCancelListener mOnCancelListener;
    public OnEmergencyListener mOnEmergencyListener;
    public OnManuallyLockListener mOnManuallyLockListener;
    public OnRebootListener mOnRebootListener;
    public OnShutdownListener mOnShutdownListener;
    public final AnonymousClass4 mOperationListener;
    public final OplusShutdownView mOplusShutdownView;
    public final ConstraintLayout mOplusShutdownViewContainer;
    public final AnonymousClass5 mOrientationChangeListener;
    public final LottieAnimationView mRebootAnimationView;
    public final ObjectAnimator mRebootRatioUpAnimator;
    public final ObjectAnimator mRebootScaleUpAnimator;
    public final int mRebootThreshold;
    public final SpringAnimation mRebootTransitionAnimation;
    public ValueAnimator mResetRebootIconAnimator;
    public ValueAnimator mResetShutdownIconAnimator;
    public final AnimatorSet mScaleAndRatioAnimator;
    public final LottieAnimationView mShutDownAnimationView;
    public final AnimatorSet mShutdownAnimator;
    public final ObjectAnimator mShutdownRatioUpAnimator;
    public final ObjectAnimator mShutdownScaleUpAnimator;
    public final int mShutdownThreshold;
    public final SpringAnimation mShutdownTransitionAnimation;
    public boolean mSlideAnimRunning;
    public final AnimatorSet mToBaseScaleAndRatioAnimator;
    public final SpringAnimation mToBaseSpringAnimation;
    public final SpringAnimation mToRebootSpringAnimation;
    public final AnonymousClass2 mToRebootSpringListener;
    public final SpringAnimation mToShutdownSpringAnimation;
    public final AnonymousClass2 mToShutdownSpringListener;
    public final AnonymousClass4 mTouchEventListener;
    public ValueAnimator sosBeginAnimation;
    public ValueAnimator sosEndAnimation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.ShutdownViewControl$1, reason: invalid class name */
    public final class AnonymousClass1 extends FloatPropertyCompat {
        public final float getValue(Object obj) {
            return ((OplusShutdownView) obj).getHandlerTransition();
        }

        public final void setValue(Object obj, float f) {
            ((OplusShutdownView) obj).setHandlerTransition(f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.ShutdownViewControl$2, reason: invalid class name */
    public final class AnonymousClass2 implements DynamicAnimation.OnAnimationEndListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ShutdownViewControl this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            int i = 0;
            int i2 = 1;
            switch (this.$r8$classId) {
                case 0:
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d("Keyguard", "ShutdownViewControl", "ShutdownAnimationEnd");
                    }
                    ShutdownViewControl shutdownViewControl = this.this$0;
                    if (!(CustomizeFeatureOption.sAntitheftRlockSupport && shutdownViewControl.mIsWarningTonePlayingState)) {
                        OnShutdownListener onShutdownListener = shutdownViewControl.mOnShutdownListener;
                        if (onShutdownListener != null) {
                            OplusGlobalActionsDialog.AnonymousClass3 anonymousClass3 = (OplusGlobalActionsDialog.AnonymousClass3) onShutdownListener;
                            OplusGlobalActionsDialog$8$$ExternalSyntheticLambda1 oplusGlobalActionsDialog$8$$ExternalSyntheticLambda1 = new OplusGlobalActionsDialog$8$$ExternalSyntheticLambda1(i2);
                            oplusGlobalActionsDialog$8$$ExternalSyntheticLambda1.f$0 = anonymousClass3;
                            VarHandle.storeStoreFence();
                            OplusGlobalActionsDialog$8$$ExternalSyntheticLambda1 oplusGlobalActionsDialog$8$$ExternalSyntheticLambda12 = new OplusGlobalActionsDialog$8$$ExternalSyntheticLambda1(i);
                            oplusGlobalActionsDialog$8$$ExternalSyntheticLambda12.f$0 = anonymousClass3;
                            VarHandle.storeStoreFence();
                            OplusGlobalActionsDialog.AnonymousClass3 anonymousClass32 = anonymousClass3.this$0.mAuthListener;
                            if (anonymousClass32 == null || !anonymousClass32.handleAuthentication(oplusGlobalActionsDialog$8$$ExternalSyntheticLambda1, oplusGlobalActionsDialog$8$$ExternalSyntheticLambda12)) {
                                oplusGlobalActionsDialog$8$$ExternalSyntheticLambda1.run();
                            }
                        }
                        this.this$0.mShutdownAnimator.start();
                        break;
                    } else {
                        shutdownViewControl.animateBack(1.0f);
                        break;
                    }
                    break;
                case 1:
                    ShutdownViewControl shutdownViewControl2 = this.this$0;
                    shutdownViewControl2.mRebootScaleUpAnimator.setFloatValues(shutdownViewControl2.mOplusShutdownView.getRebootScale(), 1.0f);
                    shutdownViewControl2.mRebootRatioUpAnimator.setFloatValues(shutdownViewControl2.mOplusShutdownView.getRebootRatio(), 1.0f);
                    shutdownViewControl2.mShutdownScaleUpAnimator.setFloatValues(shutdownViewControl2.mOplusShutdownView.getShutdownScale(), 1.0f);
                    shutdownViewControl2.mShutdownRatioUpAnimator.setFloatValues(shutdownViewControl2.mOplusShutdownView.getShutdownRatio(), 1.0f);
                    shutdownViewControl2.mToBaseScaleAndRatioAnimator.play(shutdownViewControl2.mRebootScaleUpAnimator).with(shutdownViewControl2.mRebootRatioUpAnimator).with(shutdownViewControl2.mShutdownScaleUpAnimator).with(shutdownViewControl2.mShutdownRatioUpAnimator);
                    shutdownViewControl2.mToBaseScaleAndRatioAnimator.start();
                    break;
                default:
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d("Keyguard", "ShutdownViewControl", "oRebootAnimationEnd");
                    }
                    ShutdownViewControl shutdownViewControl3 = this.this$0;
                    if (!(CustomizeFeatureOption.sAntitheftRlockSupport && shutdownViewControl3.mIsWarningTonePlayingState)) {
                        OnRebootListener onRebootListener = shutdownViewControl3.mOnRebootListener;
                        if (onRebootListener != null) {
                            OplusGlobalActionsDialog.AnonymousClass3 anonymousClass33 = (OplusGlobalActionsDialog.AnonymousClass3) onRebootListener;
                            OplusGlobalActionsDialog$9$$ExternalSyntheticLambda1 oplusGlobalActionsDialog$9$$ExternalSyntheticLambda1 = new OplusGlobalActionsDialog$9$$ExternalSyntheticLambda1(i2);
                            oplusGlobalActionsDialog$9$$ExternalSyntheticLambda1.f$0 = anonymousClass33;
                            VarHandle.storeStoreFence();
                            OplusGlobalActionsDialog$9$$ExternalSyntheticLambda1 oplusGlobalActionsDialog$9$$ExternalSyntheticLambda12 = new OplusGlobalActionsDialog$9$$ExternalSyntheticLambda1(i);
                            oplusGlobalActionsDialog$9$$ExternalSyntheticLambda12.f$0 = anonymousClass33;
                            VarHandle.storeStoreFence();
                            OplusGlobalActionsDialog.AnonymousClass3 anonymousClass34 = anonymousClass33.this$0.mAuthListener;
                            if (anonymousClass34 == null || !anonymousClass34.handleAuthentication(oplusGlobalActionsDialog$9$$ExternalSyntheticLambda1, oplusGlobalActionsDialog$9$$ExternalSyntheticLambda12)) {
                                oplusGlobalActionsDialog$9$$ExternalSyntheticLambda1.run();
                            }
                        }
                        this.this$0.mShutdownAnimator.start();
                        break;
                    } else {
                        shutdownViewControl3.animateBack(1.0f);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.ShutdownViewControl$4, reason: invalid class name */
    public final class AnonymousClass4 implements OplusShutdownView.OperationListener, OplusShutdownView.TouchEventListener {
        public /* synthetic */ ShutdownViewControl this$0;

        public static float getScaleRatio(float f, float f2) {
            float f3 = f * f2;
            if (f3 < 2500.0f) {
                return 1.0f;
            }
            if (f3 > 72160.0f) {
                return 0.98f;
            }
            return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f3, 2500.0f, 7.177722E-7f, 0.93f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.ShutdownViewControl$5, reason: invalid class name */
    public final class AnonymousClass5 implements OplusShutdownView.OrientationChangeListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.ShutdownViewControl$7, reason: invalid class name */
    public final class AnonymousClass7 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ShutdownViewControl this$0;

        public /* synthetic */ AnonymousClass7(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.mOplusShutdownView.setBarHeightDelta(((Integer) valueAnimator.getAnimatedValue()).intValue());
                    break;
                case 1:
                    this.this$0.mOplusShutdownView.setHandlerAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                case 2:
                    this.this$0.mOplusShutdownView.setEmergencyAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                case 3:
                    this.this$0.mOplusShutdownView.setRebootAndShutdownTextAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                case 4:
                    this.this$0.mRebootAnimationView.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                case 5:
                    this.this$0.mShutDownAnimationView.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                case 6:
                    this.this$0.mOplusShutdownView.setBarAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                default:
                    this.this$0.mOplusShutdownView.setHandlerScale(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnCancelListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnEmergencyListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnManuallyLockListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnRebootListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnShutdownListener {
    }

    public ShutdownViewControl(Context context) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1("handlerTransition");
        this.mFloatEvaluator = new FloatEvaluator();
        new IntEvaluator();
        int i = 0;
        this.mSlideAnimRunning = false;
        this.isRunningAnimation = false;
        this.mIsWarningTonePlayingState = false;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        int i2 = 2;
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(i2);
        anonymousClass22.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        AnonymousClass4 anonymousClass42 = new AnonymousClass4();
        anonymousClass42.this$0 = this;
        VarHandle.storeStoreFence();
        ConstraintLayout constraintLayout = (ConstraintLayout) LayoutInflater.from(context).inflate(R.layout.oplus_shutdown_item, (ViewGroup) null);
        this.mOplusShutdownViewContainer = constraintLayout;
        this.mOplusShutdownView = (OplusShutdownView) constraintLayout.findViewById(R.id.oplus_shutdown_view);
        this.mArrowUpAnimationView = (LottieAnimationView) this.mOplusShutdownViewContainer.findViewById(R.id.global_actions_arrow_up_view);
        this.mArrowDownAnimationView = (LottieAnimationView) this.mOplusShutdownViewContainer.findViewById(R.id.global_actions_arrow_down_view);
        this.mRebootAnimationView = (LottieAnimationView) this.mOplusShutdownViewContainer.findViewById(R.id.reboot_animation_view);
        this.mShutDownAnimationView = (LottieAnimationView) this.mOplusShutdownViewContainer.findViewById(R.id.shutdown_animation_view);
        ViewStub viewStub = (ViewStub) this.mOplusShutdownViewContainer.findViewById(R.id.oplus_locate_phone_tip);
        ShutdownFeatureOption.INSTANCE.getClass();
        if (ShutdownFeatureOption.isShutdownFinderSupport()) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isExpRegion() && viewStub != null) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(this.mOplusShutdownViewContainer);
                constraintSet.constrainMaxWidth(viewStub.getId(), ColumnWidthUtil.getTipMaxWidthPx(context));
                constraintSet.applyTo(this.mOplusShutdownViewContainer);
                View viewInflate = viewStub.inflate();
                this.mLocatePhoneView = viewInflate;
                if (viewInflate != null) {
                    ShutdownViewControl$$ExternalSyntheticLambda0 shutdownViewControl$$ExternalSyntheticLambda0 = new ShutdownViewControl$$ExternalSyntheticLambda0();
                    shutdownViewControl$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    viewInflate.setOnClickListener(shutdownViewControl$$ExternalSyntheticLambda0);
                }
            }
        }
        this.mOplusShutdownView.setTouchEventListener(anonymousClass42);
        this.mOplusShutdownView.setOrientationChangeListener(anonymousClass5);
        this.mBarHeight = context.getResources().getDimensionPixelSize(R.dimen.oplus_bar_height);
        this.mOplusShutdownView.setHandlerTransition(0.0f, true);
        AnimatorSet animatorSet = new AnimatorSet();
        PathInterpolator pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.1f, 1.0f);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) (this.mBarHeight * 0.35d), 0);
        valueAnimatorOfInt.setDuration(400L);
        valueAnimatorOfInt.setInterpolator(pathInterpolator);
        AnonymousClass7 anonymousClass7 = new AnonymousClass7(i);
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(anonymousClass7);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.2f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        AnonymousClass7 anonymousClass72 = new AnonymousClass7(6);
        anonymousClass72.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass72);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat2.setDuration(400L);
        valueAnimatorOfFloat2.setInterpolator(pathInterpolator);
        AnonymousClass7 anonymousClass73 = new AnonymousClass7(7);
        anonymousClass73.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(anonymousClass73);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 0.85f);
        valueAnimatorOfFloat3.setDuration(400L);
        valueAnimatorOfFloat3.setInterpolator(pathInterpolator);
        AnonymousClass7 anonymousClass74 = new AnonymousClass7(1);
        anonymousClass74.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat3.addUpdateListener(anonymousClass74);
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat4.setDuration(400L);
        valueAnimatorOfFloat4.setInterpolator(pathInterpolator);
        AnonymousClass7 anonymousClass75 = new AnonymousClass7(i2);
        anonymousClass75.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat4.addUpdateListener(anonymousClass75);
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat5.setDuration(400L);
        valueAnimatorOfFloat5.setInterpolator(pathInterpolator);
        AnonymousClass7 anonymousClass76 = new AnonymousClass7(3);
        anonymousClass76.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat5.addUpdateListener(anonymousClass76);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this.mRebootAnimationView, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, 85);
        objectAnimatorOfInt.setDuration(400L);
        objectAnimatorOfInt.setInterpolator(pathInterpolator);
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(this.mShutDownAnimationView, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, 85);
        objectAnimatorOfInt2.setDuration(400L);
        objectAnimatorOfInt2.setInterpolator(pathInterpolator);
        animatorSet.play(valueAnimatorOfInt).with(valueAnimatorOfFloat).with(valueAnimatorOfFloat2).with(valueAnimatorOfFloat3).with(valueAnimatorOfFloat4).with(valueAnimatorOfFloat5).with(objectAnimatorOfInt).with(objectAnimatorOfInt2);
        animatorSet.start();
        this.mOplusShutdownView.setOperationListener(anonymousClass4);
        this.mRebootThreshold = this.mOplusShutdownView.getRebootTransitionThreshold();
        this.mShutdownThreshold = this.mOplusShutdownView.getShutdownTransitionThreshold();
        this.initialSosRadius = this.mOplusShutdownView.mRadiusEmergency;
        ((ShutDownDependencyEx) DependencyEx.sDependency.getDependency(ShutDownDependencyEx.class)).getOplusManuallyLockEx().getClass();
        FlavorOneFeatureOption.INSTANCE.getClass();
        FlavorOneFeatureOption.isFlavorOneDevice();
        new LockPatternUtils(context).getStrongAuthForUser(OsBinderCacheUtils.getCurrentUserId());
        Settings.Global.getInt(context.getContentResolver(), "children_mode_on", 0);
        Settings.Global.getInt(context.getContentResolver(), CommonSettingsValueProxy.KEY_STUDY_CENTER_MODE, 0);
        this.mOplusShutdownView.setManuallyLockEnable(false);
        this.mHandlerDownAnimator = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mOplusShutdownView, "handlerScale", 1.0f, 1.2f);
        objectAnimatorOfFloat.setDuration(200L);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.5f, 0.0f, 0.5f, 1.0f, objectAnimatorOfFloat);
        this.mHandlerDownAnimator.play(objectAnimatorOfFloat);
        this.mRebootTransitionAnimation = new SpringAnimation(this.mOplusShutdownView, anonymousClass1);
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(5000.0f);
        springForce.setDampingRatio(1.0f);
        this.mRebootTransitionAnimation.setSpring(springForce);
        this.mShutdownTransitionAnimation = new SpringAnimation(this.mOplusShutdownView, anonymousClass1);
        SpringForce springForce2 = new SpringForce();
        springForce2.setStiffness(5000.0f);
        springForce2.setDampingRatio(1.0f);
        this.mShutdownTransitionAnimation.setSpring(springForce2);
        this.mScaleAndRatioAnimator = new AnimatorSet();
        PathInterpolator pathInterpolator2 = new PathInterpolator(0.15f, 0.0f, 0.0f, 1.0f);
        this.mScaleAndRatioAnimator.setDuration(200L);
        this.mScaleAndRatioAnimator.setInterpolator(pathInterpolator2);
        this.mScaleAndRatioAnimator.play(ObjectAnimator.ofFloat(this.mOplusShutdownView, "rebootRatio", 1.0f, 0.67f)).with(ObjectAnimator.ofFloat(this.mOplusShutdownView, "rebootScale", 1.0f, 1.0f)).with(ObjectAnimator.ofFloat(this.mOplusShutdownView, "shutdownRatio", 1.0f, 0.75f)).with(ObjectAnimator.ofFloat(this.mOplusShutdownView, "shutdownScale", 1.0f, 1.0f));
        this.mHandlerUpAnimator = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mOplusShutdownView, "handlerScale", 1.2f, 1.0f);
        objectAnimatorOfFloat2.setDuration(200L);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.5f, 0.0f, 0.5f, 1.0f, objectAnimatorOfFloat2);
        this.mHandlerUpAnimator.play(objectAnimatorOfFloat2);
        this.mToShutdownSpringAnimation = new SpringAnimation(this.mOplusShutdownView, anonymousClass1);
        SpringForce springForce3 = new SpringForce();
        springForce3.setStiffness(10000.0f);
        springForce3.setDampingRatio(0.2f);
        this.mToShutdownSpringAnimation.setSpring(springForce3);
        this.mToShutdownSpringAnimation.addEndListener(anonymousClass2);
        this.mToRebootSpringAnimation = new SpringAnimation(this.mOplusShutdownView, anonymousClass1);
        SpringForce springForce4 = new SpringForce();
        springForce4.setStiffness(10000.0f);
        springForce4.setDampingRatio(0.2f);
        this.mToRebootSpringAnimation.setSpring(springForce4);
        this.mToRebootSpringAnimation.addEndListener(anonymousClass22);
        this.mToBaseSpringAnimation = new SpringAnimation(this.mOplusShutdownView, anonymousClass1);
        SpringForce springForce5 = new SpringForce();
        springForce5.setStiffness(800.0f);
        springForce5.setDampingRatio(1.0f);
        this.mToBaseSpringAnimation.setSpring(springForce5);
        SpringAnimation springAnimation = this.mToBaseSpringAnimation;
        AnonymousClass2 anonymousClass23 = new AnonymousClass2(1);
        anonymousClass23.this$0 = this;
        VarHandle.storeStoreFence();
        springAnimation.addEndListener(anonymousClass23);
        PathInterpolator pathInterpolator3 = new PathInterpolator(0.33f, 0.0f, 0.66f, 1.0f);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.mShutdownAnimator = animatorSet2;
        animatorSet2.setStartDelay(75L);
        this.mShutdownAnimator.setDuration(400L);
        this.mShutdownAnimator.setInterpolator(pathInterpolator3);
        this.mShutdownAnimator.play(ObjectAnimator.ofFloat(this.mOplusShutdownView, "foregroundAlpha", 1.0f, 1.0f)).with(ObjectAnimator.ofFloat(this.mOplusShutdownView, SurfaceAnimValueHolder.PROPERTY_SCALE, 1.0f, 0.9f));
        PathInterpolator pathInterpolator4 = new PathInterpolator(0.15f, 0.0f, 0.0f, 1.0f);
        this.mRebootScaleUpAnimator = ObjectAnimator.ofFloat(this.mOplusShutdownView, "rebootScale", 0.0f);
        this.mRebootRatioUpAnimator = ObjectAnimator.ofFloat(this.mOplusShutdownView, "rebootRatio", 0.0f);
        this.mShutdownScaleUpAnimator = ObjectAnimator.ofFloat(this.mOplusShutdownView, "shutdownScale", 0.0f);
        this.mShutdownRatioUpAnimator = ObjectAnimator.ofFloat(this.mOplusShutdownView, "shutdownRatio", 0.0f);
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.mToBaseScaleAndRatioAnimator = animatorSet3;
        animatorSet3.setDuration(300L);
        this.mToBaseScaleAndRatioAnimator.setInterpolator(pathInterpolator4);
    }

    public final void animateBack(float f) {
        this.mToBaseSpringAnimation.animateToFinalPosition(0.0f);
        if (f > 0.0f) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.mMoveRatio, 0.0f);
            this.mResetShutdownIconAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(300L);
            ValueAnimator valueAnimator = this.mResetShutdownIconAnimator;
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(5);
            anonymousClass7.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimator.addUpdateListener(anonymousClass7);
            this.mResetShutdownIconAnimator.start();
        } else if (f < 0.0f) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.mMoveRatio, 0.0f);
            this.mResetRebootIconAnimator = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.setDuration(300L);
            ValueAnimator valueAnimator2 = this.mResetRebootIconAnimator;
            AnonymousClass7 anonymousClass72 = new AnonymousClass7(4);
            anonymousClass72.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimator2.addUpdateListener(anonymousClass72);
            this.mResetRebootIconAnimator.start();
        }
        this.mMoveRatio = 0.0f;
        this.mShutDownAnimationView.setAlpha(255);
        this.mRebootAnimationView.setAlpha(255);
        this.mArrowDownAnimationView.setAlpha(255);
        this.mArrowUpAnimationView.setAlpha(255);
        View view = this.mLocatePhoneView;
        if (view != null) {
            view.setAlpha(1.0f);
        }
    }

    public OplusShutdownView getShutdownView() {
        return this.mOplusShutdownView;
    }

    public ConstraintLayout getShutdownViewContainer() {
        return this.mOplusShutdownViewContainer;
    }

    public void setOnCancelListener(OnCancelListener onCancelListener) {
        this.mOnCancelListener = onCancelListener;
    }

    public void setOnEmergencyListener(OnEmergencyListener onEmergencyListener) {
        this.mOnEmergencyListener = onEmergencyListener;
    }

    public void setOnManuallyLockListener(OnManuallyLockListener onManuallyLockListener) {
        this.mOnManuallyLockListener = onManuallyLockListener;
    }

    public void setOnRebootListener(OnRebootListener onRebootListener) {
        this.mOnRebootListener = onRebootListener;
    }

    public void setOnShutdownListener(OnShutdownListener onShutdownListener) {
        this.mOnShutdownListener = onShutdownListener;
    }

    public void setWarningTonePlayingState(boolean z) {
        this.mIsWarningTonePlayingState = z;
    }
}
