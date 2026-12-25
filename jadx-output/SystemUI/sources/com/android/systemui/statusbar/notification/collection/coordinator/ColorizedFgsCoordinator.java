package com.android.systemui.statusbar.notification.collection.coordinator;

import android.app.Notification;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.PromotedNotificationsInteractor;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.wm.shell.common.split.SplitLayout;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ColorizedFgsCoordinator implements Coordinator {
    public final CoroutineScope mMainScope;
    public final PromotedNotificationsInteractor mPromotedNotificationsInteractor;
    public List mOrderedPromotedNotifKeys = Collections.EMPTY_LIST;
    public final AnonymousClass1 mPromotedOngoingPromoter = new AnonymousClass1("PromotedOngoing");
    public final AnonymousClass2 mNotifSectioner = new AnonymousClass2();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.ColorizedFgsCoordinator$1, reason: invalid class name */
    public final class AnonymousClass1 extends NotifPromoter {
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter
        public final boolean shouldPromoteToTopLevel(NotificationEntry notificationEntry) {
            return ColorizedFgsCoordinator.isPromotedOngoing(notificationEntry);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.ColorizedFgsCoordinator$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 extends NotifSectioner {
        public final AnonymousClass1 mOngoingComparator;

        /* renamed from: -$$Nest$mgetSortKey, reason: not valid java name */
        public static int m6746$$Nest$mgetSortKey(AnonymousClass2 anonymousClass2, PipelineEntry pipelineEntry) {
            NotificationEntry representativeEntry;
            ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
            if (listEntryAsListEntry == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null) {
                return Integer.MAX_VALUE;
            }
            int iIndexOf = ColorizedFgsCoordinator.this.mOrderedPromotedNotifKeys.indexOf(representativeEntry.getKey());
            if (iIndexOf >= 0) {
                return iIndexOf;
            }
            if (ColorizedFgsCoordinator.isPromotedOngoing(representativeEntry)) {
                return SplitLayout.RESTING_DIM_LAYER;
            }
            return Integer.MAX_VALUE;
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [com.android.systemui.statusbar.notification.collection.coordinator.ColorizedFgsCoordinator$2$1] */
        public AnonymousClass2() {
            super("ColorizedSectioner", 3);
            this.mOngoingComparator = new NotifComparator() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.ColorizedFgsCoordinator.2.1
                @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator
                public final int compare(PipelineEntry pipelineEntry, PipelineEntry pipelineEntry2) {
                    return Integer.compare(AnonymousClass2.m6746$$Nest$mgetSortKey(AnonymousClass2.this, pipelineEntry), AnonymousClass2.m6746$$Nest$mgetSortKey(AnonymousClass2.this, pipelineEntry2));
                }
            };
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        public NotifComparator getComparator() {
            return this.mOngoingComparator;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        public final boolean isInSection(PipelineEntry pipelineEntry) {
            NotificationEntry representativeEntry;
            ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
            if (listEntryAsListEntry == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null || BundleUtil.Companion.isClassified(representativeEntry)) {
                return false;
            }
            return ColorizedFgsCoordinator.isRichOngoing(representativeEntry) || (representativeEntry.getImportance() > 1 && ColorizedFgsCoordinator.this.mOrderedPromotedNotifKeys.contains(representativeEntry.getKey()));
        }
    }

    public ColorizedFgsCoordinator(CoroutineScope coroutineScope, PromotedNotificationsInteractor promotedNotificationsInteractor) {
        this.mPromotedNotificationsInteractor = promotedNotificationsInteractor;
        this.mMainScope = coroutineScope;
    }

    public static boolean isPromotedOngoing(NotificationEntry notificationEntry) {
        return notificationEntry != null && notificationEntry.getSbn().getNotification().isPromotedOngoing();
    }

    public static boolean isRichOngoing(NotificationEntry notificationEntry) {
        if (!isPromotedOngoing(notificationEntry)) {
            Notification notification = notificationEntry.getSbn().getNotification();
            if (!notification.isForegroundService() || !notification.isColorized() || notificationEntry.getImportance() <= 1) {
                Notification notification2 = notificationEntry.getSbn().getNotification();
                if (notificationEntry.getImportance() <= 1 || !notification2.isStyle(Notification.CallStyle.class)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        notifPipeline.addPromoter(this.mPromotedOngoingPromoter);
        Flow orderedChipNotificationKeys = this.mPromotedNotificationsInteractor.getOrderedChipNotificationKeys();
        ColorizedFgsCoordinator$$ExternalSyntheticLambda0 colorizedFgsCoordinator$$ExternalSyntheticLambda0 = new ColorizedFgsCoordinator$$ExternalSyntheticLambda0();
        colorizedFgsCoordinator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(this.mMainScope, orderedChipNotificationKeys, colorizedFgsCoordinator$$ExternalSyntheticLambda0);
    }

    public NotifSectioner getSectioner() {
        return this.mNotifSectioner;
    }
}
