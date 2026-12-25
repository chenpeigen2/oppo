package com.android.systemui.statusbar.notification;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PhysicsPropertyAnimatorKt$startAnimation$2 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ Ref$ObjectRef $animator;
    public /* synthetic */ PropertyData $propertyData;

    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        boolean z = Math.signum(f2) == Math.signum(this.$propertyData.getStartOffset());
        boolean z2 = ((SpringAnimation) this.$animator.element).getSpring().getDampingRatio() == 1.0f;
        boolean z3 = Math.signum(f) == Math.signum(this.$propertyData.getStartOffset());
        if (!z3 && z && !z2) {
            ((SpringAnimation) this.$animator.element).getSpring().setDampingRatio(1.0f);
        } else if (z3) {
            if (z2 || z) {
                ((SpringAnimation) this.$animator.element).skipToEnd();
            }
        }
    }
}
