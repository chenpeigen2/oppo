package com.android.systemui.statusbar;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.service.notification.StatusBarNotification;
import android.util.Pair;
import android.view.View;
import android.widget.RemoteViews;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationRemoteInputManager$1$$ExternalSyntheticLambda0 {
    public /* synthetic */ NotificationRemoteInputManager.AnonymousClass1 f$0;
    public /* synthetic */ RemoteViews.RemoteResponse f$1;
    public /* synthetic */ View f$2;
    public /* synthetic */ ExpandableNotificationRow f$3;
    public /* synthetic */ PendingIntent f$4;
    public /* synthetic */ Integer f$5;

    public final boolean handleClick() {
        NotificationRemoteInputManager.AnonymousClass1 anonymousClass1 = this.f$0;
        RemoteViews.RemoteResponse remoteResponse = this.f$1;
        View view = this.f$2;
        ExpandableNotificationRow expandableNotificationRow = this.f$3;
        PendingIntent pendingIntent = this.f$4;
        Integer num = this.f$5;
        Pair<Intent, ActivityOptions> launchOptions = remoteResponse.getLaunchOptions(view);
        StatusBarNotification sbn = expandableNotificationRow.getEntryAdapter() != null ? expandableNotificationRow.getEntryAdapter().getSbn() : null;
        if (sbn != null) {
            ((NotificationRemoteInputManagerEx) DependencyEx.sDependency.getDependency(NotificationRemoteInputManagerEx.class)).handleAppForNotification(sbn);
        }
        anonymousClass1.this$0.mLogger.logStartingIntentWithDefaultHandler(expandableNotificationRow.getLoggingKey(), pendingIntent, num);
        boolean zStartPendingIntent = RemoteViews.startPendingIntent(view, pendingIntent, ((NotificationRemoteInputManagerEx) DependencyEx.sDependency.getDependency(NotificationRemoteInputManagerEx.class)).notificationStartWithoutAnim(launchOptions));
        if (zStartPendingIntent) {
            NotificationRemoteInputManager notificationRemoteInputManager = anonymousClass1.this$0;
            EntryAdapter entryAdapter = expandableNotificationRow.getEntryAdapter();
            if (entryAdapter != null) {
                NotificationRemoteInputManager.RemoteInputListener remoteInputListener = notificationRemoteInputManager.mRemoteInputListener;
                if (remoteInputListener != null) {
                    remoteInputListener.releaseNotificationIfKeptForRemoteInputHistory(entryAdapter.getKey());
                }
                entryAdapter.onNotificationActionClicked();
            }
        }
        return zStartPendingIntent;
    }
}
