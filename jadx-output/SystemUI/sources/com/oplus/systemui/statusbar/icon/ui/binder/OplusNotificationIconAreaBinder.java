package com.oplus.systemui.statusbar.icon.ui.binder;

import android.os.Trace;
import android.view.ViewGroup;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.notification.NotificationIconAreaBinder;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.StatusBarIconViewBindingFailureTracker;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.StatusBarNotificationIconViewStore;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerStatusBarViewModel;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.oplus.systemui.statusbar.icon.ui.viewmodel.OplusNotificationIconAreaViewModel;
import com.oplus.systemui.statusbar.widget.NotificationBadgeView;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusNotificationIconAreaBinder extends NotificationIconAreaBinder {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusNotificationIconAreaBinder";
    private final ConnectedDisplaysStatusBarNotificationIconViewStore.Factory connectedDisplaysViewStoreFactory;
    private final StatusBarNotificationIconViewStore defaultDisplayViewStore;
    private final StatusBarIconViewBindingFailureTracker failureTracker;
    private final OplusNotificationIconAreaViewModel oplusViewModel;
    private final PerDisplayRepository perDisplaySubcomponentRepository;
    private final NotificationIconContainerStatusBarViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusNotificationIconAreaBinder(NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel, OplusNotificationIconAreaViewModel oplusNotificationIconAreaViewModel, PerDisplayRepository perDisplayRepository, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, StatusBarNotificationIconViewStore statusBarNotificationIconViewStore, ConnectedDisplaysStatusBarNotificationIconViewStore.Factory factory) {
        this.viewModel = notificationIconContainerStatusBarViewModel;
        this.oplusViewModel = oplusNotificationIconAreaViewModel;
        this.perDisplaySubcomponentRepository = perDisplayRepository;
        this.failureTracker = statusBarIconViewBindingFailureTracker;
        this.defaultDisplayViewStore = statusBarNotificationIconViewStore;
        this.connectedDisplaysViewStoreFactory = factory;
    }

    @Override // com.android.systemui.notification.NotificationIconAreaBinder
    public DisposableHandle bindWhileAttached(ViewGroup viewGroup, int i) {
        NotificationIconContainer notificationIconContainer = (NotificationIconContainer) viewGroup.requireViewById(R.id.notificationIcons);
        NotificationBadgeView notificationBadgeView = (NotificationBadgeView) viewGroup.requireViewById(R.id.notification_num_view);
        String str = Trace.isTagEnabled(4096L) ? "NICStatusBar#bindWhileAttached" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            DisposableHandle disposableHandleRepeatWhenAttached$default = RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new OplusNotificationIconAreaBinder$bindWhileAttached$1$1(i, this, notificationIconContainer, notificationBadgeView, null), 3);
            if (z) {
                Trace.traceEnd(4096L);
            }
            return disposableHandleRepeatWhenAttached$default;
        } finally {
        }
    }
}
