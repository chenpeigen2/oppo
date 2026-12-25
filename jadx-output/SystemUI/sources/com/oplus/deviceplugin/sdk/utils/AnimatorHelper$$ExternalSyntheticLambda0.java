package com.oplus.deviceplugin.sdk.utils;

import android.animation.ValueAnimator;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AnimatorHelper$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Number number;
        int i = this.$r8$classId;
        Function1 function1 = this.f$0;
        switch (i) {
            case 0:
                Object animatedValue = valueAnimator.getAnimatedValue();
                number = animatedValue instanceof Integer ? (Integer) animatedValue : null;
                if (number != null) {
                    function1.invoke(Integer.valueOf(number.intValue()));
                    break;
                }
                break;
            case 1:
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                number = animatedValue2 instanceof Float ? (Float) animatedValue2 : null;
                if (number != null) {
                    function1.invoke(Integer.valueOf(MathKt.roundToInt(number.floatValue())));
                    break;
                }
                break;
            case 2:
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                number = animatedValue3 instanceof Float ? (Float) animatedValue3 : null;
                if (number != null) {
                    function1.invoke(Float.valueOf(number.floatValue()));
                    break;
                }
                break;
            case 3:
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                number = animatedValue4 instanceof Float ? (Float) animatedValue4 : null;
                if (number != null) {
                    function1.invoke(Float.valueOf(number.floatValue()));
                    break;
                }
                break;
            case 4:
                Object animatedValue5 = valueAnimator.getAnimatedValue();
                number = animatedValue5 instanceof Float ? (Float) animatedValue5 : null;
                if (number != null) {
                    function1.invoke(Integer.valueOf(MathKt.roundToInt(number.floatValue())));
                    break;
                }
                break;
            case 5:
                Object animatedValue6 = valueAnimator.getAnimatedValue();
                number = animatedValue6 instanceof Integer ? (Integer) animatedValue6 : null;
                if (number != null) {
                    function1.invoke(Integer.valueOf(number.intValue()));
                    break;
                }
                break;
            case 6:
                Object animatedValue7 = valueAnimator.getAnimatedValue();
                number = animatedValue7 instanceof Float ? (Float) animatedValue7 : null;
                if (number != null) {
                    function1.invoke(Float.valueOf(number.floatValue()));
                    break;
                }
                break;
            case 7:
                Object animatedValue8 = valueAnimator.getAnimatedValue();
                number = animatedValue8 instanceof Float ? (Float) animatedValue8 : null;
                if (number != null) {
                    function1.invoke(Float.valueOf(number.floatValue()));
                    break;
                }
                break;
            case 8:
                Object animatedValue9 = valueAnimator.getAnimatedValue();
                number = animatedValue9 instanceof Float ? (Float) animatedValue9 : null;
                if (number != null) {
                    function1.invoke(Float.valueOf(number.floatValue()));
                    break;
                }
                break;
            case 9:
                Object animatedValue10 = valueAnimator.getAnimatedValue();
                number = animatedValue10 instanceof Float ? (Float) animatedValue10 : null;
                if (number != null) {
                    function1.invoke(Float.valueOf(number.floatValue()));
                    break;
                }
                break;
            case 10:
                Object animatedValue11 = valueAnimator.getAnimatedValue();
                number = animatedValue11 instanceof Integer ? (Integer) animatedValue11 : null;
                if (number != null) {
                    function1.invoke(Integer.valueOf(number.intValue()));
                    break;
                }
                break;
            case 11:
                Object animatedValue12 = valueAnimator.getAnimatedValue();
                number = animatedValue12 instanceof Float ? (Float) animatedValue12 : null;
                if (number != null) {
                    function1.invoke(Float.valueOf(number.floatValue()));
                    break;
                }
                break;
            case 12:
                Object animatedValue13 = valueAnimator.getAnimatedValue();
                number = animatedValue13 instanceof Float ? (Float) animatedValue13 : null;
                if (number != null) {
                    function1.invoke(Float.valueOf(number.floatValue()));
                    break;
                }
                break;
            case 13:
                Object animatedValue14 = valueAnimator.getAnimatedValue();
                number = animatedValue14 instanceof Float ? (Float) animatedValue14 : null;
                if (number != null) {
                    function1.invoke(Float.valueOf(number.floatValue()));
                    break;
                }
                break;
            case 14:
                Object animatedValue15 = valueAnimator.getAnimatedValue();
                number = animatedValue15 instanceof Float ? (Float) animatedValue15 : null;
                if (number != null) {
                    function1.invoke(Float.valueOf(number.floatValue()));
                    break;
                }
                break;
            case 15:
                if (valueAnimator.getCurrentPlayTime() >= 100) {
                    Object animatedValue16 = valueAnimator.getAnimatedValue();
                    number = animatedValue16 instanceof Float ? (Float) animatedValue16 : null;
                    if (number != null) {
                        function1.invoke(Float.valueOf(number.floatValue()));
                        break;
                    }
                }
                break;
            case 16:
                Object animatedValue17 = valueAnimator.getAnimatedValue();
                number = animatedValue17 instanceof Float ? (Float) animatedValue17 : null;
                if (number != null) {
                    function1.invoke(Float.valueOf(number.floatValue()));
                    break;
                }
                break;
            default:
                Object animatedValue18 = valueAnimator.getAnimatedValue();
                number = animatedValue18 instanceof Float ? (Float) animatedValue18 : null;
                if (number != null) {
                    function1.invoke(Float.valueOf(number.floatValue()));
                    break;
                }
                break;
        }
    }
}
