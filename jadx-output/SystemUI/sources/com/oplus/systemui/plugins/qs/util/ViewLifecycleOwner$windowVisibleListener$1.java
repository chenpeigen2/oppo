package com.oplus.systemui.plugins.qs.util;

import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ViewLifecycleOwner$windowVisibleListener$1 implements ViewTreeObserver.OnWindowVisibilityChangeListener {
    public /* synthetic */ ViewLifecycleOwner this$0;

    @Override // android.view.ViewTreeObserver.OnWindowVisibilityChangeListener
    public final void onWindowVisibilityChanged(int i) {
        this.this$0.updateState$4$1();
    }
}
