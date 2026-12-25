package com.oplus.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusMediaCoordinator$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusMediaCoordinator f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        final OplusMediaCoordinator oplusMediaCoordinator = this.f$0;
        return new NotifSectioner() { // from class: com.oplus.systemui.statusbar.notification.collection.coordinator.OplusMediaCoordinator$mediaNotifSectioner$2$1
            {
                super("OplusMedia", 1);
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
            public NotifComparator getComparator() {
                return new OplusMediaCoordinator$mediaNotifSectioner$2$1$getComparator$1("OplusMedia");
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
            public final boolean isInSection(PipelineEntry pipelineEntry) {
                ListEntry listEntryAsListEntry;
                return oplusMediaCoordinator.notificationMediaManager.getOplusNotificationMediaManagerExt().isMediaNotification((pipelineEntry == null || (listEntryAsListEntry = pipelineEntry.asListEntry()) == null) ? null : listEntryAsListEntry.getRepresentativeEntry());
            }
        };
    }
}
