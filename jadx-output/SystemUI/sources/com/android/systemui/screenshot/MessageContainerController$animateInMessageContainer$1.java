package com.android.systemui.screenshot;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MessageContainerController$animateInMessageContainer$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ MessageContainerController this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ViewGroup viewGroup = this.this$0.container;
        if (viewGroup == null) {
            viewGroup = null;
        }
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        this.this$0.getAnimator(true).start();
        return false;
    }
}
