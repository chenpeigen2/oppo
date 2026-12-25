package com.oplus.systemui.qs.widget;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AnimateChangeTextView$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ AnimateChangeTextView f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        AnimateChangeTextView animateChangeTextView = this.f$0;
        int i = AnimateChangeTextView.$r8$clinit;
        animateChangeTextView.setScaleX(f);
        animateChangeTextView.setScaleY(f);
    }
}
