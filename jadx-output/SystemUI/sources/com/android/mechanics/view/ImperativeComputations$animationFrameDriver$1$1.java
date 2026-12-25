package com.android.mechanics.view;

import android.animation.ValueAnimator;
import com.android.mechanics.debug.DebugInspector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ImperativeComputations$animationFrameDriver$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ValueAnimator $this_apply;
    public /* synthetic */ ImperativeComputations this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean zUpdateOutputValue = this.this$0.updateOutputValue(this.$this_apply.getCurrentPlayTime());
        DebugInspector debugInspector = this.this$0.getDebugInspector();
        if (debugInspector != null) {
            debugInspector.setAnimating$frameworks__libs__systemui__mechanics__android_common__mechanics(!zUpdateOutputValue);
        }
        if (zUpdateOutputValue) {
            this.$this_apply.pause();
        }
    }
}
