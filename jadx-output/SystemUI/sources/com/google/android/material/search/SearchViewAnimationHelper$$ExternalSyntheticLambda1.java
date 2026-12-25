package com.google.android.material.search;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.google.android.material.animation.AnimationUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SearchViewAnimationHelper$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SearchViewAnimationHelper f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float[] f$2;
    public /* synthetic */ Rect f$3;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SearchViewAnimationHelper searchViewAnimationHelper = this.f$0;
        float f = this.f$1;
        float[] fArr = this.f$2;
        Rect rect = this.f$3;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        searchViewAnimationHelper.rootView.updateClipBoundsAndCornerRadii(rect, new float[]{AnimationUtils.lerp(f, fArr[0], animatedFraction), AnimationUtils.lerp(f, fArr[1], animatedFraction), AnimationUtils.lerp(f, fArr[2], animatedFraction), AnimationUtils.lerp(f, fArr[3], animatedFraction), AnimationUtils.lerp(f, fArr[4], animatedFraction), AnimationUtils.lerp(f, fArr[5], animatedFraction), AnimationUtils.lerp(f, fArr[6], animatedFraction), AnimationUtils.lerp(f, fArr[7], animatedFraction)});
    }
}
