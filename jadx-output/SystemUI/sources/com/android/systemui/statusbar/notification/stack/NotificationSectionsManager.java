package com.android.systemui.statusbar.notification.stack;

import android.util.SparseArray;
import android.view.View;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.media.controls.ui.controller.KeyguardMediaController;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.render.MediaContainerController;
import com.android.systemui.statusbar.notification.collection.render.SectionHeaderController;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.StackScrollAlgorithm;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationSectionsManager implements StackScrollAlgorithm.SectionProvider {
    private static final SourceType BUNDLE;
    public static final Companion Companion = new Companion();
    private static final SourceType FOLLOWING;
    private static final SourceType GROUPING_DISABLED_SECTION;
    private static final SourceType PREVIOUS;
    private static final SourceType SECTION;
    private static final String TAG = "NotifSectionsManager";
    private final SectionHeaderController alertingHeaderController;
    private final ConfigurationController configurationController;
    private final NotificationSectionsManager$configurationListener$1 configurationListener;
    private final Set<Integer> groupingDisabledBuckets;
    private final SectionHeaderController highlightsHeaderController;
    private final SectionHeaderController incomingHeaderController;
    public boolean initialized;
    private final KeyguardMediaController keyguardMediaController;
    private final MediaContainerController mediaContainerController;
    private final NotificationRoundnessManager notificationRoundnessManager;
    private final OplusNotificationSectionsManagerEx notificationSectionsManagerEx;
    public NotificationStackScrollLayout parent;
    private final SectionHeaderController peopleHeaderController;
    public List sections;
    private final SectionHeaderController silentHeaderController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SourceType getBUNDLE() {
            return NotificationSectionsManager.BUNDLE;
        }

        public final SourceType getFOLLOWING() {
            return NotificationSectionsManager.FOLLOWING;
        }

        public final SourceType getGROUPING_DISABLED_SECTION() {
            return NotificationSectionsManager.GROUPING_DISABLED_SECTION;
        }

        public final SourceType getPREVIOUS() {
            return NotificationSectionsManager.PREVIOUS;
        }

        public final SourceType getSECTION() {
            return NotificationSectionsManager.SECTION;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class SectionBounds {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Many extends SectionBounds {
            private final ExpandableView first;
            private final ExpandableView last;

            public Many(ExpandableView expandableView, ExpandableView expandableView2) {
                this.first = expandableView;
                this.last = expandableView2;
            }

            public static /* synthetic */ Many copy$default(Many many, ExpandableView expandableView) {
                return many.copy(many.first, expandableView);
            }

            public final ExpandableView component1() {
                return this.first;
            }

            public final ExpandableView component2() {
                return this.last;
            }

            public final Many copy(ExpandableView expandableView, ExpandableView expandableView2) {
                return new Many(expandableView, expandableView2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Many)) {
                    return false;
                }
                Many many = (Many) obj;
                return Intrinsics.areEqual(this.first, many.first) && Intrinsics.areEqual(this.last, many.last);
            }

            public final ExpandableView getFirst() {
                return this.first;
            }

            public final ExpandableView getLast() {
                return this.last;
            }

            public final int hashCode() {
                return this.last.hashCode() + (this.first.hashCode() * 31);
            }

            public String toString() {
                return "Many(first=" + this.first + ", last=" + this.last + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class None extends SectionBounds {
            public static final None INSTANCE = new None();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class One extends SectionBounds {
            private final ExpandableView lone;

            public One(ExpandableView expandableView) {
                this.lone = expandableView;
            }

            public final ExpandableView component1() {
                return this.lone;
            }

            public final One copy(ExpandableView expandableView) {
                return new One(expandableView);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof One) && Intrinsics.areEqual(this.lone, ((One) obj).lone);
            }

            public final ExpandableView getLone() {
                return this.lone;
            }

            public final int hashCode() {
                return this.lone.hashCode();
            }

            public String toString() {
                return "One(lone=" + this.lone + ")";
            }
        }

        public final SectionBounds addNotif(ExpandableView expandableView) {
            if (this instanceof None) {
                return new One(expandableView);
            }
            if (this instanceof One) {
                return new Many(((One) this).getLone(), expandableView);
            }
            if (this instanceof Many) {
                return Many.copy$default((Many) this, expandableView);
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }

        public final boolean updateSection(NotificationSection notificationSection) {
            if (this instanceof None) {
                return notificationSection.setFirstVisibleChild(null) || notificationSection.setLastVisibleChild(null);
            }
            if (this instanceof One) {
                One one = (One) this;
                return notificationSection.setFirstVisibleChild(one.getLone()) || notificationSection.setLastVisibleChild(one.getLone());
            }
            if (!(this instanceof Many)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return false;
            }
            Many many = (Many) this;
            return notificationSection.setFirstVisibleChild(many.getFirst()) || notificationSection.setLastVisibleChild(many.getLast());
        }
    }

    static {
        SourceType.Companion companion = SourceType.Companion;
        SECTION = companion.from("Section");
        GROUPING_DISABLED_SECTION = companion.from("Grouping Disabled Section");
        BUNDLE = companion.from("Bundle");
        PREVIOUS = companion.from("Previous view bottom rounded");
        FOLLOWING = companion.from("Following view top rounded");
    }

    public NotificationSectionsManager(ConfigurationController configurationController, KeyguardMediaController keyguardMediaController, MediaContainerController mediaContainerController, NotificationRoundnessManager notificationRoundnessManager, SectionHeaderController sectionHeaderController, SectionHeaderController sectionHeaderController2, SectionHeaderController sectionHeaderController3, SectionHeaderController sectionHeaderController4, OplusNotificationSectionsManagerEx oplusNotificationSectionsManagerEx, SectionHeaderController sectionHeaderController5) {
        this.configurationController = configurationController;
        this.keyguardMediaController = keyguardMediaController;
        this.mediaContainerController = mediaContainerController;
        this.notificationRoundnessManager = notificationRoundnessManager;
        this.incomingHeaderController = sectionHeaderController;
        this.peopleHeaderController = sectionHeaderController2;
        this.alertingHeaderController = sectionHeaderController3;
        this.silentHeaderController = sectionHeaderController4;
        this.notificationSectionsManagerEx = oplusNotificationSectionsManagerEx;
        this.highlightsHeaderController = sectionHeaderController5;
        Set setCreateSetBuilder = SetsKt__SetsJVMKt.createSetBuilder();
        setCreateSetBuilder.add(3);
        this.groupingDisabledBuckets = SetsKt__SetsJVMKt.build(setCreateSetBuilder);
        NotificationSectionsManager$configurationListener$1 notificationSectionsManager$configurationListener$1 = new NotificationSectionsManager$configurationListener$1();
        notificationSectionsManager$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = notificationSectionsManager$configurationListener$1;
    }

    @VisibleForTesting
    public static /* synthetic */ void getAlertingHeaderView$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getHighlightsHeaderView$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getIncomingHeaderView$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getMediaControlsView$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getPeopleHeaderView$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getSilentHeaderView$annotations() {
    }

    @Override // com.android.systemui.statusbar.notification.stack.StackScrollAlgorithm.SectionProvider
    public boolean beginsSection(View view, View view2) {
        return (view == getSilentHeaderView() || view == getMediaControlsView() || view == getPeopleHeaderView() || view == getAlertingHeaderView() || view == getIncomingHeaderView() || !Intrinsics.areEqual(getBucket(view), getBucket(view2))) && !(view2 instanceof OnboardingAffordanceView);
    }

    public final SectionHeaderView getAlertingHeaderView() {
        return this.alertingHeaderController.getHeaderView();
    }

    public final Integer getBucket(View view) {
        EntryAdapter entryAdapter;
        if (this.notificationSectionsManagerEx.isUsingCustomBuket(view)) {
            return this.notificationSectionsManagerEx.getCustomBucket(view);
        }
        if (view == getSilentHeaderView()) {
            return 6;
        }
        if (view == getIncomingHeaderView()) {
            return 2;
        }
        if (view == getMediaControlsView()) {
            return 1;
        }
        if (view == getPeopleHeaderView()) {
            return 4;
        }
        if (view == getAlertingHeaderView()) {
            return 5;
        }
        if (view == getHighlightsHeaderView()) {
            return 14;
        }
        if (!(view instanceof ExpandableNotificationRow) || (entryAdapter = ((ExpandableNotificationRow) view).getEntryAdapter()) == null) {
            return null;
        }
        return Integer.valueOf(entryAdapter.getSectionBucket());
    }

    public final NotificationSection getFirstVisibleSection() {
        List<NotificationSection> list = this.sections;
        if (list == null) {
            list = null;
        }
        for (NotificationSection notificationSection : list) {
            if (notificationSection.getFirstVisibleChild() != null) {
                return notificationSection;
            }
        }
        return null;
    }

    public final SectionHeaderView getHighlightsHeaderView() {
        return this.highlightsHeaderController.getHeaderView();
    }

    public final SectionHeaderView getIncomingHeaderView() {
        return this.incomingHeaderController.getHeaderView();
    }

    public final NotificationSection getLastVisibleSection() {
        List list = this.sections;
        if (list == null) {
            list = null;
        }
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                List list2 = this.sections;
                if (list2 == null) {
                    list2 = null;
                }
                NotificationSection notificationSection = (NotificationSection) list2.get(size);
                if (notificationSection.getLastVisibleChild() != null) {
                    return notificationSection;
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        return null;
    }

    public final MediaContainerView getMediaControlsView() {
        return this.mediaContainerController.getMediaContainerView();
    }

    public final OplusNotificationSectionsManagerEx getNotificationSectionsManagerEx() {
        return this.notificationSectionsManagerEx;
    }

    public final SectionHeaderView getPeopleHeaderView() {
        return this.peopleHeaderController.getHeaderView();
    }

    public final SectionHeaderView getSilentHeaderView() {
        return this.silentHeaderController.getHeaderView();
    }

    @VisibleForTesting
    public final boolean hasIntrinsicBottomRoundness(ExpandableView expandableView) {
        return expandableView.getBottomRoundnessSources().contains(BUNDLE) || expandableView.getBottomRoundnessSources().contains(GROUPING_DISABLED_SECTION);
    }

    @VisibleForTesting
    public final boolean hasIntrinsicTopRoundness(ExpandableView expandableView) {
        return expandableView.getTopRoundnessSources().contains(BUNDLE) || expandableView.getTopRoundnessSources().contains(GROUPING_DISABLED_SECTION);
    }

    public final void initialize(NotificationStackScrollLayout notificationStackScrollLayout) {
        if (this.initialized) {
            Path$$ExternalSyntheticBUOutline0.m$1("NotificationSectionsManager already initialized");
            return;
        }
        int[] allInOrder = PriorityBucket.Companion.getAllInOrder();
        ArrayList arrayList = new ArrayList(allInOrder.length);
        for (int i : allInOrder) {
            NotificationSection notificationSection = new NotificationSection();
            notificationSection.mBucket = i;
            VarHandle.storeStoreFence();
            arrayList.add(notificationSection);
        }
        this.sections = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        this.initialized = true;
        this.parent = notificationStackScrollLayout;
        reinflateViews();
        this.configurationController.addCallback(this.configurationListener);
        this.notificationSectionsManagerEx.addPluginCallBack(notificationStackScrollLayout);
    }

    @Override // com.android.systemui.statusbar.notification.stack.StackScrollAlgorithm.SectionProvider
    public boolean isGroupingDisabled(View view) {
        return CollectionsKt___CollectionsKt.contains(this.groupingDisabledBuckets, getBucket(view));
    }

    public final boolean isInSameSection(ExpandableNotificationRow expandableNotificationRow, ExpandableNotificationRow expandableNotificationRow2) {
        return expandableNotificationRow.getEntryAdapter().getSectionBucket() == expandableNotificationRow2.getEntryAdapter().getSectionBucket();
    }

    public final void reinflateViews() {
        SectionHeaderController sectionHeaderController = this.silentHeaderController;
        NotificationStackScrollLayout notificationStackScrollLayout = this.parent;
        if (notificationStackScrollLayout == null) {
            notificationStackScrollLayout = null;
        }
        sectionHeaderController.reinflateView(notificationStackScrollLayout);
        SectionHeaderController sectionHeaderController2 = this.alertingHeaderController;
        NotificationStackScrollLayout notificationStackScrollLayout2 = this.parent;
        if (notificationStackScrollLayout2 == null) {
            notificationStackScrollLayout2 = null;
        }
        sectionHeaderController2.reinflateView(notificationStackScrollLayout2);
        SectionHeaderController sectionHeaderController3 = this.peopleHeaderController;
        NotificationStackScrollLayout notificationStackScrollLayout3 = this.parent;
        if (notificationStackScrollLayout3 == null) {
            notificationStackScrollLayout3 = null;
        }
        sectionHeaderController3.reinflateView(notificationStackScrollLayout3);
        SectionHeaderController sectionHeaderController4 = this.incomingHeaderController;
        NotificationStackScrollLayout notificationStackScrollLayout4 = this.parent;
        if (notificationStackScrollLayout4 == null) {
            notificationStackScrollLayout4 = null;
        }
        sectionHeaderController4.reinflateView(notificationStackScrollLayout4);
        MediaContainerController mediaContainerController = this.mediaContainerController;
        NotificationStackScrollLayout notificationStackScrollLayout5 = this.parent;
        mediaContainerController.reinflateView(notificationStackScrollLayout5 != null ? notificationStackScrollLayout5 : null);
        this.keyguardMediaController.attachSinglePaneContainer(getMediaControlsView());
    }

    public final boolean updateFirstAndLastViewsForAllSections(List<? extends ExpandableView> list) {
        boolean z;
        List<? extends ExpandableView> list2 = list;
        Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(list2);
        SectionBounds.None none = SectionBounds.None.INSTANCE;
        List list3 = this.sections;
        if (list3 == null) {
            list3 = null;
        }
        int size = list3.size();
        SparseArray sparseArray = size < 0 ? new SparseArray() : new SparseArray(size);
        Iterator<Object> it = sequenceAsSequence.iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                List list4 = this.sections;
                if (list4 == null) {
                    list4 = null;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    ExpandableView firstVisibleChild = ((NotificationSection) it2.next()).getFirstVisibleChild();
                    if (firstVisibleChild != null) {
                        arrayList.add(firstVisibleChild);
                    }
                }
                Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(CollectionsKt___CollectionsKt.toSet(arrayList));
                List list5 = this.sections;
                if (list5 == null) {
                    list5 = null;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = list5.iterator();
                while (it3.hasNext()) {
                    ExpandableView lastVisibleChild = ((NotificationSection) it3.next()).getLastVisibleChild();
                    if (lastVisibleChild != null) {
                        arrayList2.add(lastVisibleChild);
                    }
                }
                Set mutableSet2 = CollectionsKt___CollectionsKt.toMutableSet(CollectionsKt___CollectionsKt.toSet(arrayList2));
                List<NotificationSection> list6 = this.sections;
                if (list6 == null) {
                    list6 = null;
                }
                loop3: while (true) {
                    for (NotificationSection notificationSection : list6) {
                        SectionBounds sectionBounds = (SectionBounds) sparseArray.get(notificationSection.getBucket());
                        if (sectionBounds == null) {
                            sectionBounds = SectionBounds.None.INSTANCE;
                        }
                        z = sectionBounds.updateSection(notificationSection) || z;
                    }
                }
                List list7 = this.sections;
                if (list7 == null) {
                    list7 = null;
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it4 = list7.iterator();
                while (it4.hasNext()) {
                    ExpandableView firstVisibleChild2 = ((NotificationSection) it4.next()).getFirstVisibleChild();
                    if (firstVisibleChild2 != null) {
                        arrayList3.add(firstVisibleChild2);
                    }
                }
                List list8 = this.sections;
                List list9 = list8 != null ? list8 : null;
                ArrayList arrayList4 = new ArrayList();
                Iterator it5 = list9.iterator();
                while (it5.hasNext()) {
                    ExpandableView lastVisibleChild2 = ((NotificationSection) it5.next()).getLastVisibleChild();
                    if (lastVisibleChild2 != null) {
                        arrayList4.add(lastVisibleChild2);
                    }
                }
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    ExpandableView expandableView = (ExpandableView) obj;
                    if (!mutableSet.remove(expandableView)) {
                        expandableView.requestTopRoundness(1.0f, SECTION, expandableView.isShown() && !this.notificationRoundnessManager.mAnimatedChildren.contains(expandableView));
                    }
                }
                int size3 = arrayList4.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList4.get(i3);
                    i3++;
                    ExpandableView expandableView2 = (ExpandableView) obj2;
                    if (!mutableSet2.remove(expandableView2)) {
                        expandableView2.requestBottomRoundness(1.0f, SECTION, expandableView2.isShown() && !this.notificationRoundnessManager.mAnimatedChildren.contains(expandableView2));
                    }
                }
                Iterator it6 = mutableSet.iterator();
                while (it6.hasNext()) {
                    ((ExpandableView) it6.next()).requestTopRoundness(0.0f, SECTION);
                }
                Iterator it7 = mutableSet2.iterator();
                while (it7.hasNext()) {
                    ((ExpandableView) it7.next()).requestBottomRoundness(0.0f, SECTION);
                }
                for (ExpandableView expandableView3 : list2) {
                    int i4 = i + 1;
                    if (expandableView3 instanceof ExpandableNotificationRow) {
                        if (isGroupingDisabled(expandableView3)) {
                            expandableView3.requestRoundness(1.0f, 1.0f, GROUPING_DISABLED_SECTION);
                        } else {
                            expandableView3.requestRoundness(0.0f, 0.0f, GROUPING_DISABLED_SECTION);
                        }
                        int i5 = i - 1;
                        if (i5 >= 0) {
                            if (hasIntrinsicTopRoundness(expandableView3) && (list.get(i5) instanceof ExpandableNotificationRow) && isInSameSection((ExpandableNotificationRow) expandableView3, (ExpandableNotificationRow) list.get(i5))) {
                                list.get(i5).requestBottomRoundness(1.0f, FOLLOWING);
                            } else {
                                list.get(i5).requestBottomRoundness(0.0f, FOLLOWING);
                            }
                        }
                        if (i4 < list.size()) {
                            if (hasIntrinsicBottomRoundness(expandableView3) && (list.get(i4) instanceof ExpandableNotificationRow) && isInSameSection((ExpandableNotificationRow) expandableView3, (ExpandableNotificationRow) list.get(i4))) {
                                list.get(i4).requestTopRoundness(1.0f, PREVIOUS);
                            } else {
                                list.get(i4).requestTopRoundness(0.0f, PREVIOUS);
                            }
                        }
                    }
                    i = i4;
                }
                return z;
            }
            ExpandableView expandableView4 = (ExpandableView) it.next();
            Integer bucket = getBucket(expandableView4);
            if (bucket == null) {
                Path$$ExternalSyntheticBUOutline0.m("Cannot find section bucket for view");
                return false;
            }
            int iIntValue = bucket.intValue();
            Object obj3 = sparseArray.get(iIntValue);
            if (obj3 == null) {
                obj3 = none;
            }
            sparseArray.put(iIntValue, ((SectionBounds) obj3).addNotif(expandableView4));
        }
    }
}
