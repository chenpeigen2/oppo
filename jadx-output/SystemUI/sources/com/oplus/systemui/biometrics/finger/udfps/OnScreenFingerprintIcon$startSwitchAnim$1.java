package com.oplus.systemui.biometrics.finger.udfps;

import android.animation.ValueAnimator;
import android.view.View;
import com.oplus.systemui.aod.display.AODDisplayUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnScreenFingerprintIcon$startSwitchAnim$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ OnScreenFingerprintIcon this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        AODDisplayUtil.getInstance(this.this$0.getContext()).requestScreenState((View) this.this$0, 3, true);
    }
}
