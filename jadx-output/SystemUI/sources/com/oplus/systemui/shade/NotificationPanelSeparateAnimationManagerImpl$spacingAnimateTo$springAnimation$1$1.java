package com.oplus.systemui.shade;

import android.util.MathUtils;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationPanelSeparateAnimationManagerImpl$spacingAnimateTo$springAnimation$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ float $endSpacing;
    public /* synthetic */ float $startSpacing;
    public /* synthetic */ Function1 $update;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        float fLerp = MathUtils.lerp(this.$startSpacing, this.$endSpacing, f);
        Function1 function1 = this.$update;
        if (function1 != null) {
            function1.invoke(Float.valueOf(fLerp));
        }
    }
}
