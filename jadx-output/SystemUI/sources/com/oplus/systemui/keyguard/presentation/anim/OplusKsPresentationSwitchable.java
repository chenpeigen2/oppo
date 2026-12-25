package com.oplus.systemui.keyguard.presentation.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.android.systemui.R;
import com.oplus.keyguard.security.anim.AnimationOption;
import com.oplus.keyguard.security.anim.AnimatorWrapper;
import com.oplus.keyguard.security.anim.OnStateChangedListener;
import com.oplus.keyguard.security.anim.OplusKsState;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKsPresentationSwitchable implements OplusKsSwitchable {
    private static final String TAG = "OplusKsPresentationSwitchable";
    private final View containerView;
    private AnimatorSet currentAnimtor;
    private final View keyguardMessageWidget;
    private AnimatorSet lockoutAnimator;
    private AnimatorSet normalAnimator;
    private final View numericKeyboardWidget;
    private final View pinSimpleLockInputWidget;
    private OnStateChangedListener stateListener;
    public static final Companion Companion = new Companion();
    private static final PathInterpolator INTERPOLATOR = new PathInterpolator(0.3f, 0.0f, 1.0f, 1.0f);
    private static final PathInterpolator INTERPOLATOR2 = new PathInterpolator(0.0f, 0.0f, 0.1f, 1.0f);
    private static final PathInterpolator INTERPOLATOR3 = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    private static final PathInterpolator INTERPOLATOR4 = new PathInterpolator(0.29f, 0.83f, 0.2f, 1.0f);
    private static final PathInterpolator INTERPOLATOR5 = new PathInterpolator(0.3f, 0.0f, 0.15f, 1.0f);
    private static final PathInterpolator INTERPOLATOR6 = new PathInterpolator(0.0f, 0.0f, 0.15f, 1.0f);
    private static final PathInterpolator ALPHA_INTERPOLATOR = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    private static final PathInterpolator TRANSLATION_INTERPOLATOR = new PathInterpolator(0.28f, 0.0f, 0.61f, 0.89f);
    private static final LinearInterpolator LINEAR_INTERPOLATOR = new LinearInterpolator();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OplusKsState.values().length];
            try {
                OplusKsState oplusKsState = OplusKsState.STATE_NORMAL;
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OplusKsPresentationSwitchable(View view, View view2, View view3, View view4, OnStateChangedListener onStateChangedListener) {
        this.containerView = view;
        this.keyguardMessageWidget = view2;
        this.pinSimpleLockInputWidget = view3;
        this.numericKeyboardWidget = view4;
        this.stateListener = onStateChangedListener;
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public void animateTo(OplusKsState oplusKsState, OplusKsState oplusKsState2) {
        KgdLogUtil.i(TAG, "animateTo: state=" + oplusKsState + " oldState=" + oplusKsState2);
        final int i = 0;
        final int i2 = 1;
        if (WhenMappings.$EnumSwitchMapping$0[oplusKsState.ordinal()] == 1) {
            if (this.lockoutAnimator == null) {
                ArrayList arrayList = new ArrayList();
                View view = this.pinSimpleLockInputWidget;
                if (view != null) {
                    arrayList.add(AnimatorWrapper.INSTANCE.getAlphaAnimator(view, new AnimationOption(view.getAlpha(), 0.0f, 0L, 100L, ALPHA_INTERPOLATOR), false));
                }
                View view2 = this.numericKeyboardWidget;
                if (view2 != null) {
                    AnimationOption animationOption = new AnimationOption(view2.getTranslationY(), 0.0f, 0L, 167L, INTERPOLATOR);
                    AnimatorWrapper animatorWrapper = AnimatorWrapper.INSTANCE;
                    arrayList.add(animatorWrapper.getTranslationYAnimator(view2, animationOption));
                    arrayList.add(animatorWrapper.getAlphaAnimator(view2, new AnimationOption(view2.getAlpha(), 0.0f, 0L, 167L, ALPHA_INTERPOLATOR), true));
                }
                AnimatorSet animatorSet = new AnimatorSet();
                this.lockoutAnimator = animatorSet;
                animatorSet.playTogether(arrayList);
                animatorSet.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.systemui.keyguard.presentation.anim.OplusKsPresentationSwitchable$animateToNormal$3$1
                    public boolean canceled;
                    public final /* synthetic */ OplusKsPresentationSwitchable this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        switch (i2) {
                            case 0:
                                this.canceled = true;
                                break;
                            default:
                                this.canceled = true;
                                break;
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        switch (i2) {
                            case 0:
                                if (!this.canceled) {
                                    this.this$0.currentAnimtor = null;
                                }
                                this.canceled = false;
                                break;
                            default:
                                if (!this.canceled) {
                                    this.this$0.currentAnimtor = null;
                                }
                                this.canceled = false;
                                break;
                        }
                    }
                });
            }
            AnimatorSet animatorSet2 = this.lockoutAnimator;
            AnimatorSet animatorSet3 = this.currentAnimtor;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            this.currentAnimtor = animatorSet2;
            if (animatorSet2 != null) {
                animatorSet2.start();
                return;
            }
            return;
        }
        View view3 = this.pinSimpleLockInputWidget;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.numericKeyboardWidget;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        if (this.normalAnimator == null) {
            ArrayList arrayList2 = new ArrayList();
            View view5 = this.pinSimpleLockInputWidget;
            if (view5 != null) {
                arrayList2.add(AnimatorWrapper.INSTANCE.getAlphaAnimator(view5, new AnimationOption(view5.getAlpha(), 1.0f, 0L, 200L, ALPHA_INTERPOLATOR), false));
            }
            View view6 = this.numericKeyboardWidget;
            if (view6 != null) {
                AnimationOption animationOption2 = new AnimationOption(this.containerView.getResources().getDimension(R.dimen.kgd_security_biometric_keyboard_appear_translation), 0.0f, 0L, 330L, INTERPOLATOR2);
                AnimatorWrapper animatorWrapper2 = AnimatorWrapper.INSTANCE;
                arrayList2.add(animatorWrapper2.getTranslationYAnimator(view6, animationOption2));
                arrayList2.add(animatorWrapper2.getAlphaAnimator(view6, new AnimationOption(view6.getAlpha(), 1.0f, 0L, 330L, ALPHA_INTERPOLATOR), true));
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            this.normalAnimator = animatorSet4;
            animatorSet4.playTogether(arrayList2);
            animatorSet4.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.systemui.keyguard.presentation.anim.OplusKsPresentationSwitchable$animateToNormal$3$1
                public boolean canceled;
                public final /* synthetic */ OplusKsPresentationSwitchable this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    switch (i) {
                        case 0:
                            this.canceled = true;
                            break;
                        default:
                            this.canceled = true;
                            break;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    switch (i) {
                        case 0:
                            if (!this.canceled) {
                                this.this$0.currentAnimtor = null;
                            }
                            this.canceled = false;
                            break;
                        default:
                            if (!this.canceled) {
                                this.this$0.currentAnimtor = null;
                            }
                            this.canceled = false;
                            break;
                    }
                }
            });
        }
        AnimatorSet animatorSet5 = this.normalAnimator;
        AnimatorSet animatorSet6 = this.currentAnimtor;
        if (animatorSet6 != null) {
            animatorSet6.cancel();
        }
        this.currentAnimtor = animatorSet5;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public void applyTo(OplusKsState oplusKsState, OplusKsState oplusKsState2) {
        KgdLogUtil.i(TAG, "applyTo: state=" + oplusKsState + " oldState=" + oplusKsState2 + " currentAnimtor=" + this.currentAnimtor);
        AnimatorSet animatorSet = this.currentAnimtor;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        int i = WhenMappings.$EnumSwitchMapping$0[oplusKsState.ordinal()];
        View view = this.pinSimpleLockInputWidget;
        if (i == 1) {
            if (view != null) {
                view.setAlpha(0.0f);
            }
            View view2 = this.pinSimpleLockInputWidget;
            if (view2 != null) {
                view2.setVisibility(4);
            }
            View view3 = this.numericKeyboardWidget;
            if (view3 != null) {
                view3.setTranslationY(0.0f);
            }
            View view4 = this.numericKeyboardWidget;
            if (view4 != null) {
                view4.setAlpha(0.0f);
            }
            View view5 = this.numericKeyboardWidget;
            if (view5 != null) {
                view5.setVisibility(4);
                return;
            }
            return;
        }
        if (view != null) {
            view.setAlpha(1.0f);
        }
        View view6 = this.pinSimpleLockInputWidget;
        if (view6 != null) {
            view6.setVisibility(0);
        }
        View view7 = this.numericKeyboardWidget;
        if (view7 != null) {
            view7.setTranslationY(0.0f);
        }
        View view8 = this.numericKeyboardWidget;
        if (view8 != null) {
            view8.setAlpha(1.0f);
        }
        View view9 = this.numericKeyboardWidget;
        if (view9 != null) {
            view9.setVisibility(0);
        }
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public final void cancelAnimate() {
        AnimatorSet animatorSet = this.currentAnimtor;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.currentAnimtor = null;
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public final boolean isExecutingAppearAnim() {
        return false;
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public void setOnStateListener(OnStateChangedListener onStateChangedListener) {
        this.stateListener = onStateChangedListener;
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public final void startAppearAnimator() {
        throw new UnsupportedOperationException("not implemented");
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public final void startAppearAnimatorForBiometric() {
        throw new UnsupportedOperationException("not implemented");
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public void startBouncerRetractAnimation(Runnable runnable) {
        throw new UnsupportedOperationException("not implemented");
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public void startDisappearAnimation(Runnable runnable) {
        throw new UnsupportedOperationException("not implemented");
    }
}
