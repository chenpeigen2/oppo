package com.oplus.systemui.keyguard.anim.transition;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQuickLaunchRTAnimator$createSpringAnimator$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ Function2 $onUpdate;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        this.$onUpdate.invoke(Float.valueOf(f), Boolean.FALSE);
    }
}
