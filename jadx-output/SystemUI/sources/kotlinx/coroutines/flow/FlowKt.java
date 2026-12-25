package kotlinx.coroutines.flow;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.reflect.KClass;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ReceiveChannel;

/* loaded from: classes.dex */
public abstract class FlowKt {
    public static final String DEFAULT_CONCURRENCY_PROPERTY_NAME = "kotlinx.coroutines.flow.defaultConcurrency";

    public static final <T> Object all(Flow flow, Function2 function2, Continuation continuation) {
        return FlowKt__LogicKt.all(flow, function2, continuation);
    }

    public static final <T> Object any(Flow flow, Function2 function2, Continuation continuation) {
        return FlowKt__LogicKt.any(flow, function2, continuation);
    }

    public static final <T> Flow asFlow(Iterable<? extends T> iterable) {
        return FlowKt__BuildersKt.asFlow(iterable);
    }

    public static final <T> SharedFlow asSharedFlow(MutableSharedFlow mutableSharedFlow) {
        return FlowKt__ShareKt.asSharedFlow(mutableSharedFlow);
    }

    public static final <T> StateFlow asStateFlow(MutableStateFlow mutableStateFlow) {
        return FlowKt__ShareKt.asStateFlow(mutableStateFlow);
    }

    public static final <T> Flow buffer(Flow flow, int i, BufferOverflow bufferOverflow) {
        return FlowKt__ContextKt.buffer(flow, i, bufferOverflow);
    }

    public static /* synthetic */ Flow buffer$default(int i, int i2, Flow flow) {
        if ((i2 & 1) != 0) {
            i = -2;
        }
        return buffer(flow, i, BufferOverflow.SUSPEND);
    }

    @Deprecated
    public static final <T> Flow cache(Flow flow) {
        return FlowKt__MigrationKt.cache(flow);
    }

    public static final <T> Flow callbackFlow(Function2 function2) {
        return FlowKt__BuildersKt.callbackFlow(function2);
    }

    public static final <T> Flow cancellable(Flow flow) {
        return FlowKt__ContextKt.cancellable(flow);
    }

    /* renamed from: catch, reason: not valid java name */
    public static final <T> Flow m11148catch(Flow flow, Function3 function3) {
        return FlowKt__ErrorsKt.m11155catch(flow, function3);
    }

    public static final <T> Object catchImpl(Flow flow, FlowCollector flowCollector, Continuation continuation) {
        return FlowKt__ErrorsKt.catchImpl(flow, flowCollector, continuation);
    }

    public static final <T> Flow channelFlow(Function2 function2) {
        return FlowKt__BuildersKt.channelFlow(function2);
    }

    public static final <T> Flow chunked(Flow flow, int i) {
        return FlowKt__TransformKt.chunked(flow, i);
    }

    public static final Object collect(Flow flow, Continuation continuation) {
        return FlowKt__CollectKt.collect(flow, continuation);
    }

    public static final <T> Object collectIndexed(Flow flow, Function3 function3, Continuation continuation) {
        return FlowKt__CollectKt.collectIndexed(flow, function3, continuation);
    }

    public static final <T> Object collectLatest(Flow flow, Function2 function2, Continuation continuation) {
        return FlowKt__CollectKt.collectLatest(flow, function2, continuation);
    }

    public static final <T> Object collectWhile(Flow flow, Function2 function2, Continuation continuation) {
        return FlowKt__LimitKt.collectWhile(flow, function2, continuation);
    }

    public static final <T1, T2, R> Flow combine(Flow flow, Flow flow2, Function3 function3) {
        return FlowKt__ZipKt.combine(flow, flow2, function3);
    }

    @Deprecated
    public static final <T1, T2, R> Flow combineLatest(Flow flow, Flow flow2, Function3 function3) {
        return FlowKt__MigrationKt.combineLatest(flow, flow2, function3);
    }

    public static final <T1, T2, R> Flow combineTransform(Flow flow, Flow flow2, Function4 function4) {
        return FlowKt__ZipKt.combineTransform(flow, flow2, function4);
    }

    @Deprecated
    public static final <T, R> Flow compose(Flow flow, Function1 function1) {
        return FlowKt__MigrationKt.compose(flow, function1);
    }

