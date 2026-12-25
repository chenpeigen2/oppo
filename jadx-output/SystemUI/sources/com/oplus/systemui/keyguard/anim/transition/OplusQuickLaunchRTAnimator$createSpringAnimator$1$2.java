package com.oplus.systemui.keyguard.anim.transition;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQuickLaunchRTAnimator$createSpringAnimator$1$2 implements COUIDynamicAnimation.OnLogicallyCompleteListener {
    public /* synthetic */ Function0 $onLogicallyComplete;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnLogicallyCompleteListener
    public final void onLogicallyComplete(float f, float f2, boolean z) {
        Function0 function0 = this.$onLogicallyComplete;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
