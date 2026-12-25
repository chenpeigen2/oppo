package com.android.systemui.bouncer.domain.interactor;

import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BouncerInteractor$authenticate$authResult$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<Object> $input;
    final /* synthetic */ boolean $tryAutoConfirm;
    int label;
    final /* synthetic */ BouncerInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BouncerInteractor$authenticate$authResult$1(BouncerInteractor bouncerInteractor, List list, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bouncerInteractor;
        this.$input = list;
        this.$tryAutoConfirm = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BouncerInteractor$authenticate$authResult$1(this.this$0, this.$input, this.$tryAutoConfirm, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BouncerInteractor$authenticate$authResult$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        AuthenticationInteractor authenticationInteractor = this.this$0.authenticationInteractor;
        List<? extends Object> list = this.$input;
        boolean z = this.$tryAutoConfirm;
        this.label = 1;
        Object objAuthenticate = authenticationInteractor.authenticate(list, z, this);
        return objAuthenticate == coroutine_suspended ? coroutine_suspended : objAuthenticate;
    }
}
