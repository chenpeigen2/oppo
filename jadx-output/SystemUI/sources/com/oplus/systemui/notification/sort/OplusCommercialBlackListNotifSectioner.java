package com.oplus.systemui.notification.sort;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.oplusos.systemui.notification.commercialize.CommercialBlackListManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusCommercialBlackListNotifSectioner extends NotifSectioner {
    private final CommercialBlackListManager blackListManager;

    public OplusCommercialBlackListNotifSectioner(Context context) {
        super("commercialBlackList", 20);
        this.blackListManager = CommercialBlackListManager.Companion.getInstance(context);
    }

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
    public boolean isInSection(PipelineEntry pipelineEntry) {
        ListEntry listEntryAsListEntry;
        NotificationEntry representativeEntry;
        StatusBarNotification sbn;
        if (pipelineEntry == null || (listEntryAsListEntry = pipelineEntry.asListEntry()) == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null || (sbn = representativeEntry.getSbn()) == null) {
            return false;
        }
        return this.blackListManager.isInBlackList(sbn);
    }
}
