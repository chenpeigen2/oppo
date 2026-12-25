package com.oplus.systemui.plugins.qs.animator;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSPanelTranslationY$translationYAnimation$2$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ Ref$FloatRef $lastResponse;
    public /* synthetic */ COUISpringAnimation $this_apply;
    public /* synthetic */ QSPanelTranslationY this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        COUISpringAnimation cOUISpringAnimation = this.$this_apply;
        QSPanelTranslationY qSPanelTranslationY = this.this$0;
        float f3 = qSPanelTranslationY.maxResponse;
        qSPanelTranslationY.setTranslationYValue(f);
        if (qSPanelTranslationY.isOnFling && qSPanelTranslationY.panelClosedOnDown) {
            float fM = 0.35f;
            if (qSPanelTranslationY.yVelocity > 1000.0f) {
                cOUISpringAnimation.setMinimumVisibleChange(0.01f);
                fM = MonoSpline$$ExternalSyntheticOutline0.m(f3, 0.35f, RangesKt___RangesKt.coerceIn(Math.abs((Math.abs(qSPanelTranslationY.translationYValue) - Math.abs(qSPanelTranslationY.getDestTranslationY())) / (qSPanelTranslationY.getDestTranslationY() * 0.1f)), 0.0f, 1.0f), f3);
            } else {
                cOUISpringAnimation.setMinimumVisibleChange(1.0f);
            }
            Ref$FloatRef ref$FloatRef = this.$lastResponse;
            if (ref$FloatRef.element == fM) {
                return;
            }
            ref$FloatRef.element = fM;
            AnimatorUtils.tryUpdateStiffness(cOUISpringAnimation, AnimatorUtils.responseToStiffness(fM));
        }
    }
}
