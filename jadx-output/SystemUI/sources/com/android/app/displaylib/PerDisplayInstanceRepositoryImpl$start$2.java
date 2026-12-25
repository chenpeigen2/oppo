package com.android.app.displaylib;

import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class PerDisplayInstanceRepositoryImpl$start$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PerDisplayInstanceRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerDisplayInstanceRepositoryImpl$start$2(PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = perDisplayInstanceRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PerDisplayInstanceRepositoryImpl$start$2 perDisplayInstanceRepositoryImpl$start$2 = new PerDisplayInstanceRepositoryImpl$start$2(this.this$0, continuation);
        perDisplayInstanceRepositoryImpl$start$2.L$0 = obj;
        return perDisplayInstanceRepositoryImpl$start$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PerDisplayInstanceRepositoryImpl$start$2) create((Set) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Set set = (Set) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl = this.this$0;
            if (perDisplayInstanceRepositoryImpl.createInstanceEagerly) {
                this.L$0 = set;
                this.label = 1;
                if (PerDisplayInstanceRepositoryImpl.access$eagerlyCreateInstanceForDisplays(perDisplayInstanceRepositoryImpl, set, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        PerDisplayInstanceRepositoryImpl.access$removeInstances(this.this$0, SetsKt___SetsKt.minus(this.this$0.perDisplayInstances.keySet(), (Iterable) set));
        return Unit.INSTANCE;
    }
}
