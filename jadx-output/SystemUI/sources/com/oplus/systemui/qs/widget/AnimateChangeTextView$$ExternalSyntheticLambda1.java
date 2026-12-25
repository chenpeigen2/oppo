package com.oplus.systemui.qs.widget;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AnimateChangeTextView$$ExternalSyntheticLambda1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ AnimateChangeTextView f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        AnimateChangeTextView animateChangeTextView = this.f$0;
        int i = AnimateChangeTextView.$r8$clinit;
        animateChangeTextView.setScaleX(1.0f);
        animateChangeTextView.setScaleY(1.0f);
    }
}
