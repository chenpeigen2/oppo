package com.coui.appcompat.seekbar.renderer;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TexturedThumbRenderer$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TexturedThumbRenderer f$0;

    public /* synthetic */ TexturedThumbRenderer$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        int i = this.$r8$classId;
        TexturedThumbRenderer texturedThumbRenderer = this.f$0;
        switch (i) {
            case 0:
                TexturedThumbRenderer.m8930$r8$lambda$jZ6W6I91ufVQXmXmF1QgTxL14E(texturedThumbRenderer, f);
                break;
            default:
                TexturedThumbRenderer.$r8$lambda$F9S19R_JYR7jRMhYb4KsdGq4aM8(texturedThumbRenderer, f);
                break;
        }
    }
}
