package com.oplus.systemui.notification.interruption.fullscreenbanner;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FullScreenBannerColorController$springAnimation$2$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ FullScreenBannerColorController this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        FullScreenBannerColorController fullScreenBannerColorController = this.this$0;
        if (!z) {
            f = ((double) f) >= 0.5d ? 1.0f : 0.0f;
        }
        fullScreenBannerColorController.dispatchProgress(f);
    }
}
