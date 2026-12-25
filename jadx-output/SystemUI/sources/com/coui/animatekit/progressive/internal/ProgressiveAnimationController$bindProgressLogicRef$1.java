package com.coui.animatekit.progressive.internal;

import com.coui.animatekit.core.engine.OplusAnimator;
import com.coui.animatekit.core.listener.OnEndListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ProgressiveAnimationController$bindProgressLogicRef$1 implements OnEndListener {
    public /* synthetic */ ProgressiveAnimationController this$0;

    @Override // com.coui.animatekit.core.listener.OnEndListener
    public void onCancel(OplusAnimator oplusAnimator, int i) {
        OnEndListener.DefaultImpls.onCancel(this, oplusAnimator, i);
    }

    @Override // com.coui.animatekit.core.listener.OnEndListener
    public void onEnd(OplusAnimator oplusAnimator, boolean z) {
    }

    @Override // com.coui.animatekit.core.listener.OnEndListener
    public void onLogicEnd(OplusAnimator oplusAnimator) {
        ProgressiveAnimationController progressiveAnimationController = this.this$0;
        int i = progressiveAnimationController.progressLogicRefCount - 1;
        if (i < 0) {
            i = 0;
        }
        progressiveAnimationController.progressLogicRefCount = i;
    }
}
