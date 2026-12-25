package com.oplus.systemui.plugins.qs.animator;

import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSScenarioPullAnimator$pullToScenarioAnimation$2$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ QSScenarioPullAnimator this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        QSScenarioPullAnimator qSScenarioPullAnimator = this.this$0;
        if ((f == 0.0f || f == 1.0f) && !qSScenarioPullAnimator.isTracking) {
            qSScenarioPullAnimator.notifyScenarioAnimEnd(f);
        }
        boolean z2 = qSScenarioPullAnimator.isTracking;
        StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("pullToScenarioAnimation end, isCanceled=", z, ", currValue=", f, " isTracking=");
        sbM.append(z2);
        LogUtil.i$default(LogUtil.TAG_QS, "QSScenarioPullAnimator", sbM.toString(), null, 8);
    }
}
