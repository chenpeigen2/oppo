package com.oplus.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.LockScreenNotificationDispatcher;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.helper.NotificationCommHelper;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LockScreenNotificationCoordinator$mNotifTracker$1 implements OnBeforeRenderListListener {
    public static final LockScreenNotificationCoordinator$mNotifTracker$1 INSTANCE = new LockScreenNotificationCoordinator$mNotifTracker$1();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
    public final void onBeforeRenderList(List list) {
        ArrayList arrayList = new ArrayList();
        if (!NotificationCommHelper.Companion.getInstance().isKeyguardShowing) {
            list = arrayList;
        }
        ((LockScreenNotificationDispatcher) DependencyEx.sDependency.getDependency(LockScreenNotificationDispatcher.class)).updateNotificationListOnKg(list);
    }
}