    @Deprecated
    public static final <T, R> Flow concatMap(Flow flow, Function1 function1) {
        return FlowKt__MigrationKt.concatMap(flow, function1);
    }

    @Deprecated
    public static final <T> Flow concatWith(Flow flow, T t) {
        return FlowKt__MigrationKt.concatWith(flow, t);
    }

    public static final <T> Flow conflate(Flow flow) {
        return FlowKt__ContextKt.conflate(flow);
    }

    public static final <T> Flow consumeAsFlow(ReceiveChannel receiveChannel) {
        return FlowKt__ChannelsKt.consumeAsFlow(receiveChannel);
    }

    public static final <T> Object count(Flow flow, Continuation continuation) {
        return FlowKt__CountKt.count(flow, continuation);
    }

    public static final <T> Flow debounce(Flow flow, long j) {
        return FlowKt__DelayKt.debounce(flow, j);
    }

    /* renamed from: debounce-HG0u8IE, reason: not valid java name */
    public static final <T> Flow m11149debounceHG0u8IE(Flow flow, long j) {
        return FlowKt__DelayKt.m11152debounceHG0u8IE(flow, j);
    }

    public static final <T> Flow debounceDuration(Flow flow, Function1 function1) {
        return FlowKt__DelayKt.debounceDuration(flow, function1);
    }

    @Deprecated
    public static final <T> Flow delayEach(Flow flow, long j) {
        return FlowKt__MigrationKt.delayEach(flow, j);
    }

    @Deprecated
    public static final <T> Flow delayFlow(Flow flow, long j) {
        return FlowKt__MigrationKt.delayFlow(flow, j);
    }

    public static final <T> Flow distinctUntilChanged(Flow flow) {
        return FlowKt__DistinctKt.distinctUntilChanged(flow);
    }

    public static final <T, K> Flow distinctUntilChangedBy(Flow flow, Function1 function1) {
        return FlowKt__DistinctKt.distinctUntilChangedBy(flow, function1);
    }

    public static final <T> Flow drop(Flow flow, int i) {
        return FlowKt__LimitKt.drop(flow, i);
    }

    public static final <T> Flow dropWhile(Flow flow, Function2 function2) {
        return FlowKt__LimitKt.dropWhile(flow, function2);
    }

    public static final <T> Object emitAll(FlowCollector flowCollector, ReceiveChannel receiveChannel, Continuation continuation) {
        return FlowKt__ChannelsKt.emitAll(flowCollector, receiveChannel, continuation);
    }

    public static final <T> Flow emptyFlow() {
        return FlowKt__BuildersKt.emptyFlow();
    }

    public static final void ensureActive(FlowCollector flowCollector) {
        FlowKt__EmittersKt.ensureActive(flowCollector);
    }

    public static final <T> Flow filter(Flow flow, Function2 function2) {
        return FlowKt__TransformKt.filter(flow, function2);
    }

    public static final <R> Flow filterIsInstance(Flow flow, KClass kClass) {
        return FlowKt__TransformKt.filterIsInstance(flow, kClass);
    }

    public static final <T> Flow filterNot(Flow flow, Function2 function2) {
        return FlowKt__TransformKt.filterNot(flow, function2);
    }

    public static final <T> Flow filterNotNull(Flow flow) {
        return FlowKt__TransformKt.filterNotNull(flow);
    }

    public static final <T> Object first(Flow flow, Continuation continuation) {
        return FlowKt__ReduceKt.first(flow, continuation);
    }

    public static final <T> Object firstOrNull(Flow flow, Continuation continuation) {
        return FlowKt__ReduceKt.firstOrNull(flow, continuation);
    }

    public static final ReceiveChannel fixedPeriodTicker(CoroutineScope coroutineScope, long j) {
        return FlowKt__DelayKt.fixedPeriodTicker(coroutineScope, j);
    }

    @Deprecated
    public static final <T, R> Flow flatMap(Flow flow, Function2 function2) {
        return FlowKt__MigrationKt.flatMap(flow, function2);
    }

    public static final <T, R> Flow flatMapConcat(Flow flow, Function2 function2) {
        return FlowKt__MergeKt.flatMapConcat(flow, function2);
    }

    public static final <T, R> Flow flatMapLatest(Flow flow, Function2 function2) {
        return FlowKt__MergeKt.flatMapLatest(flow, function2);
    }

