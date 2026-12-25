package com.oplus.keyguard.security.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.OlockStateUtil;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.lockview.COUILockPatternView;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.coui.appcompat.passworddial.COUIPasswordDial;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.keyguard.security.view.OplusKeyguardInputView;
import com.oplus.keyguard.security.view.OplusKeyguardInputViewController$switcher$2$1;
import com.oplus.keyguard.security.view.OplusKeyguardOlockView;
import com.oplus.systemui.keyguard.anim.OplusKgdAnimParams;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.statusbar.notification.util.OpNotificationUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import oplus.util.IOplusGcSupressionExt;
import system.ext.loader.core.ExtLoader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKsBaseSwitchable implements OplusKsSwitchable {
    private static final String TAG = "OplusKsBaseSwitchable";
    private static final String TAG_PASSWORD_UNLOCK_HEADER_REVEAL = "coui_password_unlock_header_reveal";
    private AnimatorSet appearAnimatorSet;
    private final View backView;
    private AnimatorSet biometricAnimator;
    public boolean bouncerOpenedFromImmersive;
    private final View containerView;
    private AnimatorSet currentAnimtor;
    private final View emergencyView;
    private final View forgetPwdView;
    private final View inputView;
    public boolean isAppearingAnim;
    public boolean isBouncerHiding;
    private final View keyboardView;
    private AnimatorSet lockoutAnimator;
    private final View messageView;
    private final View navigationView;
    private AnimatorSet normalAnimator;
    private AnimatorSet olockAnimator;
    private final View olockForgetHelpButton;
    private final View olockInputTipsView;
    private final OplusKeyguardOlockView olockView;
    private final IOplusGcSupressionExt oplusGcSupressionExt;
    private final View resetButtonView;
    private final View secureLockDeviceTipsView;
    private final View showPwdView;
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
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.anim.OplusKsBaseSwitchable$restorePasswordDialHeaderForBiometric$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusKsBaseSwitchable$$ExternalSyntheticLambda0 $restoreHeader;
        public /* synthetic */ OplusKsBaseSwitchable this$0;

        @Override // java.lang.Runnable
        public final void run() {
            View view;
            if (((COUIPasswordDial) this.this$0.keyboardView).getVisibility() == 4 && (view = this.this$0.showPwdView) != null && view.getVisibility() == 0) {
                this.$restoreHeader.invoke();
            }
        }
    }

    public /* synthetic */ OplusKsBaseSwitchable(OplusKeyguardInputView oplusKeyguardInputView, View view, View view2, View view3, View view4, View view5, View view6, View view7, View view8, View view9, OplusKeyguardOlockView oplusKeyguardOlockView, View view10, View view11, View view12, int i) {
        this(oplusKeyguardInputView, view, view2, view3, view4, view5, view6, view7, view8, (OnStateChangedListener) null, (i & 1024) != 0 ? null : view9, (i & 2048) != 0 ? null : oplusKeyguardOlockView, (i & 4096) != 0 ? null : view10, (i & 8192) != 0 ? null : view11, (i & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? null : view12);
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public void animateTo(OplusKsState oplusKsState, OplusKsState oplusKsState2) throws Resources.NotFoundException {
        COUIPasswordDial cOUIPasswordDial;
        View view;
        KgdLogUtil.i(TAG, "animateTo: state=" + oplusKsState + " oldState=" + oplusKsState2);
        OnStateChangedListener onStateChangedListener = this.stateListener;
        if (onStateChangedListener != null) {
            ((OplusKeyguardInputViewController$switcher$2$1) onStateChangedListener).onStateChangeStart(oplusKsState2, oplusKsState);
        }
        int iOrdinal = oplusKsState.ordinal();
        int i = 0;
        int i2 = 1;
        if (iOrdinal == 1) {
            View view2 = this.keyboardView;
            cOUIPasswordDial = view2 instanceof COUIPasswordDial ? (COUIPasswordDial) view2 : null;
            if (cOUIPasswordDial != null) {
                cOUIPasswordDial.prepareForHostDisappear();
            }
            restorePasswordDialHeaderForBiometric();
            View view3 = this.olockInputTipsView;
            if (view3 != null) {
                view3.setAlpha(0.0f);
            }
            if (this.biometricAnimator == null) {
                ArrayList arrayList = new ArrayList();
                View view4 = this.inputView;
                if (view4 != null) {
                    arrayList.add(AnimatorWrapper.INSTANCE.getAlphaAnimator(view4, new AnimationOption(view4.getAlpha(), 0.0f, 0L, 200L, ALPHA_INTERPOLATOR), true));
                }
                View view5 = this.emergencyView;
                if (view5 != null) {
                    float dimension = this.containerView.getResources().getDimension(R.dimen.kgd_security_child_appear_translation);
                    AnimatorWrapper animatorWrapper = AnimatorWrapper.INSTANCE;
                    arrayList.add(animatorWrapper.getTranslationYAnimator(view5, new AnimationOption(view5.getTranslationY(), -dimension, 0L, 500L, TRANSLATION_INTERPOLATOR)));
                    arrayList.add(animatorWrapper.getAlphaAnimator(view5, new AnimationOption(view5.getAlpha(), 0.0f, 0L, 100L, ALPHA_INTERPOLATOR), true));
                }
                View view6 = this.keyboardView;
                if (view6 != null) {
                    View view7 = this.emergencyView;
                    View view8 = this.containerView;
                    AnimationOption animationOption = view7 == null ? new AnimationOption(view6.getTranslationY(), -view8.getResources().getDimension(R.dimen.kgd_security_biometric_keyboard_disappear_translation), 0L, 250L, INTERPOLATOR) : new AnimationOption(view6.getTranslationY(), view8.getResources().getDimension(R.dimen.kgd_security_keyboard_appear_translation), 0L, 100L, LINEAR_INTERPOLATOR);
                    AnimatorWrapper animatorWrapper2 = AnimatorWrapper.INSTANCE;
                    arrayList.add(animatorWrapper2.getTranslationYAnimator(view6, animationOption));
                    arrayList.add(animatorWrapper2.getAlphaAnimator(view6, new AnimationOption(view6.getAlpha(), 0.0f, 0L, 250L, ALPHA_INTERPOLATOR), true));
                }
                View view9 = this.navigationView;
                if (view9 != null) {
                    arrayList.add(AnimatorWrapper.INSTANCE.getAlphaAnimator(view9, new AnimationOption(view9.getAlpha(), 0.0f, 0L, 250L, ALPHA_INTERPOLATOR), true));
                }
                View view10 = this.forgetPwdView;
                if (view10 != null) {
                    view10.setAlpha(0.0f);
                }
                boolean safeModeEnable = OlockStateUtil.INSTANCE.getSafeModeEnable();
                View view11 = this.showPwdView;
                if (!safeModeEnable) {
                    if (view11 != null) {
                        view11.setVisibility(0);
                    }
                    View view12 = this.showPwdView;
                    if (view12 != null) {
                        long j = this.emergencyView == null ? 250L : 333L;
                        AnimatorWrapper animatorWrapper3 = AnimatorWrapper.INSTANCE;
                        arrayList.add(animatorWrapper3.getScaleAnimator(view12, new AnimationOption(0.9f, 1.0f, j, 200L, INTERPOLATOR3)));
                        arrayList.add(animatorWrapper3.getAlphaAnimator(view12, new AnimationOption(view12.getAlpha(), 1.0f, j, 200L, LINEAR_INTERPOLATOR), true));
                    }
                } else if (view11 != null) {
                    view11.setVisibility(8);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                this.biometricAnimator = animatorSet;
                animatorSet.playTogether(arrayList);
                animatorSet.addListener(new OplusKsBaseSwitchable$animateToNormal$11$1(this, oplusKsState2, i2));
            }
            runAnimate(this.biometricAnimator);
            return;
        }
        int i3 = 2;
        if (iOrdinal == 2) {
            OlockStateUtil olockStateUtil = OlockStateUtil.INSTANCE;
            if (olockStateUtil.getSafeModeEnable()) {
                boolean zIsNormalScreen = OpNotificationUtils.isNormalScreen();
                View view13 = this.containerView;
                if (zIsNormalScreen) {
                    view13.setBackgroundResource(R.drawable.olock_background);
                } else {
                    view13.setBackgroundColor(0);
                }
                View view14 = this.backView;
                if (view14 != null) {
                    view14.setVisibility(0);
                }
            } else {
                this.containerView.setBackgroundColor(0);
            }
            View view15 = this.olockInputTipsView;
            if (view15 != null) {
                view15.setVisibility(4);
            }
            View view16 = this.messageView;
            if (view16 != null) {
                view16.setVisibility(0);
                view16.setAlpha(1.0f);
            }
            if (this.lockoutAnimator == null) {
                ArrayList arrayList2 = new ArrayList();
                View view17 = this.inputView;
                if (view17 != null) {
                    arrayList2.add(AnimatorWrapper.INSTANCE.getAlphaAnimator(view17, new AnimationOption(view17.getAlpha(), 0.0f, 0L, 100L, ALPHA_INTERPOLATOR), true));
                }
                View view18 = this.emergencyView;
                if (view18 != null) {
                    float dimension2 = this.containerView.getResources().getDimension(R.dimen.kgd_security_child_disappear_translation);
                    AnimatorWrapper animatorWrapper4 = AnimatorWrapper.INSTANCE;
                    arrayList2.add(animatorWrapper4.getTranslationYAnimator(view18, new AnimationOption(view18.getTranslationY(), -dimension2, 0L, 333L, INTERPOLATOR3)));
                    arrayList2.add(animatorWrapper4.getAlphaAnimator(view18, new AnimationOption(view18.getAlpha(), 0.0f, 0L, 167L, ALPHA_INTERPOLATOR), true));
                }
                View view19 = this.keyboardView;
                if (view19 != null) {
                    AnimationOption animationOption2 = this.emergencyView == null ? new AnimationOption(view19.getTranslationY(), 0.0f, 0L, 167L, INTERPOLATOR) : new AnimationOption(view19.getTranslationY(), this.containerView.getResources().getDimension(R.dimen.kgd_security_biometric_keyboard_disappear_translation), 0L, 100L, LINEAR_INTERPOLATOR);
                    AnimatorWrapper animatorWrapper5 = AnimatorWrapper.INSTANCE;
                    arrayList2.add(animatorWrapper5.getTranslationYAnimator(view19, animationOption2));
                    arrayList2.add(animatorWrapper5.getAlphaAnimator(view19, this.emergencyView == null ? new AnimationOption(view19.getAlpha(), 0.0f, 0L, 167L, ALPHA_INTERPOLATOR) : new AnimationOption(view19.getAlpha(), 0.0f, 0L, 100L, LINEAR_INTERPOLATOR), true));
                }
                View view20 = this.navigationView;
                if (view20 != null) {
                    arrayList2.add(AnimatorWrapper.INSTANCE.getAlphaAnimator(view20, new AnimationOption(0.0f, 1.0f, 0L, 550L, ALPHA_INTERPOLATOR), true));
                }
                if (olockStateUtil.getSafeModeEnable()) {
                    View view21 = this.backView;
                    if (view21 != null) {
                        AnimatorWrapper animatorWrapper6 = AnimatorWrapper.INSTANCE;
                        arrayList2.add(animatorWrapper6.getScaleAnimator(view21, new AnimationOption(0.9f, 1.0f, 0L, 200L, INTERPOLATOR3)));
                        arrayList2.add(animatorWrapper6.getAlphaAnimator(view21, new AnimationOption(view21.getAlpha(), 1.0f, 0L, 200L, LINEAR_INTERPOLATOR), true));
                    }
                    if (olockStateUtil.getOlockTriggerMode() != 2 && (view = this.olockForgetHelpButton) != null) {
                        arrayList2.add(AnimatorWrapper.INSTANCE.getAlphaAnimator(view, new AnimationOption(0.0f, 1.0f, 133L, 367L, ALPHA_INTERPOLATOR), true));
                    }
                } else {
                    View view22 = this.forgetPwdView;
                    if (view22 != null) {
                        arrayList2.add(AnimatorWrapper.INSTANCE.getAlphaAnimator(view22, new AnimationOption(0.0f, 1.0f, 133L, 367L, ALPHA_INTERPOLATOR), true));
                    }
                }
                View view23 = this.showPwdView;
                if (view23 != null) {
                    view23.setAlpha(0.0f);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.lockoutAnimator = animatorSet2;
                animatorSet2.playTogether(arrayList2);
                animatorSet2.addListener(new OplusKsBaseSwitchable$animateToNormal$11$1(this, oplusKsState2, i3));
            }
            runAnimate(this.lockoutAnimator);
            OplusKeyguardOlockView oplusKeyguardOlockView = this.olockView;
            if (oplusKeyguardOlockView != null) {
                oplusKeyguardOlockView.setVisibility(8);
                return;
            }
            return;
        }
        if (iOrdinal == 3) {
            animateToOlock(oplusKsState2, true);
            return;
        }
        OlockStateUtil olockStateUtil2 = OlockStateUtil.INSTANCE;
        if (olockStateUtil2.getSafeModeEnable() && OpNotificationUtils.isNormalScreen()) {
            this.containerView.setBackgroundResource(R.drawable.olock_background);
        } else {
            this.containerView.setBackgroundColor(0);
        }
        if (oplusKsState2 == OplusKsState.STATE_OLOCK) {
            View view24 = this.inputView;
            if (view24 != null) {
                view24.setVisibility(0);
            }
            View view25 = this.emergencyView;
            if (view25 != null) {
                view25.setVisibility(0);
            }
            View view26 = this.keyboardView;
            if (view26 != null) {
                view26.setVisibility(0);
            }
            View view27 = this.olockInputTipsView;
            if (view27 != null) {
                view27.setVisibility(0);
            }
            this.normalAnimator = null;
        }
        View view28 = this.messageView;
        if (view28 != null) {
            view28.setVisibility(0);
            view28.setAlpha(1.0f);
        }
        View view29 = this.keyboardView;
        if (view29 != null) {
            view29.setVisibility(0);
        }
        int iOrdinal2 = oplusKsState2.ordinal();
        if (iOrdinal2 == 1) {
            View view30 = this.keyboardView;
            cOUIPasswordDial = view30 instanceof COUIPasswordDial ? (COUIPasswordDial) view30 : null;
            if (cOUIPasswordDial != null) {
                View view31 = this.emergencyView;
                View view32 = this.containerView;
                float dimension3 = view31 == null ? view32.getResources().getDimension(R.dimen.kgd_security_biometric_keyboard_appear_translation) : view32.getResources().getDimension(R.dimen.kgd_security_keyboard_appear_translation);
                cOUIPasswordDial.enterAnimRequested = true;
                cOUIPasswordDial.setTranslationY(dimension3);
                cOUIPasswordDial.showExpandedImmediately();
                cOUIPasswordDial.setAlpha(0.0f);
                KgdLogUtil.i(TAG, "resumePasswordDialFromBiometric immersive slide-up");
            }
        } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
            View view33 = this.keyboardView;
            cOUIPasswordDial = view33 instanceof COUIPasswordDial ? (COUIPasswordDial) view33 : null;
            if (cOUIPasswordDial != null) {
                cOUIPasswordDial.enterAnimRequested = true;
                OplusKsBaseSwitchable$playPasswordDialEnterAnimIfNeeded$1 oplusKsBaseSwitchable$playPasswordDialEnterAnimIfNeeded$1 = new OplusKsBaseSwitchable$playPasswordDialEnterAnimIfNeeded$1();
                oplusKsBaseSwitchable$playPasswordDialEnterAnimIfNeeded$1.$passwordDial = cOUIPasswordDial;
                VarHandle.storeStoreFence();
                cOUIPasswordDial.post(oplusKsBaseSwitchable$playPasswordDialEnterAnimIfNeeded$1);
            }
        }
        if (this.normalAnimator == null) {
            ArrayList arrayList3 = new ArrayList();
            View view34 = this.inputView;
            if (view34 != null) {
                arrayList3.add(AnimatorWrapper.INSTANCE.getAlphaAnimator(view34, new AnimationOption(view34.getAlpha(), 1.0f, 0L, 200L, ALPHA_INTERPOLATOR), true));
            }
            View view35 = this.keyboardView;
            if (view35 != null) {
                View view36 = this.emergencyView;
                View view37 = this.containerView;
                AnimationOption animationOption3 = view36 == null ? new AnimationOption(view37.getResources().getDimension(R.dimen.kgd_security_biometric_keyboard_appear_translation), 0.0f, 0L, 330L, INTERPOLATOR2) : new AnimationOption(view37.getResources().getDimension(R.dimen.kgd_security_keyboard_appear_translation), 0.0f, 0L, 250L, INTERPOLATOR2);
                AnimatorWrapper animatorWrapper7 = AnimatorWrapper.INSTANCE;
                arrayList3.add(animatorWrapper7.getTranslationYAnimator(view35, animationOption3));
                arrayList3.add(animatorWrapper7.getAlphaAnimator(view35, this.emergencyView == null ? new AnimationOption(view35.getAlpha(), 1.0f, 0L, 330L, ALPHA_INTERPOLATOR) : new AnimationOption(view35.getAlpha(), 1.0f, 0L, 250L, ALPHA_INTERPOLATOR), true));
            }
            View view38 = this.navigationView;
            if (view38 != null) {
                arrayList3.add(AnimatorWrapper.INSTANCE.getAlphaAnimator(view38, new AnimationOption(0.0f, 1.0f, 0L, 183L, ALPHA_INTERPOLATOR), true));
            }
            View view39 = this.olockForgetHelpButton;
            if (view39 != null) {
                AnimatorWrapper animatorWrapper8 = AnimatorWrapper.INSTANCE;
                arrayList3.add(animatorWrapper8.getScaleAnimator(view39, new AnimationOption(0.9f, 1.0f, 0L, 200L, INTERPOLATOR3)));
                arrayList3.add(animatorWrapper8.getAlphaAnimator(view39, new AnimationOption(view39.getAlpha(), 0.0f, 0L, 200L, LINEAR_INTERPOLATOR), true));
            }
            View view40 = this.forgetPwdView;
            if (view40 != null) {
                AnimatorWrapper animatorWrapper9 = AnimatorWrapper.INSTANCE;
                arrayList3.add(animatorWrapper9.getScaleAnimator(view40, new AnimationOption(1.0f, 0.9f, 0L, 200L, INTERPOLATOR3)));
                arrayList3.add(animatorWrapper9.getAlphaAnimator(view40, new AnimationOption(view40.getAlpha(), 0.0f, 0L, 200L, LINEAR_INTERPOLATOR), true));
            }
            View view41 = this.showPwdView;
            if (view41 != null) {
                AnimatorWrapper animatorWrapper10 = AnimatorWrapper.INSTANCE;
                arrayList3.add(animatorWrapper10.getScaleAnimator(view41, new AnimationOption(1.0f, 0.9f, 0L, 200L, INTERPOLATOR3)));
                arrayList3.add(animatorWrapper10.getAlphaAnimator(view41, new AnimationOption(view41.getAlpha(), 0.0f, 0L, 100L, LINEAR_INTERPOLATOR), true));
            }
            boolean safeModeEnable2 = olockStateUtil2.getSafeModeEnable();
            View view42 = this.backView;
            if (safeModeEnable2) {
                if (view42 != null) {
                    view42.setVisibility(0);
                }
                View view43 = this.backView;
                if (view43 != null) {
                    arrayList3.add(AnimatorWrapper.INSTANCE.getAlphaAnimator(view43, new AnimationOption(view43.getAlpha(), 1.0f, 0L, 200L, LINEAR_INTERPOLATOR), true));
                }
                View view44 = this.olockInputTipsView;
                if (view44 != null) {
                    arrayList3.add(AnimatorWrapper.INSTANCE.getAlphaAnimator(view44, new AnimationOption(view44.getAlpha(), 1.0f, 0L, 250L, ALPHA_INTERPOLATOR), true));
                }
            } else if (view42 != null) {
                view42.setVisibility(8);
            }
            View view45 = this.emergencyView;
            if (view45 != null) {
                float dimension4 = this.containerView.getResources().getDimension(R.dimen.kgd_security_emergency_button_disappear_translation);
                AnimatorWrapper animatorWrapper11 = AnimatorWrapper.INSTANCE;
                arrayList3.add(animatorWrapper11.getTranslationYAnimator(view45, new AnimationOption(-dimension4, 0.0f, 0L, 250L, TRANSLATION_INTERPOLATOR)));
                arrayList3.add(animatorWrapper11.getAlphaAnimator(view45, new AnimationOption(0.0f, 1.0f, 0L, 250L, ALPHA_INTERPOLATOR), true));
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.normalAnimator = animatorSet3;
            animatorSet3.playTogether(arrayList3);
            animatorSet3.addListener(new OplusKsBaseSwitchable$animateToNormal$11$1(this, oplusKsState2, i));
        }
        runAnimate(this.normalAnimator);
        OplusKeyguardOlockView oplusKeyguardOlockView2 = this.olockView;
        if (oplusKeyguardOlockView2 != null) {
            oplusKeyguardOlockView2.setVisibility(8);
        }
    }

    public final void animateToOlock(OplusKsState oplusKsState, boolean z) {
        AnimatorSet animatorSet;
        OplusKeyguardOlockView oplusKeyguardOlockView;
        boolean zIsNormalScreen = OpNotificationUtils.isNormalScreen();
        View view = this.containerView;
        if (zIsNormalScreen) {
            view.setBackgroundResource(R.drawable.olock_background);
        } else {
            view.setBackgroundColor(0);
        }
        cancelAnimate();
        KgdLogUtil.i(TAG, "startSafeModeAppearAnimator");
        OlockStateUtil olockStateUtil = OlockStateUtil.INSTANCE;
        int olockTriggerMode = olockStateUtil.getOlockTriggerMode();
        if (olockTriggerMode == 1) {
            OplusKeyguardOlockView oplusKeyguardOlockView2 = this.olockView;
            if (oplusKeyguardOlockView2 != null) {
                oplusKeyguardOlockView2.setOlockTipsText(R.string.keyguard_olock_tips_device_enter_olock);
            }
        } else if (olockTriggerMode == 2 && (oplusKeyguardOlockView = this.olockView) != null) {
            oplusKeyguardOlockView.setOlockTipsText(R.string.keyguard_olock_tips_sim_out);
        }
        olockStateUtil.setInOlockHomePage(true);
        int i = 3;
        View[] viewArr = {this.messageView, this.inputView, this.emergencyView, this.olockForgetHelpButton, this.olockInputTipsView, this.backView, this.resetButtonView, this.showPwdView, this.forgetPwdView, this.keyboardView};
        for (int i2 = 0; i2 < 10; i2++) {
            View view2 = viewArr[i2];
            if (view2 != null) {
                view2.setAlpha(0.0f);
            }
            if (view2 != null) {
                view2.setVisibility(4);
            }
        }
        ArrayList arrayList = new ArrayList();
        OplusKeyguardOlockView oplusKeyguardOlockView3 = this.olockView;
        if (oplusKeyguardOlockView3 != null) {
            arrayList.add(AnimatorWrapper.INSTANCE.getAlphaAnimator(oplusKeyguardOlockView3, new AnimationOption(oplusKeyguardOlockView3.getAlpha(), 1.0f, 0L, 200L, ALPHA_INTERPOLATOR), true));
        }
        int olockTriggerMode2 = OlockStateUtil.INSTANCE.getOlockTriggerMode();
        OplusKeyguardOlockView oplusKeyguardOlockView4 = this.olockView;
        if (olockTriggerMode2 == 2) {
            if (oplusKeyguardOlockView4 != null) {
                oplusKeyguardOlockView4.setAppealButtonVisible(false);
            }
        } else if (oplusKeyguardOlockView4 != null) {
            oplusKeyguardOlockView4.setAppealButtonVisible(true);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.olockAnimator = animatorSet2;
        animatorSet2.playTogether(arrayList);
        if (z && (animatorSet = this.olockAnimator) != null) {
            animatorSet.addListener(new OplusKsBaseSwitchable$animateToNormal$11$1(this, oplusKsState, i));
        }
        runAnimate(this.olockAnimator);
        View view3 = this.navigationView;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.navigationView;
        if (view4 != null) {
            view4.setAlpha(1.0f);
        }
        View view5 = this.navigationView;
        if (view5 != null) {
            view5.setTranslationY(0.0f);
        }
        this.containerView.setTranslationY(0.0f);
        this.containerView.setAlpha(1.0f);
        OplusKeyguardOlockView oplusKeyguardOlockView5 = this.olockView;
        if (oplusKeyguardOlockView5 != null) {
            oplusKeyguardOlockView5.setTranslationY(0.0f);
        }
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public void applyTo(OplusKsState oplusKsState, OplusKsState oplusKsState2) {
        COUIPasswordDial cOUIPasswordDial;
        KgdLogUtil.i(TAG, "applyTo: state=" + oplusKsState + " oldState=" + oplusKsState2);
        AnimatorSet animatorSet = this.currentAnimtor;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        OnStateChangedListener onStateChangedListener = this.stateListener;
        if (onStateChangedListener != null) {
            ((OplusKeyguardInputViewController$switcher$2$1) onStateChangedListener).onStateChangeStart(oplusKsState2, oplusKsState);
        }
        if (this.isBouncerHiding && oplusKsState == OplusKsState.STATE_NORMAL) {
            OnStateChangedListener onStateChangedListener2 = this.stateListener;
            if (onStateChangedListener2 != null) {
                ((OplusKeyguardInputViewController$switcher$2$1) onStateChangedListener2).onStateChangeFinish(oplusKsState2, oplusKsState);
                return;
            }
            return;
        }
        int iOrdinal = oplusKsState.ordinal();
        int i = 1;
        int i2 = 0;
        if (iOrdinal == 1) {
            View view = this.keyboardView;
            cOUIPasswordDial = view instanceof COUIPasswordDial ? (COUIPasswordDial) view : null;
            if (cOUIPasswordDial != null) {
                cOUIPasswordDial.collapseImmediate();
            }
            View view2 = this.messageView;
            if (view2 != null) {
                view2.setAlpha(0.0f);
            }
            View view3 = this.showPwdView;
            if (view3 != null) {
                view3.setAlpha(0.0f);
            }
            View view4 = this.inputView;
            if (view4 != null) {
                view4.setAlpha(0.0f);
            }
            View view5 = this.inputView;
            if (view5 != null) {
                view5.setVisibility(4);
            }
            View view6 = this.emergencyView;
            if (view6 != null) {
                view6.setTranslationY(0.0f);
            }
            View view7 = this.emergencyView;
            if (view7 != null) {
                view7.setAlpha(0.0f);
            }
            View view8 = this.emergencyView;
            if (view8 != null) {
                view8.setVisibility(4);
            }
            View view9 = this.keyboardView;
            if (view9 != null) {
                view9.setTranslationY(0.0f);
            }
            View view10 = this.keyboardView;
            if (view10 != null) {
                view10.setAlpha(0.0f);
            }
            View view11 = this.keyboardView;
            if (view11 != null) {
                view11.setVisibility(4);
            }
            View view12 = this.navigationView;
            if (view12 != null) {
                view12.setTranslationY(0.0f);
            }
            View view13 = this.navigationView;
            if (view13 != null) {
                view13.setAlpha(0.0f);
            }
            View view14 = this.navigationView;
            if (view14 != null) {
                view14.setVisibility(4);
            }
            View view15 = this.forgetPwdView;
            if (view15 != null) {
                view15.setAlpha(0.0f);
            }
            View view16 = this.forgetPwdView;
            if (view16 != null) {
                view16.setVisibility(4);
            }
            View view17 = this.showPwdView;
            if (view17 != null) {
                view17.setVisibility(0);
            }
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
            COUISpringForce cOUISpringForce = new COUISpringForce();
            OplusKgdAnimParams.BouncerAnimation bouncerAnimation = OplusKgdAnimParams.BouncerAnimation.INSTANCE;
            cOUISpringForce.setBounce(bouncerAnimation.getBOUNCER_SCRIM_BIOMETRIC_MESSAGE().bounce());
            cOUISpringForce.setResponse(bouncerAnimation.getBOUNCER_SCRIM_BIOMETRIC_MESSAGE().response());
            cOUISpringAnimation.setMinimumVisibleChange(0.00390625f);
            cOUISpringAnimation.setSpring(cOUISpringForce);
            cOUISpringAnimation.setStartValue(0.0f);
            COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(new FloatValueHolder());
            COUISpringForce cOUISpringForce2 = new COUISpringForce();
            cOUISpringForce2.setBounce(bouncerAnimation.getBOUNCER_SCRIM_BIOMETRIC_SHOW_PASSWARD().bounce());
            cOUISpringForce2.setResponse(bouncerAnimation.getBOUNCER_SCRIM_BIOMETRIC_SHOW_PASSWARD().response());
            cOUISpringAnimation2.setMinimumVisibleChange(0.00390625f);
            cOUISpringAnimation2.setSpring(cOUISpringForce2);
            cOUISpringAnimation2.setStartValue(0.0f);
            OplusKsBaseSwitchable$applyToBiometric$1 oplusKsBaseSwitchable$applyToBiometric$1 = new OplusKsBaseSwitchable$applyToBiometric$1(i2);
            oplusKsBaseSwitchable$applyToBiometric$1.this$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addUpdateListener(oplusKsBaseSwitchable$applyToBiometric$1);
            OplusKsBaseSwitchable$applyToBiometric$1 oplusKsBaseSwitchable$applyToBiometric$12 = new OplusKsBaseSwitchable$applyToBiometric$1(i);
            oplusKsBaseSwitchable$applyToBiometric$12.this$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation2.addUpdateListener(oplusKsBaseSwitchable$applyToBiometric$12);
            cOUISpringAnimation.animateToFinalPosition(1.0f);
            cOUISpringAnimation2.animateToFinalPosition(1.0f);
        } else if (iOrdinal == 2) {
            OplusKeyguardOlockView oplusKeyguardOlockView = this.olockView;
            if (oplusKeyguardOlockView != null) {
                oplusKeyguardOlockView.setVisibility(8);
            }
            View view18 = this.olockInputTipsView;
            if (view18 != null) {
                view18.setVisibility(4);
            }
            View view19 = this.messageView;
            if (view19 != null) {
                view19.setVisibility(0);
                view19.setAlpha(1.0f);
                view19.setTranslationY(0.0f);
            }
            OlockStateUtil olockStateUtil = OlockStateUtil.INSTANCE;
            if (olockStateUtil.getSafeModeEnable()) {
                boolean zIsNormalScreen = OpNotificationUtils.isNormalScreen();
                View view20 = this.containerView;
                if (zIsNormalScreen) {
                    view20.setBackgroundResource(R.drawable.olock_background);
                } else {
                    view20.setBackgroundResource(R.drawable.olock_background_pad);
                }
                View view21 = this.backView;
                if (view21 != null) {
                    view21.setVisibility(0);
                    view21.setAlpha(1.0f);
                    view21.setTranslationY(0.0f);
                    view21.setScaleX(1.0f);
                    view21.setScaleY(1.0f);
                }
            } else {
                this.containerView.setBackgroundColor(0);
                View view22 = this.backView;
                if (view22 != null) {
                    view22.setVisibility(8);
                }
            }
            View view23 = this.inputView;
            if (view23 != null) {
                view23.setAlpha(0.0f);
            }
            View view24 = this.inputView;
            if (view24 != null) {
                view24.setVisibility(4);
            }
            View view25 = this.emergencyView;
            if (view25 != null) {
                view25.setTranslationY(0.0f);
            }
            View view26 = this.emergencyView;
            if (view26 != null) {
                view26.setAlpha(0.0f);
            }
            View view27 = this.emergencyView;
            if (view27 != null) {
                view27.setVisibility(4);
            }
            View view28 = this.keyboardView;
            if (view28 != null) {
                view28.setTranslationY(0.0f);
            }
            View view29 = this.keyboardView;
            if (view29 != null) {
                view29.setAlpha(0.0f);
            }
            View view30 = this.keyboardView;
            if (view30 != null) {
                view30.setVisibility(4);
            }
            View view31 = this.navigationView;
            if (view31 != null) {
                view31.setTranslationY(0.0f);
            }
            View view32 = this.navigationView;
            if (view32 != null) {
                view32.setAlpha(1.0f);
            }
            View view33 = this.navigationView;
            if (view33 != null) {
                view33.setVisibility(0);
            }
            View view34 = this.forgetPwdView;
            if (view34 != null) {
                view34.setAlpha(1.0f);
            }
            View view35 = this.forgetPwdView;
            if (view35 != null) {
                view35.setVisibility(0);
            }
            View view36 = this.showPwdView;
            if (view36 != null) {
                view36.setAlpha(0.0f);
            }
            View view37 = this.showPwdView;
            if (view37 != null) {
                view37.setVisibility(4);
            }
            if (olockStateUtil.getSafeModeEnable()) {
                int olockTriggerMode = olockStateUtil.getOlockTriggerMode();
                View view38 = this.olockForgetHelpButton;
                if (olockTriggerMode != 2) {
                    if (view38 != null) {
                        view38.setVisibility(0);
                        view38.setAlpha(1.0f);
                        view38.setTranslationY(0.0f);
                        view38.setScaleX(1.0f);
                        view38.setScaleY(1.0f);
                    }
                } else if (view38 != null) {
                    view38.setVisibility(8);
                }
            }
        } else if (iOrdinal != 3) {
            View view39 = this.inputView;
            if (view39 != null) {
                view39.setAlpha(1.0f);
            }
            View view40 = this.inputView;
            if (view40 != null) {
                view40.setVisibility(0);
            }
            View view41 = this.emergencyView;
            if (view41 != null) {
                view41.setTranslationY(0.0f);
            }
            View view42 = this.emergencyView;
            if (view42 != null) {
                view42.setAlpha(1.0f);
            }
            View view43 = this.emergencyView;
            if (view43 != null) {
                view43.setVisibility(0);
            }
            View view44 = this.keyboardView;
            if (view44 != null) {
                view44.setTranslationY(0.0f);
            }
            View view45 = this.keyboardView;
            if (view45 != null) {
                view45.setAlpha(1.0f);
            }
            View view46 = this.keyboardView;
            if (view46 != null) {
                view46.setVisibility(0);
            }
            View view47 = this.keyboardView;
            cOUIPasswordDial = view47 instanceof COUIPasswordDial ? (COUIPasswordDial) view47 : null;
            if (cOUIPasswordDial != null) {
                cOUIPasswordDial.showExpandedImmediately();
            }
            View view48 = this.navigationView;
            if (view48 != null) {
                view48.setTranslationY(0.0f);
            }
            View view49 = this.navigationView;
            if (view49 != null) {
                view49.setAlpha(1.0f);
            }
            View view50 = this.navigationView;
            if (view50 != null) {
                view50.setVisibility(0);
            }
            View view51 = this.forgetPwdView;
            if (view51 != null) {
                view51.setAlpha(0.0f);
            }
            View view52 = this.forgetPwdView;
            if (view52 != null) {
                view52.setVisibility(4);
            }
            View view53 = this.showPwdView;
            if (view53 != null) {
                view53.setAlpha(0.0f);
            }
            View view54 = this.showPwdView;
            if (view54 != null) {
                view54.setVisibility(4);
            }
        } else {
            animateToOlock(oplusKsState2, false);
        }
        OnStateChangedListener onStateChangedListener3 = this.stateListener;
        if (onStateChangedListener3 != null) {
            ((OplusKeyguardInputViewController$switcher$2$1) onStateChangedListener3).onStateChangeFinish(oplusKsState2, oplusKsState);
        }
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public final void cancelAnimate() {
        AnimatorSet animatorSet = this.appearAnimatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.appearAnimatorSet = null;
        runAnimate(null);
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public final boolean isExecutingAppearAnim() {
        return this.isAppearingAnim;
    }

    public final void refreshBouncerOpenedFromImmersive() {
        boolean zIsImmersiveState = ((ILockScreenExtStateController) DependencyEx.sDependency.getDependency(ILockScreenExtStateController.class)).isImmersiveState();
        this.bouncerOpenedFromImmersive = zIsImmersiveState;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("refreshBouncerOpenedFromImmersive=", TAG, zIsImmersiveState);
    }

    public final void restorePasswordDialHeaderForBiometric() {
        View view;
        if ((this.keyboardView instanceof COUIPasswordDial) && (view = this.messageView) != null) {
            View viewFindViewWithTag = this.containerView.findViewWithTag(TAG_PASSWORD_UNLOCK_HEADER_REVEAL);
            if (viewFindViewWithTag == null) {
                Object parent = view.getParent();
                viewFindViewWithTag = parent instanceof View ? (View) parent : null;
                if (viewFindViewWithTag == null) {
                    return;
                }
            }
            View viewFindViewById = this.containerView.findViewById(R.id.password_unlock_panel);
            OplusKsBaseSwitchable$$ExternalSyntheticLambda0 oplusKsBaseSwitchable$$ExternalSyntheticLambda0 = new OplusKsBaseSwitchable$$ExternalSyntheticLambda0();
            oplusKsBaseSwitchable$$ExternalSyntheticLambda0.f$0 = viewFindViewById;
            oplusKsBaseSwitchable$$ExternalSyntheticLambda0.f$1 = viewFindViewWithTag;
            oplusKsBaseSwitchable$$ExternalSyntheticLambda0.f$2 = view;
            VarHandle.storeStoreFence();
            oplusKsBaseSwitchable$$ExternalSyntheticLambda0.invoke();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$restoreHeader = oplusKsBaseSwitchable$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            viewFindViewWithTag.post(anonymousClass1);
        }
    }

    public final void runAnimate(AnimatorSet animatorSet) {
        AnimatorSet animatorSet2 = this.currentAnimtor;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.currentAnimtor = animatorSet;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public void setOnStateListener(OnStateChangedListener onStateChangedListener) {
        this.stateListener = onStateChangedListener;
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public final void startAppearAnimator() throws Resources.NotFoundException {
        View view;
        View view2;
        this.isBouncerHiding = false;
        refreshBouncerOpenedFromImmersive();
        View view3 = this.backView;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        OplusKeyguardOlockView oplusKeyguardOlockView = this.olockView;
        if (oplusKeyguardOlockView != null) {
            oplusKeyguardOlockView.setVisibility(8);
        }
        float dimension = this.containerView.getResources().getDimension(R.dimen.kgd_security_container_appear_translation);
        ArrayList arrayList = new ArrayList();
        if (!OlockStateUtil.INSTANCE.getSafeModeEnable()) {
            AnimatorWrapper animatorWrapper = AnimatorWrapper.INSTANCE;
            arrayList.add(animatorWrapper.getTranslationYAnimator(this.containerView, new AnimationOption(dimension, 0.0f, 0L, 500L, INTERPOLATOR4)));
            arrayList.add(animatorWrapper.getAlphaAnimator(this.containerView, new AnimationOption(0.0f, 1.0f, 167L, 167L, ALPHA_INTERPOLATOR), false));
            this.containerView.setAlpha(0.0f);
        }
        View view4 = this.keyboardView;
        boolean z = (view4 instanceof COUINumericKeyboard) || (view4 instanceof COUILockPatternView);
        KgdLogUtil.i(TAG, "startAppearAnimator keyboardAnimationAlone: " + z + ", keyboardView: " + view4);
        if (z) {
            View view5 = this.keyboardView;
            AnimatorSet enterAnim = view5 instanceof COUINumericKeyboard ? ((COUINumericKeyboard) view5).getEnterAnim() : null;
            View view6 = this.keyboardView;
            if (view6 instanceof COUILockPatternView) {
                enterAnim = ((COUILockPatternView) view6).getEnterAnim();
            }
            if (enterAnim != null) {
                enterAnim.setStartDelay(100L);
                arrayList.add(enterAnim);
            }
        }
        float dimension2 = this.containerView.getResources().getDimension(R.dimen.kgd_security_child_appear_translation);
        View[] viewArr = {this.messageView, this.inputView, this.emergencyView, this.navigationView};
        for (int i = 0; i < 4; i++) {
            View view7 = viewArr[i];
            if (view7 != null && view7.getVisibility() == 0) {
                AnimatorWrapper animatorWrapper2 = AnimatorWrapper.INSTANCE;
                arrayList.add(animatorWrapper2.getTranslationYAnimator(view7, new AnimationOption(dimension2, 0.0f, 0L, 500L, INTERPOLATOR4)));
                arrayList.add(animatorWrapper2.getAlphaAnimator(view7, new AnimationOption(0.0f, 1.0f, 0L, 167L, ALPHA_INTERPOLATOR), false));
                view7.setAlpha(0.0f);
            }
        }
        if (!z && !OlockStateUtil.INSTANCE.getSafeModeEnable() && this.emergencyView != null && (view2 = this.keyboardView) != null) {
            view2.setVisibility(0);
            float dimension3 = this.containerView.getResources().getDimension(R.dimen.kgd_security_keyboard_appear_translation);
            AnimatorWrapper animatorWrapper3 = AnimatorWrapper.INSTANCE;
            arrayList.add(animatorWrapper3.getTranslationYAnimator(view2, new AnimationOption(dimension3, 0.0f, 0L, 250L, INTERPOLATOR2)));
            arrayList.add(animatorWrapper3.getAlphaAnimator(view2, new AnimationOption(0.0f, 1.0f, 0L, 250L, ALPHA_INTERPOLATOR), false));
            view2.setAlpha(0.0f);
        }
        if (OlockStateUtil.INSTANCE.getSafeModeEnable() && (view = this.olockInputTipsView) != null) {
            float dimension4 = this.containerView.getResources().getDimension(R.dimen.kgd_security_child_disappear_translation);
            AnimatorWrapper animatorWrapper4 = AnimatorWrapper.INSTANCE;
            arrayList.add(animatorWrapper4.getTranslationYAnimator(view, new AnimationOption(view.getTranslationY(), -dimension4, 0L, 333L, INTERPOLATOR3)));
            arrayList.add(animatorWrapper4.getAlphaAnimator(view, new AnimationOption(view.getAlpha(), 0.0f, 0L, 167L, ALPHA_INTERPOLATOR), true));
        }
        View view8 = this.olockInputTipsView;
        if (view8 != null) {
            view8.setAlpha(0.0f);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.addListener(new AnonymousClass4(animatorSet));
        AnimatorSet animatorSet2 = this.appearAnimatorSet;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.appearAnimatorSet = animatorSet;
        animatorSet.start();
    }

    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    public final void startAppearAnimatorForBiometric() {
        this.isBouncerHiding = false;
        refreshBouncerOpenedFromImmersive();
        OnStateChangedListener onStateChangedListener = this.stateListener;
        if (onStateChangedListener != null) {
            ((OplusKeyguardInputViewController$switcher$2$1) onStateChangedListener).onStateChangeStart(OplusKsState.STATE_NORMAL, OplusKsState.STATE_BIOMETRIC);
        }
        View view = this.keyboardView;
        COUIPasswordDial cOUIPasswordDial = view instanceof COUIPasswordDial ? (COUIPasswordDial) view : null;
        if (cOUIPasswordDial != null) {
            cOUIPasswordDial.collapseImmediate();
        }
        restorePasswordDialHeaderForBiometric();
        View view2 = this.messageView;
        if (view2 != null) {
            view2.setAlpha(0.0f);
        }
        View view3 = this.showPwdView;
        if (view3 != null) {
            view3.setAlpha(0.0f);
        }
        View view4 = this.inputView;
        if (view4 != null) {
            view4.setAlpha(0.0f);
        }
        View view5 = this.inputView;
        if (view5 != null) {
            view5.setVisibility(4);
        }
        View view6 = this.emergencyView;
        if (view6 != null) {
            view6.setTranslationY(0.0f);
        }
        View view7 = this.emergencyView;
        if (view7 != null) {
            view7.setAlpha(0.0f);
        }
        View view8 = this.emergencyView;
        if (view8 != null) {
            view8.setVisibility(4);
        }
        View view9 = this.keyboardView;
        if (view9 != null) {
            view9.setTranslationY(0.0f);
        }
        View view10 = this.keyboardView;
        if (view10 != null) {
            view10.setAlpha(0.0f);
        }
        View view11 = this.keyboardView;
        if (view11 != null) {
            view11.setVisibility(4);
        }
        View view12 = this.navigationView;
        if (view12 != null) {
            view12.setTranslationY(0.0f);
        }
        View view13 = this.navigationView;
        if (view13 != null) {
            view13.setAlpha(0.0f);
        }
        View view14 = this.navigationView;
        if (view14 != null) {
            view14.setVisibility(4);
        }
        View view15 = this.forgetPwdView;
        if (view15 != null) {
            view15.setAlpha(0.0f);
        }
        View view16 = this.forgetPwdView;
        if (view16 != null) {
            view16.setVisibility(4);
        }
        View view17 = this.showPwdView;
        if (view17 != null) {
            view17.setVisibility(0);
        }
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        COUISpringForce cOUISpringForce = new COUISpringForce();
        OplusKgdAnimParams.BouncerAnimation bouncerAnimation = OplusKgdAnimParams.BouncerAnimation.INSTANCE;
        cOUISpringForce.setBounce(bouncerAnimation.getBOUNCER_SCRIM_BIOMETRIC_MESSAGE().bounce());
        cOUISpringForce.setResponse(bouncerAnimation.getBOUNCER_SCRIM_BIOMETRIC_MESSAGE().response());
        cOUISpringAnimation.setMinimumVisibleChange(0.00390625f);
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setStartValue(0.0f);
        COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(new FloatValueHolder());
        COUISpringForce cOUISpringForce2 = new COUISpringForce();
        cOUISpringForce2.setBounce(bouncerAnimation.getBOUNCER_SCRIM_BIOMETRIC_SHOW_PASSWARD().bounce());
        cOUISpringForce2.setResponse(bouncerAnimation.getBOUNCER_SCRIM_BIOMETRIC_SHOW_PASSWARD().response());
        cOUISpringAnimation2.setMinimumVisibleChange(0.00390625f);
        cOUISpringAnimation2.setSpring(cOUISpringForce2);
        cOUISpringAnimation2.setStartValue(0.0f);
        OplusKsBaseSwitchable$applyToBiometric$1 oplusKsBaseSwitchable$applyToBiometric$1 = new OplusKsBaseSwitchable$applyToBiometric$1(2);
        oplusKsBaseSwitchable$applyToBiometric$1.this$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(oplusKsBaseSwitchable$applyToBiometric$1);
        OplusKsBaseSwitchable$applyToBiometric$1 oplusKsBaseSwitchable$applyToBiometric$12 = new OplusKsBaseSwitchable$applyToBiometric$1(3);
        oplusKsBaseSwitchable$applyToBiometric$12.this$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation2.addUpdateListener(oplusKsBaseSwitchable$applyToBiometric$12);
        cOUISpringAnimation.animateToFinalPosition(1.0f);
        cOUISpringAnimation2.animateToFinalPosition(1.0f);
        OnStateChangedListener onStateChangedListener2 = this.stateListener;
        if (onStateChangedListener2 != null) {
            ((OplusKeyguardInputViewController$switcher$2$1) onStateChangedListener2).onStateChangeFinish(OplusKsState.STATE_NORMAL, OplusKsState.STATE_BIOMETRIC);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x013a  */
    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startBouncerRetractAnimation(final java.lang.Runnable r21) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.security.anim.OplusKsBaseSwitchable.startBouncerRetractAnimation(java.lang.Runnable):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x017e  */
    @Override // com.oplus.keyguard.security.anim.OplusKsSwitchable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startDisappearAnimation(java.lang.Runnable r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.security.anim.OplusKsBaseSwitchable.startDisappearAnimation(java.lang.Runnable):void");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.anim.OplusKsBaseSwitchable$startAppearAnimator$4, reason: invalid class name */
    public final class AnonymousClass4 extends AnimatorListenerAdapter {
        public final /* synthetic */ Object $animatorSet;
        public final /* synthetic */ int $r8$classId = 0;

        public AnonymousClass4(AnimatorSet animatorSet) {
            this.$animatorSet = animatorSet;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    OplusKsBaseSwitchable oplusKsBaseSwitchable = OplusKsBaseSwitchable.this;
                    oplusKsBaseSwitchable.isAppearingAnim = false;
                    oplusKsBaseSwitchable.oplusGcSupressionExt.callGcDesupression(3);
                    break;
                default:
                    super.onAnimationCancel(animator);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    OplusKsBaseSwitchable oplusKsBaseSwitchable = OplusKsBaseSwitchable.this;
                    oplusKsBaseSwitchable.isAppearingAnim = false;
                    oplusKsBaseSwitchable.oplusGcSupressionExt.callGcDesupression(3);
                    break;
                default:
                    KgdLogUtil.i(OplusKsBaseSwitchable.TAG, "startDisappearAnimation onAnimationEnd finishRunnable:" + ((Runnable) this.$animatorSet));
                    if (OplusKsBaseSwitchable.this.keyboardView instanceof COUIPasswordDial) {
                        ((COUIPasswordDial) OplusKsBaseSwitchable.this.keyboardView).setVisibility(4);
                    }
                    Runnable runnable = (Runnable) this.$animatorSet;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                    break;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z) {
            switch (this.$r8$classId) {
                case 0:
                    OplusKsBaseSwitchable oplusKsBaseSwitchable = OplusKsBaseSwitchable.this;
                    oplusKsBaseSwitchable.isAppearingAnim = true;
                    oplusKsBaseSwitchable.oplusGcSupressionExt.callGcSupression(3, (int) ((AnimatorSet) this.$animatorSet).getTotalDuration());
                    break;
                default:
                    super.onAnimationStart(animator, z);
                    break;
            }
        }

        public AnonymousClass4(Runnable runnable, OplusKsBaseSwitchable oplusKsBaseSwitchable) {
            this.$animatorSet = runnable;
            OplusKsBaseSwitchable.this = oplusKsBaseSwitchable;
        }
    }

    public OplusKsBaseSwitchable(View view, View view2, View view3, View view4, View view5, View view6, View view7, View view8, View view9, OnStateChangedListener onStateChangedListener, View view10, OplusKeyguardOlockView oplusKeyguardOlockView, View view11, View view12, View view13) {
        this.containerView = view;
        this.messageView = view2;
        this.inputView = view3;
        this.emergencyView = view4;
        this.keyboardView = view5;
        this.navigationView = view6;
        this.forgetPwdView = view7;
        this.showPwdView = view8;
        this.resetButtonView = view9;
        this.stateListener = onStateChangedListener;
        this.backView = view10;
        this.olockView = oplusKeyguardOlockView;
        this.olockInputTipsView = view11;
        this.olockForgetHelpButton = view12;
        this.secureLockDeviceTipsView = view13;
        this.oplusGcSupressionExt = (IOplusGcSupressionExt) ExtLoader.create(IOplusGcSupressionExt.class);
    }
}
