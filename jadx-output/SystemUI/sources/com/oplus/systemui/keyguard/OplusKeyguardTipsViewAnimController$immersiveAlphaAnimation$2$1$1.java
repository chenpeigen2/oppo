package com.oplus.systemui.keyguard;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.keyguard.view.OplusKeyguardTipsView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardTipsViewAnimController$immersiveAlphaAnimation$2$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ OplusKeyguardTipsViewAnimController this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        OplusKeyguardTipsView oplusKeyguardTipsView = this.this$0.oplusKeyguardTipsView;
        float f3 = (f / 100.0f) * 1.0f;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        oplusKeyguardTipsView.setAlpha(f3 <= 1.0f ? f3 : 1.0f);
    }
}
