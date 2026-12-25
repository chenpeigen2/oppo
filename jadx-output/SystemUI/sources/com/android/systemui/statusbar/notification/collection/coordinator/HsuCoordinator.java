package com.android.systemui.statusbar.notification.collection.coordinator;

import android.app.NotificationManager;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HsuCoordinator implements Coordinator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "HsuCoordinator";
    private final NotifFilter notifFilter = new NotifFilter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.HsuCoordinator$notifFilter$1
        {
            super("HsuCoordinator");
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
        public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j) {
            ((Boolean) this.this$0.selectedUserInteractor.isCurrentUserHeadlessSystemUser().getValue()).getClass();
            return false;
        }
    };
    private final NotificationManager notificationManager;
    private final SelectedUserInteractor selectedUserInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public HsuCoordinator(SelectedUserInteractor selectedUserInteractor, NotificationManager notificationManager) {
        this.selectedUserInteractor = selectedUserInteractor;
        this.notificationManager = notificationManager;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        notifPipeline.addPreGroupFilter(this.notifFilter);
    }
}
