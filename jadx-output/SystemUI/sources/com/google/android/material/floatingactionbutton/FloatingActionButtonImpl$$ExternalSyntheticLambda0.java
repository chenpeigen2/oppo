package com.google.android.material.floatingactionbutton;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.google.android.material.animation.AnimationUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FloatingActionButtonImpl$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ FloatingActionButtonImpl f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ Matrix f$8;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        FloatingActionButtonImpl floatingActionButtonImpl = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        float f3 = this.f$3;
        float f4 = this.f$4;
        float f5 = this.f$5;
        float f6 = this.f$6;
        float f7 = this.f$7;
        Matrix matrix = this.f$8;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        FloatingActionButton floatingActionButton = floatingActionButtonImpl.view;
        floatingActionButton.setAlpha(AnimationUtils.lerp(f, f2, 0.0f, 0.2f, fFloatValue));
        floatingActionButton.setScaleX(AnimationUtils.lerp(f3, f4, fFloatValue));
        floatingActionButton.setScaleY(AnimationUtils.lerp(f5, f4, fFloatValue));
        floatingActionButtonImpl.imageMatrixScale = AnimationUtils.lerp(f6, f7, fFloatValue);
        floatingActionButtonImpl.calculateImageMatrixFromScale(AnimationUtils.lerp(f6, f7, fFloatValue), matrix);
        floatingActionButton.setImageMatrix(matrix);
    }
}
