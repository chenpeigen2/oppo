package com.android.wm.shell.bubbles;

import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda27 implements ViewTreeObserver.OnDrawListener {
    public /* synthetic */ BubbleStackView f$0;

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        this.f$0.updateSystemGestureExcludeRects();
    }
}
