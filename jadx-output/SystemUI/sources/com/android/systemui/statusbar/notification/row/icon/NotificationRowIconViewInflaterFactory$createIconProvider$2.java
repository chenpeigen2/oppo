package com.android.systemui.statusbar.notification.row.icon;

import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.service.notification.StatusBarNotification;
import com.android.internal.widget.NotificationRowIconView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationRowIconViewInflaterFactory$createIconProvider$2 implements NotificationRowIconView.NotificationIconProvider {
    public /* synthetic */ Context $context;
    public /* synthetic */ ExpandableNotificationRow $row;
    public /* synthetic */ StatusBarNotification $sbn;
    public /* synthetic */ NotificationRowIconViewInflaterFactory this$0;

    public Drawable getBridgedIcon() {
        Notification.BridgedNotificationMetadata bridgedNotificationMetadata = this.$sbn.getNotification().getBridgedNotificationMetadata();
        if (bridgedNotificationMetadata == null) {
            return null;
        }
        return this.this$0.bridgedIconProvider.getBridgedIcon(this.$context, bridgedNotificationMetadata);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int getIconType() {
        ?? ShouldShowAppIcon = this.this$0.iconStyleProvider.shouldShowAppIcon(this.$sbn, this.$context);
        if (this.$sbn.getNotification().getBridgedNotificationMetadata() != null) {
            ShouldShowAppIcon = 2;
        }
        if (ShouldShowAppIcon != 1 && ShouldShowAppIcon != 2) {
            return ShouldShowAppIcon;
        }
        this.$row.setIsShowingAppIcon(true);
        return ShouldShowAppIcon;
    }

    public Drawable getLauncherIcon() {
        return this.this$0.appIconProvider.getOrFetchAppIcon(this.$sbn.getPackageName(), this.$context.getUser(), "LEGACY");
    }
}
