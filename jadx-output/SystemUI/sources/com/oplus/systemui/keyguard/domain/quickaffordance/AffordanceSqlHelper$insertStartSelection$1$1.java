package com.oplus.systemui.keyguard.domain.quickaffordance;

import com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class AffordanceSqlHelper$insertStartSelection$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $affordanceId;
    int label;
    final /* synthetic */ AffordanceSqlHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AffordanceSqlHelper$insertStartSelection$1$1(AffordanceSqlHelper affordanceSqlHelper, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = affordanceSqlHelper;
        this.$affordanceId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AffordanceSqlHelper$insertStartSelection$1$1(this.this$0, this.$affordanceId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AffordanceSqlHelper$insertStartSelection$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        OplusKeyguardQuickAffordanceInteractorEx interactor = this.this$0.getInteractor();
        String str = this.$affordanceId;
        this.label = 1;
        Object objSelect = interactor.select("bottom_start", str, this);
        return objSelect == coroutine_suspended ? coroutine_suspended : objSelect;
    }
}
