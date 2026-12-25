package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.function.BiFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ConnectedDisplaysStatusBarNotificationIconViewStore$updateIconView$1 implements BiFunction {
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ ConnectedDisplaysStatusBarNotificationIconViewStore this$0;

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        StatusBarIconView statusBarIconView = (StatusBarIconView) obj2;
        this.this$0.iconManager.updateSbIcon(this.$entry, statusBarIconView);
        return statusBarIconView;
    }
}
