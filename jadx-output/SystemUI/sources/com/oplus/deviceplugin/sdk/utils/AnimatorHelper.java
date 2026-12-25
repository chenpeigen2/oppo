package com.oplus.deviceplugin.sdk.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AnimatorHelper {
    public static final AnimatorHelper INSTANCE = new AnimatorHelper();
    private static final COUIMoveEaseInterpolator moveEaseInterpolator = new COUIMoveEaseInterpolator();
    private static final COUIEaseInterpolator easeInterpolator = new COUIEaseInterpolator();

    public final ValueAnimator getCardItemBackgroundAnimator(int i, final int i2, final Function1 function1, final Function0 function0, final Function0 function02) {
        ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(i, i2);
        valueAnimatorOfArgb.setDuration(400L);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(0);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfArgb.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfArgb.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getCardItemBackgroundAnimator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function1.invoke(Integer.valueOf(i2));
                function02.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                function02.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                function0.invoke();
            }
        });
        return valueAnimatorOfArgb;
    }

    public final ValueAnimator getHideChargingAlphaAnimator(final Function0 function0, Function1 function1) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(easeInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(9);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getHideChargingAlphaAnimator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function0.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                function0.invoke();
            }
        });
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator getHideChargingScaleAnimator(final Function0 function0, Function1 function1) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(moveEaseInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(14);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getHideChargingScaleAnimator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function0.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                function0.invoke();
            }
        });
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator getHideHorizontalProgressAnimator(final Function0 function0, Function1 function1) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(easeInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(11);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getHideHorizontalProgressAnimator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function0.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                function0.invoke();
            }
        });
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator getHideProgressAnimator(final Function0 function0, final Function1 function1) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(easeInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(3);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getHideProgressAnimator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function1.invoke(Float.valueOf(0.0f));
                function0.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                function0.invoke();
            }
        });
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator getShowChargingAlphaAnimation(Function1 function1, final Function0 function0) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(450L);
        valueAnimatorOfFloat.setInterpolator(easeInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(13);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getShowChargingAlphaAnimation.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function0.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                function0.invoke();
            }
        });
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator getShowChargingScaleAnimation(final Function0 function0, final Function1 function1) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(450L);
        valueAnimatorOfFloat.setInterpolator(moveEaseInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(17);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getShowChargingScaleAnimation.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function0.invoke();
                function1.invoke(Float.valueOf(1.0f));
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                function0.invoke();
            }
        });
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator getShowHorizontalProgressAnimator(int i, final Function0 function0, Function1 function1, final Function0 function02) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, i);
        valueAnimatorOfFloat.setDuration(600L);
        valueAnimatorOfFloat.setInterpolator(moveEaseInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(4);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getShowHorizontalProgressAnimator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function02.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                function02.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                function0.invoke();
            }
        });
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator getShowProgressAnimation(int i, final Function0 function0, Function1 function1, final Function0 function02) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, i);
        valueAnimatorOfFloat.setDuration(600L);
        valueAnimatorOfFloat.setInterpolator(moveEaseInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(1);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getShowProgressAnimation.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function02.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                function02.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                function0.invoke();
            }
        });
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator getSubTitleShowAnimator(final Function0 function0, final Function1 function1) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setStartDelay(100L);
        valueAnimatorOfFloat.setInterpolator(easeInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(6);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getSubTitleShowAnimator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function1.invoke(Float.valueOf(1.0f));
                function0.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                function0.invoke();
            }
        });
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator getSwitchHideDrawableAlphaAnimator(Function1 function1) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(moveEaseInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(7);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator getSwitchHideDrawableScaleAnimator(Function1 function1) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(moveEaseInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(12);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator getSwitchHorizontalProgressAnimator(int i, int i2, final Function0 function0, Function1 function1, final Function0 function02) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(400L);
        valueAnimatorOfInt.setInterpolator(moveEaseInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(10);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getSwitchHorizontalProgressAnimator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function02.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                function02.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                function0.invoke();
            }
        });
        return valueAnimatorOfInt;
    }

    public final ValueAnimator getSwitchProgressAnimation(int i, int i2, Function1 function1, final Function0 function0) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(400L);
        valueAnimatorOfInt.setInterpolator(moveEaseInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(5);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getSwitchProgressAnimation.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function0.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                function0.invoke();
            }
        });
        return valueAnimatorOfInt;
    }

    public final ValueAnimator getSwitchShowDrawableAlphaAnimator(final Function0 function0, final Function1 function1) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setStartDelay(200L);
        valueAnimatorOfFloat.setInterpolator(moveEaseInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(16);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getSwitchShowDrawableAlphaAnimator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function1.invoke(Float.valueOf(1.0f));
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                function0.invoke();
            }
        });
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator getSwitchShowDrawableScaleAnimator(final Function1 function1) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setStartDelay(100L);
        valueAnimatorOfFloat.setInterpolator(moveEaseInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(15);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getSwitchShowDrawableScaleAnimator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function1.invoke(Float.valueOf(1.0f));
            }
        });
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator getTypeIconShowAlphaAnimator(Function1 function1, final Function0 function0) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(450L);
        valueAnimatorOfFloat.setInterpolator(easeInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(8);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getTypeIconShowAlphaAnimator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function0.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                function0.invoke();
            }
        });
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator getTypeIconShowScaleAnimator(Function1 function1, final Function0 function0, final Function0 function02) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(450L);
        valueAnimatorOfFloat.setInterpolator(moveEaseInterpolator);
        AnimatorHelper$$ExternalSyntheticLambda0 animatorHelper$$ExternalSyntheticLambda0 = new AnimatorHelper$$ExternalSyntheticLambda0(2);
        animatorHelper$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(animatorHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.deviceplugin.sdk.utils.AnimatorHelper.getTypeIconShowScaleAnimator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                function02.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                function02.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                function0.invoke();
            }
        });
        return valueAnimatorOfFloat;
    }
}
