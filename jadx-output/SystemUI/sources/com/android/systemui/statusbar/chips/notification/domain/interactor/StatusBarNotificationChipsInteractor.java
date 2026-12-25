package com.android.systemui.statusbar.chips.notification.domain.interactor;

import android.annotation.SuppressLint;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.chips.StatusBarChipLogTags;
import com.android.systemui.statusbar.chips.notification.domain.interactor.SingleNotificationChipInteractor;
import com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarNotificationChipsInteractor implements CoreStartable {

    @SuppressLint({"SharedFlowCreation"})
    private final MutableSharedFlow _promotedNotificationChipTapEvent;
    private final ActiveNotificationsInteractor activeNotificationsInteractor;
    private final Flow allNotificationChips;
    private final CoroutineScope backgroundScope;
    private final Comparator<NotificationChipModel> chipComparator;
    private final LogBuffer logBuffer;
    private final Logger logger;
    private final SharedFlow promotedNotificationChipTapEvent;
    private final Map<String, SingleNotificationChipInteractor> promotedNotificationInteractorMap;
    private final MutableStateFlow promotedNotificationInteractors;
    private final Flow promotedOngoingNotifications;
    private final SingleNotificationChipInteractor.Factory singleNotificationChipInteractorFactory;
    private final SystemClock systemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C04441 implements FlowCollector {
            public /* synthetic */ StatusBarNotificationChipsInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                WithPrev withPrev = (WithPrev) obj;
                StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor = this.this$0;
                List list = (List) withPrev.previousValue;
                List list2 = (List) withPrev.newValue;
                List list3 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ActiveNotificationModel) it.next()).getKey());
                }
                List<ActiveNotificationModel> list4 = list2;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((ActiveNotificationModel) it2.next()).getKey());
                }
                for (String str : CollectionsKt___CollectionsKt.minus((Iterable) arrayList, (Iterable) CollectionsKt___CollectionsKt.toSet(arrayList2))) {
                    if (((SingleNotificationChipInteractor) statusBarNotificationChipsInteractor.promotedNotificationInteractorMap.remove(str)) == null) {
                        Logger logger = statusBarNotificationChipsInteractor.logger;
                        StatusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0 statusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0 = new StatusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0(2);
                        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, statusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0, null);
                        logMessageObtain.setStr1(str);
                        logger.getBuffer().commit(logMessageObtain);
                    }
                }
                for (ActiveNotificationModel activeNotificationModel : list4) {
                    Map map = statusBarNotificationChipsInteractor.promotedNotificationInteractorMap;
                    String key = activeNotificationModel.getKey();
                    StatusBarNotificationChipsInteractor$start$1$1$2$interactor$1 statusBarNotificationChipsInteractor$start$1$1$2$interactor$1 = new StatusBarNotificationChipsInteractor$start$1$1$2$interactor$1();
                    statusBarNotificationChipsInteractor$start$1$1$2$interactor$1.this$0 = statusBarNotificationChipsInteractor;
                    statusBarNotificationChipsInteractor$start$1$1$2$interactor$1.$notif = activeNotificationModel;
                    VarHandle.storeStoreFence();
                    ((SingleNotificationChipInteractor) map.computeIfAbsent(key, statusBarNotificationChipsInteractor$start$1$1$2$interactor$1)).setNotification(activeNotificationModel);
                }
                statusBarNotificationChipsInteractor.promotedNotificationInteractors.setValue(CollectionsKt___CollectionsKt.toList(statusBarNotificationChipsInteractor.promotedNotificationInteractorMap.values()));
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StatusBarNotificationChipsInteractor.this.new AnonymousClass1(continuation);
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
                Flow flowPairwise = FlowKt.pairwise(StatusBarNotificationChipsInteractor.this.promotedOngoingNotifications, CollectionsKt__CollectionsKt.emptyList());
                StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor = StatusBarNotificationChipsInteractor.this;
                C04441 c04441 = new C04441();
                c04441.this$0 = statusBarNotificationChipsInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowPairwise.collect(c04441, this) == coroutine_suspended) {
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

    public StatusBarNotificationChipsInteractor(CoroutineScope coroutineScope, SystemClock systemClock, ActiveNotificationsInteractor activeNotificationsInteractor, SingleNotificationChipInteractor.Factory factory, LogBuffer logBuffer) {
        this.backgroundScope = coroutineScope;
        this.systemClock = systemClock;
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        this.singleNotificationChipInteractorFactory = factory;
        this.logBuffer = logBuffer;
        this.logger = new Logger(logBuffer, StatusBarChipLogTags.INSTANCE.pad("AllNotifs"));
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._promotedNotificationChipTapEvent = mutableSharedFlowMutableSharedFlow$default;
        this.promotedNotificationChipTapEvent = kotlinx.coroutines.flow.FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        this.promotedNotificationInteractorMap = new LinkedHashMap();
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this.promotedNotificationInteractors = MutableStateFlow;
        this.promotedOngoingNotifications = activeNotificationsInteractor.getPromotedOngoingNotifications();
        this.allNotificationChips = kotlinx.coroutines.flow.FlowKt.stateIn(kotlinx.coroutines.flow.FlowKt.onEach(kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(kotlinx.coroutines.flow.FlowKt.transformLatest(MutableStateFlow, new StatusBarNotificationChipsInteractor$special$$inlined$flatMapLatest$1(this, null))), new StatusBarNotificationChipsInteractor$logSort$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 1000L, 2), CollectionsKt__CollectionsKt.emptyList());
        this.chipComparator = new StatusBarNotificationChipsInteractor$special$$inlined$compareByDescending$1();
    }

    public final Flow getAllNotificationChips() {
        return this.allNotificationChips;
    }

    public final SharedFlow getPromotedNotificationChipTapEvent() {
        return this.promotedNotificationChipTapEvent;
    }

    public final Object onPromotedNotificationChipTapped(String str, Continuation continuation) {
        Object objEmit = this._promotedNotificationChipTapEvent.emit(str, continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, "StatusBarNotificationChipsInteractor", null, null, new AnonymousClass1(null), 6);
    }
}
