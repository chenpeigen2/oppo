package com.coui.appcompat.panel;

import android.animation.ValueAnimator;
import com.oplus.dynamicframerate.AnimationVelocityCalculator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIBottomSheetDialog$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ COUIBottomSheetDialog f$0;
    public /* synthetic */ AnimationVelocityCalculator f$1;
    public /* synthetic */ ValueAnimator f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.lambda$setFrameRate$0(this.f$1, this.f$2, valueAnimator);
    }
}
