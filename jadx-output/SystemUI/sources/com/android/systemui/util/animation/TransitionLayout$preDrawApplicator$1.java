package com.android.systemui.util.animation;

import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TransitionLayout$preDrawApplicator$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ TransitionLayout this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        TransitionLayout transitionLayout = this.this$0;
        transitionLayout.updateScheduled = false;
        transitionLayout.getViewTreeObserver().removeOnPreDrawListener(this);
        TransitionLayout transitionLayout2 = this.this$0;
        transitionLayout2.isPreDrawApplicatorRegistered = false;
        transitionLayout2.applyCurrentState();
        return true;
    }
}
