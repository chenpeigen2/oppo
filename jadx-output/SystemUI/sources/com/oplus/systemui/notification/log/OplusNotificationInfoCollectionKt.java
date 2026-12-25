package com.oplus.systemui.notification.log;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.ListAttachState;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusNotificationInfoCollectionKt {
    public static final String getDiffAttacthInfoOrNull(ListEntry listEntry) {
        StringBuilder sb = new StringBuilder();
        ListAttachState previousAttachState = listEntry.getPreviousAttachState();
        ListAttachState attachState = listEntry.getAttachState();
        if (previousAttachState.getSectionIndex() != attachState.getSectionIndex()) {
            sb.append(MutableVectorKt$$ExternalSyntheticOutline0.m("section:", previousAttachState.getSectionIndex(), attachState.getSectionIndex(), "->", ","));
        }
        if (!Intrinsics.areEqual(previousAttachState.getExcludingFilter(), attachState.getExcludingFilter())) {
            NotifFilter excludingFilter = previousAttachState.getExcludingFilter();
            String name = excludingFilter != null ? excludingFilter.getName() : null;
            NotifFilter excludingFilter2 = attachState.getExcludingFilter();
            sb.append(CarZone$$ExternalSyntheticOutline0.m("filter:", name, "->", excludingFilter2 != null ? excludingFilter2.getName() : null, ","));
        }
        if (!Intrinsics.areEqual(previousAttachState.getPromoter(), attachState.getPromoter())) {
            NotifPromoter promoter = previousAttachState.getPromoter();
            String name2 = promoter != null ? promoter.getName() : null;
            NotifPromoter promoter2 = attachState.getPromoter();
            sb.append(CarZone$$ExternalSyntheticOutline0.m("topLevel(", name2, "->", promoter2 != null ? promoter2.getName() : null, ","));
        }
        if (!Intrinsics.areEqual(previousAttachState.getGroupPruneReason(), attachState.getGroupPruneReason())) {
            sb.append(CarZone$$ExternalSyntheticOutline0.m("gpr:", previousAttachState.getGroupPruneReason(), "->", attachState.getGroupPruneReason(), ","));
        }
        if (!Intrinsics.areEqual(previousAttachState.getSuppressedChanges(), attachState.getSuppressedChanges())) {
            sb.append("suppressed:" + previousAttachState.getSuppressedChanges() + "->" + attachState.getSuppressedChanges());
        }
        if (sb.length() == 0) {
            return null;
        }
        return sb.toString();
    }
}