    public static final <T, R> Flow flatMapMerge(Flow flow, int i, Function2 function2) {
        return FlowKt__MergeKt.flatMapMerge(flow, i, function2);
    }

    @Deprecated
    public static final <T> Flow flatten(Flow flow) {
        return FlowKt__MigrationKt.flatten(flow);
    }

    public static final <T> Flow flattenConcat(Flow flow) {
        return FlowKt__MergeKt.flattenConcat(flow);
    }

    public static final <T> Flow flattenMerge(Flow flow, int i) {
        return FlowKt__MergeKt.flattenMerge(flow, i);
    }

    public static final <T> Flow flow(Function2 function2) {
        return FlowKt__BuildersKt.flow(function2);
    }

    public static final <T1, T2, R> Flow flowCombine(Flow flow, Flow flow2, Function3 function3) {
        return FlowKt__ZipKt.flowCombine(flow, flow2, function3);
    }

    public static final <T1, T2, R> Flow flowCombineTransform(Flow flow, Flow flow2, Function4 function4) {
        return FlowKt__ZipKt.flowCombineTransform(flow, flow2, function4);
    }

    public static final <T> Flow flowOf(T t) {
        return FlowKt__BuildersKt.flowOf(t);
    }

    public static final <T> Flow flowOn(Flow flow, CoroutineContext coroutineContext) {
        return FlowKt__ContextKt.flowOn(flow, coroutineContext);
    }

    public static final <T, R> Object fold(Flow flow, R r, Function3 function3, Continuation continuation) {
        return FlowKt__ReduceKt.fold(flow, r, function3, continuation);
    }

    @Deprecated
    public static final <T> void forEach(Flow flow, Function2 function2) {
        FlowKt__MigrationKt.forEach(flow, function2);
    }

    public static final int getDEFAULT_CONCURRENCY() {
        return FlowKt__MergeKt.getDEFAULT_CONCURRENCY();
    }

    public static final <T> Object last(Flow flow, Continuation continuation) {
        return FlowKt__ReduceKt.last(flow, continuation);
    }

    public static final <T> Object lastOrNull(Flow flow, Continuation continuation) {
        return FlowKt__ReduceKt.lastOrNull(flow, continuation);
    }

    public static final <T> Job launchIn(Flow flow, CoroutineScope coroutineScope) {
        return FlowKt__CollectKt.launchIn(flow, coroutineScope);
    }

    public static final <T, R> Flow map(Flow flow, Function2 function2) {
        return FlowKt__TransformKt.map(flow, function2);
    }

    public static final <T, R> Flow mapLatest(Flow flow, Function2 function2) {
        return FlowKt__MergeKt.mapLatest(flow, function2);
    }

    public static final <T, R> Flow mapNotNull(Flow flow, Function2 function2) {
        return FlowKt__TransformKt.mapNotNull(flow, function2);
    }

    public static final <T> Flow merge(Iterable<? extends Flow> iterable) {
        return FlowKt__MergeKt.merge(iterable);
    }

    public static final Void noImpl() {
        return FlowKt__MigrationKt.noImpl();
    }

    public static final <T> Object none(Flow flow, Function2 function2, Continuation continuation) {
        return FlowKt__LogicKt.none(flow, function2, continuation);
    }

    @Deprecated
    public static final <T> Flow observeOn(Flow flow, CoroutineContext coroutineContext) {
        return FlowKt__MigrationKt.observeOn(flow, coroutineContext);
    }

    public static final <T> Flow onCompletion(Flow flow, Function3 function3) {
        return FlowKt__EmittersKt.onCompletion(flow, function3);
    }

    public static final <T> Flow onEach(Flow flow, Function2 function2) {
        return FlowKt__TransformKt.onEach(flow, function2);
    }

    public static final <T> Flow onEmpty(Flow flow, Function2 function2) {
        return FlowKt__EmittersKt.onEmpty(flow, function2);
    }

    @Deprecated
    public static final <T> Flow onErrorResume(Flow flow, Flow flow2) {
        return FlowKt__MigrationKt.onErrorResume(flow, flow2);
    }

    @Deprecated
    public static final <T> Flow onErrorResumeNext(Flow flow, Flow flow2) {
        return FlowKt__MigrationKt.onErrorResumeNext(flow, flow2);
    }

