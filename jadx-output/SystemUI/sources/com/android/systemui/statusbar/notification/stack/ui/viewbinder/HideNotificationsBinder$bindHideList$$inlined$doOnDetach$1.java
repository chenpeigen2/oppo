package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import android.view.View;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HideNotificationsBinder$bindHideList$$inlined$doOnDetach$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ NotificationStackScrollLayout $this_doOnDetach;
    public /* synthetic */ NotificationStackScrollLayoutController $viewController$inlined;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.$this_doOnDetach.removeOnAttachStateChangeListener(this);
        HideNotificationsBinder.access$bindHideState(HideNotificationsBinder.INSTANCE, this.$viewController$inlined, false);
    }
}
