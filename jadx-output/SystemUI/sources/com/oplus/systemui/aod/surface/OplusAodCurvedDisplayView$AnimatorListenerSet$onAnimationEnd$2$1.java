package com.oplus.systemui.aod.surface;

import android.animation.Animator;
import com.oplus.systemui.aod.common.CurvedDisplayManager$$ExternalSyntheticLambda0;
import com.oplus.systemui.aod.surface.OplusAodCurvedDisplayView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAodCurvedDisplayView$AnimatorListenerSet$onAnimationEnd$2$1 implements Runnable {
    public /* synthetic */ Animator $animator;
    public /* synthetic */ OplusAodCurvedDisplayView $it;

    @Override // java.lang.Runnable
    public final void run() {
        this.$it.invalidate();
        OplusAodCurvedDisplayView.AnimationEndListener animationEndListener = this.$it.mAnimationEndListener;
        if (animationEndListener != null) {
            ((CurvedDisplayManager$$ExternalSyntheticLambda0) animationEndListener).onAnimationEnd(this.$animator);
        }
    }
}
