package com.coui.appcompat.passworddial.material;

import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.passworddial.olivelink.PasswordDialIconKeyMaterialParamsHolder;
import com.coui.iola.SpringData;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialIconKeyAlphaAnimator {
    private static final Companion Companion = new Companion();
    private final FloatValueHolder factorHolder = new FloatValueHolder(0.0f);
    private COUISpringAnimation factorSpring;
    private final Function1 onFactorChanged;
    private final Function0 onSettledAtZero;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$_g8-h7zmsPyqVqT0CtBsrS66hDU, reason: not valid java name */
    public static void m8913$r8$lambda$_g8h7zmsPyqVqT0CtBsrS66hDU(PasswordDialIconKeyAlphaAnimator passwordDialIconKeyAlphaAnimator, boolean z, float f) {
        if (z || f > 0.001f) {
            return;
        }
        passwordDialIconKeyAlphaAnimator.onSettledAtZero.invoke();
    }

    public PasswordDialIconKeyAlphaAnimator(Function1 function1, Function0 function0) {
        this.onFactorChanged = function1;
        this.onSettledAtZero = function0;
    }

    public final void animateTo(float f, SpringData springData) {
        if (this.factorSpring == null) {
            COUISpringForce cOUISpringForce = new COUISpringForce();
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this.factorHolder);
            cOUISpringAnimation.setSpring(cOUISpringForce);
            PasswordDialIconKeyAlphaAnimator$$ExternalSyntheticLambda0 passwordDialIconKeyAlphaAnimator$$ExternalSyntheticLambda0 = new PasswordDialIconKeyAlphaAnimator$$ExternalSyntheticLambda0();
            passwordDialIconKeyAlphaAnimator$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addUpdateListener(passwordDialIconKeyAlphaAnimator$$ExternalSyntheticLambda0);
            PasswordDialIconKeyAlphaAnimator$$ExternalSyntheticLambda1 passwordDialIconKeyAlphaAnimator$$ExternalSyntheticLambda1 = new PasswordDialIconKeyAlphaAnimator$$ExternalSyntheticLambda1();
            passwordDialIconKeyAlphaAnimator$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addEndListener(passwordDialIconKeyAlphaAnimator$$ExternalSyntheticLambda1);
            this.factorSpring = cOUISpringAnimation;
        }
        COUISpringAnimation cOUISpringAnimation2 = this.factorSpring;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.setMinimumVisibleChange(PasswordDialIconKeyMaterialParamsHolder.INSTANCE.get().getAlphaMinVisibleChange());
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

    public final void snapTo(float f) {
        COUISpringAnimation cOUISpringAnimation = this.factorSpring;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        this.factorHolder.setValue(fCoerceIn);
        this.onFactorChanged.invoke(Float.valueOf(fCoerceIn));
        if (fCoerceIn <= 0.001f) {
            this.onSettledAtZero.invoke();
        }
    }
}
