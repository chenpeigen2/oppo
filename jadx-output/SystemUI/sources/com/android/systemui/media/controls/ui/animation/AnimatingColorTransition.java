package com.android.systemui.media.controls.ui.animation;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.monet.ColorScheme;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class AnimatingColorTransition implements ValueAnimator.AnimatorUpdateListener, ColorTransition {
    private final Function1 applyColor;
    public int currentColor;
    public final int defaultColor;
    private final Function1 extractColor;
    public int sourceColor;
    public int targetColor;
    private final ArgbEvaluator argbEvaluator = new ArgbEvaluator();
    private final ValueAnimator valueAnimator = buildAnimator();

    public AnimatingColorTransition(int i, Function1 function1, Function1 function12) {
        this.defaultColor = i;
        this.extractColor = function1;
        this.applyColor = function12;
        this.sourceColor = i;
        this.currentColor = i;
        this.targetColor = i;
        function12.invoke(Integer.valueOf(i));
    }

    @VisibleForTesting
    public ValueAnimator buildAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(333L);
        valueAnimatorOfFloat.addUpdateListener(this);
        return valueAnimatorOfFloat;
    }

    public final int getCurrentColor() {
        return this.currentColor;
    }

    public final int getSourceColor() {
        return this.sourceColor;
    }

    public final int getTargetColor() {
        return this.targetColor;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) this.argbEvaluator.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(this.sourceColor), Integer.valueOf(this.targetColor))).intValue();
        this.currentColor = iIntValue;
        this.applyColor.invoke(Integer.valueOf(iIntValue));
    }

    public final void setCurrentColor(int i) {
        this.currentColor = i;
    }

    public final void setSourceColor(int i) {
        this.sourceColor = i;
    }

    public final void setTargetColor(int i) {
        this.targetColor = i;
    }

    @Override // com.android.systemui.media.controls.ui.animation.ColorTransition
    public boolean updateColorScheme(ColorScheme colorScheme) {
        int iIntValue = colorScheme == null ? this.defaultColor : ((Number) this.extractColor.invoke(colorScheme)).intValue();
        if (iIntValue == this.targetColor) {
            return false;
        }
        this.sourceColor = this.currentColor;
        this.targetColor = iIntValue;
        this.valueAnimator.cancel();
        this.valueAnimator.start();
        return true;
    }
}
