package com.coui.animatekit.core.manager;

import com.coui.animatekit.core.engine.OplusAnimator;
import com.coui.animatekit.core.listener.OnEndListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AnimationRegistry$endListener$1 implements OnEndListener {
    public /* synthetic */ AnimationRegistry this$0;

    @Override // com.coui.animatekit.core.listener.OnEndListener
    public void onCancel(OplusAnimator oplusAnimator, int i) {
        OnEndListener.DefaultImpls.onCancel(this, oplusAnimator, i);
    }

    @Override // com.coui.animatekit.core.listener.OnEndListener
    public final void onEnd(OplusAnimator oplusAnimator, boolean z) {
        Object obj = this.this$0.lock;
        AnimationRegistry animationRegistry = this.this$0;
        synchronized (obj) {
            animationRegistry.removeAnimatorLocked(oplusAnimator);
        }
    }

    @Override // com.coui.animatekit.core.listener.OnEndListener
    public void onLogicEnd(OplusAnimator oplusAnimator) {
        OnEndListener.DefaultImpls.onLogicEnd(this, oplusAnimator);
    }
}
