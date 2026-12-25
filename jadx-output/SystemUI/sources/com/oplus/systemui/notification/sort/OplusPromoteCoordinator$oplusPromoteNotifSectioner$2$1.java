package com.oplus.systemui.notification.sort;

import android.app.Notification;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.oplus.transition.OplusAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPromoteCoordinator$oplusPromoteNotifSectioner$2$1 extends NotifSectioner {
    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
    public final boolean isInSection(PipelineEntry pipelineEntry) {
        ListEntry listEntryAsListEntry;
        NotificationEntry representativeEntry;
        StatusBarNotification sbn;
        Notification notification;
        Integer numValueOf = (pipelineEntry == null || (listEntryAsListEntry = pipelineEntry.asListEntry()) == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null || (sbn = representativeEntry.getSbn()) == null || (notification = sbn.getNotification()) == null) ? null : Integer.valueOf(notification.flags);
        return (((numValueOf != null ? numValueOf.intValue() : 0) & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0) && (((numValueOf != null ? numValueOf.intValue() : 0) & 2) != 0);
    }
}
