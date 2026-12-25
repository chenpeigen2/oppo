package com.coui.appcompat.seekbar.core;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.seekbar.core.COUISeekBarAdvanced;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUISeekBarAdvanced$$ExternalSyntheticLambda2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ COUISeekBarAdvanced f$0;
    public /* synthetic */ Ref$IntRef f$1;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        COUISeekBarCore.OnSeekBarChangeListener mOnSeekBarChangeListener;
        COUISeekBarCore cOUISeekBarCore = this.f$0;
        Ref$IntRef ref$IntRef = this.f$1;
        COUISeekBarAdvanced.Companion companion = COUISeekBarAdvanced.Companion;
        if (!z && (mOnSeekBarChangeListener = cOUISeekBarCore.getMOnSeekBarChangeListener()) != null) {
            mOnSeekBarChangeListener.onProgressChanged(cOUISeekBarCore, ref$IntRef.element, true);
        }
        cOUISeekBarCore.stopTrackingTouch(true, true);
        cOUISeekBarCore.invalidate();
    }
}
