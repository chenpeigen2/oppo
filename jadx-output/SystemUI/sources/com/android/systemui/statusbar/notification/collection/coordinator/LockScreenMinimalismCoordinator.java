package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.IndentingPrintWriter;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockScreenMinimalismCoordinator implements Coordinator, Dumpable {
    public static final Companion Companion = new Companion();
    public static final long HEADS_UP_SEEN_TIMEOUT;
    public static final long SHADE_VISIBLE_SEEN_TIMEOUT;
    private static final String TAG = "LockScreenMinimalismCoordinator";
    private final LockScreenMinimalismCoordinator$collectionListener$1 collectionListener;
    private final DumpManager dumpManager;
    private final HeadsUpNotificationInteractor headsUpInteractor;
    public boolean isShadeVisible;
    private final LockScreenMinimalismCoordinatorLogger logger;
    public boolean minimalismEnabled;
    private final CoroutineScope scope;
    private final SeenNotificationsInteractor seenNotificationsInteractor;
    private final ShadeInteractor shadeInteractor;
    private final StatusBarStateController statusBarStateController;
    private final NotifSectioner topOngoingSectioner;
    private final NotifSectioner topUnseenSectioner;
    private final NotifPromoter unseenNotifPromoter;
    private final Set<NotificationEntry> unseenNotifications = new LinkedHashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator$attach$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeTransformGroupsListener {
        public /* synthetic */ LockScreenMinimalismCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener
        public final void onBeforeTransformGroups(List list) {
            LockScreenMinimalismCoordinator.access$pickOutTopUnseenNotifs(this.$tmp0, list);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator$attach$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LockScreenMinimalismCoordinator.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = LockScreenMinimalismCoordinator.this;
                this.label = 1;
                if (LockScreenMinimalismCoordinator.access$trackLockScreenNotificationMinimalismSettingChanges(lockScreenMinimalismCoordinator, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* renamed from: $r8$lambda$yE-6ExdSAaB2s69cMlIk2G7nsaY, reason: not valid java name */
    public static boolean m6747$r8$lambda$yE6ExdSAaB2s69cMlIk2G7nsaY(LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator, NotificationEntry notificationEntry) {
        return !ColorizedFgsCoordinator.isRichOngoing(notificationEntry) && lockScreenMinimalismCoordinator.unseenNotifications.contains(notificationEntry);
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        SHADE_VISIBLE_SEEN_TIMEOUT = DurationKt.toDuration(0.25d, durationUnit);
        HEADS_UP_SEEN_TIMEOUT = DurationKt.toDuration(0.75d, durationUnit);
    }

    public LockScreenMinimalismCoordinator(DumpManager dumpManager, HeadsUpNotificationInteractor headsUpNotificationInteractor, LockScreenMinimalismCoordinatorLogger lockScreenMinimalismCoordinatorLogger, CoroutineScope coroutineScope, SeenNotificationsInteractor seenNotificationsInteractor, StatusBarStateController statusBarStateController, ShadeInteractor shadeInteractor) {
        this.dumpManager = dumpManager;
        this.headsUpInteractor = headsUpNotificationInteractor;
        this.logger = lockScreenMinimalismCoordinatorLogger;
        this.scope = coroutineScope;
        this.seenNotificationsInteractor = seenNotificationsInteractor;
        this.statusBarStateController = statusBarStateController;
        this.shadeInteractor = shadeInteractor;
        LockScreenMinimalismCoordinator$collectionListener$1 lockScreenMinimalismCoordinator$collectionListener$1 = new LockScreenMinimalismCoordinator$collectionListener$1();
        lockScreenMinimalismCoordinator$collectionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.collectionListener = lockScreenMinimalismCoordinator$collectionListener$1;
        this.unseenNotifPromoter = new NotifPromoter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator$unseenNotifPromoter$1
            {
                super("LockScreenMinimalismCoordinator");
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter
            public final boolean shouldPromoteToTopLevel(NotificationEntry notificationEntry) {
                LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.this$0;
                return lockScreenMinimalismCoordinator.minimalismEnabled && lockScreenMinimalismCoordinator.seenNotificationsInteractor.isTopOngoingNotification(notificationEntry);
            }
        };
        final int i = 1;
        this.topOngoingSectioner = new NotifSectioner(this, i) { // from class: com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator$topUnseenSectioner$1
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ LockScreenMinimalismCoordinator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("TopUnseen", 9);
                this.$r8$classId = i;
                this.this$0 = this;
                switch (i) {
                    case 1:
                        super("TopOngoing", 8);
                        break;
                    default:
                        break;
                }
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
            public final boolean isInSection(PipelineEntry pipelineEntry) {
                int i2 = this.$r8$classId;
                LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.this$0;
                switch (i2) {
                    case 0:
                        if (!lockScreenMinimalismCoordinator.minimalismEnabled || BundleUtil.Companion.isClassified(pipelineEntry)) {
                            return false;
                        }
                        LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3 lockScreenMinimalismCoordinator$$ExternalSyntheticLambda3 = new LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3(2);
                        lockScreenMinimalismCoordinator$$ExternalSyntheticLambda3.f$0 = lockScreenMinimalismCoordinator;
                        VarHandle.storeStoreFence();
                        return LockScreenMinimalismCoordinator.access$anyEntry(lockScreenMinimalismCoordinator, pipelineEntry, lockScreenMinimalismCoordinator$$ExternalSyntheticLambda3);
                    default:
                        if (!lockScreenMinimalismCoordinator.minimalismEnabled || BundleUtil.Companion.isClassified(pipelineEntry)) {
                            return false;
                        }
                        LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3 lockScreenMinimalismCoordinator$$ExternalSyntheticLambda32 = new LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3(1);
                        lockScreenMinimalismCoordinator$$ExternalSyntheticLambda32.f$0 = lockScreenMinimalismCoordinator;
                        VarHandle.storeStoreFence();
                        return LockScreenMinimalismCoordinator.access$anyEntry(lockScreenMinimalismCoordinator, pipelineEntry, lockScreenMinimalismCoordinator$$ExternalSyntheticLambda32);
                }
            }
        };
        final int i2 = 0;
        this.topUnseenSectioner = new NotifSectioner(this, i2) { // from class: com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator$topUnseenSectioner$1
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ LockScreenMinimalismCoordinator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("TopUnseen", 9);
                this.$r8$classId = i2;
                this.this$0 = this;
                switch (i2) {
                    case 1:
                        super("TopOngoing", 8);
                        break;
                    default:
                        break;
                }
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
            public final boolean isInSection(PipelineEntry pipelineEntry) {
                int i22 = this.$r8$classId;
                LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.this$0;
                switch (i22) {
                    case 0:
                        if (!lockScreenMinimalismCoordinator.minimalismEnabled || BundleUtil.Companion.isClassified(pipelineEntry)) {
                            return false;
                        }
                        LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3 lockScreenMinimalismCoordinator$$ExternalSyntheticLambda3 = new LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3(2);
                        lockScreenMinimalismCoordinator$$ExternalSyntheticLambda3.f$0 = lockScreenMinimalismCoordinator;
                        VarHandle.storeStoreFence();
                        return LockScreenMinimalismCoordinator.access$anyEntry(lockScreenMinimalismCoordinator, pipelineEntry, lockScreenMinimalismCoordinator$$ExternalSyntheticLambda3);
                    default:
                        if (!lockScreenMinimalismCoordinator.minimalismEnabled || BundleUtil.Companion.isClassified(pipelineEntry)) {
                            return false;
                        }
                        LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3 lockScreenMinimalismCoordinator$$ExternalSyntheticLambda32 = new LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3(1);
                        lockScreenMinimalismCoordinator$$ExternalSyntheticLambda32.f$0 = lockScreenMinimalismCoordinator;
                        VarHandle.storeStoreFence();
                        return LockScreenMinimalismCoordinator.access$anyEntry(lockScreenMinimalismCoordinator, pipelineEntry, lockScreenMinimalismCoordinator$$ExternalSyntheticLambda32);
                }
            }
        };
    }

    public static final boolean access$anyEntry(LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator, PipelineEntry pipelineEntry, Function1 function1) {
        if (!(pipelineEntry instanceof ListEntry)) {
            return false;
        }
        if (((Boolean) function1.invoke(((ListEntry) pipelineEntry).getRepresentativeEntry())).booleanValue()) {
            return true;
        }
        if (!(pipelineEntry instanceof GroupEntry)) {
            return false;
        }
        List<NotificationEntry> children = ((GroupEntry) pipelineEntry).getChildren();
        if ((children instanceof Collection) && children.isEmpty()) {
            return false;
        }
        Iterator<T> it = children.iterator();
        while (it.hasNext()) {
            if (((Boolean) function1.invoke(it.next())).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final Object access$clearUnseenNotificationsWhenShadeIsExpanded(LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(lockScreenMinimalismCoordinator.shadeInteractor.isShadeFullyExpanded(), new LockScreenMinimalismCoordinator$clearUnseenNotificationsWhenShadeIsExpanded$2(lockScreenMinimalismCoordinator, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$markHeadsUpNotificationsAsSeen(LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator, Continuation continuation) {
        Flow topHeadsUpRowIfPinned = lockScreenMinimalismCoordinator.headsUpInteractor.getTopHeadsUpRowIfPinned();
        LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$$inlined$map$1 lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$$inlined$map$1 = new LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$$inlined$map$1();
        lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$$inlined$map$1.$this_unsafeTransform$inlined = topHeadsUpRowIfPinned;
        lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$$inlined$map$1.this$0 = lockScreenMinimalismCoordinator;
        VarHandle.storeStoreFence();
        Object objCollectLatest = FlowKt.collectLatest(lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$$inlined$map$1, new LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3(lockScreenMinimalismCoordinator, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final void access$pickOutTopUnseenNotifs(LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator, List list) {
        Object next;
        if (lockScreenMinimalismCoordinator.minimalismEnabled) {
            final int i = 1;
            Object next2 = null;
            if (lockScreenMinimalismCoordinator.statusBarStateController.getState() != 1) {
                lockScreenMinimalismCoordinator.seenNotificationsInteractor.setTopOngoingNotification(null);
                lockScreenMinimalismCoordinator.seenNotificationsInteractor.setTopUnseenNotification(null);
                return;
            }
            final int i2 = 0;
            Sequence sequenceFilter = SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.flatMapIterable(CollectionsKt___CollectionsKt.asSequence(list), new Function1() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    List<NotificationEntry> listEmptyList;
                    switch (i2) {
                        case 0:
                            PipelineEntry pipelineEntry = (PipelineEntry) obj;
                            LockScreenMinimalismCoordinator.Companion companion = LockScreenMinimalismCoordinator.Companion;
                            if (pipelineEntry instanceof NotificationEntry) {
                                listEmptyList = CollectionsKt__CollectionsKt.listOfNotNull(pipelineEntry);
                            } else if (pipelineEntry instanceof GroupEntry) {
                                listEmptyList = ((GroupEntry) pipelineEntry).getChildren();
                            } else {
                                if (!(pipelineEntry instanceof BundleEntry)) {
                                    JobSupport$$ExternalSyntheticBUOutline0.m(pipelineEntry, "unhandled type of ");
                                    return null;
                                }
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            return listEmptyList;
                        case 1:
                            LockScreenMinimalismCoordinator.Companion companion2 = LockScreenMinimalismCoordinator.Companion;
                            return Boolean.valueOf(((NotificationEntry) obj).getImportance() >= 3);
                        default:
                            LockScreenMinimalismCoordinator.Companion companion3 = LockScreenMinimalismCoordinator.Companion;
                            return Boolean.valueOf(ColorizedFgsCoordinator.isRichOngoing((NotificationEntry) obj));
                    }
                }
            }), new Function1() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    List<NotificationEntry> listEmptyList;
                    switch (i) {
                        case 0:
                            PipelineEntry pipelineEntry = (PipelineEntry) obj;
                            LockScreenMinimalismCoordinator.Companion companion = LockScreenMinimalismCoordinator.Companion;
                            if (pipelineEntry instanceof NotificationEntry) {
                                listEmptyList = CollectionsKt__CollectionsKt.listOfNotNull(pipelineEntry);
                            } else if (pipelineEntry instanceof GroupEntry) {
                                listEmptyList = ((GroupEntry) pipelineEntry).getChildren();
                            } else {
                                if (!(pipelineEntry instanceof BundleEntry)) {
                                    JobSupport$$ExternalSyntheticBUOutline0.m(pipelineEntry, "unhandled type of ");
                                    return null;
                                }
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            return listEmptyList;
                        case 1:
                            LockScreenMinimalismCoordinator.Companion companion2 = LockScreenMinimalismCoordinator.Companion;
                            return Boolean.valueOf(((NotificationEntry) obj).getImportance() >= 3);
                        default:
                            LockScreenMinimalismCoordinator.Companion companion3 = LockScreenMinimalismCoordinator.Companion;
                            return Boolean.valueOf(ColorizedFgsCoordinator.isRichOngoing((NotificationEntry) obj));
                    }
                }
            });
            SeenNotificationsInteractor seenNotificationsInteractor = lockScreenMinimalismCoordinator.seenNotificationsInteractor;
            final int i3 = 2;
            Iterator<Object> it = SequencesKt___SequencesKt.filter(sequenceFilter, new Function1() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    List<NotificationEntry> listEmptyList;
                    switch (i3) {
                        case 0:
                            PipelineEntry pipelineEntry = (PipelineEntry) obj;
                            LockScreenMinimalismCoordinator.Companion companion = LockScreenMinimalismCoordinator.Companion;
                            if (pipelineEntry instanceof NotificationEntry) {
                                listEmptyList = CollectionsKt__CollectionsKt.listOfNotNull(pipelineEntry);
                            } else if (pipelineEntry instanceof GroupEntry) {
                                listEmptyList = ((GroupEntry) pipelineEntry).getChildren();
                            } else {
                                if (!(pipelineEntry instanceof BundleEntry)) {
                                    JobSupport$$ExternalSyntheticBUOutline0.m(pipelineEntry, "unhandled type of ");
                                    return null;
                                }
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            return listEmptyList;
                        case 1:
                            LockScreenMinimalismCoordinator.Companion companion2 = LockScreenMinimalismCoordinator.Companion;
                            return Boolean.valueOf(((NotificationEntry) obj).getImportance() >= 3);
                        default:
                            LockScreenMinimalismCoordinator.Companion companion3 = LockScreenMinimalismCoordinator.Companion;
                            return Boolean.valueOf(ColorizedFgsCoordinator.isRichOngoing((NotificationEntry) obj));
                    }
                }
            }).iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int rank = ((NotificationEntry) next).getRanking().getRank();
                    do {
                        Object next3 = it.next();
                        int rank2 = ((NotificationEntry) next3).getRanking().getRank();
                        if (rank > rank2) {
                            next = next3;
                            rank = rank2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            seenNotificationsInteractor.setTopOngoingNotification((NotificationEntry) next);
            SeenNotificationsInteractor seenNotificationsInteractor2 = lockScreenMinimalismCoordinator.seenNotificationsInteractor;
            LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3 lockScreenMinimalismCoordinator$$ExternalSyntheticLambda3 = new LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3(i2);
            lockScreenMinimalismCoordinator$$ExternalSyntheticLambda3.f$0 = lockScreenMinimalismCoordinator;
            VarHandle.storeStoreFence();
            Iterator<Object> it2 = SequencesKt___SequencesKt.filter(sequenceFilter, lockScreenMinimalismCoordinator$$ExternalSyntheticLambda3).iterator();
            if (it2.hasNext()) {
                next2 = it2.next();
                if (it2.hasNext()) {
                    int rank3 = ((NotificationEntry) next2).getRanking().getRank();
                    do {
                        Object next4 = it2.next();
                        int rank4 = ((NotificationEntry) next4).getRanking().getRank();
                        if (rank3 > rank4) {
                            next2 = next4;
                            rank3 = rank4;
                        }
                    } while (it2.hasNext());
                }
            }
            seenNotificationsInteractor2.setTopUnseenNotification((NotificationEntry) next2);
        }
    }

    public static final Object access$trackLockScreenNotificationMinimalismSettingChanges(LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(lockScreenMinimalismCoordinator.seenNotificationsInteractor.isLockScreenNotificationMinimalismEnabled(), new LockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2(lockScreenMinimalismCoordinator, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static /* synthetic */ void getUnseenNotifPromoter$annotations() {
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        notifPipeline.addPromoter(this.unseenNotifPromoter);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeTransformGroupsListener(anonymousClass1);
        notifPipeline.addCollectionListener(this.collectionListener);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass2(null), 7);
        this.dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        this.seenNotificationsInteractor.dump(indentingPrintWriterAsIndenting);
        Set<NotificationEntry> set = this.unseenNotifications;
        indentingPrintWriterAsIndenting.append("unseen notifications").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(set.size());
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                indentingPrintWriterAsIndenting.println(((NotificationEntry) it.next()).getKey());
            }
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }

    public final NotifSectioner getTopOngoingSectioner() {
        return this.topOngoingSectioner;
    }

    public final NotifSectioner getTopUnseenSectioner() {
        return this.topUnseenSectioner;
    }

    public final NotifPromoter getUnseenNotifPromoter() {
        return this.unseenNotifPromoter;
    }
}
