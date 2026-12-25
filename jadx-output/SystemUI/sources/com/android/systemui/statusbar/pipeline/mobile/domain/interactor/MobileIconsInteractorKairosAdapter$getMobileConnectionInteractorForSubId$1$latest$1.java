package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$latest$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $block;
    final /* synthetic */ int $subId;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$latest$1(int i, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.$subId = i;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$latest$1 mobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$latest$1 = new MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$latest$1(this.$subId, continuation, this.$block);
        mobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$latest$1.L$0 = obj;
        return mobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$latest$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$latest$1) create((Map) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flow;
        Map map = (Map) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) map.get(Boxing.boxInt(this.$subId));
        return (mobileIconInteractor == null || (flow = (Flow) this.$block.invoke(mobileIconInteractor)) == null) ? FlowKt.emptyFlow() : flow;
    }
}
