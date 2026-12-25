package com.android.systemui.statusbar.notification.collection.listbuilder.pluggable;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class NotifFilter extends Pluggable {
    public void isTempFilterOut() {
    }

    public abstract boolean shouldFilterOut(NotificationEntry notificationEntry, long j);
}
