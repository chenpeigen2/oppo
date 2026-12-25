package com.coui.appcompat.passworddial.material;

import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyPressLightParamsHolder;
import com.coui.iola.SpringData;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialKeyPressLightAnimator {
    private static final Companion Companion = new Companion();
    private final FloatValueHolder factorHolder = new FloatValueHolder(0.0f);
    private COUISpringAnimation factorSpring;
    private final Function1 onFactorChanged;
    private final Function0 onSettledAtZero;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$wcYugnHbWiOJl_2_-DVIwo2pA7I, reason: not valid java name */
    public static void m8915$r8$lambda$wcYugnHbWiOJl_2_DVIwo2pA7I(PasswordDialKeyPressLightAnimator passwordDialKeyPressLightAnimator, boolean z, float f) {
        if (z || f > 0.001f) {
            return;
        }
        passwordDialKeyPressLightAnimator.onSettledAtZero.invoke();
    }

    public PasswordDialKeyPressLightAnimator(Function1 function1, Function0 function0) {
        this.onFactorChanged = function1;
        this.onSettledAtZero = function0;
    }

    public final void animateTo(float f, SpringData springData) {
        if (this.factorSpring == null) {
            COUISpringForce cOUISpringForce = new COUISpringForce();
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this.factorHolder);
            cOUISpringAnimation.setSpring(cOUISpringForce);
            PasswordDialKeyPressLightAnimator$$ExternalSyntheticLambda0 passwordDialKeyPressLightAnimator$$ExternalSyntheticLambda0 = new PasswordDialKeyPressLightAnimator$$ExternalSyntheticLambda0();
            passwordDialKeyPressLightAnimator$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addUpdateListener(passwordDialKeyPressLightAnimator$$ExternalSyntheticLambda0);
            PasswordDialKeyPressLightAnimator$$ExternalSyntheticLambda1 passwordDialKeyPressLightAnimator$$ExternalSyntheticLambda1 = new PasswordDialKeyPressLightAnimator$$ExternalSyntheticLambda1();
            passwordDialKeyPressLightAnimator$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addEndListener(passwordDialKeyPressLightAnimator$$ExternalSyntheticLambda1);
            this.factorSpring = cOUISpringAnimation;
        }
        COUISpringAnimation cOUISpringAnimation2 = this.factorSpring;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.setMinimumVisibleChange(PasswordDialKeyPressLightParamsHolder.INSTANCE.get().getPressFactorMinVisibleChange());
            COUISpringForce spring = cOUISpringAnimation2.getSpring();
            if (spring == null) {
                spring = new COUISpringForce();
                cOUISpringAnimation2.setSpring(spring);
            }
            spring.setBounce(springData.getBounce());
            spring.setResponse(springData.getResponse());
        }
        COUISpringAnimation cOUISpringAnimation3 = this.factorSpring;
        if (cOUISpringAnimation3 != null) {
            cOUISpringAnimation3.animateToFinalPosition(f);
        }
    }

    public final void cancel() {
        COUISpringAnimation cOUISpringAnimation = this.factorSpring;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        this.factorHolder.setValue(0.0f);
        this.onFactorChanged.invoke(Float.valueOf(0.0f));
        this.onSettledAtZero.invoke();
    }

    public final float currentFactor() {
        return RangesKt___RangesKt.coerceIn(this.factorHolder.getValue(), 0.0f, 1.0f);
    }

    public final void snapTo() {
        COUISpringAnimation cOUISpringAnimation = this.factorSpring;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        float fCoerceIn = RangesKt___RangesKt.coerceIn(0.0f, 0.0f, 1.0f);
        this.factorHolder.setValue(fCoerceIn);
        this.onFactorChanged.invoke(Float.valueOf(fCoerceIn));
        if (fCoerceIn <= 0.001f) {
            this.onSettledAtZero.invoke();
        }
    }
}
