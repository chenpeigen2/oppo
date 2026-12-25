package com.android.systemui.statusbar.notification.collection.coordinator;

import android.annotation.Nullable;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilderEx;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider;
import com.android.systemui.statusbar.notification.collection.render.NodeController;
import com.android.systemui.statusbar.notification.collection.render.SectionHeaderController;
import io.grpc.internal.JsonUtil$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class RankingCoordinator implements Coordinator {
    public static final Map BUNDLE_KEY_SORT_ORDER;
    public boolean mHasMinimizedEntries;
    public boolean mHasSilentEntries;
    public final HighPriorityProvider mHighPriorityProvider;
    public final ShadeListBuilderEx mShadeListBuilderEx;
    public final SectionHeaderController mSilentHeaderController;
    public final NodeController mSilentNodeController;
    public final AnonymousClass7 mStatusBarStateCallback;
    public final StatusBarStateController mStatusBarStateController;
    public final AnonymousClass1 mAlertingNotifSectioner = new NotifSectioner() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.RankingCoordinator.1
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        @Nullable
        public NodeController getHeaderNodeController() {
            return null;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        public final boolean isInSection(PipelineEntry pipelineEntry) {
            if (BundleUtil.Companion.isClassified(pipelineEntry)) {
                return false;
            }
            return RankingCoordinator.this.mHighPriorityProvider.isHighPriority(pipelineEntry, true);
        }
    };
    public final AnonymousClass2 mSilentNotifSectioner = new NotifSectioner() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.RankingCoordinator.2
        public final AnonymousClass1 mSilentSectionComparator = new AnonymousClass1("SilentSectionComparator");

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RankingCoordinator$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends NotifComparator {
            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator
            public final int compare(PipelineEntry pipelineEntry, PipelineEntry pipelineEntry2) {
                boolean z = pipelineEntry instanceof BundleEntry;
                boolean z2 = pipelineEntry2 instanceof BundleEntry;
                if (!z || !z2) {
                    return Boolean.compare(z, z2) * (-1);
                }
                String key = pipelineEntry.getKey();
                String key2 = pipelineEntry2.getKey();
                Map map = RankingCoordinator.BUNDLE_KEY_SORT_ORDER;
                int iCompare = Integer.compare(((Integer) ((HashMap) map).getOrDefault(key, Integer.MAX_VALUE)).intValue(), ((Integer) ((HashMap) map).getOrDefault(key2, Integer.MAX_VALUE)).intValue());
                return iCompare != 0 ? iCompare : key.compareTo(key2);
            }
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        @Nullable
        public NotifComparator getComparator() {
            return this.mSilentSectionComparator;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        @Nullable
        public NodeController getHeaderNodeController() {
            return RankingCoordinator.this.mSilentNodeController;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        public final boolean isInSection(PipelineEntry pipelineEntry) {
            ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
            return listEntryAsListEntry == null ? pipelineEntry instanceof BundleEntry : (BundleUtil.Companion.isClassified(listEntryAsListEntry) || RankingCoordinator.this.mHighPriorityProvider.isHighPriority(listEntryAsListEntry, true) || listEntryAsListEntry.getRepresentativeEntry() == null || listEntryAsListEntry.getRepresentativeEntry().mRanking.isAmbient()) ? false : true;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        public final void onEntriesUpdated(List list) {
            RankingCoordinator rankingCoordinator = RankingCoordinator.this;
            int i = 0;
            rankingCoordinator.mHasSilentEntries = false;
            while (true) {
                ArrayList arrayList = (ArrayList) list;
                if (i >= arrayList.size()) {
                    break;
                }
                PipelineEntry pipelineEntry = (PipelineEntry) arrayList.get(i);
                ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
                if (listEntryAsListEntry != null) {
                    NotificationEntry representativeEntry = listEntryAsListEntry.getRepresentativeEntry();
                    if (representativeEntry != null && representativeEntry.getSbn().isClearable()) {
                        rankingCoordinator.mHasSilentEntries = true;
                        break;
                    }
                    i++;
                } else {
                    if ((pipelineEntry instanceof BundleEntry) && ((BundleEntry) pipelineEntry).isClearable()) {
                        rankingCoordinator.mHasSilentEntries = true;
                        break;
                    }
                    i++;
                }
            }
            rankingCoordinator.mSilentHeaderController.setClearSectionEnabled(rankingCoordinator.mHasMinimizedEntries | rankingCoordinator.mHasSilentEntries);
        }
    };
    public final AnonymousClass3 mMinimizedNotifSectioner = new NotifSectioner() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.RankingCoordinator.3
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        @Nullable
        public NodeController getHeaderNodeController() {
            return RankingCoordinator.this.mSilentNodeController;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        public final boolean isInSection(PipelineEntry pipelineEntry) {
            ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
            return (listEntryAsListEntry == null || BundleUtil.Companion.isClassified(listEntryAsListEntry) || RankingCoordinator.this.mHighPriorityProvider.isHighPriority(listEntryAsListEntry, true) || listEntryAsListEntry.getRepresentativeEntry() == null || !listEntryAsListEntry.getRepresentativeEntry().mRanking.isAmbient()) ? false : true;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        public final void onEntriesUpdated(List list) {
            RankingCoordinator rankingCoordinator = RankingCoordinator.this;
            int i = 0;
            rankingCoordinator.mHasMinimizedEntries = false;
            while (true) {
                ArrayList arrayList = (ArrayList) list;
                if (i >= arrayList.size()) {
                    break;
                }
                PipelineEntry pipelineEntry = (PipelineEntry) arrayList.get(i);
                ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
                if (listEntryAsListEntry == null) {
                    JsonUtil$$ExternalSyntheticBUOutline0.m(pipelineEntry.getKey(), "non-ListEntry in minimized notif section: ");
                    return;
                }
                NotificationEntry representativeEntry = listEntryAsListEntry.getRepresentativeEntry();
                if (representativeEntry != null && representativeEntry.getSbn().isClearable()) {
                    rankingCoordinator.mHasMinimizedEntries = true;
                    break;
                }
                i++;
            }
            rankingCoordinator.mSilentHeaderController.setClearSectionEnabled(rankingCoordinator.mHasMinimizedEntries | rankingCoordinator.mHasSilentEntries);
        }
    };
    public final AnonymousClass4 mSuspendedFilter = new AnonymousClass4("IsSuspendedFilter");
    public final AnonymousClass5 mDndVisualEffectsFilter = new NotifFilter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.RankingCoordinator.5
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
        public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j) {
            return !RankingCoordinator.this.mStatusBarStateController.isDozing() && notificationEntry.shouldSuppressVisualEffect(256);
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RankingCoordinator$4, reason: invalid class name */
    public final class AnonymousClass4 extends NotifFilter {
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
        public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j) {
            return notificationEntry.getRanking().isSuspended();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RankingCoordinator$7, reason: invalid class name */
    public final class AnonymousClass7 implements StatusBarStateController.StateListener {
        public boolean mPrevDozeAmountIsOne;
        public /* synthetic */ RankingCoordinator this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozeAmountChanged(float f, float f2) {
            super.onDozeAmountChanged(f, f2);
            boolean z = f == 1.0f;
            if (this.mPrevDozeAmountIsOne != z) {
                invalidateList("dozeAmount changed to ".concat(z ? "one" : "not one"));
                this.mPrevDozeAmountIsOne = z;
            }
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozingChanged(boolean z) {
            invalidateList("onDozingChanged to " + z);
        }
    }

    static {
        HashMap map = new HashMap();
        BUNDLE_KEY_SORT_ORDER = map;
        map.put("android.app.social", 1);
        map.put("android.app.news", 2);
        map.put("android.app.recs", 3);
        map.put("android.app.promotions", 4);
        map.put("debug_bundle", 99);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.android.systemui.statusbar.notification.collection.coordinator.RankingCoordinator$1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.android.systemui.statusbar.notification.collection.coordinator.RankingCoordinator$2] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.android.systemui.statusbar.notification.collection.coordinator.RankingCoordinator$3] */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.android.systemui.statusbar.notification.collection.coordinator.RankingCoordinator$5] */
    public RankingCoordinator(StatusBarStateController statusBarStateController, HighPriorityProvider highPriorityProvider, NodeController nodeController, SectionHeaderController sectionHeaderController, NodeController nodeController2, ShadeListBuilderEx shadeListBuilderEx) {
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        anonymousClass7.mPrevDozeAmountIsOne = false;
        VarHandle.storeStoreFence();
        this.mStatusBarStateCallback = anonymousClass7;
        this.mStatusBarStateController = statusBarStateController;
        this.mHighPriorityProvider = highPriorityProvider;
        this.mSilentNodeController = nodeController2;
        this.mSilentHeaderController = sectionHeaderController;
        this.mShadeListBuilderEx = shadeListBuilderEx;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        this.mStatusBarStateController.addCallback(this.mStatusBarStateCallback);
        AnonymousClass5 anonymousClass5 = this.mDndVisualEffectsFilter;
        Objects.requireNonNull(anonymousClass5);
        RankingCoordinator$$ExternalSyntheticLambda0 rankingCoordinator$$ExternalSyntheticLambda0 = new RankingCoordinator$$ExternalSyntheticLambda0();
        rankingCoordinator$$ExternalSyntheticLambda0.f$0 = anonymousClass5;
        VarHandle.storeStoreFence();
        this.mShadeListBuilderEx.setDndVisualEffectsInvalidateAction(rankingCoordinator$$ExternalSyntheticLambda0);
        notifPipeline.addPreGroupFilter(this.mSuspendedFilter);
        notifPipeline.addPreGroupFilter(anonymousClass5);
    }

    public NotifSectioner getAlertingSectioner() {
        return this.mAlertingNotifSectioner;
    }

    public NotifSectioner getMinimizedSectioner() {
        return this.mMinimizedNotifSectioner;
    }

    public NotifSectioner getSilentSectioner() {
        return this.mSilentNotifSectioner;
    }
}
