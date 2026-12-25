package com.android.systemui.screenshot.scroll;

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LongScreenshotActivity$$ExternalSyntheticLambda10 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ View f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ View f$2;
    public /* synthetic */ View f$3;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view = this.f$0;
        View view2 = this.f$1;
        View view3 = this.f$2;
        View view4 = this.f$3;
        int i = LongScreenshotActivity.$r8$clinit;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.setAlpha(fFloatValue);
        view2.setAlpha(fFloatValue);
        view3.setAlpha(fFloatValue);
        view4.setAlpha(fFloatValue);
    }
}
