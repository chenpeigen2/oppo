package com.coui.appcompat.searchview;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUISearchViewAnimate$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ COUISearchViewAnimate f$0;

    public /* synthetic */ COUISearchViewAnimate$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        COUISearchViewAnimate cOUISearchViewAnimate = this.f$0;
        switch (i) {
            case 0:
                String[] strArr = COUISearchViewAnimate.TYPE_NAME;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (cOUISearchViewAnimate.mSearchViewType == 0) {
                    int i2 = (int) (fFloatValue * (cOUISearchViewAnimate.mStartY - cOUISearchViewAnimate.mExtraY));
                    ((ViewGroup.MarginLayoutParams) cOUISearchViewAnimate.getLayoutParams()).topMargin -= i2 - cOUISearchViewAnimate.mTopOffset;
                    cOUISearchViewAnimate.requestLayout();
                    cOUISearchViewAnimate.mTopOffset = i2;
                    break;
                }
                break;
            default:
                COUISearchViewAnimate.$r8$lambda$Tgk4gpCZsHWap8v0Tg1oCQ89pR4(cOUISearchViewAnimate, valueAnimator);
                break;
        }
    }
}
