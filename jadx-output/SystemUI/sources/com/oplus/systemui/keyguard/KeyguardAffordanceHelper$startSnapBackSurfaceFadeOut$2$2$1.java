package com.oplus.systemui.keyguard;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardAffordanceHelper$startSnapBackSurfaceFadeOut$2$2$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ long $sessionId;
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (this.this$0.surfaceFadeOutAnimator == valueAnimator && this.this$0.isActiveQuickAffordanceSession(this.$sessionId, null)) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            SurfaceControl quickAffordanceMirrorSurfaceControl = this.this$0.getQuickAffordanceMirrorSurfaceControl();
            if (quickAffordanceMirrorSurfaceControl == null) {
                return;
            }
            new SurfaceControl.Transaction().setAlpha(quickAffordanceMirrorSurfaceControl, fFloatValue).apply();
        }
    }
}
