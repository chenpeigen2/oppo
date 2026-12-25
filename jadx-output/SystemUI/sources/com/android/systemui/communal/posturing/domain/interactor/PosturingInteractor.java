package com.android.systemui.communal.posturing.domain.interactor;

import android.hardware.Sensor;
import com.android.systemui.communal.posturing.data.repository.PosturingRepository;
import com.android.systemui.communal.posturing.domain.model.AggregatedConfidenceState;
import com.android.systemui.communal.posturing.shared.model.PosturedState;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.util.kotlin.AsyncSensorManagerExtKt;
import com.android.systemui.util.sensors.AsyncSensorManager;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PosturingInteractor {
    public static final long BATCHING_DEBOUNCE_DURATION;
    public static final Companion Companion = new Companion();
    public static final long SLIDING_WINDOW_DURATION;
    public static final long STOP_TIMEOUT_AFTER_UNSUBSCRIBE;
    public static final String TAG = "PosturingInteractor";
    private final CoroutineScope applicationScope;
    private final AsyncSensorManager asyncSensorManager;
    private final CoroutineDispatcher bgDispatcher;
    private final SystemClock clock;
    private final MutableStateFlow debugPostured;
    private final LogBuffer logBuffer;
    private final Logger logger;
    private final Flow mayBePostured;
    private final Flow orientationSmoothed;
    private final Flow postured;
    private final StateFlow posturedSmoothed;
    private final Flow stationarySmoothed;
    private final TableLogBuffer tableLogBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getBATCHING_DEBOUNCE_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5595getBATCHING_DEBOUNCE_DURATIONUwyO8pc() {
            return PosturingInteractor.BATCHING_DEBOUNCE_DURATION;
        }

        /* renamed from: getSLIDING_WINDOW_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5596getSLIDING_WINDOW_DURATIONUwyO8pc() {
            return PosturingInteractor.SLIDING_WINDOW_DURATION;
        }

        /* renamed from: getSTOP_TIMEOUT_AFTER_UNSUBSCRIBE-UwyO8pc, reason: not valid java name */
        public final long m5597getSTOP_TIMEOUT_AFTER_UNSUBSCRIBEUwyO8pc() {
            return PosturingInteractor.STOP_TIMEOUT_AFTER_UNSUBSCRIBE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$aggregateConfidences$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
            anonymousClass2.L$0 = (List) obj;
            anonymousClass2.L$1 = (List) obj2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list = (List) this.L$0;
            List list2 = (List) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return (list.isEmpty() || !list2.isEmpty()) ? list2 : list.subList(CollectionsKt__CollectionsKt.getLastIndex(list), CollectionsKt__CollectionsKt.getLastIndex(list) + 1);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        SLIDING_WINDOW_DURATION = DurationKt.toDuration(10, durationUnit);
        STOP_TIMEOUT_AFTER_UNSUBSCRIBE = DurationKt.toDuration(5, durationUnit);
        BATCHING_DEBOUNCE_DURATION = DurationKt.toDuration(10, DurationUnit.MILLISECONDS);
    }

    public PosturingInteractor(PosturingRepository posturingRepository, AsyncSensorManager asyncSensorManager, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, LogBuffer logBuffer, TableLogBuffer tableLogBuffer, SystemClock systemClock) {
        this.asyncSensorManager = asyncSensorManager;
        this.applicationScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.logBuffer = logBuffer;
        this.tableLogBuffer = tableLogBuffer;
        this.clock = systemClock;
        this.logger = new Logger(logBuffer, TAG);
        PosturedState.Unknown unknown = PosturedState.Unknown.INSTANCE;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(unknown);
        this.debugPostured = MutableStateFlow;
        Sensor defaultSensor = asyncSensorManager.getDefaultSensor(25);
        Flow flowEmptyFlow = defaultSensor == null ? FlowKt.emptyFlow() : AsyncSensorManagerExtKt.observeTriggerSensor(asyncSensorManager, defaultSensor);
        PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$1 = new PosturingInteractor$special$$inlined$map$1(0);
        posturingInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowEmptyFlow;
        VarHandle.storeStoreFence();
        Flow flowOnEach = FlowKt.onEach(posturingInteractor$special$$inlined$map$1, new PosturingInteractor$stationarySmoothed$2(this, null));
        Sensor defaultSensor2 = asyncSensorManager.getDefaultSensor(17);
        Flow flowEmptyFlow2 = defaultSensor2 == null ? FlowKt.emptyFlow() : AsyncSensorManagerExtKt.observeTriggerSensor(asyncSensorManager, defaultSensor2);
        PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$12 = new PosturingInteractor$special$$inlined$map$1(3);
        posturingInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowEmptyFlow2;
        VarHandle.storeStoreFence();
        Flow flowOnEach2 = FlowKt.onEach(posturingInteractor$special$$inlined$map$12, new PosturingInteractor$stationarySmoothed$4(this, null));
        Flow positionState = posturingRepository.getPositionState();
        PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$13 = new PosturingInteractor$special$$inlined$map$1(4);
        posturingInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = positionState;
        VarHandle.storeStoreFence();
        PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$1AggregateConfidences = aggregateConfidences(FlowKt.merge(flowOnEach, flowOnEach2, posturingInteractor$special$$inlined$map$13));
        this.stationarySmoothed = posturingInteractor$special$$inlined$map$1AggregateConfidences;
        Flow positionState2 = posturingRepository.getPositionState();
        PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$14 = new PosturingInteractor$special$$inlined$map$1(5);
        posturingInteractor$special$$inlined$map$14.$this_unsafeTransform$inlined = positionState2;
        VarHandle.storeStoreFence();
        PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$1AggregateConfidences2 = aggregateConfidences(posturingInteractor$special$$inlined$map$14);
        this.orientationSmoothed = posturingInteractor$special$$inlined$map$1AggregateConfidences2;
        Flow flowM11149debounceHG0u8IE = FlowKt.m11149debounceHG0u8IE(FlowKt.combine(posturingInteractor$special$$inlined$map$1AggregateConfidences, posturingInteractor$special$$inlined$map$1AggregateConfidences2, PosturingInteractor$posturedSmoothed$3.INSTANCE), BATCHING_DEBOUNCE_DURATION);
        PosturingInteractor$special$$inlined$map$5 posturingInteractor$special$$inlined$map$5 = new PosturingInteractor$special$$inlined$map$5();
        posturingInteractor$special$$inlined$map$5.$this_unsafeTransform$inlined = flowM11149debounceHG0u8IE;
        posturingInteractor$special$$inlined$map$5.this$0 = this;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn = FlowKt.stateIn(FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(posturingInteractor$special$$inlined$map$5, tableLogBuffer, "", unknown), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed(Duration.m11083getInWholeMillisecondsimpl(STOP_TIMEOUT_AFTER_UNSUBSCRIBE), 0L), unknown);
        this.posturedSmoothed = stateFlowStateIn;
        this.postured = FlowKt.combine(stateFlowStateIn, MutableStateFlow, new PosturingInteractor$postured$1(3, null));
        PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$15 = new PosturingInteractor$special$$inlined$map$1(6);
        posturingInteractor$special$$inlined$map$15.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.mayBePostured = posturingInteractor$special$$inlined$map$15;
    }

    public static final boolean access$isInOrientation(PosturingInteractor posturingInteractor, AggregatedConfidenceState aggregatedConfidenceState) {
        return aggregatedConfidenceState.getAvgConfidence() >= ((double) (((PosturedState) posturingInteractor.posturedSmoothed.getValue()).getInOrientation() ? 0.5f : 0.8f));
    }

    public static final boolean access$isStationary(PosturingInteractor posturingInteractor, AggregatedConfidenceState aggregatedConfidenceState) {
        return aggregatedConfidenceState.getAvgConfidence() >= ((double) (((PosturedState) posturingInteractor.posturedSmoothed.getValue()).isStationary() ? 0.5f : 0.8f));
    }

    public final PosturingInteractor$special$$inlined$map$1 aggregateConfidences(Flow flow) {
        PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$1 = new PosturingInteractor$special$$inlined$map$1(1);
        posturingInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(com.android.systemui.util.kotlin.FlowKt.pairwiseBy(com.android.systemui.util.kotlin.FlowKt.m6896slidingWindow8Mi8wO0(posturingInteractor$special$$inlined$map$1, SLIDING_WINDOW_DURATION, this.clock), CollectionsKt__CollectionsKt.emptyList(), new AnonymousClass2(3, null)));
        PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$12 = new PosturingInteractor$special$$inlined$map$1(2);
        posturingInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        return posturingInteractor$special$$inlined$map$12;
    }

    public final Flow getMayBePostured() {
        return this.mayBePostured;
    }

    public final Flow getPostured() {
        return this.postured;
    }

    public final void setValueForDebug(PosturedState posturedState) {
        this.debugPostured.setValue(posturedState);
    }
}
