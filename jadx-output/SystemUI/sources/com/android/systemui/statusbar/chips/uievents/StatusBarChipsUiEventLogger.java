package com.android.systemui.statusbar.chips.uievents;

import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.statusbar.chips.call.ui.viewmodel.CallChipViewModel;
import com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel;
import com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel;
import com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel;
import com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.ChipsVisibilityModel;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarChipsUiEventLogger {
    public static final Companion Companion = new Companion();
    private StateFlow chipsFlow;
    private final InstanceIdSequence instanceIdSequence = new InstanceIdSequence(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE);
    private final UiEventLogger logger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final int access$chipTypeValue(Companion companion, String str) {
            companion.getClass();
            if (Intrinsics.areEqual(str, ScreenRecordChipViewModel.KEY)) {
                return 2;
            }
            if (Intrinsics.areEqual(str, ShareToAppChipViewModel.KEY)) {
                return 1;
            }
            if (Intrinsics.areEqual(str, CastToOtherDeviceChipViewModel.KEY)) {
                return 3;
            }
            return StringsKt__StringsJVMKt.startsWith(str, CallChipViewModel.KEY_PREFIX, false) ? 4 : 5;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger$hydrateUiEventLogging$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ StateFlow $chipsFlow;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StatusBarChipsUiEventLogger this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger$hydrateUiEventLogging$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ StateFlow $chipsFlow;
            int label;
            final /* synthetic */ StatusBarChipsUiEventLogger this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger$hydrateUiEventLogging$2$1$2, reason: invalid class name and collision with other inner class name */
            public final class C04462 implements FlowCollector {
                public /* synthetic */ StatusBarChipsUiEventLogger this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    WithPrev withPrev = (WithPrev) obj;
                    StatusBarChipsUiEventLogger statusBarChipsUiEventLogger = this.this$0;
                    MultipleOngoingActivityChipsModel multipleOngoingActivityChipsModel = (MultipleOngoingActivityChipsModel) withPrev.previousValue;
                    MultipleOngoingActivityChipsModel multipleOngoingActivityChipsModel2 = (MultipleOngoingActivityChipsModel) withPrev.newValue;
                    Iterable<IndexedValue> iterableWithIndex = CollectionsKt___CollectionsKt.withIndex(multipleOngoingActivityChipsModel.getActive());
                    int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterableWithIndex, 10));
                    if (iMapCapacity < 16) {
                        iMapCapacity = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
                    for (IndexedValue indexedValue : iterableWithIndex) {
                        Pair pair = TuplesKt.to(((OngoingActivityChipModel.Active) indexedValue.getValue()).getKey(), new Pair(((OngoingActivityChipModel.Active) indexedValue.getValue()).getInstanceId(), Boxing.boxInt(indexedValue.getIndex())));
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    Iterable<IndexedValue> iterableWithIndex2 = CollectionsKt___CollectionsKt.withIndex(multipleOngoingActivityChipsModel2.getActive());
                    int iMapCapacity2 = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterableWithIndex2, 10));
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(iMapCapacity2 >= 16 ? iMapCapacity2 : 16);
                    for (IndexedValue indexedValue2 : iterableWithIndex2) {
                        Pair pair2 = TuplesKt.to(((OngoingActivityChipModel.Active) indexedValue2.getValue()).getKey(), new Pair(((OngoingActivityChipModel.Active) indexedValue2.getValue()).getInstanceId(), Boxing.boxInt(indexedValue2.getIndex())));
                        linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
                    }
                    int size = linkedHashMap2.size();
                    Iterator it = SetsKt___SetsKt.minus(linkedHashMap2.keySet(), (Iterable) linkedHashMap.keySet()).iterator();
                    while (true) {
                        int id = 0;
                        if (!it.hasNext()) {
                            break;
                        }
                        String str = (String) it.next();
                        Companion companion = StatusBarChipsUiEventLogger.Companion;
                        companion.getClass();
                        StatusBarChipUiEvent statusBarChipUiEvent = Intrinsics.areEqual(str, ScreenRecordChipViewModel.KEY) ? StatusBarChipUiEvent.STATUS_BAR_NEW_CHIP_SCREEN_RECORD : Intrinsics.areEqual(str, ShareToAppChipViewModel.KEY) ? StatusBarChipUiEvent.STATUS_BAR_NEW_CHIP_SHARE_TO_APP : Intrinsics.areEqual(str, CastToOtherDeviceChipViewModel.KEY) ? StatusBarChipUiEvent.STATUS_BAR_NEW_CHIP_CAST_TO_OTHER_DEVICE : StringsKt__StringsJVMKt.startsWith(str, CallChipViewModel.KEY_PREFIX, false) ? StatusBarChipUiEvent.STATUS_BAR_NEW_CHIP_CALL : StatusBarChipUiEvent.STATUS_BAR_NEW_CHIP_NOTIFICATION;
                        Object obj2 = linkedHashMap2.get(str);
                        obj2.getClass();
                        InstanceId instanceId = (InstanceId) ((Pair) obj2).getFirst();
                        Object obj3 = linkedHashMap2.get(str);
                        obj3.getClass();
                        int iIntValue = ((Number) ((Pair) obj3).getSecond()).intValue();
                        statusBarChipsUiEventLogger.logger.logWithInstanceIdAndPosition(statusBarChipUiEvent, 0, (String) null, instanceId, iIntValue);
                        int id2 = StatusBarChipUiEvent.STATUS_BAR_CHIP_ADDED.getId();
                        int iAccess$chipTypeValue = Companion.access$chipTypeValue(companion, str);
                        if (instanceId != null) {
                            id = instanceId.getId();
                        }
                        SysUiStatsLog.write(id2, iAccess$chipTypeValue, id, size, iIntValue);
                    }
                    for (String str2 : SetsKt___SetsKt.minus(linkedHashMap.keySet(), (Iterable) linkedHashMap2.keySet())) {
                        Pair pair3 = (Pair) linkedHashMap.get(str2);
                        InstanceId instanceId2 = pair3 != null ? (InstanceId) pair3.getFirst() : null;
                        UiEventLogger uiEventLogger = statusBarChipsUiEventLogger.logger;
                        StatusBarChipUiEvent statusBarChipUiEvent2 = StatusBarChipUiEvent.STATUS_BAR_CHIP_REMOVED;
                        uiEventLogger.log(statusBarChipUiEvent2, instanceId2);
                        SysUiStatsLog.write(statusBarChipUiEvent2.getId(), Companion.access$chipTypeValue(StatusBarChipsUiEventLogger.Companion, str2), instanceId2 != null ? instanceId2.getId() : 0, size, -1);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(StateFlow stateFlow, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger, Continuation continuation) {
                super(2, continuation);
                this.$chipsFlow = stateFlow;
                this.this$0 = statusBarChipsUiEventLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$chipsFlow, this.this$0, continuation);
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
                    StateFlow stateFlow = this.$chipsFlow;
                    StatusBarChipsUiEventLogger$hydrateUiEventLogging$2$1$invokeSuspend$$inlined$map$1 statusBarChipsUiEventLogger$hydrateUiEventLogging$2$1$invokeSuspend$$inlined$map$1 = new StatusBarChipsUiEventLogger$hydrateUiEventLogging$2$1$invokeSuspend$$inlined$map$1();
                    statusBarChipsUiEventLogger$hydrateUiEventLogging$2$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
                    VarHandle.storeStoreFence();
                    Flow flowPairwise = FlowKt.pairwise(kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(statusBarChipsUiEventLogger$hydrateUiEventLogging$2$1$invokeSuspend$$inlined$map$1));
                    StatusBarChipsUiEventLogger statusBarChipsUiEventLogger = this.this$0;
                    C04462 c04462 = new C04462();
                    c04462.this$0 = statusBarChipsUiEventLogger;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowPairwise.collect(c04462, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(StateFlow stateFlow, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger, Continuation continuation) {
            super(2, continuation);
            this.$chipsFlow = stateFlow;
            this.this$0 = statusBarChipsUiEventLogger;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$chipsFlow, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$chipsFlow, this.this$0, null), 3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public StatusBarChipsUiEventLogger(UiEventLogger uiEventLogger) {
        this.logger = uiEventLogger;
    }

    private final int getCurrentChipsCount() {
        ChipsVisibilityModel chipsVisibilityModel;
        MultipleOngoingActivityChipsModel chips;
        List<OngoingActivityChipModel.Active> active;
        StateFlow stateFlow = this.chipsFlow;
        if (stateFlow == null || (chipsVisibilityModel = (ChipsVisibilityModel) stateFlow.getValue()) == null || (chips = chipsVisibilityModel.getChips()) == null || (active = chips.getActive()) == null) {
            return 0;
        }
        return active.size();
    }

    public final InstanceId createNewInstanceId() {
        return this.instanceIdSequence.newInstanceId();
    }

    public final int getChipRank(String str) {
        ChipsVisibilityModel chipsVisibilityModel;
        MultipleOngoingActivityChipsModel chips;
        List<OngoingActivityChipModel.Active> active;
        StateFlow stateFlow = this.chipsFlow;
        if (stateFlow != null && (chipsVisibilityModel = (ChipsVisibilityModel) stateFlow.getValue()) != null && (chips = chipsVisibilityModel.getChips()) != null && (active = chips.getActive()) != null) {
            Iterator<OngoingActivityChipModel.Active> it = active.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getKey(), str)) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    public final Object hydrateUiEventLogging(StateFlow stateFlow, Continuation continuation) {
        this.chipsFlow = stateFlow;
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(stateFlow, this, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void logChipTapToHide(String str, InstanceId instanceId) {
        UiEventLogger uiEventLogger = this.logger;
        StatusBarChipUiEvent statusBarChipUiEvent = StatusBarChipUiEvent.STATUS_BAR_CHIP_TAP_TO_HIDE;
        uiEventLogger.log(statusBarChipUiEvent, instanceId);
        SysUiStatsLog.write(statusBarChipUiEvent.getId(), Companion.access$chipTypeValue(Companion, str), instanceId != null ? instanceId.getId() : 0, getCurrentChipsCount(), getChipRank(str));
    }

    public final void logChipTapToShow(String str, InstanceId instanceId) {
        UiEventLogger uiEventLogger = this.logger;
        StatusBarChipUiEvent statusBarChipUiEvent = StatusBarChipUiEvent.STATUS_BAR_CHIP_TAP_TO_SHOW;
        uiEventLogger.log(statusBarChipUiEvent, instanceId);
        SysUiStatsLog.write(statusBarChipUiEvent.getId(), Companion.access$chipTypeValue(Companion, str), instanceId != null ? instanceId.getId() : 0, getCurrentChipsCount(), getChipRank(str));
    }
}
