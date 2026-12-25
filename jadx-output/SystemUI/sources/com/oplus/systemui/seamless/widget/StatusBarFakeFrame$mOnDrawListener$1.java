package com.oplus.systemui.seamless.widget;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusBarFakeFrame$mOnDrawListener$1 implements ViewTreeObserver.OnDrawListener {
    public /* synthetic */ StatusBarFakeFrame this$0;

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        Object parent = this.this$0.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null || this.this$0.getTransitionAlpha() <= 0.0f || view.getTransitionAlpha() <= 0.0f) {
            return;
        }
        this.this$0.invalidate();
    }
}
