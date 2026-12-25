package com.oplus.systemui.plugins.qs.customize.view.tile;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSThreeStageLayout$ensureSpringAnimation$1$2 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSThreeStageLayout this$0;

    public /* synthetic */ OplusQSThreeStageLayout$ensureSpringAnimation$1$2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                OplusQSThreeStageLayout oplusQSThreeStageLayout = this.this$0;
                oplusQSThreeStageLayout.indicatorTranslationX = f;
                OplusQSThreeStageLayout.access$updateIndicator(oplusQSThreeStageLayout);
                break;
            default:
                this.this$0.indicatorTranslationX = f;
                break;
        }
    }
}
