package com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusMobileIconsViewModelExImpl$stackedSubscriptionIds$2$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;
    final /* synthetic */ OplusMobileIconsViewModelExImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusMobileIconsViewModelExImpl$stackedSubscriptionIds$2$1(OplusMobileIconsViewModelExImpl oplusMobileIconsViewModelExImpl, Continuation continuation) {
        super(4, continuation);
        this.this$0 = oplusMobileIconsViewModelExImpl;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        OplusMobileIconsViewModelExImpl$stackedSubscriptionIds$2$1 oplusMobileIconsViewModelExImpl$stackedSubscriptionIds$2$1 = new OplusMobileIconsViewModelExImpl$stackedSubscriptionIds$2$1(this.this$0, (Continuation) obj4);
        oplusMobileIconsViewModelExImpl$stackedSubscriptionIds$2$1.L$0 = (List) obj;
        oplusMobileIconsViewModelExImpl$stackedSubscriptionIds$2$1.L$1 = (Integer) obj2;
        oplusMobileIconsViewModelExImpl$stackedSubscriptionIds$2$1.L$2 = (Integer) obj3;
        return oplusMobileIconsViewModelExImpl$stackedSubscriptionIds$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        Integer num = (Integer) this.L$1;
        Integer num2 = (Integer) this.L$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        OplusMobileIconsViewModelExImpl oplusMobileIconsViewModelExImpl = this.this$0;
        int i = OplusMobileIconsViewModelExImpl.$r8$clinit;
        oplusMobileIconsViewModelExImpl.getClass();
        List listTake = CollectionsKt___CollectionsKt.take(list, 2);
        if (num2 != null && listTake.contains(num2)) {
            num = num2;
        } else if (num == null || !listTake.contains(num)) {
            num = (Integer) CollectionsKt___CollectionsKt.firstOrNull(listTake);
        }
        OplusMobileIconsViewModelExImpl$buildOrderedStackedIds$$inlined$sortedByDescending$1 oplusMobileIconsViewModelExImpl$buildOrderedStackedIds$$inlined$sortedByDescending$1 = new OplusMobileIconsViewModelExImpl$buildOrderedStackedIds$$inlined$sortedByDescending$1();
        oplusMobileIconsViewModelExImpl$buildOrderedStackedIds$$inlined$sortedByDescending$1.$primarySubId$inlined = num;
        VarHandle.storeStoreFence();
        return CollectionsKt___CollectionsKt.sortedWith(listTake, oplusMobileIconsViewModelExImpl$buildOrderedStackedIds$$inlined$sortedByDescending$1);
    }
}
