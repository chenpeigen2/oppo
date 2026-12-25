package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.IndentingPrintWriter;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.statusbar.StatusBarStateControllerExtKt;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerExtKt;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Stream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OriginalUnseenKeyguardCoordinator implements Coordinator, Dumpable {
    public static final Companion Companion = new Companion();
    public static final long SEEN_TIMEOUT;
    private static final String TAG = "OriginalUnseenKeyguardCoordinator";
    private final OriginalUnseenKeyguardCoordinator$collectionListener$1 collectionListener;
    private final DumpManager dumpManager;
    private final HeadsUpManager headsUpManager;
    private final KeyguardRepository keyguardRepository;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final KeyguardCoordinatorLogger logger;
    private final SceneInteractor sceneInteractor;
    private final CoroutineScope scope;
    private final SeenNotificationsInteractor seenNotificationsInteractor;
    private final StatusBarStateController statusBarStateController;
    public boolean unseenFilterEnabled;
    private final NotifFilter unseenNotifFilter;
    private final Set<NotificationEntry> unseenNotifications = new LinkedHashSet();
    private final MutableSharedFlow unseenEntryAdded = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5);
    private final MutableSharedFlow unseenEntryRemoved = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$attach$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OriginalUnseenKeyguardCoordinator.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator = OriginalUnseenKeyguardCoordinator.this;
                this.label = 1;
                if (OriginalUnseenKeyguardCoordinator.access$trackUnseenFilterSettingChanges(originalUnseenKeyguardCoordinator, this) == coroutine_suspended) {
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

    static {
        Duration.Companion companion = Duration.Companion;
        SEEN_TIMEOUT = DurationKt.toDuration(5, DurationUnit.SECONDS);
    }

    public OriginalUnseenKeyguardCoordinator(DumpManager dumpManager, HeadsUpManager headsUpManager, KeyguardRepository keyguardRepository, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardCoordinatorLogger keyguardCoordinatorLogger, CoroutineScope coroutineScope, SeenNotificationsInteractor seenNotificationsInteractor, StatusBarStateController statusBarStateController, SceneInteractor sceneInteractor) {
        this.dumpManager = dumpManager;
        this.headsUpManager = headsUpManager;
        this.keyguardRepository = keyguardRepository;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.logger = keyguardCoordinatorLogger;
        this.scope = coroutineScope;
        this.seenNotificationsInteractor = seenNotificationsInteractor;
        this.statusBarStateController = statusBarStateController;
        this.sceneInteractor = sceneInteractor;
        OriginalUnseenKeyguardCoordinator$collectionListener$1 originalUnseenKeyguardCoordinator$collectionListener$1 = new OriginalUnseenKeyguardCoordinator$collectionListener$1();
        originalUnseenKeyguardCoordinator$collectionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.collectionListener = originalUnseenKeyguardCoordinator$collectionListener$1;
        this.unseenNotifFilter = new NotifFilter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$unseenNotifFilter$1
            public boolean hasFilteredAnyNotifs;

            {
                super("OriginalUnseenKeyguardCoordinator");
            }

            public final boolean getHasFilteredAnyNotifs() {
                return this.hasFilteredAnyNotifs;
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Pluggable
            public final void onCleanup() {
                OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator = this.this$0;
                originalUnseenKeyguardCoordinator.logger.logProviderHasFilteredOutSeenNotifs(this.hasFilteredAnyNotifs);
                originalUnseenKeyguardCoordinator.seenNotificationsInteractor.setHasFilteredOutSeenNotifications(this.hasFilteredAnyNotifs);
                this.hasFilteredAnyNotifs = false;
            }

            public final void setHasFilteredAnyNotifs(boolean z) {
                this.hasFilteredAnyNotifs = z;
            }

            /* JADX WARN: Removed duplicated region for block: B:4:0x0008  */
            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean shouldFilterOut(com.android.systemui.statusbar.notification.collection.NotificationEntry r4, long r5) {
                /*
                    r3 = this;
                    com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator r5 = r3.this$0
                    boolean r6 = r5.unseenFilterEnabled
                    r0 = 1
                    r1 = 0
                    if (r6 != 0) goto La
                L8:
                    r4 = r1
                    goto L57
                La:
                    com.android.systemui.keyguard.data.repository.KeyguardRepository r6 = com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator.access$getKeyguardRepository$p(r5)
                    com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl r6 = (com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl) r6
                    boolean r6 = r6.m5959isKeyguardShowing()
                    if (r6 != 0) goto L17
                    goto L8
                L17:
                    java.util.Set r5 = com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator.access$getUnseenNotifications$p(r5)
                    boolean r5 = r5.contains(r4)
                    if (r5 == 0) goto L22
                    goto L8
                L22:
                    com.android.systemui.statusbar.notification.collection.PipelineEntry r5 = r4.getParent()
                    boolean r6 = r5 instanceof com.android.systemui.statusbar.notification.collection.GroupEntry
                    r2 = 0
                    if (r6 == 0) goto L2e
                    com.android.systemui.statusbar.notification.collection.GroupEntry r5 = (com.android.systemui.statusbar.notification.collection.GroupEntry) r5
                    goto L2f
                L2e:
                    r5 = r2
                L2f:
                    if (r5 == 0) goto L35
                    com.android.systemui.statusbar.notification.collection.NotificationEntry r2 = r5.getSummary()
                L35:
                    boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
                    if (r5 == 0) goto L3c
                    goto L8
                L3c:
                    android.service.notification.StatusBarNotification r5 = r4.getSbn()
                    android.app.Notification r5 = r5.getNotification()
                    boolean r5 = r5.isMediaNotification()
                    if (r5 == 0) goto L4b
                    goto L55
                L4b:
                    android.service.notification.StatusBarNotification r4 = r4.getSbn()
                    boolean r4 = r4.isOngoing()
                    if (r4 == 0) goto L56
                L55:
                    goto L8
                L56:
                    r4 = r0
                L57:
                    boolean r5 = r3.hasFilteredAnyNotifs
                    if (r5 != 0) goto L5f
                    if (r4 == 0) goto L5e
                    goto L5f
                L5e:
                    r0 = r1
                L5f:
                    r3.hasFilteredAnyNotifs = r0
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$unseenNotifFilter$1.shouldFilterOut(com.android.systemui.statusbar.notification.collection.NotificationEntry, long):boolean");
            }
        };
    }

    public static final Object access$clearUnseenNotificationsWhenShadeIsExpanded(OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(StatusBarStateControllerExtKt.getExpansionChanges(originalUnseenKeyguardCoordinator.statusBarStateController), new OriginalUnseenKeyguardCoordinator$clearUnseenNotificationsWhenShadeIsExpanded$2(originalUnseenKeyguardCoordinator, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$markHeadsUpNotificationsAsSeen(OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator, Continuation continuation) {
        Stream<NotificationEntry> streamFilter = originalUnseenKeyguardCoordinator.headsUpManager.getAllEntries().filter(OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$2.INSTANCE);
        OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$3 originalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$3 = new OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$3();
        originalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$3.this$0 = originalUnseenKeyguardCoordinator;
        VarHandle.storeStoreFence();
        streamFilter.forEach(originalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$3);
        Flow headsUpEvents = HeadsUpManagerExtKt.getHeadsUpEvents(originalUnseenKeyguardCoordinator.headsUpManager);
        OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$4 originalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$4 = new OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$4();
        originalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$4.this$0 = originalUnseenKeyguardCoordinator;
        VarHandle.storeStoreFence();
        Object objCollect = headsUpEvents.collect(originalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$4, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public static final Object access$trackSeenNotifications(OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator, Continuation continuation) {
        StateFlow transitionState = originalUnseenKeyguardCoordinator.keyguardTransitionInteractor.getTransitionState();
        OriginalUnseenKeyguardCoordinator$trackSeenNotifications$$inlined$map$2 originalUnseenKeyguardCoordinator$trackSeenNotifications$$inlined$map$2 = new OriginalUnseenKeyguardCoordinator$trackSeenNotifications$$inlined$map$2();
        originalUnseenKeyguardCoordinator$trackSeenNotifications$$inlined$map$2.$this_unsafeTransform$inlined = transitionState;
        VarHandle.storeStoreFence();
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.onEach(FlowKt.distinctUntilChanged(originalUnseenKeyguardCoordinator$trackSeenNotifications$$inlined$map$2), new OriginalUnseenKeyguardCoordinator$trackSeenNotifications$isKeyguardPresentFlow$3(originalUnseenKeyguardCoordinator, null)), new OriginalUnseenKeyguardCoordinator$trackSeenNotifications$2(originalUnseenKeyguardCoordinator, new LinkedHashSet(), null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$trackUnseenFilterSettingChanges(OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(originalUnseenKeyguardCoordinator.seenNotificationsInteractor.isLockScreenShowOnlyUnseenNotificationsEnabled(), new OriginalUnseenKeyguardCoordinator$trackUnseenFilterSettingChanges$2(originalUnseenKeyguardCoordinator, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static /* synthetic */ void getUnseenNotifFilter$annotations() {
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        notifPipeline.addFinalizeFilter(this.unseenNotifFilter);
        notifPipeline.addCollectionListener(this.collectionListener);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
        this.dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("notificationListInteractor.hasFilteredOutSeenNotifications.value=" + this.seenNotificationsInteractor.getHasFilteredOutSeenNotifications().getValue());
        indentingPrintWriterAsIndenting.println("unseen notifications:");
        indentingPrintWriterAsIndenting.increaseIndent();
        Iterator<NotificationEntry> it = this.unseenNotifications.iterator();
        while (it.hasNext()) {
            indentingPrintWriterAsIndenting.println(it.next().getKey());
        }
        indentingPrintWriterAsIndenting.decreaseIndent();
    }

    public final NotifFilter getUnseenNotifFilter() {
        return this.unseenNotifFilter;
    }
}