    @Deprecated
    public static final <T> Flow onErrorReturn(Flow flow, T t) {
        return FlowKt__MigrationKt.onErrorReturn(flow, t);
    }

    public static final <T> Flow onStart(Flow flow, Function2 function2) {
        return FlowKt__EmittersKt.onStart(flow, function2);
    }

    public static final <T> SharedFlow onSubscription(SharedFlow sharedFlow, Function2 function2) {
        return FlowKt__ShareKt.onSubscription(sharedFlow, function2);
    }

    public static final <T> ReceiveChannel produceIn(Flow flow, CoroutineScope coroutineScope) {
        return FlowKt__ChannelsKt.produceIn(flow, coroutineScope);
    }

    @Deprecated
    public static final <T> Flow publish(Flow flow) {
        return FlowKt__MigrationKt.publish(flow);
    }

    @Deprecated
    public static final <T> Flow publishOn(Flow flow, CoroutineContext coroutineContext) {
        return FlowKt__MigrationKt.publishOn(flow, coroutineContext);
    }

    public static final <T> Flow receiveAsFlow(ReceiveChannel receiveChannel) {
        return FlowKt__ChannelsKt.receiveAsFlow(receiveChannel);
    }

    public static final <S, T extends S> Object reduce(Flow flow, Function3 function3, Continuation continuation) {
        return FlowKt__ReduceKt.reduce(flow, function3, continuation);
    }

    @Deprecated
    public static final <T> Flow replay(Flow flow) {
        return FlowKt__MigrationKt.replay(flow);
    }

    public static final <T> Flow retry(Flow flow, long j, Function2 function2) {
        return FlowKt__ErrorsKt.retry(flow, j, function2);
    }

    public static final <T> Flow retryWhen(Flow flow, Function4 function4) {
        return FlowKt__ErrorsKt.retryWhen(flow, function4);
    }

    public static final <T, R> Flow runningFold(Flow flow, R r, Function3 function3) {
        return FlowKt__TransformKt.runningFold(flow, r, function3);
    }

    public static final <T> Flow runningReduce(Flow flow, Function3 function3) {
        return FlowKt__TransformKt.runningReduce(flow, function3);
    }

    public static final <T> Flow sample(Flow flow, long j) {
        return FlowKt__DelayKt.sample(flow, j);
    }

    /* renamed from: sample-HG0u8IE, reason: not valid java name */
    public static final <T> Flow m11150sampleHG0u8IE(Flow flow, long j) {
        return FlowKt__DelayKt.m11153sampleHG0u8IE(flow, j);
    }

    public static final <T, R> Flow scan(Flow flow, R r, Function3 function3) {
        return FlowKt__TransformKt.scan(flow, r, function3);
    }

    @Deprecated
    public static final <T, R> Flow scanFold(Flow flow, R r, Function3 function3) {
        return FlowKt__MigrationKt.scanFold(flow, r, function3);
    }

    @Deprecated
    public static final <T> Flow scanReduce(Flow flow, Function3 function3) {
        return FlowKt__MigrationKt.scanReduce(flow, function3);
    }

    public static final <T> SharedFlow shareIn(Flow flow, CoroutineScope coroutineScope, SharingStarted sharingStarted, int i) {
        return FlowKt__ShareKt.shareIn(flow, coroutineScope, sharingStarted, i);
    }

    public static final <T> Object single(Flow flow, Continuation continuation) {
        return FlowKt__ReduceKt.single(flow, continuation);
    }

    public static final <T> Object singleOrNull(Flow flow, Continuation continuation) {
        return FlowKt__ReduceKt.singleOrNull(flow, continuation);
    }

    @Deprecated
    public static final <T> Flow skip(Flow flow, int i) {
        return FlowKt__MigrationKt.skip(flow, i);
    }

    @Deprecated
    public static final <T> Flow startWith(Flow flow, T t) {
        return FlowKt__MigrationKt.startWith(flow, t);
    }

    public static final <T> Object stateIn(Flow flow, CoroutineScope coroutineScope, Continuation continuation) {
        return FlowKt__ShareKt.stateIn(flow, coroutineScope, continuation);
    }

    @Deprecated
    public static final <T> void subscribe(Flow flow) {
        FlowKt__MigrationKt.subscribe(flow);
    }

