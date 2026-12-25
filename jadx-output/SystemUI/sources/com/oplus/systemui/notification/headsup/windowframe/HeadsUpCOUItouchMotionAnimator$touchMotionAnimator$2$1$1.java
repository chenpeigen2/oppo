package com.oplus.systemui.notification.headsup.windowframe;

import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HeadsUpCOUItouchMotionAnimator$touchMotionAnimator$2$1$1 implements COUIComposeMotionAnimator.OnAnimationUpdateCallback {
    public /* synthetic */ HeadsUpCOUItouchMotionAnimator this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator.OnAnimationUpdateCallback
    public final void onAnimationUpdate(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        HeadsUpCOUItouchMotionAnimator headsUpCOUItouchMotionAnimator = this.this$0;
        COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
        headsUpCOUItouchMotionAnimator.touchMotionTranslationY = touchMotionCollector.getTranslateY();
        headsUpCOUItouchMotionAnimator.touchMotionScaleX = 1.0f / touchMotionCollector.getScaleY();
        headsUpCOUItouchMotionAnimator.touchMotionScaleY = touchMotionCollector.getScaleY();
        if (headsUpCOUItouchMotionAnimator.ignoredTouchMotionCallbackEnabledInternal) {
            return;
        }
        headsUpCOUItouchMotionAnimator.applyCurrentViewTransform();
    }
}
