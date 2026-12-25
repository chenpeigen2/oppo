package com.android.systemui.statusbar.notification;

import android.app.Notification;
import android.content.Context;
import android.os.Handler;
import android.service.notification.NotificationListenerService;
import com.android.internal.widget.ConversationLayout;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.inflation.BindEventManager;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import kotlin.Function;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ConversationNotificationManager {
    public static final Companion Companion = new Companion();
    private final Context context;
    private final Handler mainHandler;
    private final CommonNotifCollection notifCollection;
    private final ConcurrentHashMap<String, ConversationState> states = new ConcurrentHashMap<>();
    public boolean notifPanelCollapsed = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.ConversationNotificationManager$1, reason: invalid class name */
    public final class AnonymousClass1 implements NotifCollectionListener {
        public /* synthetic */ ConversationNotificationManager this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
            ConversationNotificationManager.access$removeTrackedEntry(this.this$0, notificationEntry);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onRankingUpdate(NotificationListenerService.RankingMap rankingMap) {
            ConversationNotificationManager.access$updateNotificationRanking(this.this$0, rankingMap);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.ConversationNotificationManager$2, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass2 implements BindEventManager.Listener, FunctionAdapter {
        public /* synthetic */ ConversationNotificationManager $tmp0;

        public final boolean equals(Object obj) {
            if ((obj instanceof BindEventManager.Listener) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(1, this.$tmp0, ConversationNotificationManager.class, "onEntryViewBound", "onEntryViewBound(Lcom/android/systemui/statusbar/notification/collection/NotificationEntry;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // com.android.systemui.statusbar.notification.collection.inflation.BindEventManager.Listener
        public final void onViewBound(NotificationEntry notificationEntry) {
            this.$tmp0.onEntryViewBound(notificationEntry);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ConversationState {
        private final Notification notification;
        public final int unreadCount;

        public ConversationState(int i, Notification notification) {
            this.unreadCount = i;
            this.notification = notification;
        }

        public static /* synthetic */ ConversationState copy$default(ConversationState conversationState) {
            return conversationState.copy(0, conversationState.notification);
        }

        public final Notification component2() {
            return this.notification;
        }

        public final ConversationState copy(int i, Notification notification) {
            return new ConversationState(i, notification);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConversationState)) {
                return false;
            }
            ConversationState conversationState = (ConversationState) obj;
            return this.unreadCount == conversationState.unreadCount && Intrinsics.areEqual(this.notification, conversationState.notification);
        }

        public final Notification getNotification() {
            return this.notification;
        }

        public final int getUnreadCount() {
            return this.unreadCount;
        }

        public final int hashCode() {
            return this.notification.hashCode() + (Integer.hashCode(this.unreadCount) * 31);
        }

        public String toString() {
            return "ConversationState(unreadCount=" + this.unreadCount + ", notification=" + this.notification + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.ConversationNotificationManager$getUnreadCount$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class C16361 implements BiFunction {
        public /* synthetic */ NotificationEntry $entry;
        public /* synthetic */ Notification.Builder $recoveredBuilder;
        public /* synthetic */ ConversationNotificationManager this$0;

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            ConversationState conversationState = (ConversationState) obj2;
            return new ConversationState(conversationState != null ? ConversationNotificationManager.access$shouldIncrementUnread(this.this$0, conversationState, this.$recoveredBuilder) ? conversationState.getUnreadCount() + 1 : conversationState.getUnreadCount() : 1, this.$entry.getSbn().getNotification());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.ConversationNotificationManager$onEntryViewBound$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class C16371 implements ExpandableNotificationRow.OnExpansionChangedListener {
        public /* synthetic */ NotificationEntry $entry;
        public /* synthetic */ ConversationNotificationManager this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.ConversationNotificationManager$onEntryViewBound$1$1, reason: invalid class name and collision with other inner class name */
        public final class RunnableC04571 implements Runnable {
            public /* synthetic */ NotificationEntry $entry;
            public /* synthetic */ boolean $isExpanded;
            public /* synthetic */ ConversationNotificationManager this$0;

            @Override // java.lang.Runnable
            public final void run() {
                ConversationNotificationManager.onEntryViewBound$updateCount(this.this$0, this.$entry, this.$isExpanded);
            }
        }

        public final void onExpansionChanged(boolean z) {
            ConversationNotificationManager conversationNotificationManager = this.this$0;
            NotificationEntry notificationEntry = this.$entry;
            ExpandableNotificationRow row = notificationEntry.getRow();
            if (row == null || !row.isShown() || !z) {
                ConversationNotificationManager.onEntryViewBound$updateCount(conversationNotificationManager, notificationEntry, z);
                return;
            }
            ExpandableNotificationRow row2 = notificationEntry.getRow();
            RunnableC04571 runnableC04571 = new RunnableC04571();
            runnableC04571.$isExpanded = z;
            runnableC04571.this$0 = conversationNotificationManager;
            runnableC04571.$entry = notificationEntry;
            VarHandle.storeStoreFence();
            row2.mOnIntrinsicHeightReachedRunnable = runnableC04571;
            if (row2.getActualHeight() == row2.getIntrinsicHeight()) {
                row2.mOnIntrinsicHeightReachedRunnable.run();
                row2.mOnIntrinsicHeightReachedRunnable = null;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.ConversationNotificationManager$onNotificationPanelExpandStateChanged$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class C16381 implements BiFunction {
        public /* synthetic */ Map $expanded;

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            ConversationState conversationState = (ConversationState) obj2;
            return this.$expanded.containsKey((String) obj) ? ConversationState.copy$default(conversationState) : conversationState;
        }
    }

    public static Pair $r8$lambda$DHMWDf3arOtCjBdCik6q7aEbYSc(ConversationNotificationManager conversationNotificationManager, Map.Entry entry) {
        ExpandableNotificationRow row;
        String str = (String) entry.getKey();
        NotificationEntry entry2 = conversationNotificationManager.notifCollection.getEntry(str);
        if (entry2 == null || (row = entry2.getRow()) == null || !row.isExpanded(false)) {
            return null;
        }
        return TuplesKt.to(str, entry2);
    }

    public ConversationNotificationManager(BindEventManager bindEventManager, Context context, CommonNotifCollection commonNotifCollection, Handler handler) {
        this.context = context;
        this.notifCollection = commonNotifCollection;
        this.mainHandler = handler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        commonNotifCollection.addCollectionListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$tmp0 = this;
        VarHandle.storeStoreFence();
        bindEventManager.addListener(anonymousClass2);
    }

    public static final void access$removeTrackedEntry(ConversationNotificationManager conversationNotificationManager, NotificationEntry notificationEntry) {
        conversationNotificationManager.states.remove(notificationEntry.getKey());
    }

    public static final boolean access$shouldIncrementUnread(ConversationNotificationManager conversationNotificationManager, ConversationState conversationState, Notification.Builder builder) {
        if ((conversationState.getNotification().flags & 8) != 0) {
            return false;
        }
        return Notification.areStyledNotificationsVisiblyDifferent(Notification.Builder.recoverBuilder(conversationNotificationManager.context, conversationState.getNotification()), builder);
    }

    public static final void access$updateNotificationRanking(ConversationNotificationManager conversationNotificationManager, NotificationListenerService.RankingMap rankingMap) {
        NotificationContentView[] layouts;
        Sequence sequenceAsSequence;
        Sequence sequenceFlatMap;
        Sequence sequenceMapNotNull;
        NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
        Sequence sequenceAsSequence2 = CollectionsKt___CollectionsKt.asSequence(conversationNotificationManager.states.keySet());
        ConversationNotificationManager$$ExternalSyntheticLambda2 conversationNotificationManager$$ExternalSyntheticLambda2 = new ConversationNotificationManager$$ExternalSyntheticLambda2(1);
        conversationNotificationManager$$ExternalSyntheticLambda2.f$0 = conversationNotificationManager;
        VarHandle.storeStoreFence();
        for (NotificationEntry notificationEntry : SequencesKt___SequencesKt.mapNotNull(sequenceAsSequence2, conversationNotificationManager$$ExternalSyntheticLambda2)) {
            if (rankingMap.getRanking(notificationEntry.getSbn().getKey(), ranking) && ranking.isConversation()) {
                boolean zIsImportantConversation = ranking.getChannel().isImportantConversation();
                ExpandableNotificationRow row = notificationEntry.getRow();
                if (row != null && (layouts = row.getLayouts()) != null && (sequenceAsSequence = ArraysKt___ArraysKt.asSequence(layouts)) != null && (sequenceFlatMap = SequencesKt___SequencesKt.flatMap(sequenceAsSequence, ConversationNotificationManager$updateNotificationRanking$1.INSTANCE)) != null && (sequenceMapNotNull = SequencesKt___SequencesKt.mapNotNull(sequenceFlatMap, new ConversationNotificationManager$$ExternalSyntheticLambda0(3))) != null) {
                    ConversationNotificationManager$$ExternalSyntheticLambda6 conversationNotificationManager$$ExternalSyntheticLambda6 = new ConversationNotificationManager$$ExternalSyntheticLambda6();
                    conversationNotificationManager$$ExternalSyntheticLambda6.f$0 = zIsImportantConversation;
                    VarHandle.storeStoreFence();
                    Sequence<ConversationLayout> sequenceFilterNot = SequencesKt___SequencesKt.filterNot(sequenceMapNotNull, conversationNotificationManager$$ExternalSyntheticLambda6);
                    if (sequenceFilterNot != null) {
                        for (ConversationLayout conversationLayout : sequenceFilterNot) {
                            if (zIsImportantConversation && notificationEntry.mIsMarkedForUserTriggeredMovement) {
                                Handler handler = conversationNotificationManager.mainHandler;
                                ConversationNotificationManager$updateNotificationRanking$4$1 conversationNotificationManager$updateNotificationRanking$4$1 = new ConversationNotificationManager$updateNotificationRanking$4$1();
                                conversationNotificationManager$updateNotificationRanking$4$1.$layout = conversationLayout;
                                conversationNotificationManager$updateNotificationRanking$4$1.$important = zIsImportantConversation;
                                VarHandle.storeStoreFence();
                                handler.postDelayed(conversationNotificationManager$updateNotificationRanking$4$1, 960L);
                            } else {
                                conversationLayout.setIsImportantConversation(zIsImportantConversation, false);
                            }
                        }
                    }
                }
            }
        }
    }

    public static final void onEntryViewBound$updateCount(ConversationNotificationManager conversationNotificationManager, NotificationEntry notificationEntry, boolean z) {
        if (z) {
            if (conversationNotificationManager.notifPanelCollapsed) {
                ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
                if (expandableNotificationRow == null) {
                    return;
                }
                if (!(!expandableNotificationRow.mPinnedStatus.isPinned() ? false : expandableNotificationRow.mExpandedWhenPinned)) {
                    return;
                }
            }
            conversationNotificationManager.states.compute(notificationEntry.getKey(), ConversationNotificationManager$resetCount$1.INSTANCE);
            ExpandableNotificationRow row = notificationEntry.getRow();
            if (row != null) {
                resetBadgeUi(row);
            }
        }
    }

    public static void resetBadgeUi(ExpandableNotificationRow expandableNotificationRow) {
        Sequence sequenceEmptySequence;
        NotificationContentView[] layouts = expandableNotificationRow.getLayouts();
        if (layouts == null || (sequenceEmptySequence = ArraysKt___ArraysKt.asSequence(layouts)) == null) {
            sequenceEmptySequence = SequencesKt__SequencesKt.emptySequence();
        }
        Iterator<Object> it = SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.flatMap(sequenceEmptySequence, new ConversationNotificationManager$$ExternalSyntheticLambda0(0)), new ConversationNotificationManager$$ExternalSyntheticLambda0(1)).iterator();
        while (it.hasNext()) {
            ((ConversationLayout) it.next()).setUnreadCount(0);
        }
    }

    public final int getUnreadCount(NotificationEntry notificationEntry, Notification.Builder builder) {
        ConcurrentHashMap<String, ConversationState> concurrentHashMap = this.states;
        String key = notificationEntry.getKey();
        C16361 c16361 = new C16361();
        c16361.$entry = notificationEntry;
        c16361.this$0 = this;
        c16361.$recoveredBuilder = builder;
        VarHandle.storeStoreFence();
        ConversationState conversationStateCompute = concurrentHashMap.compute(key, c16361);
        conversationStateCompute.getClass();
        return conversationStateCompute.getUnreadCount();
    }

    public final void onEntryViewBound(NotificationEntry notificationEntry) {
        if (notificationEntry.getRanking().isConversation()) {
            ExpandableNotificationRow row = notificationEntry.getRow();
            if (row != null) {
                C16371 c16371 = new C16371();
                c16371.$entry = notificationEntry;
                c16371.this$0 = this;
                VarHandle.storeStoreFence();
                row.setOnExpansionChangedListener(c16371);
            }
            ExpandableNotificationRow row2 = notificationEntry.getRow();
            boolean z = false;
            if (row2 != null && row2.isExpanded(false)) {
                z = true;
            }
            onEntryViewBound$updateCount(this, notificationEntry, z);
        }
    }

    public final void onNotificationPanelExpandStateChanged(boolean z) {
        this.notifPanelCollapsed = z;
        if (z) {
            return;
        }
        Sequence sequenceAsSequence = MapsKt___MapsKt.asSequence(this.states);
        ConversationNotificationManager$$ExternalSyntheticLambda2 conversationNotificationManager$$ExternalSyntheticLambda2 = new ConversationNotificationManager$$ExternalSyntheticLambda2(0);
        conversationNotificationManager$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        Map map = MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.mapNotNull(sequenceAsSequence, conversationNotificationManager$$ExternalSyntheticLambda2));
        ConcurrentHashMap<String, ConversationState> concurrentHashMap = this.states;
        C16381 c16381 = new C16381();
        c16381.$expanded = map;
        VarHandle.storeStoreFence();
        concurrentHashMap.replaceAll(c16381);
        Iterator<Object> it = SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(map.values()), new ConversationNotificationManager$$ExternalSyntheticLambda0(2)).iterator();
        while (it.hasNext()) {
            resetBadgeUi((ExpandableNotificationRow) it.next());
        }
    }
}
