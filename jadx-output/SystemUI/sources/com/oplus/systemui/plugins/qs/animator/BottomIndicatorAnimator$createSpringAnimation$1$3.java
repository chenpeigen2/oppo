package com.oplus.systemui.plugins.qs.animator;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BottomIndicatorAnimator$createSpringAnimation$1$3 implements COUIDynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BottomIndicatorAnimator this$0;

    public /* synthetic */ BottomIndicatorAnimator$createSpringAnimation$1$3(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                BottomIndicatorAnimator.access$handleFadeInEnd(this.this$0, f);
                break;
            default:
                BottomIndicatorAnimator.access$handleFadeOutEnd(this.this$0, f);
                break;
        }
    }
}
