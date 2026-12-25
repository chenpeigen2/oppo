package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import android.view.View;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class NotificationListViewBinder$bindFooter$2$disposableHandle$1 implements View.OnClickListener {
    public /* synthetic */ StateFlow $hasNonClearableSilentNotifications;
    public /* synthetic */ NotificationStackScrollLayout $parentView;
    public /* synthetic */ NotificationListViewBinder this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NotificationListViewBinder.access$clearAllNotifications(this.this$0, this.$parentView, !((Boolean) this.$hasNonClearableSilentNotifications.getValue()).booleanValue());
    }
}
