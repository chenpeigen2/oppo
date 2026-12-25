package com.oplus.keyguard;

import android.util.Log;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardUnlockAnimationControllerExImpl$startSwipeUnlockBounceSpring$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ Ref$FloatRef $maxScaleReached;
    public /* synthetic */ Ref$FloatRef $minScaleReached;
    public /* synthetic */ OplusKeyguardUnlockAnimationControllerExImpl this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        Ref$FloatRef ref$FloatRef = this.$minScaleReached;
        Ref$FloatRef ref$FloatRef2 = this.$maxScaleReached;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", KeyguardVFXController$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("[SwipeUnlockBounce] spring end endValue=", f, " endVel=", f2, " minScaleReached="), ref$FloatRef.element, " maxScaleReached=", ref$FloatRef2.element, "OplusKeyguardUnlockAnimationControlExImpl-->"));
        }
        this.this$0.currentBounceScale = 1.0f;
        this.this$0.bounceSpringAnim = null;
    }
}
