package com.oplus.systemui.biometrics.finger.udfps;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnScreenFingerprintUiMech$startFingerprintColorGradientsAnim$1 implements Runnable {
    public /* synthetic */ int $end;
    public /* synthetic */ int $start;
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        OnScreenFingerprintUiMech.Companion companion = OnScreenFingerprintUiMech.Companion;
        OnScreenFingerprintUiMech.AnonymousClass1 anonymousClass1 = new OnScreenFingerprintUiMech.AnonymousClass1(1);
        anonymousClass1.this$0 = onScreenFingerprintUiMech;
        VarHandle.storeStoreFence();
        KeyguardFingerprintUtils.updateOpticalUI(anonymousClass1);
        if (this.this$0.fpIcon != null) {
            int i = this.$start;
            int i2 = this.$end;
            OnScreenFingerprintUiMech onScreenFingerprintUiMech2 = this.this$0;
            ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(i, i2);
            valueAnimatorOfArgb.setDuration(500L);
            OnScreenFingerprintUiMech$startFingerprintColorGradientsAnim$1$1$1 onScreenFingerprintUiMech$startFingerprintColorGradientsAnim$1$1$1 = new OnScreenFingerprintUiMech$startFingerprintColorGradientsAnim$1$1$1();
            onScreenFingerprintUiMech$startFingerprintColorGradientsAnim$1$1$1.this$0 = onScreenFingerprintUiMech2;
            VarHandle.storeStoreFence();
            valueAnimatorOfArgb.addUpdateListener(onScreenFingerprintUiMech$startFingerprintColorGradientsAnim$1$1$1);
            onScreenFingerprintUiMech2.fingerPrintColorAnimator = valueAnimatorOfArgb;
            Animator animator = onScreenFingerprintUiMech2.fingerPrintColorAnimator;
            if (animator != null) {
                animator.start();
            }
        }
    }
}
