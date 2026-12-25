package com.oplus.systemui.biometrics.finger.udfps;

import android.animation.ValueAnimator;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnScreenFingerprintUiMech$startFingerprintColorGradientsAnim$1$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        OnScreenFingerprintUiMech.Companion companion = OnScreenFingerprintUiMech.Companion;
        onScreenFingerprintUiMech.updateFpColor(iIntValue);
    }
}
