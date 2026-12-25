package com.oplus.systemui.statusbar.notification.stack;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationChildrenContainerExtImp$onAttachStatusChangeListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ NotificationChildrenContainerExtImp this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.this$0.viewBlurManager.releaseBlurProxyForView(view, true, "NotificationChildrenContainer detach");
    }
}
