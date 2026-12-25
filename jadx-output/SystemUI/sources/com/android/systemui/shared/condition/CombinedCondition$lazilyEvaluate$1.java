package com.android.systemui.shared.condition;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CombinedCondition$lazilyEvaluate$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Collection<Condition> $conditions;
    final /* synthetic */ boolean $filterUnknown;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ CombinedCondition this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinedCondition$lazilyEvaluate$1(Collection collection, boolean z, CombinedCondition combinedCondition, Continuation continuation) {
        super(2, continuation);
        this.$conditions = collection;
        this.$filterUnknown = z;
        this.this$0 = combinedCondition;
    }

    public static final void invokeSuspend$cancelAllExcept(List list, Collection collection, List list2, int i) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 != i && (i == -1 || ((Condition) CollectionsKt___CollectionsKt.elementAt(collection, i2)).getStartStrategy() == 2)) {
                Job job = (Job) list.get(i2);
                if (job != null) {
                    Job.Key key = Job.Key;
                    job.cancel(null);
                }
                list.set(i2, null);
                list2.set(i2, null);
            }
        }
    }

    public static final void invokeSuspend$collectFlow(List list, boolean z, List list2, ProducerScope producerScope, CombinedCondition combinedCondition, List list3, Collection collection, int i) {
        if (!list.isEmpty() && i != -1) {
            list3.set(i, BuildersKt.launch$default(combinedCondition.scope, null, null, new CombinedCondition$lazilyEvaluate$1$collectFlow$1(list, i, list2, combinedCondition, producerScope, list3, collection, z, null), 3));
            return;
        }
        if (z) {
            list2 = CollectionsKt___CollectionsKt.filterNotNull(list2);
        }
        producerScope.mo11133trySendJP2dKIU(Evaluator.INSTANCE.evaluate$vendor__oplus__packages__apps__systemui__shared__android_common__SystemUISharedLib(list2, combinedCondition.operand));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CombinedCondition$lazilyEvaluate$1 combinedCondition$lazilyEvaluate$1 = new CombinedCondition$lazilyEvaluate$1(this.$conditions, this.$filterUnknown, this.this$0, continuation);
        combinedCondition$lazilyEvaluate$1.L$0 = obj;
        return combinedCondition$lazilyEvaluate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CombinedCondition$lazilyEvaluate$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int size = this.$conditions.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(null);
            }
            int size2 = this.$conditions.size();
            ArrayList arrayList2 = new ArrayList(size2);
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList2.add(null);
            }
            Collection<Condition> collection = this.$conditions;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                arrayList3.add(ConditionExtensionsKt.toFlow((Condition) it.next()));
            }
            Iterator<T> it2 = this.$conditions.iterator();
            int i4 = 0;
            int i5 = 0;
            while (it2.hasNext()) {
                int i6 = i4 + 1;
                if (((Condition) it2.next()).getStartStrategy() == 0) {
                    invokeSuspend$collectFlow(arrayList3, this.$filterUnknown, arrayList2, producerScope, this.this$0, arrayList, this.$conditions, i4);
                    i5 = 1;
                }
                i4 = i6;
            }
            if (i5 == 0) {
                invokeSuspend$collectFlow(arrayList3, this.$filterUnknown, arrayList2, producerScope, this.this$0, arrayList, this.$conditions, 0);
            }
            Collection<Condition> collection2 = this.$conditions;
            CombinedCondition$lazilyEvaluate$1$$ExternalSyntheticLambda0 combinedCondition$lazilyEvaluate$1$$ExternalSyntheticLambda0 = new CombinedCondition$lazilyEvaluate$1$$ExternalSyntheticLambda0();
            combinedCondition$lazilyEvaluate$1$$ExternalSyntheticLambda0.f$0 = arrayList;
            combinedCondition$lazilyEvaluate$1$$ExternalSyntheticLambda0.f$1 = collection2;
            combinedCondition$lazilyEvaluate$1$$ExternalSyntheticLambda0.f$2 = arrayList2;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
            this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(arrayList3);
            this.I$0 = i5;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, combinedCondition$lazilyEvaluate$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
