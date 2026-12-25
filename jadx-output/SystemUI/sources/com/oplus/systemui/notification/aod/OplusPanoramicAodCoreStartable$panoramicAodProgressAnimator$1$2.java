package com.oplus.systemui.notification.aod;

import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPanoramicAodCoreStartable$panoramicAodProgressAnimator$1$2 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ OplusPanoramicAodCoreStartable this$0;

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "OplusPanoramicAodCoreStartable", Protection$$ExternalSyntheticOutline0.m(f, "fractionAnimation onAnimationEnd, value="), null, 8);
        this.this$0.setPanoramicAodProgress(f);
    }
}
