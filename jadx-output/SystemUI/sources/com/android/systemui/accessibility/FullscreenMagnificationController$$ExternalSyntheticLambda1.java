package com.android.systemui.accessibility;

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FullscreenMagnificationController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullscreenMagnificationController f$0;

    public /* synthetic */ FullscreenMagnificationController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        FullscreenMagnificationController fullscreenMagnificationController = this.f$0;
        switch (i) {
            case 0:
                ValueAnimator valueAnimator = fullscreenMagnificationController.mShowHideBorderAnimator;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (fullscreenMagnificationController.isActivated()) {
                    fullscreenMagnificationController.mFullscreenBorder.setAlpha(0.0f);
                    break;
                }
                break;
            case 1:
                ValueAnimator valueAnimator2 = fullscreenMagnificationController.mShowHideBorderAnimator;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                if (fullscreenMagnificationController.isActivated()) {
                    ValueAnimator valueAnimatorCreateShowTargetAnimator = fullscreenMagnificationController.createShowTargetAnimator(fullscreenMagnificationController.mFullscreenBorder);
                    fullscreenMagnificationController.mShowHideBorderAnimator = valueAnimatorCreateShowTargetAnimator;
                    valueAnimatorCreateShowTargetAnimator.start();
                    break;
                }
                break;
            case 2:
                View view = fullscreenMagnificationController.mFullscreenBorder;
                if (view != null) {
                    view.setAlpha(0.0f);
                    break;
                }
                break;
            default:
                fullscreenMagnificationController.applyCornerRadiusToBorder();
                break;
        }
    }
}
