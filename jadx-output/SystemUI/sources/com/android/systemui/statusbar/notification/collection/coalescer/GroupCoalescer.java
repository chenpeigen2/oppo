package com.android.systemui.statusbar.notification.collection.coalescer;

import android.app.NotificationChannel;
import android.os.Looper;
import android.os.UserHandle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.ArrayMap;
import android.util.Log;
import com.android.systemui.Dumpable;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.statusbar.NotificationListener;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.PipelineDumpable;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplusos.systemui.common.util.LogUtil;
import io.grpc.internal.JsonUtil$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class GroupCoalescer implements Dumpable, PipelineDumpable {
    public final SystemClock mClock;
    public final GroupCoalescer$$ExternalSyntheticLambda0 mEventComparator;
    public BatchableNotificationHandler mHandler;
    public final AnonymousClass1 mListener;
    public final GroupCoalescerLogger mLogger;
    public final DelayableExecutor mMainExecutor;
    public final long mMaxGroupLingerDuration;
    public final long mMinGroupLingerDuration;
    public final Map mCoalescedEvents = new ArrayMap();
    public final Map mBatches = new ArrayMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface BatchableNotificationHandler extends NotificationListener.NotificationHandler {
    }

    /* renamed from: -$$Nest$mapplyRanking, reason: not valid java name */
    public static void m6744$$Nest$mapplyRanking(GroupCoalescer groupCoalescer, NotificationListenerService.RankingMap rankingMap) {
        for (CoalescedEvent coalescedEvent : ((ArrayMap) groupCoalescer.mCoalescedEvents).values()) {
            NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
            if (rankingMap.getRanking(coalescedEvent.getKey(), ranking)) {
                coalescedEvent.setRanking(ranking);
            } else {
                groupCoalescer.mLogger.logMissingRanking(coalescedEvent.getKey());
            }
        }
    }

    /* renamed from: -$$Nest$mmaybeEmitBatch, reason: not valid java name */
    public static void m6745$$Nest$mmaybeEmitBatch(GroupCoalescer groupCoalescer, StatusBarNotification statusBarNotification) {
        GroupCoalescerLogger groupCoalescerLogger = groupCoalescer.mLogger;
        CoalescedEvent coalescedEvent = (CoalescedEvent) ((ArrayMap) groupCoalescer.mCoalescedEvents).get(statusBarNotification.getKey());
        EventBatch eventBatch = (EventBatch) ((ArrayMap) groupCoalescer.mBatches).get(statusBarNotification.getGroupKey());
        ((SystemClockImpl) groupCoalescer.mClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        if (coalescedEvent == null) {
            if (eventBatch == null || jElapsedRealtime - eventBatch.mCreatedTimestamp < groupCoalescer.mMaxGroupLingerDuration) {
                return;
            }
            groupCoalescerLogger.logMaxBatchTimeout(statusBarNotification.getKey(), eventBatch.mGroupKey);
            groupCoalescer.emitBatch(eventBatch);
            return;
        }
        String key = statusBarNotification.getKey();
        EventBatch batch = coalescedEvent.getBatch();
        Objects.requireNonNull(batch);
        groupCoalescerLogger.logEarlyEmit(key, batch.mGroupKey);
        EventBatch batch2 = coalescedEvent.getBatch();
        Objects.requireNonNull(batch2);
        groupCoalescer.emitBatch(batch2);
    }

    public GroupCoalescer(DelayableExecutor delayableExecutor, SystemClock systemClock, GroupCoalescerLogger groupCoalescerLogger) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mListener = anonymousClass1;
        this.mEventComparator = new GroupCoalescer$$ExternalSyntheticLambda0();
        this.mMainExecutor = delayableExecutor;
        this.mClock = systemClock;
        this.mLogger = groupCoalescerLogger;
        this.mMinGroupLingerDuration = 200L;
        this.mMaxGroupLingerDuration = 500L;
    }

    public static NotificationListenerService.Ranking requireRanking(NotificationListenerService.RankingMap rankingMap, String str) {
        NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
        if (rankingMap.getRanking(str, ranking)) {
            return ranking;
        }
        LogUtil.w(LogUtil.TAG_COMMON, "GroupCoalescer", "Ranking map does not contain key, Ranking map: " + Arrays.toString(rankingMap.getOrderedKeys()));
        Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("Ranking map does not contain key ", str));
        return null;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        ((SystemClockImpl) this.mClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        printWriter.println();
        printWriter.println("Coalesced notifications:");
        int i = 0;
        for (EventBatch eventBatch : ((ArrayMap) this.mBatches).values()) {
            printWriter.println("   Batch " + eventBatch.mGroupKey + UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            printWriter.println("       Created " + (jElapsedRealtime - eventBatch.mCreatedTimestamp) + "ms ago");
            Iterator it = eventBatch.mMembers.iterator();
            while (it.hasNext()) {
                printWriter.println("       " + ((CoalescedEvent) it.next()).getKey());
                i++;
            }
        }
        if (i != ((ArrayMap) this.mCoalescedEvents).size()) {
            printWriter.println("    ERROR: batches contain " + ((ArrayMap) this.mCoalescedEvents).size() + " events but am tracking " + ((ArrayMap) this.mCoalescedEvents).size() + " total events");
            printWriter.println("    All tracked events:");
            Iterator it2 = ((ArrayMap) this.mCoalescedEvents).values().iterator();
            while (it2.hasNext()) {
                printWriter.println("        " + ((CoalescedEvent) it2.next()).getKey());
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public final void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump("handler", this.mHandler);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void emitBatch(com.android.systemui.statusbar.notification.collection.coalescer.EventBatch r10) {
        /*
            r9 = this;
            java.util.Map r0 = r9.mBatches
            java.lang.String r1 = r10.mGroupKey
            android.util.ArrayMap r0 = (android.util.ArrayMap) r0
            java.lang.Object r0 = r0.get(r1)
            if (r10 != r0) goto Ld8
            java.util.List r0 = r10.mMembers
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lcc
            com.android.systemui.util.concurrency.ExecutorImpl$ExecutionToken r0 = r10.mCancelShortTimeout
            r2 = 0
            if (r0 == 0) goto L1e
            r0.run()
            r10.mCancelShortTimeout = r2
        L1e:
            java.util.Map r0 = r9.mBatches
            android.util.ArrayMap r0 = (android.util.ArrayMap) r0
            r0.remove(r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List r3 = r10.mMembers
            r0.<init>(r3)
            int r3 = r0.size()
            r4 = 0
            r5 = r4
        L32:
            if (r5 >= r3) goto L4b
            java.lang.Object r6 = r0.get(r5)
            int r5 = r5 + 1
            com.android.systemui.statusbar.notification.collection.coalescer.CoalescedEvent r6 = (com.android.systemui.statusbar.notification.collection.coalescer.CoalescedEvent) r6
            java.util.Map r7 = r9.mCoalescedEvents
            java.lang.String r8 = r6.getKey()
            android.util.ArrayMap r7 = (android.util.ArrayMap) r7
            r7.remove(r8)
            r6.setBatch(r2)
            goto L32
        L4b:
            com.android.systemui.statusbar.notification.collection.coalescer.GroupCoalescer$$ExternalSyntheticLambda0 r2 = r9.mEventComparator
            r0.sort(r2)
            com.android.systemui.util.time.SystemClock r2 = r9.mClock
            com.android.systemui.util.time.SystemClockImpl r2 = (com.android.systemui.util.time.SystemClockImpl) r2
            r2.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r5 = r10.mCreatedTimestamp
            long r2 = r2 - r5
            java.util.List r10 = r10.mMembers
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            int r10 = r10.size()
            com.android.systemui.statusbar.notification.collection.coalescer.GroupCoalescerLogger r5 = r9.mLogger
            r5.logEmitBatch(r1, r10, r2)
            com.android.systemui.statusbar.notification.collection.coalescer.GroupCoalescer$BatchableNotificationHandler r9 = r9.mHandler
            com.android.systemui.statusbar.notification.collection.NotifCollection$1 r9 = (com.android.systemui.statusbar.notification.collection.NotifCollection.AnonymousClass1) r9
            com.android.systemui.statusbar.notification.collection.NotifCollection r9 = r9.this$0
            com.android.systemui.util.Assert.isMainThread()
            java.lang.Object r10 = r0.get(r4)
            com.android.systemui.statusbar.notification.collection.coalescer.CoalescedEvent r10 = (com.android.systemui.statusbar.notification.collection.coalescer.CoalescedEvent) r10
            android.service.notification.StatusBarNotification r10 = r10.getSbn()
            com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger r1 = r9.mLogger
            java.lang.String r2 = r10.getGroupKey()
            int r3 = r0.size()
            r1.logNotifGroupPosted(r2, r3)
            int r1 = r0.size()
            r2 = 1
            if (r1 != r2) goto La9
            com.android.systemui.statusbar.notification.collection.NotifCollectionEx r1 = r9.mNotifCollectionEx
            java.util.Map r3 = r9.mNotificationSet
            java.lang.String r5 = r10.getKey()
            android.util.ArrayMap r3 = (android.util.ArrayMap) r3
            java.lang.Object r3 = r3.get(r5)
            com.android.systemui.statusbar.notification.collection.NotificationEntry r3 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r3
            boolean r10 = r1.tryUpdateProgressOnly(r3, r10)
            if (r10 == 0) goto La9
            goto Laa
        La9:
            r2 = r4
        Laa:
            int r10 = r0.size()
        Lae:
            if (r4 >= r10) goto Lc4
            java.lang.Object r1 = r0.get(r4)
            int r4 = r4 + 1
            com.android.systemui.statusbar.notification.collection.coalescer.CoalescedEvent r1 = (com.android.systemui.statusbar.notification.collection.coalescer.CoalescedEvent) r1
            android.service.notification.StatusBarNotification r3 = r1.getSbn()
            android.service.notification.NotificationListenerService$Ranking r1 = r1.getRanking()
            r9.postNotification(r1, r3)
            goto Lae
        Lc4:
            r9.mHasSkipPostBuildList = r2
            java.lang.String r10 = "onNotificationGroupPosted"
            r9.dispatchEventsAndRebuildList(r10, r2)
            return
        Lcc:
            java.lang.String r9 = "Batch "
            java.lang.String r10 = " cannot be empty"
            java.lang.String r9 = androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0.m(r9, r1, r10)
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return
        Ld8:
            java.lang.String r9 = "Cannot emit out-of-date batch "
            java.lang.String r9 = android.support.v4.content.FileProvider$$ExternalSyntheticOutline0.m(r9, r1)
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coalescer.GroupCoalescer.emitBatch(com.android.systemui.statusbar.notification.collection.coalescer.EventBatch):void");
    }

    public Set<String> getCoalescedKeySet() {
        return Collections.unmodifiableSet(((ArrayMap) this.mCoalescedEvents).keySet());
    }

    public void setNotificationHandler(BatchableNotificationHandler batchableNotificationHandler) {
        this.mHandler = batchableNotificationHandler;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coalescer.GroupCoalescer$1, reason: invalid class name */
    public final class AnonymousClass1 implements NotificationListener.NotificationHandler {
        public /* synthetic */ GroupCoalescer this$0;

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationChannelModified(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i) {
            ((NotifCollection.AnonymousClass1) this.this$0.mHandler).onNotificationChannelModified(str, userHandle, notificationChannel, i);
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationPosted(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
            StatusBarNotification statusBarNotification2;
            GroupCoalescer groupCoalescer = this.this$0;
            if (Looper.myLooper() != Looper.getMainLooper()) {
                LogUtil.i(LogUtil.TAG_COMMON, "GroupCoalescer", "NotificationPosted Not running on the main thread! Callers is :" + Log.getStackTraceString(new Throwable()));
            }
            GroupCoalescer.m6745$$Nest$mmaybeEmitBatch(groupCoalescer, statusBarNotification);
            GroupCoalescer.m6744$$Nest$mapplyRanking(groupCoalescer, rankingMap);
            if (((ArrayMap) groupCoalescer.mCoalescedEvents).containsKey(statusBarNotification.getKey())) {
                JsonUtil$$ExternalSyntheticBUOutline0.m(statusBarNotification.getKey(), "Notification has already been coalesced: ");
                return;
            }
            if (!statusBarNotification.isGroup() || statusBarNotification.getNotification().isMediaNotification()) {
                ((NotifCollection.AnonymousClass1) groupCoalescer.mHandler).onNotificationPosted(statusBarNotification, rankingMap);
                return;
            }
            String groupKey = statusBarNotification.getGroupKey();
            EventBatch eventBatch = (EventBatch) ((ArrayMap) groupCoalescer.mBatches).get(groupKey);
            if (eventBatch == null) {
                ((SystemClockImpl) groupCoalescer.mClock).getClass();
                long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
                eventBatch = new EventBatch();
                eventBatch.mMembers = new ArrayList();
                eventBatch.mCreatedTimestamp = jElapsedRealtime;
                eventBatch.mGroupKey = groupKey;
                VarHandle.storeStoreFence();
                ((ArrayMap) groupCoalescer.mBatches).put(groupKey, eventBatch);
            }
            EventBatch eventBatch2 = eventBatch;
            try {
                statusBarNotification2 = statusBarNotification;
            } catch (IllegalArgumentException e) {
                e = e;
                statusBarNotification2 = statusBarNotification;
            }
            try {
                CoalescedEvent coalescedEvent = new CoalescedEvent(statusBarNotification.getKey(), ((ArrayList) eventBatch2.mMembers).size(), statusBarNotification2, GroupCoalescer.requireRanking(rankingMap, statusBarNotification.getKey()), eventBatch2);
                ((ArrayMap) groupCoalescer.mCoalescedEvents).put(coalescedEvent.getKey(), coalescedEvent);
                eventBatch2.mMembers.add(coalescedEvent);
                ExecutorImpl.ExecutionToken executionToken = eventBatch2.mCancelShortTimeout;
                if (executionToken != null) {
                    executionToken.run();
                }
                DelayableExecutor delayableExecutor = groupCoalescer.mMainExecutor;
                GroupCoalescer$$ExternalSyntheticLambda1 groupCoalescer$$ExternalSyntheticLambda1 = new GroupCoalescer$$ExternalSyntheticLambda1();
                groupCoalescer$$ExternalSyntheticLambda1.f$0 = groupCoalescer;
                groupCoalescer$$ExternalSyntheticLambda1.f$1 = eventBatch2;
                VarHandle.storeStoreFence();
                eventBatch2.mCancelShortTimeout = delayableExecutor.executeDelayed(groupCoalescer$$ExternalSyntheticLambda1, groupCoalescer.mMinGroupLingerDuration);
                groupCoalescer.mLogger.logEventCoalesced(statusBarNotification2.getKey());
                ((NotifCollection.AnonymousClass1) groupCoalescer.mHandler).onNotificationRankingUpdate(rankingMap);
            } catch (IllegalArgumentException e2) {
                e = e2;
                IllegalArgumentException illegalArgumentException = e;
                if (!eventBatch2.mMembers.isEmpty()) {
                    throw illegalArgumentException;
                }
                LogUtil.w(LogUtil.TAG_COMMON, "GroupCoalescer", "batch.mMembers is empty, Ranking map does not contain key " + statusBarNotification2.getKey());
                ((ArrayMap) groupCoalescer.mBatches).remove(statusBarNotification2.getGroupKey());
                throw illegalArgumentException;
            }
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationRankingUpdate(NotificationListenerService.RankingMap rankingMap) {
            GroupCoalescer groupCoalescer = this.this$0;
            GroupCoalescer.m6744$$Nest$mapplyRanking(groupCoalescer, rankingMap);
            ((NotifCollection.AnonymousClass1) groupCoalescer.mHandler).onNotificationRankingUpdate(rankingMap);
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationRemoved(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
            GroupCoalescer groupCoalescer = this.this$0;
            GroupCoalescer.m6745$$Nest$mmaybeEmitBatch(groupCoalescer, statusBarNotification);
            GroupCoalescer.m6744$$Nest$mapplyRanking(groupCoalescer, rankingMap);
            ((NotifCollection.AnonymousClass1) groupCoalescer.mHandler).onNotificationRemoved(statusBarNotification, rankingMap);
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationsInitialized() {
            ((NotifCollection.AnonymousClass1) this.this$0.mHandler).onNotificationsInitialized();
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationRemoved(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap, int i) {
            GroupCoalescer groupCoalescer = this.this$0;
            GroupCoalescer.m6745$$Nest$mmaybeEmitBatch(groupCoalescer, statusBarNotification);
            GroupCoalescer.m6744$$Nest$mapplyRanking(groupCoalescer, rankingMap);
            ((NotifCollection.AnonymousClass1) groupCoalescer.mHandler).onNotificationRemoved(statusBarNotification, rankingMap, i);
        }
    }
}
