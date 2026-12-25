package com.coui.appcompat.seekbar.core;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.seekbar.core.COUISeekBarAdvanced;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUISeekBarAdvanced$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ COUISeekBarAdvanced f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        COUISeekBarCore.OnSeekBarChangeListener mOnSeekBarChangeListener;
        COUISeekBarCore cOUISeekBarCore = this.f$0;
        COUISeekBarAdvanced.Companion companion = COUISeekBarAdvanced.Companion;
        if (cOUISeekBarCore.getMPixPerProgress() <= 0.0f) {
            return;
        }
        float seekBarLength = cOUISeekBarCore.getSeekBarLength();
        if (seekBarLength <= 0.0f) {
            return;
        }
        SeekBarState state = cOUISeekBarCore.getState();
        int progress = state.getProgress();
        float mPixPerProgress = seekBarLength > 0.0f ? (f - (cOUISeekBarCore.getMPixPerProgress() * state.getMin())) / seekBarLength : 0.0f;
        float fInteractionFloorScale = cOUISeekBarCore.interactionFloorScale();
        state.setScale(RangesKt___RangesKt.coerceIn(mPixPerProgress, fInteractionFloorScale > 0.0f ? fInteractionFloorScale : -1.0f, 2.0f));
        state.setDrawProgressScale(RangesKt___RangesKt.coerceIn(mPixPerProgress, fInteractionFloorScale, 1.0f));
        state.setProgress(RangesKt___RangesKt.coerceIn((int) (f / cOUISeekBarCore.getMPixPerProgress()), cOUISeekBarCore.effectiveLowerBound(), state.getMax()));
        cOUISeekBarCore.setMInternalProgress(state.getProgress());
        if (state.isSupportDeformation) {
            cOUISeekBarCore.calculateTouchDeformationValue();
            cOUISeekBarCore.notifyDeformedListener();
        }
        cOUISeekBarCore.syncProgressToParent(state.getProgress());
        if (progress != state.getProgress() && (mOnSeekBarChangeListener = cOUISeekBarCore.getMOnSeekBarChangeListener()) != null) {
            mOnSeekBarChangeListener.onProgressChanged(cOUISeekBarCore, state.getProgress(), true);
        }
        cOUISeekBarCore.invalidate();
    }
}
