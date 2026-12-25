package com.oplus.systemui.qs.base.springtransition;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SpringTransition$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ SpringTransition this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        SpringTransition springTransition = this.this$0;
        float f3 = springTransition.startValue;
        if (f3 != Float.MIN_VALUE) {
            float f4 = springTransition.endValue;
            if (f4 != Float.MIN_VALUE && f4 != f3) {
                f = (f - f3) / (f4 - f3);
            }
        }
        if (springTransition._allTargetProperties.size() == 0) {
            LogUtil.w$default(LogUtil.TAG_COMMON, springTransition.getTag(), FileProvider$$ExternalSyntheticOutline0.m("[updateFrame] now is empty animation ", springTransition.getTransitionName()), null, 8);
            return;
        }
        Iterator<TransitionProperty> allTargetProperties = springTransition.getAllTargetProperties();
        while (allTargetProperties.hasNext()) {
            allTargetProperties.next().setProgress(f);
        }
    }
}
