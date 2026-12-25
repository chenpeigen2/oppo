package com.oplus.systemui.notification.lockscreen.capsule.animtor;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ContainerStateAnimator$couiGlobalAnimationEndListener$1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ ContainerStateAnimator this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        ContainerStateAnimator containerStateAnimator = this.this$0;
        containerStateAnimator.animatorSet.remove(cOUIDynamicAnimation);
        if (containerStateAnimator.animatorSet.isEmpty()) {
            containerStateAnimator.onAnimationFinished();
        }
        containerStateAnimator.mCouiAnimationEndPool.push(this);
    }
}
