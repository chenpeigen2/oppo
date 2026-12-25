package com.android.systemui.shared.condition;

import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CombinedCondition$lazilyEvaluate$1$collectFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ProducerScope $$this$callbackFlow;
    final /* synthetic */ Collection<Condition> $conditions;
    final /* synthetic */ boolean $filterUnknown;
    final /* synthetic */ List<Flow> $flows;
    final /* synthetic */ int $index;
    final /* synthetic */ List<Job> $jobs;
    final /* synthetic */ List<Boolean> $values;
    int label;
    final /* synthetic */ CombinedCondition this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.condition.CombinedCondition$lazilyEvaluate$1$collectFlow$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ ProducerScope $$this$callbackFlow;
        public /* synthetic */ Collection $conditions;
        public /* synthetic */ boolean $filterUnknown;
        public /* synthetic */ List $flows;
        public /* synthetic */ int $index;
        public /* synthetic */ List $jobs;
        public /* synthetic */ List $values;
        public /* synthetic */ CombinedCondition this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Boolean bool = (Boolean) obj;
            List list = this.$values;
            int i = this.$index;
            list.set(i, bool);
            int i2 = this.this$0.operand;
            if (i2 != 0 ? i2 != 1 ? false : Intrinsics.areEqual(bool, Boolean.TRUE) : Intrinsics.areEqual(bool, Boolean.FALSE)) {
                this.$$this$callbackFlow.mo11133trySendJP2dKIU(bool);
                CombinedCondition$lazilyEvaluate$1.invokeSuspend$cancelAllExcept(this.$jobs, this.$conditions, this.$values, i);
            } else {
                int i3 = 0;
                List list2 = this.$flows;
                boolean z = this.$filterUnknown;
                List list3 = this.$values;
                ProducerScope producerScope = this.$$this$callbackFlow;
                CombinedCondition combinedCondition = this.this$0;
                List list4 = this.$jobs;
                Collection collection = this.$conditions;
                Iterator it = list4.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                        break;
                    }
                    if (((Job) it.next()) == null) {
                        break;
                    }
                    i3++;
                }
                CombinedCondition$lazilyEvaluate$1.invokeSuspend$collectFlow(list2, z, list3, producerScope, combinedCondition, list4, collection, i3);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinedCondition$lazilyEvaluate$1$collectFlow$1(List list, int i, List list2, CombinedCondition combinedCondition, ProducerScope producerScope, List list3, Collection collection, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$flows = list;
        this.$index = i;
        this.$values = list2;
        this.this$0 = combinedCondition;
        this.$$this$callbackFlow = producerScope;
        this.$jobs = list3;
        this.$conditions = collection;
        this.$filterUnknown = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CombinedCondition$lazilyEvaluate$1$collectFlow$1(this.$flows, this.$index, this.$values, this.this$0, this.$$this$callbackFlow, this.$jobs, this.$conditions, this.$filterUnknown, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CombinedCondition$lazilyEvaluate$1$collectFlow$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flow = this.$flows.get(this.$index);
            List<Boolean> list = this.$values;
            int i2 = this.$index;
            CombinedCondition combinedCondition = this.this$0;
            ProducerScope producerScope = this.$$this$callbackFlow;
            List<Job> list2 = this.$jobs;
            Collection<Condition> collection = this.$conditions;
            List<Flow> list3 = this.$flows;
            boolean z = this.$filterUnknown;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$values = list;
            anonymousClass1.$index = i2;
            anonymousClass1.this$0 = combinedCondition;
            anonymousClass1.$$this$callbackFlow = producerScope;
            anonymousClass1.$jobs = list2;
            anonymousClass1.$conditions = collection;
            anonymousClass1.$flows = list3;
            anonymousClass1.$filterUnknown = z;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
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
