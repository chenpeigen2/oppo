package com.android.systemui.common.domain.interactor;

import android.os.UserHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PackageChangeInteractor$packageChanged$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ String $packageName$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ PackageChangeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageChangeInteractor$packageChanged$$inlined$flatMapLatest$1(Continuation continuation, PackageChangeInteractor packageChangeInteractor, String str) {
        super(3, continuation);
        this.this$0 = packageChangeInteractor;
        this.$packageName$inlined = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PackageChangeInteractor$packageChanged$$inlined$flatMapLatest$1 packageChangeInteractor$packageChanged$$inlined$flatMapLatest$1 = new PackageChangeInteractor$packageChanged$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$packageName$inlined);
        packageChangeInteractor$packageChanged$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        packageChangeInteractor$packageChanged$$inlined$flatMapLatest$1.L$1 = obj2;
        return packageChangeInteractor$packageChanged$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PackageChangeInteractor$packageChangedInternal$$inlined$filter$1 packageChangeInteractor$packageChangedInternal$$inlined$filter$1PackageChangedInternal = this.this$0.packageChangedInternal(UserHandle.of(((Number) obj2).intValue()), this.$packageName$inlined);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, packageChangeInteractor$packageChangedInternal$$inlined$filter$1PackageChangedInternal, this) == coroutine_suspended) {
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
