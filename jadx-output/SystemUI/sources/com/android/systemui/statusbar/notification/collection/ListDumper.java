package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.NotificationInteractionTracker;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifDismissInterceptor;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ListDumper {
    public static void dumpEntry(PipelineEntry pipelineEntry, String str, String str2, StringBuilder sb, boolean z, boolean z2) {
        sb.append(str2);
        sb.append("[");
        sb.append(str);
        sb.append("] ");
        sb.append(str.length() == 1 ? " " : "");
        sb.append(NotificationUtils.logKey(pipelineEntry));
        ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
        NotificationEntry representativeEntry = listEntryAsListEntry == null ? null : listEntryAsListEntry.getRepresentativeEntry();
        if (z) {
            sb.append(" (parent=");
            sb.append(NotificationUtils.logKey(pipelineEntry.getParent()));
            sb.append(")");
            if (representativeEntry != null) {
                sb.append(" rank=");
                sb.append(representativeEntry.getRanking().getRank());
            }
        }
        if (pipelineEntry.getSection() != null) {
            sb.append(" section=");
            sb.append(pipelineEntry.getSection().getLabel());
        }
        if (listEntryAsListEntry != null) {
            Objects.requireNonNull(representativeEntry);
            StringBuilder sb2 = new StringBuilder();
            if (!representativeEntry.mLifetimeExtenders.isEmpty()) {
                int size = ((ArrayList) representativeEntry.mLifetimeExtenders).size();
                String[] strArr = new String[size];
                for (int i = 0; i < size; i++) {
                    strArr[i] = ((NotifLifetimeExtender) ((ArrayList) representativeEntry.mLifetimeExtenders).get(i)).getName();
                }
                sb2.append("lifetimeExtenders=");
                sb2.append(Arrays.toString(strArr));
                sb2.append(" ");
            }
            if (!representativeEntry.mDismissInterceptors.isEmpty()) {
                int size2 = ((ArrayList) representativeEntry.mDismissInterceptors).size();
                String[] strArr2 = new String[size2];
                for (int i2 = 0; i2 < size2; i2++) {
                    strArr2[i2] = ((BubbleCoordinator.AnonymousClass2) ((NotifDismissInterceptor) ((ArrayList) representativeEntry.mDismissInterceptors).get(i2))).getName();
                }
                sb2.append("dismissInterceptors=");
                sb2.append(Arrays.toString(strArr2));
                sb2.append(" ");
            }
            if (representativeEntry.getExcludingFilter() != null) {
                sb2.append("filter=");
                sb2.append(representativeEntry.getExcludingFilter().getName());
                sb2.append(" ");
            }
            if (representativeEntry.getNotifPromoter() != null) {
                sb2.append("promoter=");
                sb2.append(representativeEntry.getNotifPromoter().getName());
                sb2.append(" ");
            }
            if (representativeEntry.mCancellationReason != -1) {
                sb2.append("cancellationReason=");
                sb2.append(representativeEntry.mCancellationReason);
                sb2.append(" ");
            }
            if (representativeEntry.getDismissState() != NotificationEntry.DismissState.NOT_DISMISSED) {
                sb2.append("dismissState=");
                sb2.append(representativeEntry.getDismissState());
                sb2.append(" ");
            }
            if (representativeEntry.getAttachState().getSuppressedChanges().getParent() != null) {
                sb2.append("suppressedParent=");
                sb2.append(NotificationUtils.logKey(representativeEntry.getAttachState().getSuppressedChanges().getParent()));
                sb2.append(" ");
            }
            if (representativeEntry.getAttachState().getSuppressedChanges().getSection() != null) {
                sb2.append("suppressedSection=");
                sb2.append(representativeEntry.getAttachState().getSuppressedChanges().getSection().getLabel());
                sb2.append(" ");
            }
            if (z2) {
                sb2.append("interacted=yes ");
            }
            String string = sb2.toString();
            if (!string.isEmpty()) {
                sb.append("\n\t");
                sb.append(str2);
                sb.append(string);
            }
        }
        sb.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
    }

    public static String dumpTree(List list, NotificationInteractionTracker notificationInteractionTracker, String str, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        String strConcat = str.concat("  ");
        int i = 0;
        while (i < list.size()) {
            PipelineEntry pipelineEntry = (PipelineEntry) list.get(i);
            String str4 = str2 + i;
            dumpEntry(pipelineEntry, str4, str, sb, true, notificationInteractionTracker.hasUserInteractedWith(NotificationUtils.logKey(pipelineEntry)));
            if (pipelineEntry instanceof GroupEntry) {
                GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                NotificationEntry summary = groupEntry.getSummary();
                if (summary != null) {
                    str3 = strConcat;
                    dumpEntry(summary, str4.concat(":*"), str3, sb, true, notificationInteractionTracker.hasUserInteractedWith(NotificationUtils.logKey(summary)));
                } else {
                    str3 = strConcat;
                }
                sb.append(dumpTree(groupEntry.getChildren(), notificationInteractionTracker, str3, str4.concat(".")));
            } else {
                str3 = strConcat;
                if (pipelineEntry instanceof BundleEntry) {
                    sb.append(dumpTree(((BundleEntry) pipelineEntry).getChildren(), notificationInteractionTracker, str3, str4.concat(".")));
                }
            }
            i++;
            strConcat = str3;
        }
        return sb.toString();
    }
}
