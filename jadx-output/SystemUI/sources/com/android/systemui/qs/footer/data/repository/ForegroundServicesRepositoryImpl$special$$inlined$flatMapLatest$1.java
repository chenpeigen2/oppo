package com.android.systemui.qs.footer.data.repository;

import com.android.systemui.qs.FgsManagerController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ForegroundServicesRepositoryImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ FgsManagerController $fgsManagerController$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ForegroundServicesRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForegroundServicesRepositoryImpl$special$$inlined$flatMapLatest$1(Continuation continuation, ForegroundServicesRepositoryImpl foregroundServicesRepositoryImpl, FgsManagerController fgsManagerController) {
        super(3, continuation);
        this.this$0 = foregroundServicesRepositoryImpl;
        this.$fgsManagerController$inlined = fgsManagerController;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ForegroundServicesRepositoryImpl$special$$inlined$flatMapLatest$1 foregroundServicesRepositoryImpl$special$$inlined$flatMapLatest$1 = new ForegroundServicesRepositoryImpl$special$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$fgsManagerController$inlined);
        foregroundServicesRepositoryImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        foregroundServicesRepositoryImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return foregroundServicesRepositoryImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowDistinctUntilChanged;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                Flow flowMerge = FlowKt.merge(this.this$0.getForegroundServicesCount(), FlowConflatedKt.conflatedCallbackFlow(new ForegroundServicesRepositoryImpl$hasNewChanges$1$dialogDismissedEvents$1(this.$fgsManagerController$inlined, null)));
                FgsManagerController fgsManagerController = this.$fgsManagerController$inlined;
                ForegroundServicesRepositoryImpl$hasNewChanges$lambda$1$$inlined$map$1 foregroundServicesRepositoryImpl$hasNewChanges$lambda$1$$inlined$map$1 = new ForegroundServicesRepositoryImpl$hasNewChanges$lambda$1$$inlined$map$1();
                foregroundServicesRepositoryImpl$hasNewChanges$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = flowMerge;
                foregroundServicesRepositoryImpl$hasNewChanges$lambda$1$$inlined$map$1.$fgsManagerController$inlined = fgsManagerController;
                VarHandle.storeStoreFence();
                flowDistinctUntilChanged = FlowKt.distinctUntilChanged(foregroundServicesRepositoryImpl$hasNewChanges$lambda$1$$inlined$map$1);
            } else {
                flowDistinctUntilChanged = FlowKt.flowOf(Boxing.boxBoolean(false));
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowDistinctUntilChanged, this) == coroutine_suspended) {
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
