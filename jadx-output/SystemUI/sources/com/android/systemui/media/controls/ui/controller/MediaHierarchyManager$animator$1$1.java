package com.android.systemui.media.controls.ui.controller;

import android.animation.ValueAnimator;
import android.util.MathUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaHierarchyManager$animator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ValueAnimator $this_apply;
    public /* synthetic */ MediaHierarchyManager this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fLerp;
        this.this$0.updateTargetState();
        float animatedFraction = this.$this_apply.getAnimatedFraction();
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        if (mediaHierarchyManager.isCrossFadeAnimatorRunning) {
            mediaHierarchyManager.animationCrossFadeProgress = MathUtils.lerp(mediaHierarchyManager.animationStartCrossFadeProgress, 1.0f, this.$this_apply.getAnimatedFraction());
            float f = this.this$0.animationCrossFadeProgress;
            float f2 = f < 0.5f ? 0.0f : 1.0f;
            fLerp = f <= 0.5f ? 1.0f - (f / 0.5f) : (f - 0.5f) / 0.5f;
            animatedFraction = f2;
        } else {
            fLerp = MathUtils.lerp(mediaHierarchyManager.animationStartAlpha, 1.0f, this.$this_apply.getAnimatedFraction());
        }
        MediaHierarchyManager.interpolateBounds(this.this$0.animationStartBounds, this.this$0.targetBounds, animatedFraction, this.this$0.currentBounds);
        MediaHierarchyManager mediaHierarchyManager2 = this.this$0;
        MediaHierarchyManager.access$resolveClipping(mediaHierarchyManager2, mediaHierarchyManager2.currentClipping);
        MediaHierarchyManager mediaHierarchyManager3 = this.this$0;
        MediaHierarchyManager.applyState$default(mediaHierarchyManager3, mediaHierarchyManager3.currentBounds, fLerp, this.this$0.currentClipping, 4);
    }
}
