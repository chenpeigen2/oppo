package com.android.wm.shell.splitscreen.animation;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class AnimationAdapter {
    private final AnimationSpec mAnim;
    private final SurfaceControl mLeash;

    public AnimationAdapter(SurfaceControl surfaceControl, AnimationSpec animationSpec) {
        this.mLeash = surfaceControl;
        this.mAnim = animationSpec;
    }

    public long getDurationHint() {
        return this.mAnim.getDuration();
    }

    public void onAnimationUpdate(SurfaceControl.Transaction transaction, ValueAnimator valueAnimator) {
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        this.mAnim.apply(transaction, this.mLeash, valueAnimator.getCurrentPlayTime());
    }

    public void prepareForFirstFrame(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        transaction.show(this.mLeash);
        this.mAnim.apply(transaction, this.mLeash, 0L);
    }
}
