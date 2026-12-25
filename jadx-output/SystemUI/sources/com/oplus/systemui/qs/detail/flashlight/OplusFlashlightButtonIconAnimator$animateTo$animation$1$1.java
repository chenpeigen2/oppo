package com.oplus.systemui.qs.detail.flashlight;

import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusFlashlightButtonIconAnimator$animateTo$animation$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ OplusFlashlightButtonIconAnimator this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        OplusFlashlightButtonIconAnimator oplusFlashlightButtonIconAnimator = this.this$0;
        int size = oplusFlashlightButtonIconAnimator.translationViews.size();
        for (int i = 1; i < size; i++) {
            ((View) oplusFlashlightButtonIconAnimator.translationViews.get(i)).setTranslationY(f);
        }
    }
}
