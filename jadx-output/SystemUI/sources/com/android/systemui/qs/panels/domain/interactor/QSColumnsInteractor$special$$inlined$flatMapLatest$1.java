package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.repository.QSColumnsRepository;
import com.android.systemui.shade.shared.model.ShadeMode;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSColumnsInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ QSColumnsRepository $repo$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSColumnsInteractor$special$$inlined$flatMapLatest$1(Continuation continuation, QSColumnsRepository qSColumnsRepository) {
        super(3, continuation);
        this.$repo$inlined = qSColumnsRepository;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        QSColumnsInteractor$special$$inlined$flatMapLatest$1 qSColumnsInteractor$special$$inlined$flatMapLatest$1 = new QSColumnsInteractor$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$repo$inlined);
        qSColumnsInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        qSColumnsInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return qSColumnsInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow columns;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ShadeMode shadeMode = (ShadeMode) obj2;
            if (Intrinsics.areEqual(shadeMode, ShadeMode.Dual.INSTANCE)) {
                columns = this.$repo$inlined.getDualShadeColumns();
            } else if (Intrinsics.areEqual(shadeMode, ShadeMode.Split.INSTANCE)) {
                columns = this.$repo$inlined.getSplitShadeColumns();
            } else {
                if (!Intrinsics.areEqual(shadeMode, ShadeMode.Single.INSTANCE)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                columns = this.$repo$inlined.getColumns();
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, columns, this) == coroutine_suspended) {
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
