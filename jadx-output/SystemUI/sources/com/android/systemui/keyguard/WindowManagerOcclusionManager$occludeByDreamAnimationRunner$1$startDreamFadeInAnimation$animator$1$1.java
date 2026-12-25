package com.android.systemui.keyguard;

import android.animation.ValueAnimator;
import android.view.RemoteAnimationTarget;
import android.view.SyncRtSurfaceTransactionApplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1$startDreamFadeInAnimation$animator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SyncRtSurfaceTransactionApplier $applier;
    public /* synthetic */ RemoteAnimationTarget $target;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (!this.$target.leash.isValid()) {
            valueAnimator.cancel();
        } else {
            this.$applier.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(this.$target.leash).withAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue()).build()});
        }
    }
}
