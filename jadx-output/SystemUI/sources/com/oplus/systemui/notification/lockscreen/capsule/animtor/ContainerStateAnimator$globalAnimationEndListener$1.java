package com.oplus.systemui.notification.lockscreen.capsule.animtor;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ContainerStateAnimator$globalAnimationEndListener$1 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ ContainerStateAnimator this$0;

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        this.this$0.animatorSet.remove(dynamicAnimation);
        if (this.this$0.animatorSet.isEmpty()) {
            this.this$0.onAnimationFinished();
        }
        this.this$0.mAnimationEndPool.push(this);
    }
}
