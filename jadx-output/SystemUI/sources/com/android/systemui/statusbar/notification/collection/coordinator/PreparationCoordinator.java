package com.android.systemui.statusbar.notification.collection.coordinator;

import android.os.Trace;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.notifications.content.icon.AppIconProvider;
import com.android.systemui.statusbar.notification.PreparationCoordinatorEx;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.inflation.BindEventManagerImpl;
import com.android.systemui.statusbar.notification.collection.inflation.NotifInflater;
import com.android.systemui.statusbar.notification.collection.inflation.NotifUiAdjustment;
import com.android.systemui.statusbar.notification.collection.inflation.NotifUiAdjustmentProvider;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.render.NotifViewBarn;
import com.android.systemui.statusbar.notification.helper.InflationStatesHelper;
import com.android.systemui.statusbar.notification.row.NotifInflationErrorManager;
import com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProvider;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class PreparationCoordinator implements Coordinator {
    public final NotifUiAdjustmentProvider mAdjustmentProvider;
    public final AppIconProvider mAppIconProvider;
    public final BindEventManagerImpl mBindEventManager;
    public final int mChildBindCutoff;
    public final ArraySet mInflatingNotifs;
    public final ArrayMap mInflationAdjustments;
    public final AnonymousClass4 mInflationErrorListener;
    public final ArrayMap mInflationStates;
    public final InflationStatesHelper mInflationStatesHelper;
    public final PreparationCoordinatorLogger mLogger;
    public final long mMaxGroupInflationDelay;
    public final AnonymousClass1 mNotifCollectionListener;
    public final NotifInflationErrorManager mNotifErrorManager;
    public final NotifInflater mNotifInflater;
    public final AnonymousClass3 mNotifInflatingFilter;
    public final AnonymousClass2 mNotifInflationErrorFilter;
    public final NotificationIconStyleProvider mNotificationIconStyleProvider;
    public final PreparationCoordinatorEx mPreparationCoordinatorEx;
    public final IStatusBarService mStatusBarService;
    public final NotifViewBarn mViewBarn;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator$1, reason: invalid class name */
    public final class AnonymousClass1 implements NotifCollectionListener {
        public /* synthetic */ PreparationCoordinator this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryCleanUp(NotificationEntry notificationEntry) {
            PreparationCoordinator preparationCoordinator = this.this$0;
            preparationCoordinator.mInflationStates.remove(notificationEntry);
            preparationCoordinator.mInflationStatesHelper.removeEntryInflationState(notificationEntry);
            preparationCoordinator.mViewBarn.removeViewForEntry(notificationEntry);
            preparationCoordinator.mInflationAdjustments.remove(notificationEntry);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryInit(NotificationEntry notificationEntry) {
            this.this$0.mInflationStates.put(notificationEntry, 0);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
            this.this$0.abortInflation(notificationEntry, "entryRemoved reason=" + i);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryUpdated(NotificationEntry notificationEntry) {
            PreparationCoordinator preparationCoordinator = this.this$0;
            preparationCoordinator.abortInflation(notificationEntry, "entryUpdated");
            int inflationState = preparationCoordinator.getInflationState(notificationEntry);
            if (inflationState == 1) {
                preparationCoordinator.mInflationStates.put(notificationEntry, 2);
            } else if (inflationState == -1) {
                preparationCoordinator.mInflationStates.put(notificationEntry, 0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass4 {
        public /* synthetic */ PreparationCoordinator this$0;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator$2] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator$3] */
    @VisibleForTesting
    public PreparationCoordinator(PreparationCoordinatorLogger preparationCoordinatorLogger, NotifInflater notifInflater, NotifInflationErrorManager notifInflationErrorManager, NotifViewBarn notifViewBarn, NotifUiAdjustmentProvider notifUiAdjustmentProvider, IStatusBarService iStatusBarService, BindEventManagerImpl bindEventManagerImpl, AppIconProvider appIconProvider, NotificationIconStyleProvider notificationIconStyleProvider, int i, long j, InflationStatesHelper inflationStatesHelper, PreparationCoordinatorEx preparationCoordinatorEx) {
        this.mInflationStates = new ArrayMap();
        this.mInflationAdjustments = new ArrayMap();
        this.mInflatingNotifs = new ArraySet();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNotifCollectionListener = anonymousClass1;
        this.mNotifInflationErrorFilter = new NotifFilter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator.2
            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
            public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j2) {
                return PreparationCoordinator.this.getInflationState(notificationEntry) == -1;
            }
        };
        this.mNotifInflatingFilter = new NotifFilter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator.3
            public final Map mIsDelayedGroupCache = new ArrayMap();

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Pluggable
            public final void onCleanup() {
                ((ArrayMap) this.mIsDelayedGroupCache).clear();
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
            public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j2) {
                boolean z;
                boolean z2;
                PipelineEntry parent = notificationEntry.getParent();
                Objects.requireNonNull(parent);
                Boolean boolValueOf = (Boolean) ((ArrayMap) this.mIsDelayedGroupCache).get(parent);
                PreparationCoordinator preparationCoordinator = PreparationCoordinator.this;
                if (boolValueOf == null && (parent instanceof GroupEntry)) {
                    GroupEntry groupEntry = (GroupEntry) parent;
                    PreparationCoordinatorLogger preparationCoordinatorLogger2 = preparationCoordinator.mLogger;
                    if (groupEntry == GroupEntry.ROOT_ENTRY || groupEntry.wasAttachedInPreviousPass()) {
                        z = false;
                        boolValueOf = Boolean.valueOf(z);
                        ((ArrayMap) this.mIsDelayedGroupCache).put(groupEntry, boolValueOf);
                    } else {
                        if (j2 - groupEntry.getCreationTime() > preparationCoordinator.mMaxGroupInflationDelay) {
                            preparationCoordinatorLogger2.logGroupInflationTookTooLong(groupEntry);
                        } else {
                            PreparationCoordinatorEx preparationCoordinatorEx2 = preparationCoordinator.mPreparationCoordinatorEx;
                            Iterator<NotificationEntry> it = groupEntry.getChildren().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                NotificationEntry next = it.next();
                                if (next.wasAttachedInPreviousPass() && preparationCoordinator.isInflated(next)) {
                                    z2 = true;
                                    break;
                                }
                            }
                            if (preparationCoordinatorEx2.shouldBypassUninflatedSummaryWait(groupEntry, z2)) {
                                preparationCoordinatorLogger2.logBypassingGroupInflateWait(groupEntry);
                            } else {
                                if (groupEntry.getSummary() == null || preparationCoordinator.isInflated(groupEntry.getSummary())) {
                                    for (NotificationEntry notificationEntry2 : groupEntry.getChildren()) {
                                        if (preparationCoordinator.mInflatingNotifs.contains(notificationEntry2) && !notificationEntry2.wasAttachedInPreviousPass()) {
                                            preparationCoordinatorLogger2.logDelayingGroupRelease(groupEntry, notificationEntry2);
                                        }
                                    }
                                    preparationCoordinatorLogger2.logDoneWaitingForGroupInflation(groupEntry);
                                } else {
                                    preparationCoordinatorLogger2.logDelayingGroupRelease(groupEntry, groupEntry.getSummary());
                                }
                                z = true;
                                boolValueOf = Boolean.valueOf(z);
                                ((ArrayMap) this.mIsDelayedGroupCache).put(groupEntry, boolValueOf);
                            }
                        }
                        z = false;
                        boolValueOf = Boolean.valueOf(z);
                        ((ArrayMap) this.mIsDelayedGroupCache).put(groupEntry, boolValueOf);
                    }
                }
                return !preparationCoordinator.isInflated(notificationEntry) || (boolValueOf != null && boolValueOf.booleanValue());
            }
        };
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mInflationErrorListener = anonymousClass4;
        this.mLogger = preparationCoordinatorLogger;
        this.mNotifInflater = notifInflater;
        this.mNotifErrorManager = notifInflationErrorManager;
        this.mViewBarn = notifViewBarn;
        this.mAdjustmentProvider = notifUiAdjustmentProvider;
        this.mStatusBarService = iStatusBarService;
        this.mChildBindCutoff = i;
        this.mMaxGroupInflationDelay = j;
        this.mBindEventManager = bindEventManagerImpl;
        this.mAppIconProvider = appIconProvider;
        this.mNotificationIconStyleProvider = notificationIconStyleProvider;
        this.mInflationStatesHelper = inflationStatesHelper;
        this.mPreparationCoordinatorEx = preparationCoordinatorEx;
    }

    public static String getPackage(ListEntry listEntry) {
        NotificationEntry representativeEntry = listEntry.getRepresentativeEntry();
        if (representativeEntry != null) {
            return representativeEntry.getSbn().getPackageName();
        }
        Log.wtf("PreparationCoordinator", "notification entry " + listEntry.getKey() + " has no representative entry");
        return null;
    }

    public final void abortInflation(NotificationEntry notificationEntry, String str) {
        boolean zAbortInflation = this.mNotifInflater.abortInflation(notificationEntry);
        boolean zRemove = this.mInflatingNotifs.remove(notificationEntry);
        if (zAbortInflation || zRemove) {
            this.mLogger.logInflationAborted(notificationEntry, str);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        this.mNotifErrorManager.mListeners.add(this.mInflationErrorListener);
        PreparationCoordinator$$ExternalSyntheticLambda0 preparationCoordinator$$ExternalSyntheticLambda0 = new PreparationCoordinator$$ExternalSyntheticLambda0();
        preparationCoordinator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAdjustmentProvider.addDirtyListener(preparationCoordinator$$ExternalSyntheticLambda0);
        notifPipeline.addCollectionListener(this.mNotifCollectionListener);
        PreparationCoordinator$$ExternalSyntheticLambda1 preparationCoordinator$$ExternalSyntheticLambda1 = new PreparationCoordinator$$ExternalSyntheticLambda1();
        preparationCoordinator$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeTransformGroupsListener(preparationCoordinator$$ExternalSyntheticLambda1);
        PreparationCoordinator$$ExternalSyntheticLambda2 preparationCoordinator$$ExternalSyntheticLambda2 = new PreparationCoordinator$$ExternalSyntheticLambda2();
        preparationCoordinator$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeFinalizeFilterListener(preparationCoordinator$$ExternalSyntheticLambda2);
        notifPipeline.addFinalizeFilter(this.mNotifInflationErrorFilter);
        notifPipeline.addFinalizeFilter(this.mNotifInflatingFilter);
    }

    public final int getInflationState(NotificationEntry notificationEntry) {
        Integer numApplyInflationStateIfNull = this.mPreparationCoordinatorEx.applyInflationStateIfNull((Integer) this.mInflationStates.get(notificationEntry), -1, notificationEntry);
        Objects.requireNonNull(numApplyInflationStateIfNull, "Asking state of a notification preparation coordinator doesn't know about");
        return numApplyInflationStateIfNull.intValue();
    }

    public final void inflateEntry(NotificationEntry notificationEntry, NotifUiAdjustment notifUiAdjustment, String str) {
        Trace.beginSection("PrepCoord.inflateEntry");
        abortInflation(notificationEntry, str);
        this.mInflationAdjustments.put(notificationEntry, notifUiAdjustment);
        this.mInflatingNotifs.add(notificationEntry);
        NotifInflater.Params params = new NotifInflater.Params(notifUiAdjustment.isMinimized, str, notifUiAdjustment.isSnoozeEnabled, notifUiAdjustment.isChildInGroup, notifUiAdjustment.isGroupSummary, notifUiAdjustment.getRedactionType());
        PreparationCoordinator$$ExternalSyntheticLambda6 preparationCoordinator$$ExternalSyntheticLambda6 = new PreparationCoordinator$$ExternalSyntheticLambda6();
        preparationCoordinator$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mNotifInflater.inflateViews(notificationEntry, params, preparationCoordinator$$ExternalSyntheticLambda6);
        Trace.endSection();
    }

    public final void inflateRequiredGroupViews(GroupEntry groupEntry) {
        NotificationEntry summary = groupEntry.getSummary();
        if (summary != null) {
            summary.mHasEverBeenGroupSummary = true;
        }
        List<NotificationEntry> children = groupEntry.getChildren();
        inflateRequiredNotifViews(summary);
        for (int i = 0; i < children.size(); i++) {
            NotificationEntry notificationEntry = children.get(i);
            notificationEntry.mHasEverBeenGroupChild = true;
            if (i < this.mChildBindCutoff || notificationEntry.getPreviousAttachState().getParent() == GroupEntry.ROOT_ENTRY) {
                inflateRequiredNotifViews(notificationEntry);
            } else {
                if (this.mInflatingNotifs.contains(notificationEntry)) {
                    abortInflation(notificationEntry, "Past last visible group child");
                }
                if (isInflated(notificationEntry)) {
                    this.mLogger.logFreeNotifViews(notificationEntry, "Past last visible group child");
                    this.mViewBarn.removeViewForEntry(notificationEntry);
                    this.mNotifInflater.releaseViews(notificationEntry);
                    this.mInflationStates.put(notificationEntry, 0);
                }
            }
        }
    }

    public final void inflateRequiredNotifViews(NotificationEntry notificationEntry) {
        NotifUiAdjustment notifUiAdjustmentCalculateAdjustment = this.mAdjustmentProvider.calculateAdjustment(notificationEntry);
        if (this.mInflatingNotifs.contains(notificationEntry)) {
            if (needToReinflate(notificationEntry, notifUiAdjustmentCalculateAdjustment, "Inflating notification has no adjustments")) {
                inflateEntry(notificationEntry, notifUiAdjustmentCalculateAdjustment, "adjustment changed while inflating");
                return;
            }
            return;
        }
        Integer num = (Integer) this.mInflationStates.get(notificationEntry);
        if (num == null) {
            Log.w("PreparationCoordinator", "Inflation state not found for entry " + notificationEntry.getKey());
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue == -1) {
            if (needToReinflate(notificationEntry, notifUiAdjustmentCalculateAdjustment, null)) {
                inflateEntry(notificationEntry, notifUiAdjustmentCalculateAdjustment, "adjustment changed after error");
            }
        } else {
            if (iIntValue == 0) {
                inflateEntry(notificationEntry, notifUiAdjustmentCalculateAdjustment, "entryAdded");
                return;
            }
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    return;
                }
                rebind(notificationEntry, notifUiAdjustmentCalculateAdjustment, "entryUpdated");
            } else if (needToReinflate(notificationEntry, notifUiAdjustmentCalculateAdjustment, "Fully inflated notification has no adjustments")) {
                rebind(notificationEntry, notifUiAdjustmentCalculateAdjustment, "adjustment changed after inflated");
            }
        }
    }

    public final boolean isInflated(NotificationEntry notificationEntry) {
        int inflationState = getInflationState(notificationEntry);
        return inflationState == 1 || inflationState == 2;
    }

    public final boolean needToReinflate(NotificationEntry notificationEntry, NotifUiAdjustment notifUiAdjustment, String str) {
        NotifUiAdjustment notifUiAdjustment2 = (NotifUiAdjustment) this.mInflationAdjustments.get(notificationEntry);
        if (notifUiAdjustment2 != null) {
            return NotifUiAdjustment.needReinflate(notifUiAdjustment2, notifUiAdjustment);
        }
        if (str == null) {
            return true;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(str);
        return false;
    }

    public final void rebind(NotificationEntry notificationEntry, NotifUiAdjustment notifUiAdjustment, String str) {
        this.mInflationAdjustments.put(notificationEntry, notifUiAdjustment);
        this.mInflatingNotifs.add(notificationEntry);
        NotifInflater.Params params = new NotifInflater.Params(notifUiAdjustment.isMinimized, str, notifUiAdjustment.isSnoozeEnabled, notifUiAdjustment.isChildInGroup, notifUiAdjustment.isGroupSummary, notifUiAdjustment.getRedactionType());
        PreparationCoordinator$$ExternalSyntheticLambda6 preparationCoordinator$$ExternalSyntheticLambda6 = new PreparationCoordinator$$ExternalSyntheticLambda6();
        preparationCoordinator$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mNotifInflater.rebindViews(notificationEntry, params, preparationCoordinator$$ExternalSyntheticLambda6);
    }

    public PreparationCoordinator(PreparationCoordinatorLogger preparationCoordinatorLogger, NotifInflater notifInflater, NotifInflationErrorManager notifInflationErrorManager, NotifViewBarn notifViewBarn, NotifUiAdjustmentProvider notifUiAdjustmentProvider, IStatusBarService iStatusBarService, BindEventManagerImpl bindEventManagerImpl, AppIconProvider appIconProvider, NotificationIconStyleProvider notificationIconStyleProvider, InflationStatesHelper inflationStatesHelper, PreparationCoordinatorEx preparationCoordinatorEx) {
        this(preparationCoordinatorLogger, notifInflater, notifInflationErrorManager, notifViewBarn, notifUiAdjustmentProvider, iStatusBarService, bindEventManagerImpl, appIconProvider, notificationIconStyleProvider, 9, 500L, inflationStatesHelper, preparationCoordinatorEx);
    }
}
