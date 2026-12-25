package com.oplus.systemui.plugins.qs.customize.view.tile;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSThreeStageLayout$indicatorTranslationXAnimation$1$3 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ OplusQSThreeStageLayout this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        this.this$0.indicatorTranslationEnd = true;
    }
}
