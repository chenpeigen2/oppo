package com.android.systemui.util.kotlin;

import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class Utils {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public final <A, B, R> StateFlow combineState(StateFlow stateFlow, StateFlow stateFlow2, CoroutineScope coroutineScope, SharingStarted sharingStarted, Function2 function2) {
            return kotlinx.coroutines.flow.FlowKt.stateIn(kotlinx.coroutines.flow.FlowKt.combine(stateFlow, stateFlow2, new Utils$Companion$combineState$1(function2, null)), coroutineScope, sharingStarted, function2.invoke(stateFlow.getValue(), stateFlow2.getValue()));
        }

        public final <A, B, C, D, E, F, G> Flow sample(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Flow flow6, Flow flow7) {
            Flow[] flowArr = {flow2, flow3, flow4, flow5, flow6, flow7};
            Utils$Companion$sample$$inlined$combine$1 utils$Companion$sample$$inlined$combine$1 = new Utils$Companion$sample$$inlined$combine$1(0);
            utils$Companion$sample$$inlined$combine$1.$flows$inlined = flowArr;
            VarHandle.storeStoreFence();
            return FlowKt.sample(flow, utils$Companion$sample$$inlined$combine$1, new Utils$Companion$sample$20(3, this, Companion.class, "toSeptuple", "toSeptuple(Ljava/lang/Object;Lcom/android/systemui/util/kotlin/Sextuple;)Lcom/android/systemui/util/kotlin/Septuple;", 4));
        }

        public final <A, B> Flow sampleFilter(Flow flow, Flow flow2, Function1 function1) {
            Flow flowSample = FlowKt.sample(flow, flow2, Utils$Companion$sampleFilter$3.INSTANCE);
            Utils$Companion$sampleFilter$$inlined$filter$1 utils$Companion$sampleFilter$$inlined$filter$1 = new Utils$Companion$sampleFilter$$inlined$filter$1();
            utils$Companion$sampleFilter$$inlined$filter$1.$this_unsafeTransform$inlined = flowSample;
            utils$Companion$sampleFilter$$inlined$filter$1.$predicate$inlined$1 = function1;
            VarHandle.storeStoreFence();
            Utils$Companion$sample$$inlined$combine$1 utils$Companion$sample$$inlined$combine$1 = new Utils$Companion$sample$$inlined$combine$1(1);
            utils$Companion$sample$$inlined$combine$1.$flows$inlined = utils$Companion$sampleFilter$$inlined$filter$1;
            VarHandle.storeStoreFence();
            return utils$Companion$sample$$inlined$combine$1;
        }

        public final <A, B, C, D> Quad toQuad(A a, Triple<? extends B, ? extends C, ? extends D> triple) {
            return new Quad(a, triple.getFirst(), triple.getSecond(), triple.getThird());
        }

        public final <A, B, C, D, E> Quint toQuint(A a, Quad quad) {
            return new Quint(a, quad.getFirst(), quad.getSecond(), quad.getThird(), quad.getFourth());
        }

        public final <A, B, C, D, E, F, G> Septuple toSeptuple(A a, Sextuple sextuple) {
            return new Septuple(a, sextuple.getFirst(), sextuple.getSecond(), sextuple.getThird(), sextuple.getFourth(), sextuple.getFifth(), sextuple.getSixth());
        }

        public final <A, B, C, D, E, F> Sextuple toSextuple(A a, Quint quint) {
            return new Sextuple(a, quint.getFirst(), quint.getSecond(), quint.getThird(), quint.getFourth(), quint.getFifth());
        }

        public final <A, B, C> Triple<A, B, C> toTriple(A a, Pair<? extends B, ? extends C> pair) {
            return new Triple<>(a, pair.getFirst(), pair.getSecond());
        }

        public final <A, B, C> Triple<A, B, C> toTriple(Pair<? extends A, ? extends B> pair, C c) {
            return new Triple<>(pair.getFirst(), pair.getSecond(), c);
        }

        public final <A, B, C, D> Quad toQuad(A a, B b, C c, D d) {
            return new Quad(a, b, c, d);
        }

        public final <A, B, C, D> Quad toQuad(Triple<? extends A, ? extends B, ? extends C> triple, D d) {
            return new Quad(triple.getFirst(), triple.getSecond(), triple.getThird(), d);
        }

        public final <A, B, C, D, E> Quint toQuint(A a, B b, C c, D d, E e) {
            return new Quint(a, b, c, d, e);
        }

        public final <A, B, C, D> Flow sample(Flow flow, Flow flow2, Flow flow3, Flow flow4) {
            return FlowKt.sample(flow, kotlinx.coroutines.flow.FlowKt.combine(flow2, flow3, flow4, Utils$Companion$sample$7.INSTANCE), new Utils$Companion$sample$8(3, this, Companion.class, "toQuad", "toQuad(Ljava/lang/Object;Lkotlin/Triple;)Lcom/android/systemui/util/kotlin/Quad;", 4));
        }

        public final <A, B, C, D, E> Flow sample(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5) {
            return FlowKt.sample(flow, kotlinx.coroutines.flow.FlowKt.combine(flow2, flow3, flow4, flow5, Utils$Companion$sample$11.INSTANCE), new Utils$Companion$sample$12(3, this, Companion.class, "toQuint", "toQuint(Ljava/lang/Object;Lcom/android/systemui/util/kotlin/Quad;)Lcom/android/systemui/util/kotlin/Quint;", 4));
        }

        public final <A, B, C, D, E, F> Flow sample(Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, Flow flow6) {
            return FlowKt.sample(flow, kotlinx.coroutines.flow.FlowKt.combine(flow2, flow3, flow4, flow5, flow6, Utils$Companion$sample$15.INSTANCE), new Utils$Companion$sample$16(3, this, Companion.class, "toSextuple", "toSextuple(Ljava/lang/Object;Lcom/android/systemui/util/kotlin/Quint;)Lcom/android/systemui/util/kotlin/Sextuple;", 4));
        }

        public final <A, B, C> Flow sample(Flow flow, Flow flow2, Flow flow3) {
            return FlowKt.sample(flow, kotlinx.coroutines.flow.FlowKt.combine(flow2, flow3, Utils$Companion$sample$3.INSTANCE), new Utils$Companion$sample$4(3, this, Companion.class, "toTriple", "toTriple(Ljava/lang/Object;Lkotlin/Pair;)Lkotlin/Triple;", 4));
        }
    }
}
