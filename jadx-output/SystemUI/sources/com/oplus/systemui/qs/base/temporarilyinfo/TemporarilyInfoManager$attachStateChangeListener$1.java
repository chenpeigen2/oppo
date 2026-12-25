package com.oplus.systemui.qs.base.temporarilyinfo;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TemporarilyInfoManager$attachStateChangeListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ TemporarilyInfoManager this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.removeOnAttachStateChangeListener(this);
        if (view.equals(this.this$0.getQsRootView())) {
            this.this$0.setStarted(false);
            this.this$0.setQsRootView(null);
            this.this$0.setStatusBarContainerView(null);
            this.this$0.setQsQuickEntranceContainerView(null);
            this.this$0.setPrivacyContainerView(null);
        }
    }
}
