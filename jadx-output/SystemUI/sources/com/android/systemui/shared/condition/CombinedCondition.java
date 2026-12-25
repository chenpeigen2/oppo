package com.android.systemui.shared.condition;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CombinedCondition extends Condition {
    private final Lazy _startStrategy$delegate;
    private final Collection<Condition> conditions;
    public final int operand;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.condition.CombinedCondition$start$3, reason: invalid class name */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ CombinedCondition this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Boolean bool = (Boolean) obj;
            CombinedCondition combinedCondition = this.this$0;
            if (bool == null) {
                combinedCondition.clearCondition();
            } else {
                combinedCondition.updateCondition(bool.booleanValue());
            }
            return Unit.INSTANCE;
        }
    }

    /* renamed from: $r8$lambda$7TEX-xRBF2UrBHS-Kdv2IG69MNE, reason: not valid java name */
    public static int m6682$r8$lambda$7TEXxRBF2UrBHSKdv2IG69MNE(CombinedCondition combinedCondition) {
        Iterator<Condition> it = combinedCondition.conditions.iterator();
        int i = 2;
        while (it.hasNext()) {
            int startStrategy = it.next().getStartStrategy();
            if (startStrategy == 0) {
                return 0;
            }
            if (startStrategy == 1) {
                i = 1;
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CombinedCondition(CoroutineScope coroutineScope, Collection<? extends Condition> collection, int i) {
        super(coroutineScope, (Boolean) null, false);
        this.scope = coroutineScope;
        this.conditions = collection;
        this.operand = i;
        CombinedCondition$$ExternalSyntheticLambda0 combinedCondition$$ExternalSyntheticLambda0 = new CombinedCondition$$ExternalSyntheticLambda0();
        combinedCondition$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this._startStrategy$delegate = LazyKt__LazyJVMKt.lazy(combinedCondition$$ExternalSyntheticLambda0);
    }

    private final int get_startStrategy() {
        return ((Number) this._startStrategy$delegate.getValue()).intValue();
    }

    @Override // com.android.systemui.shared.condition.Condition
    public int getStartStrategy() {
        return get_startStrategy();
    }

    @Override // com.android.systemui.shared.condition.Condition
    public Object start(Continuation continuation) {
        Collection<Condition> collection = this.conditions;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : collection) {
            Boolean boolBoxBoolean = Boxing.boxBoolean(((Condition) obj).isOverridingCondition);
            Object arrayList = linkedHashMap.get(boolBoxBoolean);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(boolBoxBoolean, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        Flow flowTransformLatest = FlowKt.transformLatest(FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new CombinedCondition$lazilyEvaluate$1((Collection) linkedHashMap.getOrDefault(Boxing.boxBoolean(true), CollectionsKt__CollectionsKt.emptyList()), true, this, null))), new CombinedCondition$start$$inlined$flatMapLatest$1(null, this, linkedHashMap));
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = flowTransformLatest.collect(anonymousClass3, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    @Override // com.android.systemui.shared.condition.Condition
    public final void stop() {
    }
}
