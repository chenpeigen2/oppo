package com.android.systemui.statusbar.notification.collection;

import android.app.NotificationChannel;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.os.UserHandle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.ArrayMap;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.LogBufferEulogizer;
import com.android.systemui.statusbar.notification.BundleInteractionLogger;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder;
import com.android.systemui.statusbar.notification.collection.coalescer.GroupCoalescer;
import com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.notifcollection.BindEntryEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.ChannelChangedEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.CleanUpEntryEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.CollectionReadyForBuildListener;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import com.android.systemui.statusbar.notification.collection.notifcollection.EntryAddedEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.EntryRemovedEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.EntryUpdatedEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.InitEntryEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionInconsistencyTracker;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLoggerKt;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifDismissInterceptor;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import com.android.systemui.statusbar.notification.collection.notifcollection.RankingAppliedEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.RankingUpdatedEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.UpdateSource;
import com.android.systemui.statusbar.notification.collection.provider.NotificationDismissibilityProvider;
import com.android.systemui.util.Assert;
import com.android.systemui.util.NamedListenerSet;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplus.systemui.media.seedling.utils.StatisticsManager;
import com.oplus.systemui.notification.data.NotificationForceGroupEx;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
import java.util.stream.Stream;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotifCollection implements Dumpable, PipelineDumpable {
    public boolean mAmDispatchingToOtherCode;
    public boolean mAttached;
    public final Executor mBgExecutor;
    public CollectionReadyForBuildListener mBuildListener;
    public final BundleInteractionLogger mBundleLogger;
    public final SystemClock mClock;
    public final List mDismissInterceptors;
    public final NotificationDismissibilityProvider mDismissibilityProvider;
    public final DumpManager mDumpManager;
    public final LogBufferEulogizer mEulogizer;
    public final Queue mEventQueue;
    public final HashMap mFutureDismissals;
    public boolean mHasSkipPostBuildList;
    public final NotifCollectionInconsistencyTracker mInconsistencyTracker;
    public final List mLifetimeExtenders;
    public final NotifCollectionLogger mLogger;
    public final Handler mMainHandler;
    public final NotifCollectionEx mNotifCollectionEx;
    public final NamedListenerSet mNotifCollectionListeners;
    public final AnonymousClass1 mNotifHandler;
    public final NotificationForceGroupEx mNotificationForceGroupEx;
    public final Map mNotificationSet;
    public final Collection mReadOnlyNotificationSet;
    public final NotifCollection$$ExternalSyntheticLambda1 mRebuildListRunnable;
    public final IStatusBarService mStatusBarService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class BundleDismissalRunnable extends DismissalRunnable {
        public final BundleEntry mBundleEntry;
        public final String mLabel;
        public final OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0 mStatsCreator;

        public BundleDismissalRunnable(BundleEntry bundleEntry, OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0 onUserInteractionCallbackImpl$$ExternalSyntheticLambda0) {
            super();
            this.mBundleEntry = bundleEntry;
            this.mStatsCreator = onUserInteractionCallbackImpl$$ExternalSyntheticLambda0;
            this.mLabel = "<FutureBundleDismissal@" + Integer.toHexString(hashCode()) + " key=" + bundleEntry.getKey() + " reason=" + NotifCollectionLoggerKt.cancellationReasonDebugString(24) + ">";
        }

        @Override // com.android.systemui.statusbar.notification.collection.NotifCollection.DismissalRunnable
        public String getLabel() {
            return this.mLabel;
        }

        @Override // com.android.systemui.statusbar.notification.collection.NotifCollection.DismissalRunnable
        public final void onUiCancel() {
            ArrayList arrayList = new ArrayList();
            Iterator<ListEntry> it = this.mBundleEntry.getChildren().iterator();
            while (it.hasNext()) {
                NotificationEntry representativeEntry = it.next().getRepresentativeEntry();
                if (representativeEntry != null) {
                    NotificationEntry notificationEntryFetchSummaryToDismiss = NotifCollection.this.fetchSummaryToDismiss(representativeEntry);
                    if (notificationEntryFetchSummaryToDismiss != null) {
                        NotifCollection.this.mLogger.logBundleDismissal(this, notificationEntryFetchSummaryToDismiss, "summary");
                        arrayList.add(new EntryWithDismissStats(OnUserInteractionCallbackImpl.$r8$lambda$uLuCy0mTzW1z4nEMCho8OT7yHl0(this.mStatsCreator.f$0, notificationEntryFetchSummaryToDismiss), notificationEntryFetchSummaryToDismiss.getKey(), notificationEntryFetchSummaryToDismiss.hashCode()));
                    }
                    NotifCollection.this.mLogger.logBundleDismissal(this, representativeEntry, StatisticsManager.UPLOAD_KEY_ENTRY);
                    arrayList.add(new EntryWithDismissStats(OnUserInteractionCallbackImpl.$r8$lambda$uLuCy0mTzW1z4nEMCho8OT7yHl0(this.mStatsCreator.f$0, representativeEntry), representativeEntry.getKey(), representativeEntry.hashCode()));
                }
            }
            NotifCollection.this.dismissNotifications(arrayList, true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public abstract class DismissalRunnable implements Runnable {
        public boolean mDidRun;

        public DismissalRunnable() {
        }

        public abstract String getLabel();

        public abstract void onUiCancel();

        @Override // java.lang.Runnable
        public final void run() {
            Assert.isMainThread();
            if (this.mDidRun) {
                NotifCollection.this.mLogger.logFutureDismissalDoubleRun(this);
            } else {
                this.mDidRun = true;
                onUiCancel();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FutureDismissal extends DismissalRunnable {
        public boolean mDidSystemServerCancel;
        public final NotificationEntry mEntry;
        public final String mLabel;
        public final OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0 mStatsCreator;
        public final NotificationEntry mSummaryToDismiss;

        public FutureDismissal(NotificationEntry notificationEntry, int i, OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0 onUserInteractionCallbackImpl$$ExternalSyntheticLambda0) {
            super();
            this.mEntry = notificationEntry;
            this.mStatsCreator = onUserInteractionCallbackImpl$$ExternalSyntheticLambda0;
            NotificationEntry notificationEntryFetchSummaryToDismiss = NotifCollection.this.fetchSummaryToDismiss(notificationEntry);
            this.mSummaryToDismiss = notificationEntryFetchSummaryToDismiss;
            this.mLabel = "<FutureDismissal@" + Integer.toHexString(hashCode()) + " entry=" + NotificationUtils.logKey(notificationEntry) + " reason=" + NotifCollectionLoggerKt.cancellationReasonDebugString(i) + " summary=" + NotificationUtils.logKey(notificationEntryFetchSummaryToDismiss) + ">";
        }

        @Override // com.android.systemui.statusbar.notification.collection.NotifCollection.DismissalRunnable
        public String getLabel() {
            return this.mLabel;
        }

        @Override // com.android.systemui.statusbar.notification.collection.NotifCollection.DismissalRunnable
        public final void onUiCancel() {
            NotifCollection.this.mFutureDismissals.remove(this.mEntry.getKey());
            NotificationEntry entry = NotifCollection.this.getEntry(this.mEntry.getKey());
            OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0 onUserInteractionCallbackImpl$$ExternalSyntheticLambda0 = this.mStatsCreator;
            DismissedByUserStats dismissedByUserStats$r8$lambda$uLuCy0mTzW1z4nEMCho8OT7yHl0 = OnUserInteractionCallbackImpl.$r8$lambda$uLuCy0mTzW1z4nEMCho8OT7yHl0(onUserInteractionCallbackImpl$$ExternalSyntheticLambda0.f$0, this.mEntry);
            NotificationEntry notificationEntry = this.mSummaryToDismiss;
            if (notificationEntry != null) {
                NotificationEntry entry2 = NotifCollection.this.getEntry(notificationEntry.getKey());
                NotificationEntry notificationEntry2 = this.mSummaryToDismiss;
                NotifCollection notifCollection = NotifCollection.this;
                if (entry2 == notificationEntry2) {
                    notifCollection.mLogger.logFutureDismissalDismissing(this, "summary");
                    NotifCollection notifCollection2 = NotifCollection.this;
                    NotificationEntry notificationEntry3 = this.mSummaryToDismiss;
                    notifCollection2.dismissNotification(notificationEntry3, OnUserInteractionCallbackImpl.$r8$lambda$uLuCy0mTzW1z4nEMCho8OT7yHl0(this.mStatsCreator.f$0, notificationEntry3));
                } else {
                    notifCollection.mLogger.logFutureDismissalMismatchedEntry(this, "summary", entry2);
                }
            }
            if (this.mDidSystemServerCancel) {
                NotifCollection.this.mLogger.logFutureDismissalAlreadyCancelledByServer(this);
                return;
            }
            NotificationEntry notificationEntry4 = this.mEntry;
            NotifCollection notifCollection3 = NotifCollection.this;
            if (entry != notificationEntry4) {
                notifCollection3.mLogger.logFutureDismissalMismatchedEntry(this, StatisticsManager.UPLOAD_KEY_ENTRY, entry);
            } else {
                notifCollection3.mLogger.logFutureDismissalDismissing(this, StatisticsManager.UPLOAD_KEY_ENTRY);
                NotifCollection.this.dismissNotification(this.mEntry, dismissedByUserStats$r8$lambda$uLuCy0mTzW1z4nEMCho8OT7yHl0);
            }
        }
    }

    /* renamed from: -$$Nest$monNotificationRemoved, reason: not valid java name */
    public static void m6742$$Nest$monNotificationRemoved(NotifCollection notifCollection, StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap, int i) {
        Assert.isMainThread();
        NotifCollectionLogger notifCollectionLogger = notifCollection.mLogger;
        notifCollectionLogger.logNotifRemoved(statusBarNotification, i);
        NotificationEntry notificationEntry = (NotificationEntry) ((ArrayMap) notifCollection.mNotificationSet).get(statusBarNotification.getKey());
        if (notificationEntry == null) {
            notifCollectionLogger.logNoNotificationToRemoveWithKey(statusBarNotification, i);
            return;
        }
        notificationEntry.mCancellationReason = i;
        notifCollection.tryRemoveNotification(notificationEntry);
        notifCollection.applyRanking(rankingMap, false);
        if (Looper.myLooper() != Looper.getMainLooper() && LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotifCollection", "remove notification not in main thread, key: " + statusBarNotification.getKey() + "--" + Debug.getCallers(10));
        }
        notifCollection.mHasSkipPostBuildList = false;
        notifCollection.dispatchEventsAndRebuildList("onNotificationRemoved", false);
    }

    public NotifCollection(IStatusBarService iStatusBarService, SystemClock systemClock, NotifCollectionLogger notifCollectionLogger, Handler handler, Executor executor, LogBufferEulogizer logBufferEulogizer, DumpManager dumpManager, NotificationDismissibilityProvider notificationDismissibilityProvider, NotifCollectionEx notifCollectionEx, NotificationForceGroupEx notificationForceGroupEx, BundleInteractionLogger bundleInteractionLogger) {
        ArrayMap arrayMap = new ArrayMap();
        this.mNotificationSet = arrayMap;
        this.mReadOnlyNotificationSet = Collections.unmodifiableCollection(arrayMap.values());
        this.mFutureDismissals = new HashMap();
        this.mNotifCollectionListeners = new NamedListenerSet();
        this.mLifetimeExtenders = new ArrayList();
        this.mDismissInterceptors = new ArrayList();
        this.mEventQueue = new ArrayDeque();
        NotifCollection$$ExternalSyntheticLambda1 notifCollection$$ExternalSyntheticLambda1 = new NotifCollection$$ExternalSyntheticLambda1();
        notifCollection$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRebuildListRunnable = notifCollection$$ExternalSyntheticLambda1;
        this.mAttached = false;
        this.mHasSkipPostBuildList = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNotifHandler = anonymousClass1;
        this.mStatusBarService = iStatusBarService;
        this.mClock = systemClock;
        this.mLogger = notifCollectionLogger;
        this.mMainHandler = handler;
        this.mBgExecutor = executor;
        this.mEulogizer = logBufferEulogizer;
        this.mDumpManager = dumpManager;
        this.mInconsistencyTracker = new NotifCollectionInconsistencyTracker(notifCollectionLogger);
        this.mDismissibilityProvider = notificationDismissibilityProvider;
        this.mNotifCollectionEx = notifCollectionEx;
        this.mNotificationForceGroupEx = notificationForceGroupEx;
        this.mBundleLogger = bundleInteractionLogger;
    }

    public static boolean hasFlag(NotificationEntry notificationEntry, int i) {
        return (notificationEntry.getSbn().getNotification().flags & i) != 0;
    }

    @VisibleForTesting
    public static boolean shouldAutoDismissChildren(NotificationEntry notificationEntry, String str) {
        if (!notificationEntry.getSbn().getGroupKey().equals(str) || notificationEntry.getSbn().getNotification().isGroupSummary() || hasFlag(notificationEntry, 2) || hasFlag(notificationEntry, OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) || hasFlag(notificationEntry, 4096) || hasFlag(notificationEntry, 32)) {
            return false;
        }
        return (notificationEntry.getChannel() == null || !notificationEntry.getChannel().isImportantConversation()) && notificationEntry.getDismissState() != NotificationEntry.DismissState.DISMISSED;
    }

    public final boolean applyRanking(NotificationListenerService.RankingMap rankingMap, boolean z) {
        boolean z2 = !z;
        ArrayMap<String, NotificationEntry> arrayMap = null;
        for (NotificationEntry notificationEntry : ((ArrayMap) this.mNotificationSet).values()) {
            if (!notificationEntry.isCanceled()) {
                NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
                if (rankingMap.getRanking(notificationEntry.getKey(), ranking)) {
                    NotificationListenerService.Ranking ranking2 = notificationEntry.getRanking();
                    notificationEntry.setRanking(ranking);
                    if (!z2) {
                        z2 = !ranking2.equals(notificationEntry.getRanking());
                    }
                    String overrideGroupKey = ranking.getOverrideGroupKey();
                    if (!Objects.equals(notificationEntry.getSbn().getOverrideGroupKey(), overrideGroupKey)) {
                        notificationEntry.getSbn().setOverrideGroupKey(overrideGroupKey);
                    }
                } else {
                    if (arrayMap == null) {
                        arrayMap = new ArrayMap<>();
                    }
                    arrayMap.put(notificationEntry.getKey(), notificationEntry);
                }
            }
        }
        NotifCollectionInconsistencyTracker notifCollectionInconsistencyTracker = this.mInconsistencyTracker;
        notifCollectionInconsistencyTracker.logNewMissingNotifications(rankingMap);
        notifCollectionInconsistencyTracker.logNewInconsistentRankings(arrayMap, rankingMap);
        if (arrayMap != null) {
            for (NotificationEntry notificationEntry2 : arrayMap.values()) {
                notificationEntry2.mCancellationReason = 100;
                tryRemoveNotification(notificationEntry2);
            }
        }
        this.mEventQueue.add(new RankingAppliedEvent("onRankingApplied"));
        return z2;
    }

    public final void cancelDismissInterception(NotificationEntry notificationEntry) {
        this.mAmDispatchingToOtherCode = true;
        Iterator it = notificationEntry.mDismissInterceptors.iterator();
        while (it.hasNext()) {
            ((BubbleCoordinator.AnonymousClass2) ((NotifDismissInterceptor) it.next())).this$0.mInterceptedDismissalEntries.remove(notificationEntry.getKey());
        }
        this.mAmDispatchingToOtherCode = false;
        notificationEntry.mDismissInterceptors.clear();
    }

    public final void cancelLifetimeExtension$1(NotificationEntry notificationEntry) {
        this.mAmDispatchingToOtherCode = true;
        Iterator it = notificationEntry.mLifetimeExtenders.iterator();
        while (it.hasNext()) {
            ((NotifLifetimeExtender) it.next()).cancelLifetimeExtension(notificationEntry);
        }
        this.mAmDispatchingToOtherCode = false;
        notificationEntry.mLifetimeExtenders.clear();
    }

    public final void checkForReentrantCall() {
        if (this.mAmDispatchingToOtherCode) {
            throw ((IllegalStateException) this.mEulogizer.record(new IllegalStateException("Reentrant call detected")));
        }
    }

    public final void dismissNotification(NotificationEntry notificationEntry, DismissedByUserStats dismissedByUserStats) {
        dismissNotifications(List.of(new EntryWithDismissStats(dismissedByUserStats, notificationEntry.getKey(), notificationEntry.hashCode())), false);
    }

    public final void dismissNotifications(List list, boolean z) {
        NotificationEntry notificationEntryFetchSummaryToDismiss;
        Assert.isMainThread();
        checkForReentrantCall();
        HashSet hashSet = new HashSet(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NotificationEntry notificationEntry = (NotificationEntry) ((ArrayMap) this.mNotificationSet).get(((EntryWithDismissStats) it.next()).getKey());
            if (notificationEntry != null) {
                hashSet.add(notificationEntry);
            }
        }
        ArrayList arrayList = new ArrayList(list.size() + 1);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            EntryWithDismissStats entryWithDismissStats = (EntryWithDismissStats) it2.next();
            arrayList.add(entryWithDismissStats);
            NotificationEntry notificationEntry2 = (NotificationEntry) ((ArrayMap) this.mNotificationSet).get(entryWithDismissStats.getKey());
            if (notificationEntry2 != null && (notificationEntryFetchSummaryToDismiss = fetchSummaryToDismiss(notificationEntry2)) != null && !hashSet.contains(notificationEntryFetchSummaryToDismiss)) {
                arrayList.add(entryWithDismissStats.copyForEntry(notificationEntryFetchSummaryToDismiss));
            }
        }
        List<EntryWithDismissStats> listIncludeOplusAutoGroupToDismiss = this.mNotificationForceGroupEx.includeOplusAutoGroupToDismiss(arrayList, this.mReadOnlyNotificationSet, this.mNotificationSet);
        int size = listIncludeOplusAutoGroupToDismiss.size();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < listIncludeOplusAutoGroupToDismiss.size(); i++) {
            EntryWithDismissStats entryWithDismissStats2 = listIncludeOplusAutoGroupToDismiss.get(i);
            String key = entryWithDismissStats2.getKey();
            int entryHashCode = entryWithDismissStats2.getEntryHashCode();
            DismissedByUserStats stats = entryWithDismissStats2.getStats();
            Objects.requireNonNull(stats);
            NotificationEntry notificationEntry3 = (NotificationEntry) ((ArrayMap) this.mNotificationSet).get(key);
            NotifCollectionLogger notifCollectionLogger = this.mLogger;
            if (notificationEntry3 == null) {
                notifCollectionLogger.logDismissNonExistentNotif(key, i, size);
            } else {
                if (entryHashCode != notificationEntry3.hashCode()) {
                    throw ((IllegalStateException) this.mEulogizer.record(new IllegalStateException("Invalid entry: different stored and dismissed entries for " + NotificationUtils.logKey(key) + " (" + i + "/" + size + ") dismissed=@" + Integer.toHexString(entryHashCode) + " stored=@" + Integer.toHexString(notificationEntry3.hashCode()))));
                }
                if (notificationEntry3.getDismissState() == NotificationEntry.DismissState.DISMISSED) {
                    notifCollectionLogger.logDismissAlreadyDismissedNotif(notificationEntry3, i, size);
                } else {
                    if (notificationEntry3.getDismissState() == NotificationEntry.DismissState.PARENT_DISMISSED) {
                        notifCollectionLogger.logDismissAlreadyParentDismissedNotif(notificationEntry3, i, size);
                    }
                    updateDismissInterceptors(notificationEntry3);
                    if (((ArrayList) notificationEntry3.mDismissInterceptors).size() > 0) {
                        notifCollectionLogger.logNotifDismissedIntercepted(notificationEntry3, i, size);
                    } else {
                        arrayList2.add(notificationEntry3);
                        if (!notificationEntry3.isCanceled()) {
                            Executor executor = this.mBgExecutor;
                            NotifCollection$$ExternalSyntheticLambda3 notifCollection$$ExternalSyntheticLambda3 = new NotifCollection$$ExternalSyntheticLambda3();
                            notifCollection$$ExternalSyntheticLambda3.f$0 = this;
                            notifCollection$$ExternalSyntheticLambda3.f$1 = notificationEntry3;
                            notifCollection$$ExternalSyntheticLambda3.f$2 = stats;
                            notifCollection$$ExternalSyntheticLambda3.f$3 = z;
                            notifCollection$$ExternalSyntheticLambda3.f$4 = i;
                            notifCollection$$ExternalSyntheticLambda3.f$5 = size;
                            VarHandle.storeStoreFence();
                            executor.execute(notifCollection$$ExternalSyntheticLambda3);
                        }
                    }
                }
            }
        }
        locallyDismissNotifications(arrayList2, z);
        this.mHasSkipPostBuildList = false;
        dispatchEventsAndRebuildList("dismissNotifications", false);
    }

    public final void dispatchEvents() {
        Trace.beginSection("NotifCollection.dispatchEvents");
        this.mAmDispatchingToOtherCode = true;
        while (!this.mEventQueue.isEmpty()) {
            ((NotifEvent) ((ArrayDeque) this.mEventQueue).remove()).dispatchTo(this.mNotifCollectionListeners);
        }
        this.mAmDispatchingToOtherCode = false;
        Trace.endSection();
    }

    public final void dispatchEventsAndRebuildList(String str, boolean z) {
        CollectionReadyForBuildListener collectionReadyForBuildListener;
        Trace.beginSection("NotifCollection.dispatchEventsAndRebuildList");
        if (z) {
            LogUtil.i(LogUtil.TAG_NOTIFICATION, "NotifCollection", "dispatchEventsAndRebuildList:needSkipBuildList");
        }
        if (!z) {
            Handler handler = this.mMainHandler;
            NotifCollection$$ExternalSyntheticLambda1 notifCollection$$ExternalSyntheticLambda1 = this.mRebuildListRunnable;
            if (handler.hasCallbacks(notifCollection$$ExternalSyntheticLambda1)) {
                handler.removeCallbacks(notifCollection$$ExternalSyntheticLambda1);
            }
        }
        dispatchEvents();
        if (!z && (collectionReadyForBuildListener = this.mBuildListener) != null) {
            Collection collection = this.mReadOnlyNotificationSet;
            Assert.isMainThread();
            ShadeListBuilder shadeListBuilder = ((ShadeListBuilder.AnonymousClass1) collectionReadyForBuildListener).this$0;
            shadeListBuilder.mPendingEntries = new ArrayList(collection);
            shadeListBuilder.mLogger.logOnBuildList(str);
            shadeListBuilder.rebuildListIfBefore(1);
        }
        Trace.endSection();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return;
        }
        ArrayList arrayList = new ArrayList(getAllNotifs());
        arrayList.sort(Comparator.comparing(new NotifCollection$$ExternalSyntheticLambda2()));
        printWriter.println("\tNotifCollection unsorted/unfiltered notifications: " + arrayList.size());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            ListDumper.dumpEntry((PipelineEntry) arrayList.get(i), Integer.toString(i), "\t\t", sb, false, false);
        }
        printWriter.println(sb.toString());
        this.mInconsistencyTracker.dump(printWriter);
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public final void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump("notifCollectionListeners", this.mNotifCollectionListeners);
        pipelineDumper.dump("lifetimeExtenders", this.mLifetimeExtenders);
        pipelineDumper.dump("dismissInterceptors", this.mDismissInterceptors);
        pipelineDumper.dump("buildListener", this.mBuildListener);
    }

    public final NotificationEntry fetchSummaryToDismiss(NotificationEntry notificationEntry) {
        String groupKey = notificationEntry.getSbn().getGroupKey();
        if (((ArrayMap) this.mNotificationSet).get(notificationEntry.getKey()) == notificationEntry) {
            Stream stream = ((ArrayMap) this.mNotificationSet).values().stream();
            final int i = 0;
            NotifCollection$$ExternalSyntheticLambda6 notifCollection$$ExternalSyntheticLambda6 = new NotifCollection$$ExternalSyntheticLambda6(i);
            notifCollection$$ExternalSyntheticLambda6.f$0 = groupKey;
            VarHandle.storeStoreFence();
            if (stream.filter(notifCollection$$ExternalSyntheticLambda6).filter(new Predicate() { // from class: com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda7
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    NotificationEntry notificationEntry2 = (NotificationEntry) obj;
                    switch (i) {
                        case 0:
                            return !notificationEntry2.getSbn().getNotification().isGroupSummary();
                        default:
                            return notificationEntry2.getSbn().getNotification().isGroupSummary();
                    }
                }
            }).count() == 1) {
                String groupKey2 = notificationEntry.getSbn().getGroupKey();
                Stream stream2 = ((ArrayMap) this.mNotificationSet).values().stream();
                final int i2 = 1;
                NotifCollection$$ExternalSyntheticLambda6 notifCollection$$ExternalSyntheticLambda62 = new NotifCollection$$ExternalSyntheticLambda6(i2);
                notifCollection$$ExternalSyntheticLambda62.f$0 = groupKey2;
                VarHandle.storeStoreFence();
                NotificationEntry notificationEntry2 = (NotificationEntry) stream2.filter(notifCollection$$ExternalSyntheticLambda62).filter(new Predicate() { // from class: com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda7
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        NotificationEntry notificationEntry22 = (NotificationEntry) obj;
                        switch (i2) {
                            case 0:
                                return !notificationEntry22.getSbn().getNotification().isGroupSummary();
                            default:
                                return notificationEntry22.getSbn().getNotification().isGroupSummary();
                        }
                    }
                }).findFirst().orElse(null);
                if (notificationEntry2 != null && this.mDismissibilityProvider.isDismissable(notificationEntry2.getKey())) {
                    return notificationEntry2;
                }
            }
        }
        return null;
    }

    public Collection<NotificationEntry> getAllNotifs() {
        Assert.isMainThread();
        return this.mReadOnlyNotificationSet;
    }

    public final NotificationEntry getEntry(String str) {
        return (NotificationEntry) ((ArrayMap) this.mNotificationSet).get(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void locallyDismissNotifications(java.util.List r14, boolean r15) {
        /*
            r13 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r14 = (java.util.ArrayList) r14
            int r1 = r14.size()
            r2 = 0
            r3 = r2
        Ld:
            int r4 = r14.size()
            com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger r5 = r13.mLogger
            if (r3 >= r4) goto Led
            java.lang.Object r4 = r14.get(r3)
            com.android.systemui.statusbar.notification.collection.NotificationEntry r4 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r4
            java.util.Map r6 = r13.mNotificationSet
            java.lang.String r7 = r4.getKey()
            android.util.ArrayMap r6 = (android.util.ArrayMap) r6
            java.lang.Object r6 = r6.get(r7)
            com.android.systemui.statusbar.notification.collection.NotificationEntry r6 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r6
            if (r6 != 0) goto L2f
            r5.logLocallyDismissNonExistentNotif(r4, r3, r1)
            goto L34
        L2f:
            if (r6 == r4) goto L34
            r5.logLocallyDismissMismatchedEntry(r4, r3, r1, r6)
        L34:
            com.android.systemui.statusbar.notification.collection.NotificationEntry$DismissState r6 = r4.getDismissState()
            com.android.systemui.statusbar.notification.collection.NotificationEntry$DismissState r7 = com.android.systemui.statusbar.notification.collection.NotificationEntry.DismissState.DISMISSED
            com.android.systemui.statusbar.notification.collection.NotificationEntry$DismissState r8 = com.android.systemui.statusbar.notification.collection.NotificationEntry.DismissState.PARENT_DISMISSED
            if (r6 != r7) goto L42
            r5.logLocallyDismissAlreadyDismissedNotif(r4, r3, r1)
            goto L4b
        L42:
            com.android.systemui.statusbar.notification.collection.NotificationEntry$DismissState r6 = r4.getDismissState()
            if (r6 != r8) goto L4b
            r5.logLocallyDismissAlreadyParentDismissedNotif(r4, r3, r1)
        L4b:
            if (r15 == 0) goto L4f
            r6 = r8
            goto L50
        L4f:
            r6 = r7
        L50:
            r4.setDismissState(r6)
            java.lang.String r6 = r4.getKey()
            com.android.systemui.statusbar.notification.collection.NotifCollectionEx r9 = r13.mNotifCollectionEx
            r9.markLocalDismissalIfCoalesced(r6)
            boolean r6 = r9.isOplusLogic()
            if (r6 != 0) goto L65
            r5.logLocallyDismissed(r4, r3, r1)
        L65:
            boolean r6 = r4.isCanceled()
            if (r6 == 0) goto L7d
            java.util.Map r6 = r13.mNotificationSet
            java.lang.String r10 = r4.getKey()
            android.util.ArrayMap r6 = (android.util.ArrayMap) r6
            java.lang.Object r6 = r6.get(r10)
            if (r6 != r4) goto L7d
            r0.add(r4)
            goto Le9
        L7d:
            android.service.notification.StatusBarNotification r6 = r4.getSbn()
            android.app.Notification r6 = r6.getNotification()
            boolean r6 = r6.isGroupSummary()
            if (r6 == 0) goto Le9
            java.util.Map r6 = r13.mNotificationSet
            android.util.ArrayMap r6 = (android.util.ArrayMap) r6
            java.util.Collection r6 = r6.values()
            java.util.Iterator r6 = r6.iterator()
        L97:
            boolean r10 = r6.hasNext()
            if (r10 == 0) goto Le9
            java.lang.Object r10 = r6.next()
            com.android.systemui.statusbar.notification.collection.NotificationEntry r10 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r10
            android.service.notification.StatusBarNotification r11 = r4.getSbn()
            java.lang.String r11 = r11.getGroupKey()
            boolean r11 = shouldAutoDismissChildren(r10, r11)
            if (r11 == 0) goto L97
            com.android.systemui.statusbar.notification.collection.NotificationEntry$DismissState r11 = r10.getDismissState()
            if (r11 != r7) goto Lbb
            r5.logLocallyDismissAlreadyDismissedChild(r10, r4, r3, r1)
            goto Lc4
        Lbb:
            com.android.systemui.statusbar.notification.collection.NotificationEntry$DismissState r11 = r10.getDismissState()
            if (r11 != r8) goto Lc4
            r5.logLocallyDismissAlreadyParentDismissedChild(r10, r4, r3, r1)
        Lc4:
            r10.setDismissState(r8)
            java.lang.String r11 = r10.getKey()
            r9.markLocalDismissalIfCoalesced(r11)
            r5.logLocallyDismissedChild(r10, r4, r3, r1)
            boolean r11 = r10.isCanceled()
            if (r11 == 0) goto L97
            java.util.Map r11 = r13.mNotificationSet
            java.lang.String r12 = r10.getKey()
            android.util.ArrayMap r11 = (android.util.ArrayMap) r11
            java.lang.Object r11 = r11.get(r12)
            if (r11 != r10) goto L97
            r0.add(r10)
            goto L97
        Le9:
            int r3 = r3 + 1
            goto Ld
        Led:
            int r14 = r0.size()
        Lf1:
            if (r2 >= r14) goto L102
            java.lang.Object r15 = r0.get(r2)
            int r2 = r2 + 1
            com.android.systemui.statusbar.notification.collection.NotificationEntry r15 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r15
            r5.logLocallyDismissedAlreadyCanceledEntry(r15)
            r13.tryRemoveNotification(r15)
            goto Lf1
        L102:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.NotifCollection.locallyDismissNotifications(java.util.List, boolean):void");
    }

    public final void postNotification(NotificationListenerService.Ranking ranking, StatusBarNotification statusBarNotification) {
        String key = statusBarNotification.getKey();
        NotifCollectionEx notifCollectionEx = this.mNotifCollectionEx;
        boolean zConsumeCoalescedDismissalMark = notifCollectionEx.consumeCoalescedDismissalMark(key);
        if (notifCollectionEx.shouldSuppressPostInBootWindow()) {
            LogUtil.w(LogUtil.TAG_NOTIFICATION, "NotifCollection", "drop posted in collection because boot suppress window active, key=" + statusBarNotification.getKey());
            return;
        }
        if (notifCollectionEx.shouldSuppressPostBecauseFluidShowing(statusBarNotification)) {
            LogUtil.w(LogUtil.TAG_NOTIFICATION, "NotifCollection", "drop posted in collection because fluid is showing, key=" + statusBarNotification.getKey());
            return;
        }
        NotificationEntry notificationEntry = (NotificationEntry) ((ArrayMap) this.mNotificationSet).get(statusBarNotification.getKey());
        NotifCollectionLogger notifCollectionLogger = this.mLogger;
        if (notificationEntry == null) {
            if (zConsumeCoalescedDismissalMark) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotifCollection", "shouldKeepLocalDismissal: Do not recreate an entry");
                return;
            }
            ((SystemClockImpl) this.mClock).getClass();
            NotificationEntry notificationEntry2 = new NotificationEntry(statusBarNotification, ranking, android.os.SystemClock.elapsedRealtime());
            notifCollectionEx.handleEntryDataForCommercialization(notificationEntry2, statusBarNotification);
            this.mEventQueue.add(new InitEntryEvent(notificationEntry2));
            this.mEventQueue.add(new BindEntryEvent(notificationEntry2, statusBarNotification));
            ((ArrayMap) this.mNotificationSet).put(statusBarNotification.getKey(), notificationEntry2);
            notifCollectionLogger.logNotifPosted(notificationEntry2);
            this.mEventQueue.add(new EntryAddedEvent(notificationEntry2));
            return;
        }
        UpdateSource updateSource = statusBarNotification.getPostTime() == notificationEntry.getSbn().getPostTime() ? UpdateSource.SystemServer : UpdateSource.App;
        if (!zConsumeCoalescedDismissalMark) {
            NotificationEntry.DismissState dismissState = notificationEntry.getDismissState();
            NotificationEntry.DismissState dismissState2 = NotificationEntry.DismissState.NOT_DISMISSED;
            if (dismissState != dismissState2) {
                notifCollectionLogger.logCancelLocalDismissal(notificationEntry);
                notificationEntry.setDismissState(dismissState2);
                if (notificationEntry.getSbn().getNotification().isGroupSummary()) {
                    for (NotificationEntry notificationEntry3 : ((ArrayMap) this.mNotificationSet).values()) {
                        if (notificationEntry3.getSbn().getGroupKey().equals(notificationEntry.getSbn().getGroupKey()) && notificationEntry3.getDismissState() == NotificationEntry.DismissState.PARENT_DISMISSED) {
                            notificationEntry3.setDismissState(dismissState2);
                        }
                    }
                }
            }
        }
        cancelLifetimeExtension$1(notificationEntry);
        cancelDismissInterception(notificationEntry);
        notificationEntry.mCancellationReason = -1;
        notificationEntry.setSbn(statusBarNotification);
        this.mEventQueue.add(new BindEntryEvent(notificationEntry, statusBarNotification));
        notifCollectionLogger.logNotifUpdated(notificationEntry);
        this.mEventQueue.add(new EntryUpdatedEvent(notificationEntry, updateSource));
    }

    public void setBuildListener(CollectionReadyForBuildListener collectionReadyForBuildListener) {
        Assert.isMainThread();
        this.mBuildListener = collectionReadyForBuildListener;
    }

    public final boolean tryRemoveNotification(NotificationEntry notificationEntry) {
        NotificationEntry notificationEntry2 = (NotificationEntry) ((ArrayMap) this.mNotificationSet).get(notificationEntry.getKey());
        if (notificationEntry2 == null) {
            Log.wtf("NotifCollection", "TRY REMOVE non-existent notification " + NotificationUtils.logKey(notificationEntry));
            return false;
        }
        LogBufferEulogizer logBufferEulogizer = this.mEulogizer;
        if (notificationEntry2 != notificationEntry) {
            throw ((IllegalStateException) logBufferEulogizer.record(new IllegalStateException("Mismatched stored and tryRemoved entries for key " + NotificationUtils.logKey(notificationEntry) + ": stored=@" + Integer.toHexString(notificationEntry2.hashCode()) + " tryRemoved=@" + Integer.toHexString(notificationEntry.hashCode()))));
        }
        if (!notificationEntry.isCanceled()) {
            throw ((IllegalStateException) logBufferEulogizer.record(new IllegalStateException("Cannot remove notification " + NotificationUtils.logKey(notificationEntry) + ": has not been marked for removal")));
        }
        boolean z = notificationEntry.getDismissState() != NotificationEntry.DismissState.NOT_DISMISSED;
        int i = notificationEntry.mCancellationReason;
        boolean z2 = i == 1 || i == 2;
        NotifCollectionLogger notifCollectionLogger = this.mLogger;
        if (z || z2) {
            cancelLifetimeExtension$1(notificationEntry);
        } else {
            notificationEntry.mLifetimeExtenders.clear();
            this.mAmDispatchingToOtherCode = true;
            for (NotifLifetimeExtender notifLifetimeExtender : this.mLifetimeExtenders) {
                if (notifLifetimeExtender.maybeExtendLifetime(notificationEntry, notificationEntry.mCancellationReason)) {
                    notifCollectionLogger.logLifetimeExtended(notificationEntry, notifLifetimeExtender);
                    notificationEntry.mLifetimeExtenders.add(notifLifetimeExtender);
                } else {
                    notifLifetimeExtender.cancelLifetimeExtension(notificationEntry);
                }
            }
            this.mAmDispatchingToOtherCode = false;
        }
        if (((ArrayList) notificationEntry.mLifetimeExtenders).size() > 0) {
            return false;
        }
        notifCollectionLogger.logNotifReleased(notificationEntry);
        ((ArrayMap) this.mNotificationSet).remove(notificationEntry.getKey());
        cancelDismissInterception(notificationEntry);
        this.mEventQueue.add(new EntryRemovedEvent(notificationEntry, notificationEntry.mCancellationReason));
        this.mEventQueue.add(new CleanUpEntryEvent(notificationEntry));
        FutureDismissal futureDismissal = (FutureDismissal) this.mFutureDismissals.remove(notificationEntry.getKey());
        if (futureDismissal != null) {
            int i2 = notificationEntry.mCancellationReason;
            Assert.isMainThread();
            boolean z3 = futureDismissal.mDidSystemServerCancel;
            NotifCollection notifCollection = NotifCollection.this;
            if (z3) {
                notifCollection.mLogger.logFutureDismissalDoubleCancelledByServer(futureDismissal);
                return true;
            }
            notifCollection.mLogger.logFutureDismissalGotSystemServerCancel(futureDismissal, i2);
            futureDismissal.mDidSystemServerCancel = true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateDismissInterceptors(com.android.systemui.statusbar.notification.collection.NotificationEntry r12) {
        /*
            r11 = this;
            java.util.List r0 = r12.mDismissInterceptors
            r0.clear()
            r0 = 1
            r11.mAmDispatchingToOtherCode = r0
            java.util.List r1 = r11.mDismissInterceptors
            java.util.Iterator r1 = r1.iterator()
        Le:
            boolean r2 = r1.hasNext()
            r3 = 0
            if (r2 == 0) goto L8e
            java.lang.Object r2 = r1.next()
            com.android.systemui.statusbar.notification.collection.notifcollection.NotifDismissInterceptor r2 = (com.android.systemui.statusbar.notification.collection.notifcollection.NotifDismissInterceptor) r2
            r4 = r2
            com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator$2 r4 = (com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator.AnonymousClass2) r4
            com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator r4 = r4.this$0
            java.util.Optional r5 = r4.mBubblesManagerOptional
            boolean r5 = r5.isPresent()
            if (r5 == 0) goto L7d
            java.util.Optional r5 = r4.mBubblesManagerOptional
            java.lang.Object r5 = r5.get()
            com.android.systemui.wmshell.BubblesManager r5 = (com.android.systemui.wmshell.BubblesManager) r5
            r5.getClass()
            java.util.List r6 = r12.getAttachedNotifChildren()
            if (r6 == 0) goto L55
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r8 = r3
        L3f:
            int r9 = r6.size()
            if (r8 >= r9) goto L56
            java.lang.Object r9 = r6.get(r8)
            com.android.systemui.statusbar.notification.collection.NotificationEntry r9 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r9
            com.android.wm.shell.bubbles.BubbleEntry r9 = r5.notifToBubbleEntry(r9)
            r7.add(r9)
            int r8 = r8 + 1
            goto L3f
        L55:
            r7 = 0
        L56:
            com.android.wm.shell.bubbles.Bubbles r8 = r5.mBubbles
            com.android.wm.shell.bubbles.BubbleEntry r9 = r5.notifToBubbleEntry(r12)
            com.android.systemui.wmshell.BubblesManager$$ExternalSyntheticLambda2 r10 = new com.android.systemui.wmshell.BubblesManager$$ExternalSyntheticLambda2
            r10.<init>()
            r10.f$0 = r5
            r10.f$1 = r6
            r10.f$2 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            java.util.concurrent.Executor r5 = r5.mSysuiMainExecutor
            boolean r5 = r8.handleDismissalInterception(r9, r7, r10, r5)
            if (r5 == 0) goto L7d
            java.util.Set r3 = r4.mInterceptedDismissalEntries
            java.lang.String r4 = r12.getKey()
            r3.add(r4)
            r3 = r0
            goto L86
        L7d:
            java.util.Set r4 = r4.mInterceptedDismissalEntries
            java.lang.String r5 = r12.getKey()
            r4.remove(r5)
        L86:
            if (r3 == 0) goto Le
            java.util.List r3 = r12.mDismissInterceptors
            r3.add(r2)
            goto Le
        L8e:
            r11.mAmDispatchingToOtherCode = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.NotifCollection.updateDismissInterceptors(com.android.systemui.statusbar.notification.collection.NotificationEntry):void");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.NotifCollection$1, reason: invalid class name */
    public final class AnonymousClass1 implements GroupCoalescer.BatchableNotificationHandler {
        public /* synthetic */ NotifCollection this$0;

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationChannelModified(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i) {
            NotifCollection notifCollection = this.this$0;
            Assert.isMainThread();
            notifCollection.mEventQueue.add(new ChannelChangedEvent(str, userHandle, notificationChannel, i));
            Trace.beginSection("NotifCollection.dispatchEventsAndAsynchronouslyRebuildList");
            notifCollection.dispatchEvents();
            Handler handler = notifCollection.mMainHandler;
            NotifCollection$$ExternalSyntheticLambda1 notifCollection$$ExternalSyntheticLambda1 = notifCollection.mRebuildListRunnable;
            if (!handler.hasCallbacks(notifCollection$$ExternalSyntheticLambda1)) {
                handler.postDelayed(notifCollection$$ExternalSyntheticLambda1, 1000L);
            }
            Trace.endSection();
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationPosted(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
            NotifCollection notifCollection = this.this$0;
            Assert.isMainThread();
            boolean zTryUpdateProgressOnly = notifCollection.mNotifCollectionEx.tryUpdateProgressOnly((NotificationEntry) ((ArrayMap) notifCollection.mNotificationSet).get(statusBarNotification.getKey()), statusBarNotification);
            String key = statusBarNotification.getKey();
            NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
            if (!rankingMap.getRanking(key, ranking)) {
                Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("Ranking map doesn't contain key: ", key));
                return;
            }
            notifCollection.postNotification(ranking, statusBarNotification);
            boolean z = !notifCollection.applyRanking(rankingMap, zTryUpdateProgressOnly);
            notifCollection.mHasSkipPostBuildList = z;
            notifCollection.dispatchEventsAndRebuildList("onNotificationPosted", z);
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationRankingUpdate(NotificationListenerService.RankingMap rankingMap) {
            NotifCollection notifCollection = this.this$0;
            Assert.isMainThread();
            notifCollection.mEventQueue.add(new RankingUpdatedEvent(rankingMap));
            notifCollection.dispatchEventsAndRebuildList("onNotificationRankingUpdate", !notifCollection.applyRanking(rankingMap, notifCollection.mHasSkipPostBuildList));
            notifCollection.mHasSkipPostBuildList = false;
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationRemoved(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
            NotifCollection.m6742$$Nest$monNotificationRemoved(this.this$0, statusBarNotification, rankingMap, 0);
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationsInitialized() {
            ((SystemClockImpl) this.this$0.mClock).getClass();
            android.os.SystemClock.elapsedRealtime();
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationRemoved(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap, int i) {
            NotifCollection.m6742$$Nest$monNotificationRemoved(this.this$0, statusBarNotification, rankingMap, i);
        }
    }
}
