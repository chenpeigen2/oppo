package com.google.android.setupdesign.view;

import android.animation.ValueAnimator;
import com.google.android.setupdesign.ToolTipBlobDrawable;
import com.google.android.setupdesign.view.ToolTipOverlayView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ToolTipOverlayView$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ToolTipBlobDrawable f$0;

    public /* synthetic */ ToolTipOverlayView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        ToolTipBlobDrawable toolTipBlobDrawable = this.f$0;
        switch (i) {
            case 0:
                ToolTipOverlayView.Companion companion = ToolTipOverlayView.Companion;
                toolTipBlobDrawable.setBlobScale(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ToolTipOverlayView.Companion companion2 = ToolTipOverlayView.Companion;
                toolTipBlobDrawable.setBlobScale(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
