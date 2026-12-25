package com.android.systemui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FaceScanningOverlay$faceScanningRimAnimator$1$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ FaceScanningOverlay this$0;

    public /* synthetic */ FaceScanningOverlay$faceScanningRimAnimator$1$1(FaceScanningOverlay faceScanningOverlay, int i) {
        this.$r8$classId = i;
        this.this$0 = faceScanningOverlay;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.rimAnimator = null;
                FaceScanningOverlay faceScanningOverlay = this.this$0;
                if (!faceScanningOverlay.showScanningAnim) {
                    faceScanningOverlay.requestLayout();
                    break;
                }
                break;
            case 1:
                FaceScanningOverlay faceScanningOverlay2 = this.this$0;
                if (!faceScanningOverlay2.showScanningAnim) {
                    FaceScanningOverlay.access$hide(faceScanningOverlay2);
                    break;
                }
                break;
            case 2:
                FaceScanningOverlay faceScanningOverlay3 = this.this$0;
                faceScanningOverlay3.rimProgress = 0.5f;
                faceScanningOverlay3.invalidate();
                break;
            default:
                this.this$0.rimPaint.setAlpha(255);
                this.this$0.invalidate();
                break;
        }
    }
}
