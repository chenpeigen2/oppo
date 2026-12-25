package com.android.systemui.authentication.data.repository;

import android.content.IntentFilter;
import android.os.UserHandle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import java.lang.invoke.VarHandle;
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
/* loaded from: classes3.dex */
public final class AuthenticationRepositoryImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ BroadcastDispatcher $broadcastDispatcher$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationRepositoryImpl$special$$inlined$flatMapLatest$1(Continuation continuation, BroadcastDispatcher broadcastDispatcher) {
        super(3, continuation);
        this.$broadcastDispatcher$inlined = broadcastDispatcher;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AuthenticationRepositoryImpl$special$$inlined$flatMapLatest$1 authenticationRepositoryImpl$special$$inlined$flatMapLatest$1 = new AuthenticationRepositoryImpl$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$broadcastDispatcher$inlined);
        authenticationRepositoryImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        authenticationRepositoryImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return authenticationRepositoryImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iIntValue = ((Number) obj2).intValue();
            Flow flowOnStart = FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(this.$broadcastDispatcher$inlined, new IntentFilter("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED"), UserHandle.of(iIntValue), 0, (String) null, 12), new AuthenticationRepositoryImpl$authenticationMethod$2$1(2, null));
            AuthenticationRepositoryImpl$authenticationMethod$lambda$1$$inlined$map$1 authenticationRepositoryImpl$authenticationMethod$lambda$1$$inlined$map$1 = new AuthenticationRepositoryImpl$authenticationMethod$lambda$1$$inlined$map$1();
            authenticationRepositoryImpl$authenticationMethod$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
            authenticationRepositoryImpl$authenticationMethod$lambda$1$$inlined$map$1.$selectedUserId$inlined = iIntValue;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, authenticationRepositoryImpl$authenticationMethod$lambda$1$$inlined$map$1, this) == coroutine_suspended) {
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
