package com.android.systemui.qs.tiles.impl.cell.domain.interactor;

import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MobileDataTileDataInteractor$mobileDescriptionFlow$lambda$2$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ MobileIconInteractor $it$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MobileDataTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileDataTileDataInteractor$mobileDescriptionFlow$lambda$2$$inlined$flatMapLatest$1(MobileDataTileDataInteractor mobileDataTileDataInteractor, MobileIconInteractor mobileIconInteractor, Continuation continuation) {
        super(3, continuation);
        this.$it$inlined = mobileIconInteractor;
        this.this$0 = mobileDataTileDataInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MobileIconInteractor mobileIconInteractor = this.$it$inlined;
        MobileDataTileDataInteractor$mobileDescriptionFlow$lambda$2$$inlined$flatMapLatest$1 mobileDataTileDataInteractor$mobileDescriptionFlow$lambda$2$$inlined$flatMapLatest$1 = new MobileDataTileDataInteractor$mobileDescriptionFlow$lambda$2$$inlined$flatMapLatest$1(this.this$0, mobileIconInteractor, (Continuation) obj3);
        mobileDataTileDataInteractor$mobileDescriptionFlow$lambda$2$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        mobileDataTileDataInteractor$mobileDescriptionFlow$lambda$2$$inlined$flatMapLatest$1.L$1 = obj2;
        return mobileDataTileDataInteractor$mobileDescriptionFlow$lambda$2$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowFlowOf = !((Boolean) obj2).booleanValue() ? FlowKt.flowOf((Object) null) : FlowKt.combine(this.$it$inlined.getNetworkName(), this.$it$inlined.getSignalLevelIcon(), this.this$0.mobileDataContentName, new MobileDataTileDataInteractor$mobileDescriptionFlow$1$1$1(this.this$0, null));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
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
