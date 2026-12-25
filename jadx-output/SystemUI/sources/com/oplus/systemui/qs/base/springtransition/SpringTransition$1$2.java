package com.oplus.systemui.qs.base.springtransition;

import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SpringTransition$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ SpringTransition this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        SpringTransition springTransition = this.this$0;
        String tag = springTransition.getTag();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR);
            sbM16m.append("[onTransitionEnd] cancelled = " + z + " ");
            Log.d("SystemUi--Common", sbM16m.toString());
        }
        if (!z) {
            springTransition.releaseInvalidProperty();
        }
        Iterator<TransitionProperty> allTargetProperties = springTransition.getAllTargetProperties();
        while (allTargetProperties.hasNext()) {
            allTargetProperties.next().onTransitionEnd(z);
        }
    }
}
