package com.android.systemui.statusbar.notification;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PhysicsPropertyAnimatorKt$startAnimation$1 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ PropertyData $propertyData;

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        this.$propertyData.setAnimator(null);
        this.$propertyData.setDoubleOvershootAvoidingListener(null);
        this.$propertyData.setOffset(0.0f);
    }
}
