package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import com.google.android.material.shape.MaterialShapeDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AppBarLayout$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ AppBarLayout f$0;
    public /* synthetic */ ColorStateList f$1;
    public /* synthetic */ MaterialShapeDrawable f$2;
    public /* synthetic */ Integer f$3;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.lambda$initializeLiftOnScrollWithColor$0(this.f$1, this.f$2, this.f$3, valueAnimator);
    }
}
