package com.coui.appcompat.seekbar.animation;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.seekbar.COUIIntentSeekBar$mLoadingDragReturnHandler$1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LoadingDragReturnHandler$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ LoadingDragReturnHandler f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        LoadingDragReturnHandler loadingDragReturnHandler = this.f$0;
        ((COUIIntentSeekBar$mLoadingDragReturnHandler$1) loadingDragReturnHandler.callback).setProgress(RangesKt___RangesKt.coerceIn((int) f, ((COUIIntentSeekBar$mLoadingDragReturnHandler$1) loadingDragReturnHandler.callback).getMin(), ((COUIIntentSeekBar$mLoadingDragReturnHandler$1) loadingDragReturnHandler.callback).getMax()));
    }
}
