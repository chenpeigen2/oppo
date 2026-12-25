package com.android.systemui.statusbar.pipeline.shared.data.repository;

import android.net.NetworkCapabilities;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class ConnectivityRepositoryImpl$resolvedConnections$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ConnectivityRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectivityRepositoryImpl$resolvedConnections$1(ConnectivityRepositoryImpl connectivityRepositoryImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = connectivityRepositoryImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ConnectivityRepositoryImpl$resolvedConnections$1 connectivityRepositoryImpl$resolvedConnections$1 = new ConnectivityRepositoryImpl$resolvedConnections$1(this.this$0, (Continuation) obj3);
        connectivityRepositoryImpl$resolvedConnections$1.L$0 = (NetworkCapabilities) obj;
        connectivityRepositoryImpl$resolvedConnections$1.L$1 = (NetworkCapabilities) obj2;
        return connectivityRepositoryImpl$resolvedConnections$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NetworkCapabilities networkCapabilities = (NetworkCapabilities) this.L$0;
        NetworkCapabilities networkCapabilities2 = (NetworkCapabilities) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.getConnectionModel(networkCapabilities, networkCapabilities2);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
