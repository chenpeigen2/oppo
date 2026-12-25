package com.oplus.deviceplugin.sdk;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class c extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ com.oplus.deviceplugin.sdk.data.a b;
    public final /* synthetic */ SysUiPluginService c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(com.oplus.deviceplugin.sdk.data.a aVar, SysUiPluginService sysUiPluginService, Continuation continuation) {
        super(2, continuation);
        this.b = aVar;
        this.c = sysUiPluginService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new c(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x008c, code lost:
    
        if (r8.a(r1, r3) != r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.a
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2c
            if (r1 == r5) goto L28
            if (r1 == r4) goto L24
            if (r1 == r3) goto L20
            if (r1 != r2) goto L19
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8f
        L19:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L20:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L77
        L24:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5f
        L28:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L47
        L2c:
            kotlin.ResultKt.throwOnFailure(r8)
            com.oplus.deviceplugin.sdk.data.a r8 = r7.b
            java.lang.String r1 = "qs_device_space"
            android.net.Uri r1 = android.provider.Settings.Secure.getUriFor(r1)
            com.oplus.deviceplugin.sdk.SysUiPluginService r6 = r7.c
            com.oplus.deviceplugin.sdk.e r6 = com.oplus.deviceplugin.sdk.SysUiPluginService.access$getSubscriptionObserver$p(r6)
            r7.a = r5
            kotlin.Unit r8 = r8.a(r1, r6)
            if (r8 != r0) goto L47
            goto L8e
        L47:
            com.oplus.deviceplugin.sdk.data.a r8 = r7.b
            java.lang.String r1 = "qs_separate_device_space"
            android.net.Uri r1 = android.provider.Settings.Secure.getUriFor(r1)
            com.oplus.deviceplugin.sdk.SysUiPluginService r5 = r7.c
            com.oplus.deviceplugin.sdk.e r5 = com.oplus.deviceplugin.sdk.SysUiPluginService.access$getSubscriptionObserver$p(r5)
            r7.a = r4
            kotlin.Unit r8 = r8.a(r1, r5)
            if (r8 != r0) goto L5f
            goto L8e
        L5f:
            com.oplus.deviceplugin.sdk.data.a r8 = r7.b
            java.lang.String r1 = "qs_device_space_first_open"
            android.net.Uri r1 = android.provider.Settings.Secure.getUriFor(r1)
            com.oplus.deviceplugin.sdk.SysUiPluginService r4 = r7.c
            com.oplus.deviceplugin.sdk.e r4 = com.oplus.deviceplugin.sdk.SysUiPluginService.access$getSubscriptionObserver$p(r4)
            r7.a = r3
            kotlin.Unit r8 = r8.a(r1, r4)
            if (r8 != r0) goto L77
            goto L8e
        L77:
            com.oplus.deviceplugin.sdk.data.a r8 = r7.b
            java.lang.String r1 = "separate_noti_and_qs_enable"
            android.net.Uri r1 = android.provider.Settings.System.getUriFor(r1)
            com.oplus.deviceplugin.sdk.SysUiPluginService r3 = r7.c
            com.oplus.deviceplugin.sdk.e r3 = com.oplus.deviceplugin.sdk.SysUiPluginService.access$getSubscriptionObserver$p(r3)
            r7.a = r2
            kotlin.Unit r7 = r8.a(r1, r3)
            if (r7 != r0) goto L8f
        L8e:
            return r0
        L8f:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
