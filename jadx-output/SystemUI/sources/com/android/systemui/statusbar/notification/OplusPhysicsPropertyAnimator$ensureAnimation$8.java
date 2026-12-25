package com.android.systemui.statusbar.notification;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPhysicsPropertyAnimator$ensureAnimation$8 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ OplusPropertyData $propertyData;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        OplusPropertyData oplusPropertyData = this.$propertyData;
        oplusPropertyData.setAnimator(null);
        oplusPropertyData.setOffset(0.0f);
    }
}
