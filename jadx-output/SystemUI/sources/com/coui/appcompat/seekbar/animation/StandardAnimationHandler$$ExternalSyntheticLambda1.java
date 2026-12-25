package com.coui.appcompat.seekbar.animation;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StandardAnimationHandler$$ExternalSyntheticLambda1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ COUISeekBarCore f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        COUISeekBarCore cOUISeekBarCore = this.f$0;
        int i = this.f$1;
        boolean z2 = this.f$2;
        if (z) {
            return;
        }
        cOUISeekBarCore.onProgressAnimationEnd(i, z2);
    }
}
