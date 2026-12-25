package com.android.systemui.keyguard;

import android.animation.ValueAnimator;
import android.view.RemoteAnimationTarget;
import android.view.SyncRtSurfaceTransactionApplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SyncRtSurfaceTransactionApplier $applier;
    public /* synthetic */ RemoteAnimationTarget $target;
    public /* synthetic */ WindowManagerOcclusionManager$unoccludeAnimationRunner$1 this$0;
    public /* synthetic */ WindowManagerOcclusionManager this$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (!this.$target.leash.isValid()) {
            valueAnimator.cancel();
            return;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.this$0.getUnoccludeMatrix().setTranslate(0.0f, (1.0f - fFloatValue) * this.$target.screenSpaceBounds.height() * 0.1f);
        this.$applier.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(this.$target.leash).withAlpha(fFloatValue).withMatrix(this.this$0.getUnoccludeMatrix()).withCornerRadius(this.this$1.getWindowCornerRadius()).build()});
    }
}