    @Deprecated
    public static final <T> Flow subscribeOn(Flow flow, CoroutineContext coroutineContext) {
        return FlowKt__MigrationKt.subscribeOn(flow, coroutineContext);
    }

    @Deprecated
    public static final <T, R> Flow switchMap(Flow flow, Function2 function2) {
        return FlowKt__MigrationKt.switchMap(flow, function2);
    }

    public static final <T> Flow take(Flow flow, int i) {
        return FlowKt__LimitKt.take(flow, i);
    }

    public static final <T> Flow takeWhile(Flow flow, Function2 function2) {
        return FlowKt__LimitKt.takeWhile(flow, function2);
    }

    /* renamed from: timeout-HG0u8IE, reason: not valid java name */
    public static final <T> Flow m11151timeoutHG0u8IE(Flow flow, long j) {
        return FlowKt__DelayKt.m11154timeoutHG0u8IE(flow, j);
    }

    public static final <T, C extends Collection<? super T>> Object toCollection(Flow flow, C c, Continuation continuation) {
        return FlowKt__CollectionKt.toCollection(flow, c, continuation);
    }

    public static final <T> Object toList(Flow flow, List<T> list, Continuation continuation) {
        return FlowKt__CollectionKt.toList(flow, list, continuation);
    }

    public static final <T> Object toSet(Flow flow, Set<T> set, Continuation continuation) {
        return FlowKt__CollectionKt.toSet(flow, set, continuation);
    }

    public static final <T, R> Flow transform(Flow flow, Function3 function3) {
        return FlowKt__EmittersKt.transform(flow, function3);
    }

    public static final <T, R> Flow transformLatest(Flow flow, Function3 function3) {
        return FlowKt__MergeKt.transformLatest(flow, function3);
    }

    public static final <T, R> Flow transformWhile(Flow flow, Function3 function3) {
        return FlowKt__LimitKt.transformWhile(flow, function3);
    }

    public static final <T, R> Flow unsafeTransform(Flow flow, Function3 function3) {
        return FlowKt__EmittersKt.unsafeTransform(flow, function3);
    }

    public static final <T> Flow withIndex(Flow flow) {
        return FlowKt__TransformKt.withIndex(flow);
    }

    public static final <T1, T2, R> Flow zip(Flow flow, Flow flow2, Function3 function3) {
        return FlowKt__ZipKt.zip(flow, flow2, function3);
    }

    @Deprecated
    public static final <T> void subscribe(Flow flow, Function2 function2) {
        FlowKt__MigrationKt.subscribe(flow, function2);
    }

    public static final <T> Flow asFlow(Iterator<? extends T> it) {
        return FlowKt__BuildersKt.asFlow(it);
    }

    public static final <T1, T2, T3, R> Flow combine(Flow flow, Flow flow2, Flow flow3, Function4 function4) {
        return FlowKt__ZipKt.combine(flow, flow2, flow3, function4);
    }

    @Deprecated
    public static final <T1, T2, T3, R> Flow combineLatest(Flow flow, Flow flow2, Flow flow3, Function4 function4) {
        return FlowKt__MigrationKt.combineLatest(flow, flow2, flow3, function4);
    }

    public static final <T1, T2, T3, R> Flow combineTransform(Flow flow, Flow flow2, Flow flow3, Function5 function5) {
        return FlowKt__ZipKt.combineTransform(flow, flow2, flow3, function5);
    }

    @Deprecated
    public static final <T> Flow concatWith(Flow flow, Flow flow2) {
        return FlowKt__MigrationKt.concatWith(flow, flow2);
    }

    public static final <T> Object count(Flow flow, Function2 function2, Continuation continuation) {
        return FlowKt__CountKt.count(flow, function2, continuation);
    }

    public static final <T> Flow debounce(Flow flow, Function1 function1) {
        return FlowKt__DelayKt.debounce(flow, function1);
    }

    public static final <T> Flow distinctUntilChanged(Flow flow, Function2 function2) {
        return FlowKt__DistinctKt.distinctUntilChanged(flow, function2);
    }

    public static final <T> Object emitAll(FlowCollector flowCollector, Flow flow, Continuation continuation) {
        return FlowKt__CollectKt.emitAll(flowCollector, flow, continuation);
    }

