package com.oplus.systemui.notification.material;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationSpotLightDelegate$detachListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ NotificationSpotLightDelegate this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        if (this.this$0.sessionHost == view) {
            this.this$0.endSessionDueToDetach(view);
        }
    }
}
