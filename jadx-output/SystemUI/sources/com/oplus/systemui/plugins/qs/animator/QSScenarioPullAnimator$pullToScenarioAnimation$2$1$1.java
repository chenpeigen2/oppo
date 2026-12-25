package com.oplus.systemui.plugins.qs.animator;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSScenarioPullAnimator$pullToScenarioAnimation$2$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ QSScenarioPullAnimator this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        QSScenarioPullAnimator qSScenarioPullAnimator = this.this$0;
        qSScenarioPullAnimator.scenarioFraction = f;
        qSScenarioPullAnimator.qsScenarioAnimListener.onAnimatorUpdate(f, 0.0f, qSScenarioPullAnimator.isTracking);
    }
}