    public static final <T> Object first(Flow flow, Function2 function2, Continuation continuation) {
        return FlowKt__ReduceKt.first(flow, function2, continuation);
    }

    public static final <T> Object firstOrNull(Flow flow, Function2 function2, Continuation continuation) {
        return FlowKt__ReduceKt.firstOrNull(flow, function2, continuation);
    }

    public static final <T> Flow flowOf(T... tArr) {
        return FlowKt__BuildersKt.flowOf((Object[]) tArr);
    }

    @Deprecated
    public static final <T> Flow merge(Flow flow) {
        return FlowKt__MigrationKt.merge(flow);
    }

    @Deprecated
    public static final <T> Flow onErrorReturn(Flow flow, T t, Function1 function1) {
        return FlowKt__MigrationKt.onErrorReturn(flow, t, function1);
    }

    @Deprecated
    public static final <T> Flow publish(Flow flow, int i) {
        return FlowKt__MigrationKt.publish(flow, i);
    }

    @Deprecated
    public static final <T> Flow replay(Flow flow, int i) {
        return FlowKt__MigrationKt.replay(flow, i);
    }

    @Deprecated
    public static final <T> Flow startWith(Flow flow, Flow flow2) {
        return FlowKt__MigrationKt.startWith(flow, flow2);
    }

    public static final <T> StateFlow stateIn(Flow flow, CoroutineScope coroutineScope, SharingStarted sharingStarted, T t) {
        return FlowKt__ShareKt.stateIn(flow, coroutineScope, sharingStarted, t);
    }

    @Deprecated
    public static final <T> void subscribe(Flow flow, Function2 function2, Function2 function22) {
        FlowKt__MigrationKt.subscribe(flow, function2, function22);
    }

    public static final <T> Flow asFlow(Function0 function0) {
        return FlowKt__BuildersKt.asFlow(function0);
    }

    public static final <T1, T2, T3, T4, R> Flow combine(Flow flow, Flow flow2, Flow flow3, Flow flow4, Function5 function5) {
        return FlowKt__ZipKt.combine(flow, flow2, flow3, flow4, function5);
    }

    @Deprecated
    public static final <T1, T2, T3, T4, R> Flow combineLatest(Flow flow, Flow flow2, Flow flow3, Flow flow4, Function5 function5) {
        return FlowKt__MigrationKt.combineLatest(flow, flow2, flow3, flow4, function5);
    }

    public static final <T1, T2, T3, T4, R> Flow combineTransform(Flow flow, Flow flow2, Flow flow3, Flow flow4, Function6 function6) {
        return FlowKt__ZipKt.combineTransform(flow, flow2, flow3, flow4, function6);
    }

    public static final <T> Flow merge(Flow... flowArr) {
        return FlowKt__MergeKt.merge(flowArr);
    }

    public static final <T> Flow asFlow(Function1 function1) {
        return FlowKt__BuildersKt.asFlow(function1);
    }

    public static final <T1, T2, T3, T4, T5, R> Flow combine(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Function6 function6) {
        return FlowKt__ZipKt.combine(flow, flow2, flow3, flow4, flow5, function6);
    }

    @Deprecated
    public static final <T1, T2, T3, T4, T5, R> Flow combineLatest(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Function6 function6) {
        return FlowKt__MigrationKt.combineLatest(flow, flow2, flow3, flow4, flow5, function6);
    }

    public static final <T1, T2, T3, T4, T5, R> Flow combineTransform(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Function7 function7) {
        return FlowKt__ZipKt.combineTransform(flow, flow2, flow3, flow4, flow5, function7);
    }

    public static final Flow asFlow(IntRange intRange) {
        return FlowKt__BuildersKt.asFlow(intRange);
    }

    public static final Flow asFlow(LongRange longRange) {
        return FlowKt__BuildersKt.asFlow(longRange);
    }

    public static final <T> Flow asFlow(Sequence sequence) {
        return FlowKt__BuildersKt.asFlow(sequence);
    }

    public static final Flow asFlow(int[] iArr) {
        return FlowKt__BuildersKt.asFlow(iArr);
    }

    public static final Flow asFlow(long[] jArr) {
        return FlowKt__BuildersKt.asFlow(jArr);
    }

    public static final <T> Flow asFlow(T[] tArr) {
        return FlowKt__BuildersKt.asFlow(tArr);
    }
}
