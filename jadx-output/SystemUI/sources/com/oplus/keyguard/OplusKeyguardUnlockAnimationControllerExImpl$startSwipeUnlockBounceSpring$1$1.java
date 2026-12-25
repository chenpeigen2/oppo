package com.oplus.keyguard;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.keyguard.utils.KgdLogUtil;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardUnlockAnimationControllerExImpl$startSwipeUnlockBounceSpring$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ Ref$FloatRef $maxScaleReached;
    public /* synthetic */ Ref$FloatRef $minScaleReached;
    public /* synthetic */ OplusKeyguardUnlockAnimationControllerExImpl this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        this.this$0.currentBounceScale = f;
        Ref$FloatRef ref$FloatRef = this.$minScaleReached;
        if (f < ref$FloatRef.element) {
            ref$FloatRef.element = f;
        }
        Ref$FloatRef ref$FloatRef2 = this.$maxScaleReached;
        if (f > ref$FloatRef2.element) {
            ref$FloatRef2.element = f;
        }
        KgdLogUtil.i(OplusKeyguardUnlockAnimationControllerExImpl.TAG, "[SwipeUnlockBounce] spring update value=" + f);
    }
}
