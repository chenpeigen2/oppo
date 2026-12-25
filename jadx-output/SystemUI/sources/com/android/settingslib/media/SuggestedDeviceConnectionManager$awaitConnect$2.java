package com.android.settingslib.media;

import android.media.RoutingChangeInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class SuggestedDeviceConnectionManager$awaitConnect$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ RoutingChangeInfo $routingChangeInfo;
    final /* synthetic */ SuggestedDeviceState $suggestedDeviceState;
    int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SuggestedDeviceConnectionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestedDeviceConnectionManager$awaitConnect$2(SuggestedDeviceState suggestedDeviceState, SuggestedDeviceConnectionManager suggestedDeviceConnectionManager, RoutingChangeInfo routingChangeInfo, Continuation continuation) {
        super(2, continuation);
        this.$suggestedDeviceState = suggestedDeviceState;
        this.this$0 = suggestedDeviceConnectionManager;
        this.$routingChangeInfo = routingChangeInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SuggestedDeviceConnectionManager$awaitConnect$2 suggestedDeviceConnectionManager$awaitConnect$2 = new SuggestedDeviceConnectionManager$awaitConnect$2(this.$suggestedDeviceState, this.this$0, this.$routingChangeInfo, continuation);
        suggestedDeviceConnectionManager$awaitConnect$2.L$0 = obj;
        return suggestedDeviceConnectionManager$awaitConnect$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SuggestedDeviceConnectionManager$awaitConnect$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            r11 = this;
            java.lang.String r0 = "Connecting to device. id = "
            java.lang.String r1 = "Failed to find a device to connect to. routeId = "
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r11.label
            r4 = 0
            r5 = 0
            r6 = 2
            r7 = 1
            if (r3 == 0) goto L32
            if (r3 == r7) goto L24
            if (r3 != r6) goto L1e
            int r5 = r11.I$0
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L1b
            goto Lbc
        L1b:
            r12 = move-exception
            goto Lc0
        L1e:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            return r4
        L24:
            int r7 = r11.I$0
            java.lang.Object r3 = r11.L$0
            java.lang.String r3 = (java.lang.String) r3
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L2e
            goto L72
        L2e:
            r12 = move-exception
            r5 = r7
            goto Lc0
        L32:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.L$0
            kotlinx.coroutines.CoroutineScope r12 = (kotlinx.coroutines.CoroutineScope) r12
            com.android.settingslib.media.SuggestedDeviceState r3 = r11.$suggestedDeviceState     // Catch: java.lang.Throwable -> L1b
            android.media.SuggestedDeviceInfo r3 = r3.getSuggestedDeviceInfo()     // Catch: java.lang.Throwable -> L1b
            java.lang.String r3 = r3.getRouteId()     // Catch: java.lang.Throwable -> L1b
            com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnect$2$deviceDiscoveryResult$1 r8 = new com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnect$2$deviceDiscoveryResult$1     // Catch: java.lang.Throwable -> L1b
            com.android.settingslib.media.SuggestedDeviceConnectionManager r9 = r11.this$0     // Catch: java.lang.Throwable -> L1b
            r8.<init>(r9, r3, r4)     // Catch: java.lang.Throwable -> L1b
            r9 = 3
            kotlinx.coroutines.Deferred r12 = kotlinx.coroutines.BuildersKt.async$default(r12, r4, r9, r8)     // Catch: java.lang.Throwable -> L1b
            com.android.settingslib.media.SuggestedDeviceConnectionManager r8 = r11.this$0     // Catch: java.lang.Throwable -> L1b
            com.android.settingslib.media.LocalMediaManager r8 = com.android.settingslib.media.SuggestedDeviceConnectionManager.access$getLocalMediaManager$p(r8)     // Catch: java.lang.Throwable -> L1b
            com.android.settingslib.media.InfoMediaManager r8 = r8.mInfoMediaManager     // Catch: java.lang.Throwable -> L1b
            r8.getClass()     // Catch: java.lang.Throwable -> L1b
            java.lang.String r9 = "InfoMediaManager"
            java.lang.String r10 = "startScan()"
            android.util.Log.i(r9, r10)     // Catch: java.lang.Throwable -> L1b
            r8.startScanOnRouter()     // Catch: java.lang.Throwable -> L1b
            r11.L$0 = r3     // Catch: java.lang.Throwable -> L2e
            r11.I$0 = r7     // Catch: java.lang.Throwable -> L2e
            r11.label = r7     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r12 = r12.await(r11)     // Catch: java.lang.Throwable -> L2e
            if (r12 != r2) goto L72
            goto Lba
        L72:
            com.android.settingslib.media.MediaDevice r12 = (com.android.settingslib.media.MediaDevice) r12     // Catch: java.lang.Throwable -> L2e
            java.lang.String r8 = "SuggestedDeviceConnectionManager"
            if (r12 != 0) goto L97
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r12.<init>(r1)     // Catch: java.lang.Throwable -> L2e
            r12.append(r3)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> L2e
            android.util.Log.w(r8, r12)     // Catch: java.lang.Throwable -> L2e
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)     // Catch: java.lang.Throwable -> L2e
            if (r7 == 0) goto L96
        L8d:
            com.android.settingslib.media.SuggestedDeviceConnectionManager r11 = r11.this$0
            com.android.settingslib.media.LocalMediaManager r11 = com.android.settingslib.media.SuggestedDeviceConnectionManager.access$getLocalMediaManager$p(r11)
            r11.stopScan()
        L96:
            return r12
        L97:
            java.lang.String r1 = r12.getId()     // Catch: java.lang.Throwable -> L2e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L2e
            r3.append(r1)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L2e
            android.util.Log.i(r8, r0)     // Catch: java.lang.Throwable -> L2e
            com.android.settingslib.media.SuggestedDeviceConnectionManager r0 = r11.this$0     // Catch: java.lang.Throwable -> L2e
            android.media.RoutingChangeInfo r1 = r11.$routingChangeInfo     // Catch: java.lang.Throwable -> L2e
            r11.L$0 = r4     // Catch: java.lang.Throwable -> L2e
            r11.I$0 = r7     // Catch: java.lang.Throwable -> L2e
            r11.label = r6     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r12 = com.android.settingslib.media.SuggestedDeviceConnectionManager.access$awaitConnectToDevice(r0, r12, r1, r11)     // Catch: java.lang.Throwable -> L2e
            if (r12 != r2) goto Lbb
        Lba:
            return r2
        Lbb:
            r5 = r7
        Lbc:
            if (r5 == 0) goto Lbf
            goto L8d
        Lbf:
            return r12
        Lc0:
            if (r5 == 0) goto Lcb
            com.android.settingslib.media.SuggestedDeviceConnectionManager r11 = r11.this$0
            com.android.settingslib.media.LocalMediaManager r11 = com.android.settingslib.media.SuggestedDeviceConnectionManager.access$getLocalMediaManager$p(r11)
            r11.stopScan()
        Lcb:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnect$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
