package com.android.systemui.statusbar.notification.row.icon;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import android.util.AttributeSet;
import android.view.View;
import com.android.internal.widget.NotificationRowIconView;
import com.android.systemui.notifications.content.icon.AppIconProvider;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotifRemoteViewsFactory;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationRowIconViewInflaterFactory implements NotifRemoteViewsFactory {
    private final AppIconProvider appIconProvider;
    private final BridgedIconProvider bridgedIconProvider;
    private final NotificationIconStyleProvider iconStyleProvider;

    public NotificationRowIconViewInflaterFactory(AppIconProvider appIconProvider, NotificationIconStyleProvider notificationIconStyleProvider, BridgedIconProvider bridgedIconProvider) {
        this.appIconProvider = appIconProvider;
        this.iconStyleProvider = notificationIconStyleProvider;
        this.bridgedIconProvider = bridgedIconProvider;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotifRemoteViewsFactory
    public View instantiate(ExpandableNotificationRow expandableNotificationRow, int i, View view, String str, Context context, AttributeSet attributeSet) {
        NotificationRowIconView.NotificationIconProvider notificationRowIconViewInflaterFactory$createIconProvider$1;
        if (!Intrinsics.areEqual(str, NotificationRowIconView.class.getName())) {
            return null;
        }
        NotificationRowIconView notificationRowIconView = new NotificationRowIconView(context, attributeSet);
        StatusBarNotification sbn = expandableNotificationRow.getEntryAdapter().getSbn();
        if (sbn == null) {
            notificationRowIconViewInflaterFactory$createIconProvider$1 = new NotificationRowIconViewInflaterFactory$createIconProvider$1();
        } else {
            NotificationRowIconViewInflaterFactory$createIconProvider$2 notificationRowIconViewInflaterFactory$createIconProvider$2 = new NotificationRowIconViewInflaterFactory$createIconProvider$2();
            notificationRowIconViewInflaterFactory$createIconProvider$2.this$0 = this;
            notificationRowIconViewInflaterFactory$createIconProvider$2.$sbn = sbn;
            notificationRowIconViewInflaterFactory$createIconProvider$2.$context = context;
            notificationRowIconViewInflaterFactory$createIconProvider$2.$row = expandableNotificationRow;
            VarHandle.storeStoreFence();
            notificationRowIconViewInflaterFactory$createIconProvider$1 = notificationRowIconViewInflaterFactory$createIconProvider$2;
        }
        notificationRowIconView.setIconProvider(notificationRowIconViewInflaterFactory$createIconProvider$1);
        return notificationRowIconView;
    }
}
