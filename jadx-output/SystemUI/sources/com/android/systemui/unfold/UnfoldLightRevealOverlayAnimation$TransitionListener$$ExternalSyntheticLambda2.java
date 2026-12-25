package com.android.systemui.unfold;

import com.android.systemui.unfold.UnfoldLightRevealOverlayAnimation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ UnfoldLightRevealOverlayAnimation f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        UnfoldLightRevealOverlayAnimation unfoldLightRevealOverlayAnimation = this.f$0;
        float f = this.f$1;
        FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController = unfoldLightRevealOverlayAnimation.controller;
        if (fullscreenLightRevealAnimationController == null) {
            fullscreenLightRevealAnimationController = null;
        }
        fullscreenLightRevealAnimationController.updateRevealAmount(unfoldLightRevealOverlayAnimation.calculateRevealAmount(Float.valueOf(f)));
        FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController2 = unfoldLightRevealOverlayAnimation.controller;
        (fullscreenLightRevealAnimationController2 != null ? fullscreenLightRevealAnimationController2 : null).setTouchBlocked(unfoldLightRevealOverlayAnimation.overlayAddReason == UnfoldLightRevealOverlayAnimation.AddOverlayReason.FOLD || f < 0.8f);
        return Unit.INSTANCE;
    }
}
