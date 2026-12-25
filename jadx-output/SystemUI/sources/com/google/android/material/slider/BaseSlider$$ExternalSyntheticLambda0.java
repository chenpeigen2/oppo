package com.google.android.material.slider;

import android.animation.ValueAnimator;
import com.google.android.material.tooltip.TooltipDrawable;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BaseSlider$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ BaseSlider f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        BaseSlider baseSlider = this.f$0;
        int i = BaseSlider.$r8$clinit;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        Iterator it = baseSlider.labels.iterator();
        while (it.hasNext()) {
            ((TooltipDrawable) it.next()).setRevealFraction(fFloatValue);
        }
        baseSlider.postInvalidateOnAnimation();
    }
}
