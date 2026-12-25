package com.android.systemui.statusbar.notification.stack;

import androidx.core.view.ViewGroupKt;
import com.android.systemui.statusbar.notification.Roundable;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationTargetsHelperImpl implements NotificationTargetsHelper {
    public static MagneticRoundableTarget toMagneticRoundableTarget(ExpandableView expandableView, boolean z) {
        return new MagneticRoundableTarget(expandableView, z ? expandableView.getMagneticRowListener() : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0110  */
    @Override // com.android.systemui.statusbar.notification.stack.NotificationTargetsHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.android.systemui.statusbar.notification.stack.MagneticRoundableTarget> findMagneticRoundableTargets(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r18, com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r19, com.android.systemui.statusbar.notification.stack.NotificationSectionsManager r20, int r21) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationTargetsHelperImpl.findMagneticRoundableTargets(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow, com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout, com.android.systemui.statusbar.notification.stack.NotificationSectionsManager, int):java.util.List");
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationTargetsHelper
    public RoundableTargets findRoundableTargets(ExpandableNotificationRow expandableNotificationRow, NotificationStackScrollLayout notificationStackScrollLayout, NotificationSectionsManager notificationSectionsManager) {
        Roundable roundableHeaderWrapper;
        ExpandableView expandableView;
        ExpandableNotificationRow notificationParent = expandableNotificationRow.getNotificationParent();
        ExpandableView expandableView2 = null;
        NotificationChildrenContainer childrenContainer = notificationParent != null ? notificationParent.getChildrenContainer() : null;
        List list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filter(ViewGroupKt.getChildren(notificationStackScrollLayout), NotificationTargetsHelperImpl$findRoundableTargets$$inlined$filterIsInstance$1.INSTANCE), new NotificationTargetsHelperImpl$$ExternalSyntheticLambda0(1)));
        if (notificationParent == null || childrenContainer == null) {
            int iIndexOf = list.indexOf(expandableNotificationRow);
            ExpandableView expandableView3 = (ExpandableView) CollectionsKt___CollectionsKt.getOrNull(list, iIndexOf - 1);
            roundableHeaderWrapper = (expandableView3 == null || notificationSectionsManager.beginsSection(expandableNotificationRow, expandableView3)) ? null : expandableView3;
            ExpandableView expandableView4 = (ExpandableView) CollectionsKt___CollectionsKt.getOrNull(list, iIndexOf + 1);
            if (expandableView4 != null && !notificationSectionsManager.beginsSection(expandableView4, expandableNotificationRow)) {
                expandableView2 = expandableView4;
            }
            expandableView = expandableView2;
        } else {
            List<ExpandableNotificationRow> attachedChildren = childrenContainer.getAttachedChildren();
            ArrayList arrayList = new ArrayList();
            for (Object obj : attachedChildren) {
                ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) obj;
                expandableNotificationRow2.getClass();
                if (expandableNotificationRow2.getVisibility() == 0) {
                    arrayList.add(obj);
                }
            }
            int iIndexOf2 = arrayList.indexOf(expandableNotificationRow);
            roundableHeaderWrapper = (ExpandableNotificationRow) CollectionsKt___CollectionsKt.getOrNull(arrayList, iIndexOf2 - 1);
            if (roundableHeaderWrapper == null) {
                roundableHeaderWrapper = childrenContainer.getRoundableHeaderWrapper();
            }
            expandableView = (ExpandableNotificationRow) CollectionsKt___CollectionsKt.getOrNull(arrayList, iIndexOf2 + 1);
            if (expandableView == null) {
                expandableView = (ExpandableView) CollectionsKt___CollectionsKt.getOrNull(list, list.indexOf(notificationParent) + 1);
            }
        }
        return new RoundableTargets(roundableHeaderWrapper, expandableNotificationRow, expandableView);
    }
}
