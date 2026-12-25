package com.oplus.systemui.statusbar.notification.customcard;

import android.view.View;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusCustomRowControllerManager$setCustomContainerControllerList$3$test$lambda$5$$inlined$doOnDetach$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ NotificationBackgroundView $this_doOnDetach;
    public /* synthetic */ OplusCustomRowControllerManager this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.$this_doOnDetach.removeOnAttachStateChangeListener(this);
        this.this$0.viewBlurManager.releaseBlurProxyForView(view, true, "customBackgroundNormal remove");
    }
}
