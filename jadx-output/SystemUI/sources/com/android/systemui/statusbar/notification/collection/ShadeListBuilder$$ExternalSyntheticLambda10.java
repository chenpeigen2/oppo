package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ShadeListBuilder$$ExternalSyntheticLambda10 implements Comparator {
    public /* synthetic */ ShadeListBuilder f$0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare;
        ShadeListBuilder shadeListBuilder = this.f$0;
        PipelineEntry pipelineEntry = (PipelineEntry) obj;
        PipelineEntry pipelineEntry2 = (PipelineEntry) obj2;
        int iCompare2 = Integer.compare(pipelineEntry.getSectionIndex(), pipelineEntry2.getSectionIndex());
        if (iCompare2 != 0) {
            return iCompare2;
        }
        NotifSection section = pipelineEntry.getSection();
        if (section != pipelineEntry2.getSection()) {
            a$$ExternalSyntheticBUOutline0.m("Entry ordering should only be done within sections");
            return 0;
        }
        NotifComparator comparator = section != null ? section.getComparator() : null;
        if (comparator != null && (iCompare = comparator.compare(pipelineEntry, pipelineEntry2)) != 0) {
            return iCompare;
        }
        for (int i = 0; i < ((ArrayList) shadeListBuilder.mNotifComparators).size(); i++) {
            int iCompare3 = ((NotifComparator) ((ArrayList) shadeListBuilder.mNotifComparators).get(i)).compare(pipelineEntry, pipelineEntry2);
            if (iCompare3 != 0) {
                return iCompare3;
            }
        }
        ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
        int rank = listEntryAsListEntry != null ? listEntryAsListEntry.getRepresentativeEntry().getRanking().getRank() : Integer.MAX_VALUE;
        ListEntry listEntryAsListEntry2 = pipelineEntry2.asListEntry();
        int iCompare4 = Integer.compare(rank, listEntryAsListEntry2 != null ? listEntryAsListEntry2.getRepresentativeEntry().getRanking().getRank() : Integer.MAX_VALUE);
        if (iCompare4 != 0) {
            return iCompare4;
        }
        ListEntry listEntryAsListEntry3 = pipelineEntry.asListEntry();
        long when = listEntryAsListEntry3 != null ? listEntryAsListEntry3.getRepresentativeEntry().getSbn().getNotification().getWhen() : -2147483648L;
        ListEntry listEntryAsListEntry4 = pipelineEntry2.asListEntry();
        return Long.compare(when, listEntryAsListEntry4 != null ? listEntryAsListEntry4.getRepresentativeEntry().getSbn().getNotification().getWhen() : -2147483648L) * (-1);
    }
}
