package com.android.systemui.keyguard.ui.binder;

import androidx.dynamicanimation.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardSurfaceBehindParamsApplier$translateYSpring$1$2 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ KeyguardSurfaceBehindParamsApplier this$0;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        try {
            KeyguardSurfaceBehindParamsApplier keyguardSurfaceBehindParamsApplier = this.this$0;
            keyguardSurfaceBehindParamsApplier.animatingFromTranslationY = Float.NaN;
            keyguardSurfaceBehindParamsApplier.updateIsAnimatingSurface();
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
    }
}
