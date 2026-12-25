package com.android.systemui.statusbar.policy.vpn.data.repository.impl;

import com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VpnRepositoryImpl$internalState$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VpnRepositoryImpl$internalState$2 vpnRepositoryImpl$internalState$2 = new VpnRepositoryImpl$internalState$2(3, (Continuation) obj3);
        vpnRepositoryImpl$internalState$2.L$0 = (VpnRepositoryImpl.VpnInternalState) obj;
        vpnRepositoryImpl$internalState$2.L$1 = (Function1) obj2;
        return vpnRepositoryImpl$internalState$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VpnRepositoryImpl.VpnInternalState vpnInternalState = (VpnRepositoryImpl.VpnInternalState) this.L$0;
        Function1 function1 = (Function1) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return function1.invoke(vpnInternalState);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
