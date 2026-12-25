package com.android.systemui.unfold;

import com.android.systemui.unfold.UnfoldLightRevealOverlayAnimation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UnfoldLightRevealOverlayAnimation f$0;

    public /* synthetic */ UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        UnfoldLightRevealOverlayAnimation unfoldLightRevealOverlayAnimation = this.f$0;
        switch (i) {
            case 0:
                UnfoldLightRevealOverlayAnimation.AddOverlayReason addOverlayReason = UnfoldLightRevealOverlayAnimation.AddOverlayReason.FOLD;
                unfoldLightRevealOverlayAnimation.overlayAddReason = UnfoldLightRevealOverlayAnimation.AddOverlayReason.FOLD;
                FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController = unfoldLightRevealOverlayAnimation.controller;
                if (fullscreenLightRevealAnimationController == null) {
                    fullscreenLightRevealAnimationController = null;
                }
                fullscreenLightRevealAnimationController.addOverlay(unfoldLightRevealOverlayAnimation.calculateRevealAmount(null), null);
                break;
            default:
                FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController2 = unfoldLightRevealOverlayAnimation.controller;
                (fullscreenLightRevealAnimationController2 != null ? fullscreenLightRevealAnimationController2 : null).ensureOverlayRemoved();
                break;
        }
        return Unit.INSTANCE;
    }
}
