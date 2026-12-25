package com.google.android.material.search;

import android.animation.ValueAnimator;
import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SearchViewAnimationHelper$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SearchViewAnimationHelper f$0;
    public /* synthetic */ Rect f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SearchViewAnimationHelper searchViewAnimationHelper = this.f$0;
        Rect rect = this.f$1;
        rect.right = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        searchViewAnimationHelper.editText.setClipBounds(rect);
    }
}
