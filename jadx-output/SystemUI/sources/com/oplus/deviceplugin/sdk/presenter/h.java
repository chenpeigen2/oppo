package com.oplus.deviceplugin.sdk.presenter;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class h extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ l b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar, Continuation continuation) {
        super(2, continuation);
        this.b = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new h(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        if (r4 == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Throwable {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r5)
            goto L5a
        L12:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L19:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L31
        L1d:
            kotlin.ResultKt.throwOnFailure(r5)
            com.oplus.deviceplugin.sdk.presenter.l r5 = r4.b
            com.oplus.deviceplugin.sdk.port.a r1 = r5.c
            com.oplus.deviceplugin.sdk.presenter.d r5 = r5.m
            r4.a = r3
            com.oplus.deviceplugin.sdk.data.a r1 = (com.oplus.deviceplugin.sdk.data.a) r1
            kotlin.Unit r5 = r1.a(r5)
            if (r5 != r0) goto L31
            goto L59
        L31:
            com.oplus.deviceplugin.sdk.presenter.l r5 = r4.b
            r4.a = r2
            com.oplus.deviceplugin.sdk.port.a r4 = r5.c
            android.net.Uri r1 = com.oplus.deviceplugin.sdk.constants.a.a
            int r5 = r5.i
            android.os.Bundle r5 = com.oplus.deviceplugin.sdk.utils.PluginUtils.buildDefaultBundle(r5)
            java.lang.String r2 = "panel_oaf_keepalive"
            r5.putBoolean(r2, r3)
            com.oplus.deviceplugin.sdk.data.a r4 = (com.oplus.deviceplugin.sdk.data.a) r4
            java.lang.String r2 = "panel_state"
            java.lang.String r3 = "panel_pause"
            android.os.Bundle r4 = r4.a(r1, r2, r3, r5)
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r5) goto L55
            goto L57
        L55:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L57:
            if (r4 != r0) goto L5a
        L59:
            return r0
        L5a:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.presenter.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
