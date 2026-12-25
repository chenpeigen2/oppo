package com.google.android.material.sidesheet;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.animation.AnimationUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SideSheetBehavior$$ExternalSyntheticLambda2 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SideSheetBehavior f$0;
    public /* synthetic */ ViewGroup.MarginLayoutParams f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ View f$3;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SideSheetBehavior sideSheetBehavior = this.f$0;
        ViewGroup.MarginLayoutParams marginLayoutParams = this.f$1;
        int i = this.f$2;
        View view = this.f$3;
        sideSheetBehavior.sheetDelegate.updateCoplanarSiblingAdjacentMargin(marginLayoutParams, AnimationUtils.lerp(valueAnimator.getAnimatedFraction(), i, 0));
        view.requestLayout();
    }
}
