package com.oplus.systemui.qs.base.widget.recyclerview;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMultiSpringAnimation$updateListenerWrapper$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ OplusMultiSpringAnimation this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        COUIDynamicAnimation.OnAnimationUpdateListener onAnimationUpdateListener = this.this$0.updateListener;
        if (onAnimationUpdateListener != null) {
            onAnimationUpdateListener.onAnimationUpdate(cOUIDynamicAnimation, f, f2);
        }
    }
}
