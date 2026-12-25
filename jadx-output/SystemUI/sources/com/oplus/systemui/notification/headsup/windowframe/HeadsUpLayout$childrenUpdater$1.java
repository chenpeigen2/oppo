package com.oplus.systemui.notification.headsup.windowframe;

import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class HeadsUpLayout$childrenUpdater$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ HeadsUpLayout this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.this$0.updateChildren();
        this.this$0.setChildrenUpdateRequested(false);
        this.this$0.getViewTreeObserver().removeOnPreDrawListener(this);
        return true;
    }
}
