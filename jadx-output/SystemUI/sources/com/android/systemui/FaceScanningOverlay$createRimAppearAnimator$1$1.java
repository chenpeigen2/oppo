package com.android.systemui;

import android.animation.ValueAnimator;
import com.android.systemui.FaceScanningOverlay;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FaceScanningOverlay$createRimAppearAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FaceScanningOverlay $tmp0;

    public /* synthetic */ FaceScanningOverlay$createRimAppearAnimator$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                FaceScanningOverlay faceScanningOverlay = this.$tmp0;
                FaceScanningOverlay.Companion companion = FaceScanningOverlay.Companion;
                faceScanningOverlay.rimProgress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                faceScanningOverlay.invalidate();
                break;
            case 1:
                FaceScanningOverlay faceScanningOverlay2 = this.$tmp0;
                FaceScanningOverlay.Companion companion2 = FaceScanningOverlay.Companion;
                faceScanningOverlay2.setCameraProtectionProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                faceScanningOverlay2.invalidate();
                break;
            case 2:
                FaceScanningOverlay faceScanningOverlay3 = this.$tmp0;
                FaceScanningOverlay.Companion companion3 = FaceScanningOverlay.Companion;
                faceScanningOverlay3.rimProgress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                faceScanningOverlay3.invalidate();
                break;
            default:
                FaceScanningOverlay.access$updateRimAlpha(this.$tmp0, valueAnimator);
                break;
        }
    }
}
