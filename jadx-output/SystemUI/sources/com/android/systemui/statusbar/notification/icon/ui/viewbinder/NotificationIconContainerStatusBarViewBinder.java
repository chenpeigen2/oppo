package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import android.os.Trace;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerStatusBarViewModel;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationIconContainerStatusBarViewBinder {
    private final ConnectedDisplaysStatusBarNotificationIconViewStore.Factory connectedDisplaysViewStoreFactory;
    private final StatusBarNotificationIconViewStore defaultDisplayViewStore;
    private final StatusBarIconViewBindingFailureTracker failureTracker;
    private final PerDisplayRepository perDisplaySubcomponentRepository;
    private final NotificationIconContainerStatusBarViewModel viewModel;

    public NotificationIconContainerStatusBarViewBinder(NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel, PerDisplayRepository perDisplayRepository, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, StatusBarNotificationIconViewStore statusBarNotificationIconViewStore, ConnectedDisplaysStatusBarNotificationIconViewStore.Factory factory) {
        this.viewModel = notificationIconContainerStatusBarViewModel;
        this.perDisplaySubcomponentRepository = perDisplayRepository;
        this.failureTracker = statusBarIconViewBindingFailureTracker;
        this.defaultDisplayViewStore = statusBarNotificationIconViewStore;
        this.connectedDisplaysViewStoreFactory = factory;
    }

    public final DisposableHandle bindWhileAttached(NotificationIconContainer notificationIconContainer, int i) {
        String str = Trace.isTagEnabled(4096L) ? "NICStatusBar#bindWhileAttached" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            return RepeatWhenAttachedKt.repeatWhenAttached$default(notificationIconContainer, null, new NotificationIconContainerStatusBarViewBinder$bindWhileAttached$1$1(i, this, notificationIconContainer, null), 3);
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
