package com.android.systemui.statusbar.notification.collection;

import android.os.Looper;
import android.os.Trace;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.android.internal.util.Preconditions;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.NotificationInteractionTracker;
import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.collection.listbuilder.PipelineState;
import com.android.systemui.statusbar.notification.collection.listbuilder.SemiStableSort;
import com.android.systemui.statusbar.notification.collection.listbuilder.ShadeListBuilderHelper;
import com.android.systemui.statusbar.notification.collection.listbuilder.ShadeListBuilderLogger;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.DefaultNotifBundler;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.DefaultNotifStabilityManager;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifBundler;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Pluggable;
import com.android.systemui.statusbar.notification.collection.notifcollection.CollectionReadyForBuildListener;
import com.android.systemui.statusbar.notification.collection.render.RenderStageManager;
import com.android.systemui.util.Assert;
import com.android.systemui.util.NamedListenerSet;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.wm.shell.pip.PipTransitionState$$ExternalSyntheticBUOutline0;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import com.oplus.systemui.notification.NotificationSortEx;
import com.oplus.systemui.notification.data.NotificationForceGroupEx;
import com.oplus.systemui.notification.livealertfilter.NotificationLiveAlertFilterEx;
import com.oplus.systemui.statusbar.notification.collection.ShadeListBuilderExImpl;
import dagger.Lazy;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.properties.NotNullVar$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ShadeListBuilder implements Dumpable, PipelineDumpable {
    public static final AnonymousClass2 DEFAULT_SECTIONER = new AnonymousClass2("UnknownSection", 0);
    public static final int MAX_CONSECUTIVE_REENTRANT_REBUILDS = 3;
    public Collection mAllEntries;
    public final ShadeListBuilder$$ExternalSyntheticLambda11 mBundleChildrenComparator;
    public final NotifPipelineChoreographer mChoreographer;
    public int mConsecutiveReentrantRebuilds;
    public final DumpManager mDumpManager;
    public final ShadeListBuilder$$ExternalSyntheticLambda11 mGroupChildrenComparator;
    public final Map mGroups;
    public final Map mIdToBundleEntry;
    public final NotificationInteractionTracker mInteractionTracker;
    public int mIterationCount;
    public final ShadeListBuilderLogger mLogger;
    public NotifBundler mNotifBundler;
    public final List mNotifComparators;
    public final List mNotifFinalizeFilters;
    public final List mNotifFinalizeFiltersForKeyguard;
    public final List mNotifPreGroupFilters;
    public final List mNotifPromoters;
    public final List mNotifSections;
    public NotifStabilityManager mNotifStabilityManager;
    public final NotificationForceGroupEx mNotificationForceGroupEx;
    public final Lazy mNotificationLiveAlertFilterEx;
    public final Lazy mNotificationSortEx;
    public final NamedListenerSet mOnBeforeFinalizeFilterListeners;
    public final NamedListenerSet mOnBeforeRenderListListeners;
    public final NamedListenerSet mOnBeforeSortListeners;
    public final NamedListenerSet mOnBeforeTransformGroupsListeners;
    public OnRenderListListener mOnRenderListListener;
    public Collection mPendingEntries;
    public final PipelineState mPipelineState;
    public List mReadOnlyNewNotifList;
    public List mReadOnlyNotifList;
    public final AnonymousClass1 mReadyForBuildListener;
    public final ShadeListBuilderEx mShadeListBuilderEx;
    public final ShadeListBuilder$$ExternalSyntheticLambda0 mStableOrder;
    public final SystemClock mSystemClock;
    public final ShadeListBuilder$$ExternalSyntheticLambda10 mTopLevelComparator;
    public final ArrayList mTempSectionMembers = new ArrayList();
    public List mNotifList = new ArrayList();
    public final List mGoneNotifList = new ArrayList();
    public List mNewNotifList = new ArrayList();
    public final SemiStableSort mSemiStableSort = new SemiStableSort();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.ShadeListBuilder$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements CollectionReadyForBuildListener {
        public /* synthetic */ ShadeListBuilder this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.ShadeListBuilder$2, reason: invalid class name */
    public final class AnonymousClass2 extends NotifSectioner {
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        public final boolean isInSection(PipelineEntry pipelineEntry) {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface OnRenderListListener {
    }

    /* renamed from: $r8$lambda$jMUUAuHZVtIMMRsi2N1ab-_SXjs, reason: not valid java name */
    public static Integer m6743$r8$lambda$jMUUAuHZVtIMMRsi2N1ab_SXjs(ShadeListBuilder shadeListBuilder, PipelineEntry pipelineEntry) {
        int stableIndex;
        if (shadeListBuilder.getStabilityManager().isEntryReorderingAllowed(pipelineEntry) || pipelineEntry.getAttachState().getSectionIndex() != pipelineEntry.getPreviousAttachState().getSectionIndex() || (stableIndex = pipelineEntry.getPreviousAttachState().getStableIndex()) == -1) {
            return null;
        }
        return Integer.valueOf(stableIndex);
    }

    public static void $r8$lambda$l4PwF27vkvsssdGTFjxwGcU4jjs(ShadeListBuilder shadeListBuilder) {
        NotifSection section;
        boolean zSort;
        Iterator<? extends PipelineEntry> it;
        ShadeListBuilderEx shadeListBuilderEx = shadeListBuilder.mShadeListBuilderEx;
        ShadeListBuilderLogger shadeListBuilderLogger = shadeListBuilder.mLogger;
        Trace.beginSection("ShadeListBuilder.buildList");
        PipelineState pipelineState = shadeListBuilder.mPipelineState;
        int i = 1;
        if (pipelineState.mState >= 1) {
            PipTransitionState$$ExternalSyntheticBUOutline0.m(pipelineState.mState, "Required state is <1 but actual state is ");
            return;
        }
        ShadeListBuilder$$ExternalSyntheticLambda3 shadeListBuilder$$ExternalSyntheticLambda3 = new ShadeListBuilder$$ExternalSyntheticLambda3(i);
        shadeListBuilder$$ExternalSyntheticLambda3.f$0 = shadeListBuilder;
        VarHandle.storeStoreFence();
        BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda3);
        Collection collection = shadeListBuilder.mPendingEntries;
        if (collection != null) {
            shadeListBuilder.mAllEntries = collection;
            shadeListBuilder.mPendingEntries = null;
        }
        if (!shadeListBuilder.mNotifStabilityManager.isPipelineRunAllowed()) {
            shadeListBuilderLogger.logPipelineRunSuppressed();
            Trace.endSection();
            return;
        }
        ((NotificationLiveAlertFilterEx) shadeListBuilder.mNotificationLiveAlertFilterEx.get()).onBuildList();
        pipelineState.setState(1);
        int i2 = 2;
        pipelineState.incrementTo(2);
        for (GroupEntry groupEntry : ((ArrayMap) shadeListBuilder.mGroups).values()) {
            groupEntry.beginNewAttachState();
            groupEntry.mChildren.clear();
            groupEntry.setSummary(null);
        }
        Iterator it2 = shadeListBuilder.mAllEntries.iterator();
        while (it2.hasNext()) {
            ((NotificationEntry) it2.next()).beginNewAttachState();
        }
        for (BundleEntry bundleEntry : shadeListBuilder.mIdToBundleEntry.values()) {
            bundleEntry.beginNewAttachState();
            bundleEntry.clearChildren();
        }
        shadeListBuilder.mNotifList.clear();
        shadeListBuilder.getStabilityManager().onBeginRun$1();
        pipelineState.incrementTo(3);
        BundleCoordinator.Companion companion = BundleCoordinator.Companion;
        shadeListBuilder.filterNotifs(shadeListBuilder.mAllEntries, shadeListBuilder.mNotifList, null, shadeListBuilder.mNotifPreGroupFilters);
        pipelineState.incrementTo(4);
        List<? extends PipelineEntry> list = shadeListBuilder.mNotifList;
        List list2 = shadeListBuilder.mNewNotifList;
        Trace.beginSection("ShadeListBuilder.groupNotifs");
        NotificationForceGroupEx notificationForceGroupEx = shadeListBuilder.mNotificationForceGroupEx;
        notificationForceGroupEx.startGroupNotifs(list);
        for (Iterator<? extends PipelineEntry> it3 = list.iterator(); it3.hasNext(); it3 = it) {
            NotificationEntry notificationEntry = (NotificationEntry) it3.next();
            NotificationEntry oplusAutoGroupSummary = notificationForceGroupEx.getOplusAutoGroupSummary(notificationEntry.getSbn());
            if (notificationEntry.getSbn().isGroup() || oplusAutoGroupSummary != null) {
                String groupKey = notificationForceGroupEx.getGroupKey(notificationEntry.getSbn());
                GroupEntry groupEntry2 = (GroupEntry) ((ArrayMap) shadeListBuilder.mGroups).get(groupKey);
                if (groupEntry2 == null) {
                    ((SystemClockImpl) shadeListBuilder.mSystemClock).getClass();
                    it = it3;
                    groupEntry2 = new GroupEntry(groupKey, android.os.SystemClock.elapsedRealtime());
                    ((ArrayMap) shadeListBuilder.mGroups).put(groupKey, groupEntry2);
                    if (oplusAutoGroupSummary != null) {
                        groupEntry2.setSummary(oplusAutoGroupSummary);
                    }
                } else {
                    it = it3;
                }
                if (groupEntry2.getParent() == null) {
                    groupEntry2.setParent(GroupEntry.ROOT_ENTRY);
                    list2.add(groupEntry2);
                }
                notificationEntry.setParent(groupEntry2);
                if (notificationEntry.getSbn().getNotification().isGroupSummary()) {
                    NotificationEntry summary = groupEntry2.getSummary();
                    if (summary != null) {
                        if (oplusAutoGroupSummary != null && notificationEntry != oplusAutoGroupSummary) {
                            annulAddition(notificationEntry, list2);
                        }
                        if (oplusAutoGroupSummary == null) {
                            shadeListBuilderLogger.logDuplicateSummary(shadeListBuilder.mIterationCount, groupEntry2, summary, notificationEntry);
                            NotificationEntry notificationEntry2 = (notificationEntry.getSbn().getNotification().flags & 1024) != 0 ? notificationEntry : (summary.getSbn().getNotification().flags & 1024) != 0 ? summary : null;
                            if (notificationEntry2 != null) {
                                groupEntry2.setSummary(notificationEntry2);
                                if (notificationEntry2 == notificationEntry) {
                                    notificationEntry = summary;
                                }
                                annulAddition(notificationEntry, list2);
                            } else if (notificationEntry.getSbn().getPostTime() > summary.getSbn().getPostTime()) {
                                groupEntry2.setSummary(notificationEntry);
                                annulAddition(summary, list2);
                            } else {
                                annulAddition(notificationEntry, list2);
                            }
                        }
                    } else if (oplusAutoGroupSummary != null) {
                        groupEntry2.setSummary(oplusAutoGroupSummary);
                    } else {
                        groupEntry2.setSummary(notificationEntry);
                    }
                } else {
                    groupEntry2.mChildren.add(notificationEntry);
                }
            } else {
                String key = notificationEntry.getKey();
                if (((ArrayMap) shadeListBuilder.mGroups).containsKey(key)) {
                    shadeListBuilderLogger.logDuplicateTopLevelKey(shadeListBuilder.mIterationCount, key);
                } else {
                    notificationEntry.setParent(GroupEntry.ROOT_ENTRY);
                    list2.add(notificationEntry);
                }
                it = it3;
            }
        }
        notificationForceGroupEx.endGroupList();
        Trace.endSection();
        shadeListBuilder.applyNewNotifList();
        shadeListBuilder.pruneIncompleteGroups(shadeListBuilder.mNotifList);
        List list3 = shadeListBuilder.mNotifList;
        List list4 = shadeListBuilder.mNewNotifList;
        Trace.beginSection("ShadeListBuilder.bundleNotifs");
        Iterator it4 = list3.iterator();
        while (true) {
            int i3 = 0;
            if (!it4.hasNext()) {
                break;
            }
            PipelineEntry pipelineEntry = (PipelineEntry) it4.next();
            if (pipelineEntry instanceof ListEntry) {
                ListEntry listEntry = (ListEntry) pipelineEntry;
                String bundleIdOrNull = shadeListBuilder.getNotifBundler().getBundleIdOrNull(listEntry);
                if (bundleIdOrNull == null) {
                    ShadeListBuilder$$ExternalSyntheticLambda3 shadeListBuilder$$ExternalSyntheticLambda32 = new ShadeListBuilder$$ExternalSyntheticLambda3(i2);
                    shadeListBuilder$$ExternalSyntheticLambda32.f$0 = listEntry;
                    VarHandle.storeStoreFence();
                    BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda32);
                    list4.add(listEntry);
                } else {
                    BundleEntry bundleEntry2 = (BundleEntry) shadeListBuilder.mIdToBundleEntry.get(bundleIdOrNull);
                    if (bundleEntry2 == null) {
                        ShadeListBuilder$$ExternalSyntheticLambda3 shadeListBuilder$$ExternalSyntheticLambda33 = new ShadeListBuilder$$ExternalSyntheticLambda3(3);
                        shadeListBuilder$$ExternalSyntheticLambda33.f$0 = bundleIdOrNull;
                        VarHandle.storeStoreFence();
                        BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda33);
                    }
                    if (bundleEntry2 == null) {
                        ShadeListBuilder$$ExternalSyntheticLambda23 shadeListBuilder$$ExternalSyntheticLambda23 = new ShadeListBuilder$$ExternalSyntheticLambda23(i3);
                        shadeListBuilder$$ExternalSyntheticLambda23.f$0 = listEntry;
                        shadeListBuilder$$ExternalSyntheticLambda23.f$1 = bundleIdOrNull;
                        VarHandle.storeStoreFence();
                        BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda23);
                        list4.add(listEntry);
                    } else {
                        ShadeListBuilder$$ExternalSyntheticLambda15 shadeListBuilder$$ExternalSyntheticLambda15 = new ShadeListBuilder$$ExternalSyntheticLambda15(i);
                        shadeListBuilder$$ExternalSyntheticLambda15.f$0 = listEntry;
                        shadeListBuilder$$ExternalSyntheticLambda15.f$1 = bundleEntry2;
                        VarHandle.storeStoreFence();
                        BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda15);
                        bundleEntry2.addChild(listEntry);
                        listEntry.setParent(bundleEntry2);
                    }
                }
            }
        }
        Collection collectionValues = shadeListBuilder.mIdToBundleEntry.values();
        Iterator it5 = collectionValues.iterator();
        while (it5.hasNext()) {
            ((BundleEntry) it5.next()).setParent(GroupEntry.ROOT_ENTRY);
        }
        list4.addAll(collectionValues);
        Trace.endSection();
        shadeListBuilder.applyNewNotifList();
        BundleCoordinator.Companion companion2 = BundleCoordinator.Companion;
        List list5 = shadeListBuilder.mReadOnlyNotifList;
        Trace.beginSection("ShadeListBuilder.dispatchOnBeforeTransformGroups");
        NamedListenerSet namedListenerSet = shadeListBuilder.mOnBeforeTransformGroupsListeners;
        ShadeListBuilder$$ExternalSyntheticLambda16 shadeListBuilder$$ExternalSyntheticLambda16 = new ShadeListBuilder$$ExternalSyntheticLambda16(0);
        shadeListBuilder$$ExternalSyntheticLambda16.f$0 = list5;
        VarHandle.storeStoreFence();
        namedListenerSet.forEachTraced(shadeListBuilder$$ExternalSyntheticLambda16);
        Trace.endSection();
        pipelineState.incrementTo(5);
        List list6 = shadeListBuilder.mNotifList;
        Trace.beginSection("ShadeListBuilder.promoteNotifs");
        int i4 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list6;
            if (i4 >= arrayList.size()) {
                break;
            }
            PipelineEntry pipelineEntry2 = (PipelineEntry) arrayList.get(i4);
            if (pipelineEntry2 instanceof GroupEntry) {
                List<NotificationEntry> rawChildren = ((GroupEntry) pipelineEntry2).getRawChildren();
                ShadeListBuilder$$ExternalSyntheticLambda20 shadeListBuilder$$ExternalSyntheticLambda20 = new ShadeListBuilder$$ExternalSyntheticLambda20();
                shadeListBuilder$$ExternalSyntheticLambda20.f$0 = shadeListBuilder;
                shadeListBuilder$$ExternalSyntheticLambda20.f$1 = arrayList;
                VarHandle.storeStoreFence();
                rawChildren.removeIf(shadeListBuilder$$ExternalSyntheticLambda20);
            }
            i4++;
        }
        Trace.endSection();
        shadeListBuilder.pruneIncompleteGroups(shadeListBuilder.mNotifList);
        pipelineState.incrementTo(6);
        List list7 = shadeListBuilder.mNotifList;
        if (!shadeListBuilder.getStabilityManager().isEveryChangeAllowed() || shadeListBuilderEx.isHeadsUpAnimatingAway()) {
            Trace.beginSection("ShadeListBuilder.stabilizeGroupingNotifs");
            int i5 = 0;
            while (true) {
                ArrayList arrayList2 = (ArrayList) list7;
                if (i5 >= arrayList2.size()) {
                    break;
                }
                PipelineEntry pipelineEntry3 = (PipelineEntry) arrayList2.get(i5);
                if (pipelineEntry3 instanceof BundleEntry) {
                    List<ListEntry> rawChildren2 = ((BundleEntry) pipelineEntry3).getRawChildren();
                    int i6 = 0;
                    while (i6 < rawChildren2.size()) {
                        ListEntry listEntry2 = rawChildren2.get(i6);
                        if (shadeListBuilder.maybeSuppressParentChange(listEntry2, arrayList2)) {
                            rawChildren2.remove(i6);
                            i6--;
                        }
                        if (listEntry2 instanceof GroupEntry) {
                            List<NotificationEntry> rawChildren3 = ((GroupEntry) listEntry2).getRawChildren();
                            int i7 = 0;
                            while (i7 < rawChildren3.size()) {
                                if (shadeListBuilder.maybeSuppressParentChange(rawChildren3.get(i7), arrayList2)) {
                                    rawChildren3.remove(i7);
                                    i7--;
                                }
                                i7++;
                            }
                        }
                        i6++;
                    }
                } else if (pipelineEntry3 instanceof GroupEntry) {
                    GroupEntry groupEntry3 = (GroupEntry) pipelineEntry3;
                    List<NotificationEntry> rawChildren4 = groupEntry3.getRawChildren();
                    int i8 = 0;
                    while (i8 < groupEntry3.getChildren().size()) {
                        if (shadeListBuilder.maybeSuppressParentChange(rawChildren4.get(i8), arrayList2)) {
                            rawChildren4.remove(i8);
                            i8--;
                        }
                        i8++;
                    }
                } else if ((pipelineEntry3 instanceof NotificationEntry) && shadeListBuilder.maybeSuppressParentChange((NotificationEntry) pipelineEntry3, arrayList2)) {
                    arrayList2.remove(i5);
                    i5--;
                }
                i5++;
            }
            Trace.endSection();
        }
        BundleCoordinator.Companion companion3 = BundleCoordinator.Companion;
        List list8 = shadeListBuilder.mReadOnlyNotifList;
        Trace.beginSection("ShadeListBuilder.dispatchOnBeforeSort");
        NamedListenerSet namedListenerSet2 = shadeListBuilder.mOnBeforeSortListeners;
        ShadeListBuilder$$ExternalSyntheticLambda16 shadeListBuilder$$ExternalSyntheticLambda162 = new ShadeListBuilder$$ExternalSyntheticLambda16(1);
        shadeListBuilder$$ExternalSyntheticLambda162.f$0 = list8;
        VarHandle.storeStoreFence();
        namedListenerSet2.forEachTraced(shadeListBuilder$$ExternalSyntheticLambda162);
        Trace.endSection();
        pipelineState.incrementTo(7);
        Trace.beginSection("ShadeListBuilder.assignSections");
        for (PipelineEntry pipelineEntry4 : shadeListBuilder.mNotifList) {
            for (int i9 = 0; i9 < ((ArrayList) shadeListBuilder.mNotifSections).size(); i9++) {
                NotifSection section2 = (NotifSection) ((ArrayList) shadeListBuilder.mNotifSections).get(i9);
                if (section2.getSectioner().isInSection(pipelineEntry4)) {
                    ListAttachState previousAttachState = pipelineEntry4.getPreviousAttachState();
                    ListEntry listEntryAsListEntry = pipelineEntry4.asListEntry();
                    if (listEntryAsListEntry != null && listEntryAsListEntry.wasAttachedInPreviousPass() && section2 != previousAttachState.getSection() && !shadeListBuilder.getStabilityManager().isSectionChangeAllowed(listEntryAsListEntry.getRepresentativeEntry())) {
                        pipelineEntry4.getAttachState().getSuppressedChanges().setSection(section2);
                        if (previousAttachState.getSection() != null) {
                            section2 = previousAttachState.getSection();
                        } else {
                            Log.e("ShadeListBuilder", "findSection: prevAttachState.getSection() == null");
                        }
                    }
                    setEntrySection(pipelineEntry4, section2);
                    if (pipelineEntry4 instanceof GroupEntry) {
                        Iterator<NotificationEntry> it6 = ((GroupEntry) pipelineEntry4).getChildren().iterator();
                        while (it6.hasNext()) {
                            setEntrySection(it6.next(), section2);
                        }
                    } else if (pipelineEntry4 instanceof BundleEntry) {
                        for (ListEntry listEntry3 : ((BundleEntry) pipelineEntry4).getChildren()) {
                            setEntrySection(listEntry3, section2);
                            if (listEntry3 instanceof GroupEntry) {
                                Iterator<NotificationEntry> it7 = ((GroupEntry) listEntry3).getChildren().iterator();
                                while (it7.hasNext()) {
                                    setEntrySection(it7.next(), section2);
                                }
                            }
                        }
                    }
                }
            }
            a$$ExternalSyntheticBUOutline0.m("Missing default sectioner!");
            return;
        }
        Trace.endSection();
        Trace.beginSection("ShadeListBuilder.notifySectionEntriesUpdated");
        shadeListBuilder.mTempSectionMembers.clear();
        for (NotifSection notifSection : shadeListBuilder.mNotifSections) {
            for (PipelineEntry pipelineEntry5 : shadeListBuilder.mNotifList) {
                if (notifSection == pipelineEntry5.getSection()) {
                    shadeListBuilder.mTempSectionMembers.add(pipelineEntry5);
                }
            }
            Trace.beginSection(notifSection.getLabel());
            notifSection.getSectioner().onEntriesUpdated(shadeListBuilder.mTempSectionMembers);
            Trace.endSection();
            shadeListBuilder.mTempSectionMembers.clear();
        }
        Trace.endSection();
        Trace.beginSection("ShadeListBuilder.sortListAndGroups");
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = shadeListBuilder.mStableOrder;
        SemiStableSort semiStableSort = shadeListBuilder.mSemiStableSort;
        boolean zStabilizeTo = true;
        for (PipelineEntry pipelineEntry6 : shadeListBuilder.mNotifList) {
            if (pipelineEntry6 instanceof GroupEntry) {
                zStabilizeTo &= shadeListBuilder.sortGroupChildren(((GroupEntry) pipelineEntry6).getRawChildren());
            } else if (pipelineEntry6 instanceof BundleEntry) {
                BundleEntry bundleEntry3 = (BundleEntry) pipelineEntry6;
                List<ListEntry> rawChildren5 = bundleEntry3.getRawChildren();
                boolean zIsEveryChangeAllowed = shadeListBuilder.getStabilityManager().isEveryChangeAllowed();
                ShadeListBuilder$$ExternalSyntheticLambda11 shadeListBuilder$$ExternalSyntheticLambda11 = shadeListBuilder.mBundleChildrenComparator;
                if (zIsEveryChangeAllowed) {
                    rawChildren5.sort(shadeListBuilder$$ExternalSyntheticLambda11);
                    zSort = true;
                } else {
                    zSort = semiStableSort.sort(rawChildren5, shadeListBuilder$$ExternalSyntheticLambda0, shadeListBuilder$$ExternalSyntheticLambda11);
                }
                zStabilizeTo &= zSort;
                for (ListEntry listEntry4 : bundleEntry3.getChildren()) {
                    if (listEntry4 instanceof GroupEntry) {
                        zStabilizeTo &= shadeListBuilder.sortGroupChildren(((GroupEntry) listEntry4).getRawChildren());
                    }
                }
            }
        }
        ((ArrayList) shadeListBuilder.mNotifList).sort(shadeListBuilder.mTopLevelComparator);
        if (!shadeListBuilder.getStabilityManager().isEveryChangeAllowed()) {
            Iterator<List<PipelineEntry>> it8 = ShadeListBuilderHelper.INSTANCE.getSectionSubLists(shadeListBuilder.mNotifList).iterator();
            while (it8.hasNext()) {
                zStabilizeTo &= semiStableSort.stabilizeTo(it8.next(), shadeListBuilder$$ExternalSyntheticLambda0, shadeListBuilder.mNewNotifList);
            }
            shadeListBuilder.applyNewNotifList();
        }
        ArrayList arrayList3 = (ArrayList) shadeListBuilder.mNotifList;
        if (arrayList3.size() != 0) {
            NotifSection section3 = ((PipelineEntry) arrayList3.get(0)).getSection();
            Objects.requireNonNull(section3);
            int i10 = 0;
            for (int i11 = 0; i11 < arrayList3.size(); i11++) {
                PipelineEntry pipelineEntry7 = (PipelineEntry) arrayList3.get(i11);
                NotifSection section4 = pipelineEntry7.getSection();
                Objects.requireNonNull(section4);
                if (section4.getIndex() != section3.getIndex()) {
                    i10 = 0;
                    section3 = section4;
                }
                int i12 = i10 + 1;
                pipelineEntry7.getAttachState().setStableIndex(i10);
                if (pipelineEntry7 instanceof GroupEntry) {
                    GroupEntry groupEntry4 = (GroupEntry) pipelineEntry7;
                    NotificationEntry summary2 = groupEntry4.getSummary();
                    if (summary2 != null) {
                        summary2.getAttachState().setStableIndex(i12);
                        i12 = i10 + 2;
                    }
                    Iterator<NotificationEntry> it9 = groupEntry4.getChildren().iterator();
                    while (it9.hasNext()) {
                        it9.next().getAttachState().setStableIndex(i12);
                        i12++;
                    }
                    shadeListBuilderEx.dealLabel(groupEntry4);
                } else if (pipelineEntry7 instanceof BundleEntry) {
                    for (ListEntry listEntry5 : ((BundleEntry) pipelineEntry7).getChildren()) {
                        int i13 = i12 + 1;
                        listEntry5.getAttachState().setStableIndex(i12);
                        if (listEntry5 instanceof GroupEntry) {
                            GroupEntry groupEntry5 = (GroupEntry) listEntry5;
                            NotificationEntry summary3 = groupEntry5.getSummary();
                            if (summary3 != null) {
                                summary3.getAttachState().setStableIndex(i13);
                                i13 = i12 + 2;
                            }
                            Iterator<NotificationEntry> it10 = groupEntry5.getChildren().iterator();
                            while (it10.hasNext()) {
                                it10.next().getAttachState().setStableIndex(i13);
                                i13++;
                            }
                        }
                        i12 = i13;
                    }
                }
                i10 = i12;
            }
        }
        if (!zStabilizeTo) {
            shadeListBuilder.getStabilityManager().onEntryReorderSuppressed();
        }
        Trace.endSection();
        BundleCoordinator.Companion companion4 = BundleCoordinator.Companion;
        List list9 = shadeListBuilder.mReadOnlyNotifList;
        Trace.beginSection("ShadeListBuilder.dispatchOnBeforeFinalizeFilter");
        NamedListenerSet namedListenerSet3 = shadeListBuilder.mOnBeforeFinalizeFilterListeners;
        ShadeListBuilder$$ExternalSyntheticLambda16 shadeListBuilder$$ExternalSyntheticLambda163 = new ShadeListBuilder$$ExternalSyntheticLambda16(3);
        shadeListBuilder$$ExternalSyntheticLambda163.f$0 = list9;
        VarHandle.storeStoreFence();
        namedListenerSet3.forEachTraced(shadeListBuilder$$ExternalSyntheticLambda163);
        Trace.endSection();
        pipelineState.incrementTo(8);
        shadeListBuilder.filterNotifs(shadeListBuilder.mNotifList, shadeListBuilder.mNewNotifList, null, shadeListBuilder.mNotifFinalizeFilters);
        shadeListBuilder.applyNewNotifList();
        shadeListBuilder.pruneIncompleteGroups(shadeListBuilder.mNotifList);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayMap arrayMap = new ArrayMap();
        for (PipelineEntry pipelineEntry8 : shadeListBuilder.mNotifList) {
            NotifSection section5 = pipelineEntry8.getAttachState().getSection();
            if (section5 != null) {
                linkedHashMap.put(pipelineEntry8, section5);
            }
            if (pipelineEntry8 instanceof GroupEntry) {
                GroupEntry groupEntry6 = (GroupEntry) pipelineEntry8;
                Iterator<NotificationEntry> it11 = groupEntry6.getChildren().iterator();
                while (it11.hasNext()) {
                    arrayMap.put(it11.next().getKey(), groupEntry6.getKey());
                }
            }
        }
        shadeListBuilder.filterNotifs(shadeListBuilder.mNotifList, shadeListBuilder.mNewNotifList, shadeListBuilder.mGoneNotifList, shadeListBuilder.mNotifFinalizeFiltersForKeyguard);
        shadeListBuilder.applyNewNotifList();
        shadeListBuilder.pruneIncompleteGroups(shadeListBuilder.mNotifList);
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.addAll(shadeListBuilder.mNotifList);
        Set setNewSetFromMap2 = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap2.addAll(shadeListBuilder.mGoneNotifList);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (PipelineEntry pipelineEntry9 : linkedHashMap.keySet()) {
            if (setNewSetFromMap.contains(pipelineEntry9)) {
                NotifSection section6 = pipelineEntry9.getAttachState().getSection();
                if (section6 != null) {
                    linkedHashMap2.put(pipelineEntry9, section6);
                }
            } else if (setNewSetFromMap2.contains(pipelineEntry9)) {
                linkedHashMap2.put(pipelineEntry9, (NotifSection) linkedHashMap.get(pipelineEntry9));
            } else if (pipelineEntry9 instanceof GroupEntry) {
                GroupEntry groupEntry7 = (GroupEntry) pipelineEntry9;
                NotifSection notifSection2 = (NotifSection) linkedHashMap.get(pipelineEntry9);
                for (PipelineEntry pipelineEntry10 : shadeListBuilder.mNotifList) {
                    int i14 = i;
                    if (linkedHashMap2.containsKey(pipelineEntry10)) {
                        i = i14;
                    } else if (pipelineEntry10 instanceof NotificationEntry) {
                        NotificationEntry notificationEntry3 = (NotificationEntry) pipelineEntry10;
                        ShadeListBuilderEx shadeListBuilderEx2 = shadeListBuilderEx;
                        if (groupEntry7.getKey().equals(arrayMap.get(notificationEntry3.getKey()))) {
                            NotifSection section7 = notificationEntry3.getAttachState().getSection();
                            if (section7 == null) {
                                section7 = notifSection2;
                            }
                            linkedHashMap2.put(pipelineEntry10, section7);
                        }
                        i = i14;
                        shadeListBuilderEx = shadeListBuilderEx2;
                    } else {
                        i = i14;
                    }
                }
            }
            i = i;
            shadeListBuilderEx = shadeListBuilderEx;
        }
        ShadeListBuilderEx shadeListBuilderEx3 = shadeListBuilderEx;
        for (PipelineEntry pipelineEntry11 : shadeListBuilder.mNotifList) {
            if (!linkedHashMap2.containsKey(pipelineEntry11) && (section = pipelineEntry11.getAttachState().getSection()) != null) {
                linkedHashMap2.put(pipelineEntry11, section);
            }
        }
        pipelineState.incrementTo(9);
        if (!shadeListBuilderEx3.isOplusLogic()) {
            Trace.beginSection("ShadeListBuilder.logChanges");
            Iterator it12 = shadeListBuilder.mAllEntries.iterator();
            while (it12.hasNext()) {
                shadeListBuilder.logAttachStateChanges((NotificationEntry) it12.next());
            }
            Iterator it13 = ((ArrayMap) shadeListBuilder.mGroups).values().iterator();
            while (it13.hasNext()) {
                shadeListBuilder.logAttachStateChanges((GroupEntry) it13.next());
            }
            Trace.endSection();
        }
        Trace.beginSection("ShadeListBuilder.freeEmptyGroups");
        ((ArrayMap) shadeListBuilder.mGroups).values().removeIf(new ShadeListBuilder$$ExternalSyntheticLambda17());
        Trace.endSection();
        BundleCoordinator.Companion companion5 = BundleCoordinator.Companion;
        Trace.beginSection("ShadeListBuilder.cleanupPluggables");
        callOnCleanup(shadeListBuilder.mNotifPreGroupFilters);
        callOnCleanup(shadeListBuilder.mNotifPromoters);
        callOnCleanup(shadeListBuilder.mNotifFinalizeFilters);
        callOnCleanup(shadeListBuilder.mNotifComparators);
        for (int i15 = 0; i15 < ((ArrayList) shadeListBuilder.mNotifSections).size(); i15++) {
            NotifSection notifSection3 = (NotifSection) ((ArrayList) shadeListBuilder.mNotifSections).get(i15);
            notifSection3.getSectioner().getClass();
            notifSection3.getComparator();
        }
        callOnCleanup(List.of(shadeListBuilder.getStabilityManager()));
        Trace.endSection();
        BundleCoordinator.Companion companion6 = BundleCoordinator.Companion;
        List list10 = shadeListBuilder.mReadOnlyNotifList;
        Trace.beginSection("ShadeListBuilder.dispatchOnBeforeRenderList");
        NamedListenerSet namedListenerSet4 = shadeListBuilder.mOnBeforeRenderListListeners;
        ShadeListBuilder$$ExternalSyntheticLambda16 shadeListBuilder$$ExternalSyntheticLambda164 = new ShadeListBuilder$$ExternalSyntheticLambda16(2);
        shadeListBuilder$$ExternalSyntheticLambda164.f$0 = list10;
        VarHandle.storeStoreFence();
        namedListenerSet4.forEachTraced(shadeListBuilder$$ExternalSyntheticLambda164);
        Trace.endSection();
        Trace.beginSection("ShadeListBuilder.onRenderList");
        OnRenderListListener onRenderListListener = shadeListBuilder.mOnRenderListListener;
        if (onRenderListListener != null) {
            RenderStageManager.access$onRenderList(((RenderStageManager.AnonymousClass1) onRenderListListener).$tmp0, shadeListBuilder.mReadOnlyNotifList, shadeListBuilder.mGoneNotifList, linkedHashMap2);
        }
        Trace.endSection();
        Trace.beginSection("ShadeListBuilder.logEndBuildList");
        ShadeListBuilderLogger shadeListBuilderLogger2 = shadeListBuilder.mLogger;
        int i16 = shadeListBuilder.mIterationCount;
        List list11 = shadeListBuilder.mReadOnlyNotifList;
        boolean z = !shadeListBuilder.mNotifStabilityManager.isEveryChangeAllowed();
        Trace.beginSection("ShadeListBuilder.logEndBuildList");
        int size = list11.size();
        int i17 = 0;
        int size2 = 0;
        int i18 = 0;
        int size3 = 0;
        while (i17 < size) {
            PipelineEntry pipelineEntry12 = (PipelineEntry) list11.get(i17);
            if (pipelineEntry12 instanceof GroupEntry) {
                size2 += ((GroupEntry) pipelineEntry12).getChildren().size();
            } else if (pipelineEntry12 instanceof BundleEntry) {
                BundleEntry bundleEntry4 = (BundleEntry) pipelineEntry12;
                int size4 = bundleEntry4.getChildren().size();
                i18 += size4;
                int i19 = 0;
                while (i19 < size4) {
                    ListEntry listEntry6 = bundleEntry4.getChildren().get(i19);
                    int i20 = i17;
                    if (listEntry6 instanceof GroupEntry) {
                        size3 = ((GroupEntry) listEntry6).getChildren().size() + size3;
                    }
                    i19++;
                    i17 = i20;
                }
            }
            i17++;
        }
        shadeListBuilderLogger2.logEndBuildList(i16, size, size2, i18, size3, z);
        Trace.endSection();
        if (shadeListBuilder.mIterationCount % 10 == 0) {
            Trace.beginSection("ShadeListBuilder.logFinalList");
            shadeListBuilderLogger.logFinalList(shadeListBuilder.mNotifList);
            Trace.endSection();
        }
        Trace.endSection();
        pipelineState.setState(0);
        shadeListBuilder.mIterationCount++;
        Trace.endSection();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda11] */
    /* JADX WARN: Type inference failed for: r2v18, types: [com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda11] */
    public ShadeListBuilder(DumpManager dumpManager, NotifPipelineChoreographer notifPipelineChoreographer, NotificationInteractionTracker notificationInteractionTracker, ShadeListBuilderLogger shadeListBuilderLogger, SystemClock systemClock, ShadeListBuilderEx shadeListBuilderEx, NotificationForceGroupEx notificationForceGroupEx, Lazy lazy, Lazy lazy2) {
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = new ShadeListBuilder$$ExternalSyntheticLambda0(7);
        shadeListBuilder$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mStableOrder = shadeListBuilder$$ExternalSyntheticLambda0;
        PipelineState pipelineState = new PipelineState();
        final int i = 0;
        pipelineState.mState = 0;
        this.mPipelineState = pipelineState;
        this.mGroups = new ArrayMap();
        List<NotifSectioner> list = Collections.EMPTY_LIST;
        this.mAllEntries = list;
        this.mPendingEntries = null;
        this.mIterationCount = 0;
        this.mNotifPreGroupFilters = new ArrayList();
        this.mNotifPromoters = new ArrayList();
        this.mNotifFinalizeFilters = new ArrayList();
        this.mNotifFinalizeFiltersForKeyguard = new ArrayList();
        this.mNotifComparators = new ArrayList();
        this.mNotifSections = new ArrayList();
        this.mIdToBundleEntry = new HashMap();
        this.mOnBeforeTransformGroupsListeners = new NamedListenerSet();
        this.mOnBeforeSortListeners = new NamedListenerSet();
        this.mOnBeforeFinalizeFilterListeners = new NamedListenerSet();
        this.mOnBeforeRenderListListeners = new NamedListenerSet();
        this.mReadOnlyNotifList = Collections.unmodifiableList(this.mNotifList);
        this.mReadOnlyNewNotifList = Collections.unmodifiableList(this.mNewNotifList);
        this.mConsecutiveReentrantRebuilds = 0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mReadyForBuildListener = anonymousClass1;
        ShadeListBuilder$$ExternalSyntheticLambda10 shadeListBuilder$$ExternalSyntheticLambda10 = new ShadeListBuilder$$ExternalSyntheticLambda10();
        shadeListBuilder$$ExternalSyntheticLambda10.f$0 = this;
        VarHandle.storeStoreFence();
        this.mTopLevelComparator = shadeListBuilder$$ExternalSyntheticLambda10;
        this.mGroupChildrenComparator = new Comparator() { // from class: com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda11
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        NotificationEntry notificationEntry = (NotificationEntry) obj;
                        NotificationEntry notificationEntry2 = (NotificationEntry) obj2;
                        int iCompare = Integer.compare(notificationEntry.getRepresentativeEntry().getRanking().getRank(), notificationEntry2.getRepresentativeEntry().getRanking().getRank());
                        return iCompare != 0 ? iCompare : Long.compare(notificationEntry.getRepresentativeEntry().getSbn().getNotification().getWhen(), notificationEntry2.getRepresentativeEntry().getSbn().getNotification().getWhen()) * (-1);
                    default:
                        ListEntry listEntry = (ListEntry) obj;
                        ListEntry listEntry2 = (ListEntry) obj2;
                        int iCompare2 = Integer.compare(listEntry.getRepresentativeEntry().getRanking().getRank(), listEntry2.getRepresentativeEntry().getRanking().getRank());
                        return iCompare2 != 0 ? iCompare2 : Long.compare(listEntry.getRepresentativeEntry().getSbn().getNotification().getWhen(), listEntry2.getRepresentativeEntry().getSbn().getNotification().getWhen()) * (-1);
                }
            }
        };
        final int i2 = 1;
        this.mBundleChildrenComparator = new Comparator() { // from class: com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda11
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        NotificationEntry notificationEntry = (NotificationEntry) obj;
                        NotificationEntry notificationEntry2 = (NotificationEntry) obj2;
                        int iCompare = Integer.compare(notificationEntry.getRepresentativeEntry().getRanking().getRank(), notificationEntry2.getRepresentativeEntry().getRanking().getRank());
                        return iCompare != 0 ? iCompare : Long.compare(notificationEntry.getRepresentativeEntry().getSbn().getNotification().getWhen(), notificationEntry2.getRepresentativeEntry().getSbn().getNotification().getWhen()) * (-1);
                    default:
                        ListEntry listEntry = (ListEntry) obj;
                        ListEntry listEntry2 = (ListEntry) obj2;
                        int iCompare2 = Integer.compare(listEntry.getRepresentativeEntry().getRanking().getRank(), listEntry2.getRepresentativeEntry().getRanking().getRank());
                        return iCompare2 != 0 ? iCompare2 : Long.compare(listEntry.getRepresentativeEntry().getSbn().getNotification().getWhen(), listEntry2.getRepresentativeEntry().getSbn().getNotification().getWhen()) * (-1);
                }
            }
        };
        this.mSystemClock = systemClock;
        this.mLogger = shadeListBuilderLogger;
        this.mInteractionTracker = notificationInteractionTracker;
        this.mChoreographer = notifPipelineChoreographer;
        this.mDumpManager = dumpManager;
        this.mNotificationLiveAlertFilterEx = lazy2;
        setSectioners(list);
        this.mShadeListBuilderEx = shadeListBuilderEx;
        this.mNotificationForceGroupEx = notificationForceGroupEx;
        this.mNotificationSortEx = lazy;
    }

    public static void annulAddition(PipelineEntry pipelineEntry, List list) {
        PipelineEntry parent = pipelineEntry.getParent();
        if (parent == null) {
            NotNullVar$$ExternalSyntheticBUOutline0.m("Cannot nullify addition of ", pipelineEntry.getKey(), ": no parent.");
            return;
        }
        if (parent == GroupEntry.ROOT_ENTRY && list.contains(pipelineEntry)) {
            NotNullVar$$ExternalSyntheticBUOutline0.m("Cannot nullify addition of ", pipelineEntry.getKey(), ": it's still in the shade list.");
            return;
        }
        if (pipelineEntry instanceof GroupEntry) {
            GroupEntry groupEntry = (GroupEntry) pipelineEntry;
            if (groupEntry.getSummary() != null) {
                NotNullVar$$ExternalSyntheticBUOutline0.m("Cannot nullify group ", groupEntry.getKey(), ": summary is not null");
                return;
            } else if (!groupEntry.getChildren().isEmpty()) {
                NotNullVar$$ExternalSyntheticBUOutline0.m("Cannot nullify group ", groupEntry.getKey(), ": still has children");
                return;
            }
        } else if (pipelineEntry instanceof BundleEntry) {
            BundleEntry bundleEntry = (BundleEntry) pipelineEntry;
            if (!bundleEntry.getChildren().isEmpty()) {
                NotNullVar$$ExternalSyntheticBUOutline0.m("Cannot nullify bundle ", bundleEntry.getKey(), ": still has children");
                return;
            }
        }
        if (parent instanceof GroupEntry) {
            GroupEntry groupEntry2 = (GroupEntry) parent;
            if (pipelineEntry == groupEntry2.getSummary() || groupEntry2.getChildren().contains(pipelineEntry)) {
                NotNullVar$$ExternalSyntheticBUOutline0.m("Cannot nullify addition of child ", pipelineEntry.getKey(), ": it's still attached to its parent.");
                return;
            }
        } else if ((parent instanceof BundleEntry) && ((BundleEntry) parent).getChildren().contains(pipelineEntry)) {
            NotNullVar$$ExternalSyntheticBUOutline0.m("Cannot nullify addition of child ", pipelineEntry.getKey(), ": it's still attached to its parent.");
            return;
        }
        pipelineEntry.getAttachState().detach();
    }

    public static boolean applyFilters(NotificationEntry notificationEntry, long j, List list) {
        NotifFilter notifFilter;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                notifFilter = null;
                break;
            }
            notifFilter = (NotifFilter) list.get(i);
            if (notifFilter.shouldFilterOut(notificationEntry, j)) {
                break;
            }
            i++;
        }
        notificationEntry.getAttachState().setExcludingFilter(notifFilter);
        if (notifFilter != null && notificationEntry.getRow() != null) {
            notificationEntry.getRow().initializationTime = -1L;
        }
        return notifFilter != null;
    }

    public static void callOnCleanup(List list) {
        for (int i = 0; i < list.size(); i++) {
            ((Pluggable) list.get(i)).onCleanup();
        }
    }

    private NotifBundler getNotifBundler() {
        NotifBundler notifBundler = this.mNotifBundler;
        return notifBundler == null ? DefaultNotifBundler.INSTANCE : notifBundler;
    }

    private NotifStabilityManager getStabilityManager() {
        NotifStabilityManager notifStabilityManager = this.mNotifStabilityManager;
        return notifStabilityManager == null ? DefaultNotifStabilityManager.INSTANCE : notifStabilityManager;
    }

    public static <T> boolean isSorted(List<T> list, Comparator<? super T> comparator) {
        if (list.size() <= 1) {
            return true;
        }
        Iterator<T> it = list.iterator();
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public static void setEntrySection(PipelineEntry pipelineEntry, NotifSection notifSection) {
        NotificationEntry representativeEntry;
        pipelineEntry.getAttachState().setSection(notifSection);
        ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
        if (listEntryAsListEntry == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null) {
            return;
        }
        representativeEntry.getAttachState().setSection(notifSection);
        if (notifSection != null) {
            representativeEntry.setBucket(notifSection.getBucket());
        }
    }

    public final void applyFilterToGroup(GroupEntry groupEntry, long j, List list, List list2) {
        NotificationEntry representativeEntry = groupEntry.getRepresentativeEntry();
        if (applyFilters(representativeEntry, j, list2)) {
            groupEntry.setSummary(null);
            representativeEntry.getAttachState().detach();
        }
        ShadeListBuilderEx shadeListBuilderEx = this.mShadeListBuilderEx;
        shadeListBuilderEx.getClass();
        if (!(shadeListBuilderEx instanceof ShadeListBuilderExImpl) || list == null) {
            List<NotificationEntry> rawChildren = groupEntry.getRawChildren();
            for (int size = rawChildren.size() - 1; size >= 0; size--) {
                NotificationEntry notificationEntry = rawChildren.get(size);
                if (applyFilters(notificationEntry, j, list2)) {
                    rawChildren.remove(notificationEntry);
                    notificationEntry.getAttachState().detach();
                }
            }
            return;
        }
        List<NotificationEntry> rawChildren2 = groupEntry.getRawChildren();
        ArrayList arrayList = new ArrayList();
        for (int size2 = rawChildren2.size() - 1; size2 >= 0; size2--) {
            NotificationEntry notificationEntry2 = rawChildren2.get(size2);
            if (applyFilters(notificationEntry2, j, list2)) {
                arrayList.add(notificationEntry2);
            }
        }
        if (arrayList.size() == rawChildren2.size()) {
            groupEntry.setSummary(representativeEntry);
            groupEntry.getAttachState().detach();
            list.add(groupEntry);
            return;
        }
        int size3 = arrayList.size();
        int i = 0;
        while (i < size3) {
            Object obj = arrayList.get(i);
            i++;
            NotificationEntry notificationEntry3 = (NotificationEntry) obj;
            rawChildren2.remove(notificationEntry3);
            notificationEntry3.getAttachState().detach();
        }
    }

    public final void applyNewNotifList() {
        this.mNotifList.clear();
        List list = this.mNotifList;
        this.mNotifList = this.mNewNotifList;
        this.mNewNotifList = list;
        List list2 = this.mReadOnlyNotifList;
        this.mReadOnlyNotifList = this.mReadOnlyNewNotifList;
        this.mReadOnlyNewNotifList = list2;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return;
        }
        printWriter.println("\tShadeListBuilder shade notifications:");
        if (getShadeList().size() == 0) {
            printWriter.println("\t\t None");
        }
        printWriter.println(ListDumper.dumpTree(getShadeList(), this.mInteractionTracker, "\t\t", ""));
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public final void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump("choreographer", this.mChoreographer);
        pipelineDumper.dump("notifPreGroupFilters", this.mNotifPreGroupFilters);
        pipelineDumper.dump("onBeforeTransformGroupsListeners", this.mOnBeforeTransformGroupsListeners);
        pipelineDumper.dump("notifPromoters", this.mNotifPromoters);
        pipelineDumper.dump("onBeforeSortListeners", this.mOnBeforeSortListeners);
        pipelineDumper.dump("notifSections", this.mNotifSections);
        pipelineDumper.dump("notifComparators", this.mNotifComparators);
        pipelineDumper.dump("onBeforeFinalizeFilterListeners", this.mOnBeforeFinalizeFilterListeners);
        pipelineDumper.dump("notifFinalizeFilters", this.mNotifFinalizeFilters);
        pipelineDumper.dump("onBeforeRenderListListeners", this.mOnBeforeRenderListListeners);
        pipelineDumper.dump("onRenderListListener", this.mOnRenderListListener);
    }

    public final void filterNotifs(Collection collection, List list, List list2, List list3) {
        List list4;
        List list5;
        ShadeListBuilder shadeListBuilder;
        int i;
        List list6;
        List list7;
        Trace.beginSection("ShadeListBuilder.filterNotifs");
        ((SystemClockImpl) this.mSystemClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        if (list2 != null) {
            list2.clear();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof BundleEntry) {
                BundleEntry bundleEntry = (BundleEntry) pipelineEntry;
                List<ListEntry> children = bundleEntry.getChildren();
                ArrayList arrayList = new ArrayList();
                Iterator<ListEntry> it2 = children.iterator();
                while (true) {
                    i = 0;
                    if (!it2.hasNext()) {
                        break;
                    }
                    ListEntry next = it2.next();
                    if (next instanceof GroupEntry) {
                        list6 = list2;
                        list7 = list3;
                        this.applyFilterToGroup((GroupEntry) next, jElapsedRealtime, list6, list7);
                    } else {
                        list6 = list2;
                        list7 = list3;
                        if (applyFilters((NotificationEntry) next, jElapsedRealtime, list7)) {
                            arrayList.add(next);
                            ShadeListBuilder$$ExternalSyntheticLambda15 shadeListBuilder$$ExternalSyntheticLambda15 = new ShadeListBuilder$$ExternalSyntheticLambda15(i);
                            shadeListBuilder$$ExternalSyntheticLambda15.f$0 = next;
                            shadeListBuilder$$ExternalSyntheticLambda15.f$1 = bundleEntry;
                            VarHandle.storeStoreFence();
                            BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda15);
                        }
                    }
                    list2 = list6;
                    list3 = list7;
                }
                list4 = list2;
                list5 = list3;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ListEntry listEntry = (ListEntry) obj;
                    bundleEntry.removeChild(listEntry);
                    listEntry.getAttachState().detach();
                }
                list.add(bundleEntry);
                shadeListBuilder = this;
            } else {
                list4 = list2;
                list5 = list3;
                if (pipelineEntry instanceof GroupEntry) {
                    GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                    shadeListBuilder = this;
                    shadeListBuilder.applyFilterToGroup(groupEntry, jElapsedRealtime, list4, list5);
                    if (list4 == null || !list4.contains(groupEntry)) {
                        list.add(groupEntry);
                    }
                } else {
                    shadeListBuilder = this;
                    if (applyFilters((NotificationEntry) pipelineEntry, jElapsedRealtime, list5)) {
                        pipelineEntry.getAttachState().detach();
                        if (list4 != null && !((NotificationEntry) pipelineEntry).getSbn().isGroup()) {
                            list4.add(pipelineEntry);
                        }
                    } else {
                        list.add(pipelineEntry);
                    }
                }
            }
            this = shadeListBuilder;
            list2 = list4;
            list3 = list5;
        }
        Trace.endSection();
    }

    public Collection<BundleEntry> getBundleEntries() {
        return Collections.unmodifiableCollection(this.mIdToBundleEntry.values());
    }

    public List<PipelineEntry> getShadeList() {
        Assert.isMainThread();
        this.mPipelineState.requireState();
        return this.mReadOnlyNotifList;
    }

    public final void logAttachStateChanges(ListEntry listEntry) {
        ListAttachState attachState = listEntry.getAttachState();
        ListAttachState previousAttachState = listEntry.getPreviousAttachState();
        if (Objects.equals(attachState, previousAttachState)) {
            return;
        }
        int i = this.mIterationCount;
        PipelineEntry parent = previousAttachState.getParent();
        PipelineEntry parent2 = attachState.getParent();
        ShadeListBuilderLogger shadeListBuilderLogger = this.mLogger;
        shadeListBuilderLogger.logEntryAttachStateChanged(i, listEntry, parent, parent2);
        if (attachState.getParent() != previousAttachState.getParent()) {
            shadeListBuilderLogger.logParentChanged(this.mIterationCount, previousAttachState.getParent(), attachState.getParent());
        }
        PipelineEntry parent3 = attachState.getSuppressedChanges().getParent();
        PipelineEntry parent4 = previousAttachState.getSuppressedChanges().getParent();
        if (parent3 != null && (parent4 == null || !parent4.getKey().equals(parent3.getKey()))) {
            shadeListBuilderLogger.logParentChangeSuppressedStarted(this.mIterationCount, parent3, attachState.getParent());
        }
        if (parent4 != null && parent3 == null) {
            shadeListBuilderLogger.logParentChangeSuppressedStopped(this.mIterationCount, parent4, previousAttachState.getParent());
        }
        if (attachState.getSuppressedChanges().getSection() != null) {
            shadeListBuilderLogger.logSectionChangeSuppressed(this.mIterationCount, attachState.getSuppressedChanges().getSection(), attachState.getSection());
        }
        if (attachState.getSuppressedChanges().getWasPruneSuppressed()) {
            shadeListBuilderLogger.logGroupPruningSuppressed(this.mIterationCount, attachState.getParent());
        }
        if (!Objects.equals(attachState.getGroupPruneReason(), previousAttachState.getGroupPruneReason())) {
            shadeListBuilderLogger.logPrunedReasonChanged(this.mIterationCount, previousAttachState.getGroupPruneReason(), attachState.getGroupPruneReason());
        }
        if (attachState.getExcludingFilter() != previousAttachState.getExcludingFilter()) {
            shadeListBuilderLogger.logFilterChanged(this.mIterationCount, previousAttachState.getExcludingFilter(), attachState.getExcludingFilter());
        }
        boolean z = attachState.getParent() == null && previousAttachState.getParent() != null;
        if (!z && attachState.getPromoter() != previousAttachState.getPromoter()) {
            shadeListBuilderLogger.logPromoterChanged(this.mIterationCount, previousAttachState.getPromoter(), attachState.getPromoter());
        }
        if (z || attachState.getSection() == previousAttachState.getSection()) {
            return;
        }
        shadeListBuilderLogger.logSectionChanged(this.mIterationCount, previousAttachState.getSection(), attachState.getSection());
    }

    public final boolean maybeSuppressParentChange(ListEntry listEntry, List list) {
        PipelineEntry parent;
        GroupEntry groupEntry;
        PipelineEntry parent2 = listEntry.getPreviousAttachState().getParent();
        if (parent2 != null && parent2 != (parent = listEntry.getParent()) && (parent2 == (groupEntry = GroupEntry.ROOT_ENTRY) || parent2.getParent() != null)) {
            if (listEntry instanceof NotificationEntry) {
                NotificationEntry notificationEntry = (NotificationEntry) listEntry;
                if (!getStabilityManager().isParentChangeAllowed(notificationEntry)) {
                    listEntry.getAttachState().getSuppressedChanges().setParent(parent);
                    listEntry.setParent(parent2);
                    if (parent2 == groupEntry) {
                        list.add(listEntry);
                        return true;
                    }
                    if (parent2 instanceof GroupEntry) {
                        GroupEntry groupEntry2 = (GroupEntry) parent2;
                        groupEntry2.mChildren.add(notificationEntry);
                        if (!((ArrayMap) this.mGroups).containsKey(groupEntry2.getKey())) {
                            ((ArrayMap) this.mGroups).put(groupEntry2.getKey(), groupEntry2);
                            return true;
                        }
                    } else if (parent2 instanceof BundleEntry) {
                        ((BundleEntry) parent2).addChild(listEntry);
                    }
                    return true;
                }
            } else if (listEntry instanceof GroupEntry) {
                GroupEntry groupEntry3 = (GroupEntry) listEntry;
                if (!getStabilityManager().isParentChangeAllowed(groupEntry3)) {
                    listEntry.getAttachState().getSuppressedChanges().setParent(parent);
                    listEntry.setParent(parent2);
                    if (parent2 == groupEntry) {
                        list.add(listEntry);
                        return true;
                    }
                    if (parent2 instanceof BundleEntry) {
                        ((BundleEntry) parent2).addChild(listEntry);
                        return true;
                    }
                    Status$$ExternalSyntheticBUOutline0.m("GroupEntry ", groupEntry3.getKey(), " was previously attached to illegal parent: ", parent2.getKey());
                }
            }
        }
        return false;
    }

    public final void pruneGroupAtIndexAndPromoteAnyChildren(PipelineEntry pipelineEntry, List list, GroupEntry groupEntry, int i, String str, List list2) {
        boolean z = groupEntry.getAttachState().getParent() instanceof BundleEntry;
        ShadeListBuilder$$ExternalSyntheticLambda28 shadeListBuilder$$ExternalSyntheticLambda28 = new ShadeListBuilder$$ExternalSyntheticLambda28(1);
        shadeListBuilder$$ExternalSyntheticLambda28.f$0 = this;
        shadeListBuilder$$ExternalSyntheticLambda28.f$3 = str;
        shadeListBuilder$$ExternalSyntheticLambda28.f$1 = groupEntry;
        shadeListBuilder$$ExternalSyntheticLambda28.f$2 = z;
        VarHandle.storeStoreFence();
        BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda28);
        PipelineEntry pipelineEntry2 = (PipelineEntry) list.remove(i);
        if (pipelineEntry2 != groupEntry) {
            ShadeListBuilder$$ExternalSyntheticLambda31 shadeListBuilder$$ExternalSyntheticLambda31 = new ShadeListBuilder$$ExternalSyntheticLambda31();
            shadeListBuilder$$ExternalSyntheticLambda31.f$0 = this;
            shadeListBuilder$$ExternalSyntheticLambda31.f$1 = pipelineEntry2;
            shadeListBuilder$$ExternalSyntheticLambda31.f$2 = groupEntry;
            VarHandle.storeStoreFence();
            BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda31);
        }
        Preconditions.checkState(pipelineEntry2 == groupEntry);
        List<NotificationEntry> rawChildren = groupEntry.getRawChildren();
        boolean z2 = groupEntry.getSummary() != null;
        this.mShadeListBuilderEx.markSuppressPromotionAnimations(groupEntry);
        PipelineState pipelineState = this.mPipelineState;
        if (z2) {
            NotificationEntry summary = groupEntry.getSummary();
            groupEntry.setSummary(null);
            annulAddition(summary, list2);
            summary.getAttachState().setGroupPruneReason("SUMMARY with too few children @ " + pipelineState.getStateName());
        }
        if (!rawChildren.isEmpty()) {
            String str2 = z2 ? "CHILD with " + (rawChildren.size() - 1) + " siblings @ " + pipelineState.getStateName() : "CHILD with no summary @ " + pipelineState.getStateName();
            for (int i2 = 0; i2 < rawChildren.size(); i2++) {
                NotificationEntry notificationEntry = rawChildren.get(i2);
                notificationEntry.setParent(pipelineEntry);
                notificationEntry.getAttachState().setGroupPruneReason(str2);
            }
            list.addAll(i, rawChildren);
            rawChildren.clear();
        }
        annulAddition(groupEntry, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void pruneGroupEntry(GroupEntry groupEntry, int i, PipelineEntry pipelineEntry, List list, ArraySet arraySet, List list2) {
        List<NotificationEntry> rawChildren = groupEntry.getRawChildren();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        int i2 = 1;
        boolean z = groupEntry.getSummary() != null;
        ShadeListBuilder$$ExternalSyntheticLambda28 shadeListBuilder$$ExternalSyntheticLambda28 = new ShadeListBuilder$$ExternalSyntheticLambda28(objArr2 == true ? 1 : 0);
        shadeListBuilder$$ExternalSyntheticLambda28.f$0 = this;
        shadeListBuilder$$ExternalSyntheticLambda28.f$1 = groupEntry;
        shadeListBuilder$$ExternalSyntheticLambda28.f$2 = z;
        shadeListBuilder$$ExternalSyntheticLambda28.f$3 = rawChildren;
        VarHandle.storeStoreFence();
        BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda28);
        if (z && rawChildren.isEmpty()) {
            if (arraySet.contains(groupEntry.getKey())) {
                pruneGroupAtIndexAndPromoteAnyChildren(pipelineEntry, list, groupEntry, i, "no child", list2);
                return;
            }
            ShadeListBuilder$$ExternalSyntheticLambda29 shadeListBuilder$$ExternalSyntheticLambda29 = new ShadeListBuilder$$ExternalSyntheticLambda29(i2);
            shadeListBuilder$$ExternalSyntheticLambda29.f$0 = this;
            shadeListBuilder$$ExternalSyntheticLambda29.f$1 = groupEntry;
            VarHandle.storeStoreFence();
            BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda29);
            Preconditions.checkArgument(groupEntry.getChildren().isEmpty(), "group should have no children");
            NotificationEntry summary = groupEntry.getSummary();
            summary.setParent(pipelineEntry);
            Preconditions.checkState(((PipelineEntry) list.set(i, summary)) == groupEntry);
            groupEntry.setSummary(null);
            annulAddition(groupEntry, list2);
            summary.getAttachState().setGroupPruneReason("SUMMARY with no children @ " + this.mPipelineState.getStateName());
            return;
        }
        if (!z) {
            pruneGroupAtIndexAndPromoteAnyChildren(pipelineEntry, list, groupEntry, i, "no summary", list2);
            return;
        }
        if (rawChildren.size() >= 2) {
            ShadeListBuilder$$ExternalSyntheticLambda29 shadeListBuilder$$ExternalSyntheticLambda292 = new ShadeListBuilder$$ExternalSyntheticLambda29(objArr == true ? 1 : 0);
            shadeListBuilder$$ExternalSyntheticLambda292.f$0 = this;
            shadeListBuilder$$ExternalSyntheticLambda292.f$1 = groupEntry;
            VarHandle.storeStoreFence();
            BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda292);
            return;
        }
        Preconditions.checkState(z, "group must have summary at this point");
        Preconditions.checkState(!rawChildren.isEmpty(), "empty group should have been promoted");
        if (!groupEntry.wasAttachedInPreviousPass() || getStabilityManager().isGroupPruneAllowed(groupEntry)) {
            pruneGroupAtIndexAndPromoteAnyChildren(pipelineEntry, list, groupEntry, i, "too small", list2);
        } else {
            Preconditions.checkState(!rawChildren.isEmpty(), "empty group should have been pruned");
            groupEntry.getAttachState().getSuppressedChanges().setWasPruneSuppressed(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.util.ArraySet] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Collection] */
    public final void pruneIncompleteGroups(List list) {
        ?? arraySet;
        PipelineEntry parent;
        ArrayList arrayList;
        ShadeListBuilder shadeListBuilder;
        int i;
        Trace.beginSection("ShadeListBuilder.pruneIncompleteGroups");
        int i2 = 0;
        if (!getStabilityManager().isEveryChangeAllowed()) {
            arraySet = new ArraySet();
            int i3 = 0;
            while (true) {
                ArrayList arrayList2 = (ArrayList) list;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                PipelineEntry pipelineEntry = (PipelineEntry) arrayList2.get(i3);
                if (pipelineEntry instanceof BundleEntry) {
                    List<ListEntry> children = ((BundleEntry) pipelineEntry).getChildren();
                    for (int i4 = 0; i4 < children.size(); i4++) {
                        PipelineEntry parent2 = children.get(i4).getAttachState().getSuppressedChanges().getParent();
                        if (parent2 != null) {
                            arraySet.add(parent2.getKey());
                        }
                    }
                } else if ((pipelineEntry instanceof ListEntry) && (parent = ((ListEntry) pipelineEntry).getAttachState().getSuppressedChanges().getParent()) != null) {
                    arraySet.add(parent.getKey());
                }
                i3++;
            }
        } else {
            arraySet = Collections.EMPTY_SET;
        }
        ArraySet arraySet2 = new ArraySet((Collection) arraySet);
        Iterator it = this.mAllEntries.iterator();
        while (it.hasNext()) {
            ListEntry listEntryAsListEntry = ((PipelineEntry) it.next()).asListEntry();
            if (listEntryAsListEntry != null) {
                StatusBarNotification sbn = listEntryAsListEntry.getRepresentativeEntry().getSbn();
                if (sbn.isGroup() && !sbn.getNotification().isGroupSummary() && listEntryAsListEntry.getAttachState().getExcludingFilter() != null) {
                    arraySet2.add(sbn.getGroupKey());
                }
            }
        }
        int i5 = 0;
        while (true) {
            arrayList = (ArrayList) list;
            if (i5 >= arrayList.size()) {
                break;
            }
            ListEntry listEntryAsListEntry2 = ((PipelineEntry) arrayList.get(i5)).asListEntry();
            if (listEntryAsListEntry2 != null && listEntryAsListEntry2.getAttachState().getPromoter() != null) {
                arraySet2.add(listEntryAsListEntry2.getRepresentativeEntry().getSbn().getGroupKey());
            }
            i5++;
        }
        int i6 = 1;
        ShadeListBuilder$$ExternalSyntheticLambda23 shadeListBuilder$$ExternalSyntheticLambda23 = new ShadeListBuilder$$ExternalSyntheticLambda23(i6);
        shadeListBuilder$$ExternalSyntheticLambda23.f$0 = this;
        shadeListBuilder$$ExternalSyntheticLambda23.f$1 = arrayList;
        VarHandle.storeStoreFence();
        BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda23);
        int size = arrayList.size() - 1;
        while (size >= 0) {
            PipelineEntry pipelineEntry2 = (PipelineEntry) arrayList.get(size);
            if (pipelineEntry2 instanceof GroupEntry) {
                shadeListBuilder = this;
                shadeListBuilder.pruneGroupEntry((GroupEntry) pipelineEntry2, size, GroupEntry.ROOT_ENTRY, arrayList, arraySet2, arrayList);
                i = size;
            } else {
                shadeListBuilder = this;
                i = size;
                if (pipelineEntry2 instanceof BundleEntry) {
                    BundleEntry bundleEntry = (BundleEntry) pipelineEntry2;
                    ArrayList arrayList3 = arrayList;
                    List<ListEntry> rawChildren = bundleEntry.getRawChildren();
                    int size2 = rawChildren.size() - 1;
                    while (size2 >= 0) {
                        ListEntry listEntry = rawChildren.get(size2);
                        if (listEntry instanceof GroupEntry) {
                            shadeListBuilder.pruneGroupEntry((GroupEntry) listEntry, size2, bundleEntry, rawChildren, arraySet2, arrayList3);
                        }
                        size2--;
                        arrayList3 = arrayList3;
                        rawChildren = rawChildren;
                    }
                    arrayList = arrayList3;
                    if (bundleEntry.getChildren().isEmpty()) {
                        BundleEntry bundleEntry2 = (BundleEntry) arrayList.remove(i);
                        annulAddition(bundleEntry, arrayList);
                        ShadeListBuilder$$ExternalSyntheticLambda26 shadeListBuilder$$ExternalSyntheticLambda26 = new ShadeListBuilder$$ExternalSyntheticLambda26(i2);
                        shadeListBuilder$$ExternalSyntheticLambda26.f$0 = shadeListBuilder;
                        shadeListBuilder$$ExternalSyntheticLambda26.f$1 = bundleEntry2;
                        VarHandle.storeStoreFence();
                        BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda26);
                    } else {
                        ShadeListBuilder$$ExternalSyntheticLambda26 shadeListBuilder$$ExternalSyntheticLambda262 = new ShadeListBuilder$$ExternalSyntheticLambda26(i6);
                        shadeListBuilder$$ExternalSyntheticLambda262.f$0 = shadeListBuilder;
                        shadeListBuilder$$ExternalSyntheticLambda262.f$1 = bundleEntry;
                        VarHandle.storeStoreFence();
                        BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda262);
                    }
                }
            }
            size = i - 1;
            this = shadeListBuilder;
        }
        Trace.endSection();
    }

    public final void rebuildListIfBefore(int i) {
        int state = this.mPipelineState.getState();
        if (state == 0) {
            scheduleRebuild(i, false);
        } else {
            if (i > state) {
                return;
            }
            scheduleRebuild(i, true);
        }
    }

    public final void scheduleRebuild(int i, boolean z) {
        NotifPipelineChoreographer notifPipelineChoreographer = this.mChoreographer;
        if (!z) {
            this.mConsecutiveReentrantRebuilds = 0;
            ((NotifPipelineChoreographerImpl) notifPipelineChoreographer).schedule();
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException(CarZone$$ExternalSyntheticOutline0.m("Reentrant notification pipeline rebuild of state ", PipelineState.getStateName(i), " while pipeline in state ", PipelineState.getStateName(this.mPipelineState.getState()), "."));
        int i2 = this.mConsecutiveReentrantRebuilds + 1;
        this.mConsecutiveReentrantRebuilds = i2;
        if (i2 > 3) {
            Log.e("ShadeListBuilder", "Crashing after more than 3 consecutive reentrant notification pipeline rebuilds.", illegalStateException);
            throw illegalStateException;
        }
        Log.wtf("ShadeListBuilder", "Allowing " + this.mConsecutiveReentrantRebuilds + " consecutive reentrant notification pipeline rebuild(s).", illegalStateException);
        ((NotifPipelineChoreographerImpl) notifPipelineChoreographer).schedule();
    }

    public void setBundler(NotifBundler notifBundler) {
        Assert.isMainThread();
        this.mPipelineState.requireState();
        this.mNotifBundler = notifBundler;
        if (notifBundler == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("ShadeListBuilder.setBundler: null");
            return;
        }
        this.mIdToBundleEntry.clear();
        for (BundleSpec bundleSpec : this.mNotifBundler.getBundleSpecs()) {
            ShadeListBuilder$$ExternalSyntheticLambda3 shadeListBuilder$$ExternalSyntheticLambda3 = new ShadeListBuilder$$ExternalSyntheticLambda3(0);
            shadeListBuilder$$ExternalSyntheticLambda3.f$0 = bundleSpec;
            VarHandle.storeStoreFence();
            BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda3);
            this.mIdToBundleEntry.put(bundleSpec.getKey(), new BundleEntry(bundleSpec));
        }
    }

    public void setComparators(List<NotifComparator> list) {
        Assert.isMainThread();
        this.mPipelineState.requireState();
        this.mNotifComparators.clear();
        for (NotifComparator notifComparator : list) {
            this.mNotifComparators.add(notifComparator);
            ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = new ShadeListBuilder$$ExternalSyntheticLambda0(2);
            shadeListBuilder$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            notifComparator.setInvalidationListener(shadeListBuilder$$ExternalSyntheticLambda0);
        }
    }

    public void setNotifStabilityManager(NotifStabilityManager notifStabilityManager) {
        Assert.isMainThread();
        this.mPipelineState.requireState();
        if (this.mNotifStabilityManager != null) {
            Status$$ExternalSyntheticBUOutline0.m("Attempting to set the NotifStabilityManager more than once. There should only be one visual stability manager. Manager is being set by ", this.mNotifStabilityManager.getName(), " and ", notifStabilityManager.getName());
            return;
        }
        this.mNotifStabilityManager = notifStabilityManager;
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = new ShadeListBuilder$$ExternalSyntheticLambda0(1);
        shadeListBuilder$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        notifStabilityManager.setInvalidationListener(shadeListBuilder$$ExternalSyntheticLambda0);
    }

    public void setOnRenderListListener(OnRenderListListener onRenderListListener) {
        Assert.isMainThread();
        this.mPipelineState.requireState();
        this.mOnRenderListListener = onRenderListListener;
    }

    public void setSectioners(List<NotifSectioner> list) {
        Assert.isMainThread();
        this.mPipelineState.requireState();
        this.mNotifSections.clear();
        for (NotifSectioner notifSectioner : list) {
            NotifSection notifSectionCreateNotifSection = ((NotificationSortEx) this.mNotificationSortEx.get()).createNotifSection(notifSectioner, ((ArrayList) this.mNotifSections).size());
            NotifComparator comparator = notifSectionCreateNotifSection.getComparator();
            this.mNotifSections.add(notifSectionCreateNotifSection);
            ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = new ShadeListBuilder$$ExternalSyntheticLambda0(3);
            shadeListBuilder$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            notifSectioner.setInvalidationListener(shadeListBuilder$$ExternalSyntheticLambda0);
            if (comparator != null) {
                ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda02 = new ShadeListBuilder$$ExternalSyntheticLambda0(2);
                shadeListBuilder$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                comparator.setInvalidationListener(shadeListBuilder$$ExternalSyntheticLambda02);
            }
        }
        List list2 = this.mNotifSections;
        list2.add(new NotifSection(DEFAULT_SECTIONER, ((ArrayList) list2).size()));
        ArraySet arraySet = new ArraySet();
        int bucket = ((ArrayList) this.mNotifSections).size() > 0 ? ((NotifSection) ((ArrayList) this.mNotifSections).get(0)).getBucket() : 0;
        for (NotifSection notifSection : this.mNotifSections) {
            if (bucket != notifSection.getBucket() && arraySet.contains(Integer.valueOf(notifSection.getBucket()))) {
                NotNullVar$$ExternalSyntheticBUOutline0.m("setSectioners with non contiguous sections ", notifSection.getLabel(), " has an already seen bucket");
                return;
            } else {
                bucket = notifSection.getBucket();
                arraySet.add(Integer.valueOf(bucket));
            }
        }
    }

    public final boolean sortGroupChildren(List list) {
        boolean zIsEveryChangeAllowed = getStabilityManager().isEveryChangeAllowed();
        ShadeListBuilder$$ExternalSyntheticLambda11 shadeListBuilder$$ExternalSyntheticLambda11 = this.mGroupChildrenComparator;
        Lazy lazy = this.mNotificationSortEx;
        if (zIsEveryChangeAllowed) {
            list.sort(((NotificationSortEx) lazy.get()).getGroupChildrenComparator(shadeListBuilder$$ExternalSyntheticLambda11));
            return true;
        }
        return this.mSemiStableSort.sort(list, this.mStableOrder, ((NotificationSortEx) lazy.get()).getGroupChildrenComparator(shadeListBuilder$$ExternalSyntheticLambda11));
    }
}
