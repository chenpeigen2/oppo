package com.android.wm.shell.pip2.tv;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TvPipTransition$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TvPipTransition f$0;

    public /* synthetic */ TvPipTransition$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        TvPipTransition tvPipTransition = this.f$0;
        switch (i) {
            case 0:
                tvPipTransition.lambda$startExpandAnimation$3(valueAnimator);
                break;
            default:
                tvPipTransition.lambda$startRemoveAnimation$7(valueAnimator);
                break;
        }
    }
}
