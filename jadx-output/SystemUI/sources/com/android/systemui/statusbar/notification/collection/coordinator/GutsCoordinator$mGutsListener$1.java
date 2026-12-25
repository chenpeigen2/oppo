package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.render.NotifGutsViewListener;
import com.android.systemui.statusbar.notification.row.NotificationGuts;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GutsCoordinator$mGutsListener$1 implements NotifGutsViewListener {
    public /* synthetic */ GutsCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifGutsViewListener
    public final void onGutsClose(EntryAdapter entryAdapter) {
        GutsCoordinator gutsCoordinator = this.this$0;
        gutsCoordinator.logger.logGutsClosed(entryAdapter.getKey());
        GutsCoordinator.access$closeGutsAndEndLifetimeExtension(gutsCoordinator, entryAdapter);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifGutsViewListener
    public final void onGutsOpen(EntryAdapter entryAdapter, NotificationGuts notificationGuts) {
        GutsCoordinator gutsCoordinator = this.this$0;
        gutsCoordinator.logger.logGutsOpened(entryAdapter.getKey(), notificationGuts);
        NotificationGuts.GutsContent gutsContent = notificationGuts.mGutsContent;
        if (gutsContent == null || !gutsContent.isLeavebehind()) {
            gutsCoordinator.notifsWithOpenGuts.add(entryAdapter.getKey());
        } else {
            GutsCoordinator.access$closeGutsAndEndLifetimeExtension(gutsCoordinator, entryAdapter);
        }
    }
}
