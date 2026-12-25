package com.oplus.systemui.media.output;

import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputDiscoverPage$startScanningJob$1$1$1 implements FlowCollector {
    public /* synthetic */ long $startScanTime;
    public /* synthetic */ OplusMediaOutputDiscoverPage this$0;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.util.List r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            com.oplus.systemui.media.output.OplusMediaOutputDiscoverPage r0 = r10.this$0
            boolean r1 = r12 instanceof com.oplus.systemui.media.output.OplusMediaOutputDiscoverPage$startScanningJob$1$1$1$emit$1
            if (r1 == 0) goto L15
            r1 = r12
            com.oplus.systemui.media.output.OplusMediaOutputDiscoverPage$startScanningJob$1$1$1$emit$1 r1 = (com.oplus.systemui.media.output.OplusMediaOutputDiscoverPage$startScanningJob$1$1$1$emit$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.oplus.systemui.media.output.OplusMediaOutputDiscoverPage$startScanningJob$1$1$1$emit$1 r1 = new com.oplus.systemui.media.output.OplusMediaOutputDiscoverPage$startScanningJob$1$1$1$emit$1
            r1.<init>(r10, r12)
        L1a:
            java.lang.Object r12 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L3a
            if (r3 != r4) goto L34
            java.lang.Object r10 = r1.L$1
            com.oplus.systemui.media.output.data.BluetoothWrapper r10 = (com.oplus.systemui.media.output.data.BluetoothWrapper) r10
            java.lang.Object r10 = r1.L$0
            java.util.List r10 = (java.util.List) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L9c
        L34:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r5
        L3a:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull(r11)
            com.oplus.systemui.media.output.data.BluetoothWrapper r12 = (com.oplus.systemui.media.output.data.BluetoothWrapper) r12
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r3 == 0) goto L73
            java.lang.String r3 = "QuickSettings"
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r3)
            if (r3 == 0) goto L73
            if (r12 == 0) goto L58
            android.bluetooth.BluetoothDevice r3 = r12.getDevice()
            goto L59
        L58:
            r3 = r5
        L59:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "startScanningJob: scanning device: "
            r6.<init>(r7)
            r6.append(r3)
            java.lang.String r3 = r6.toString()
            java.lang.String r6 = "OplusMediaOutputDiscoverPage-->"
            java.lang.String r3 = r6.concat(r3)
            java.lang.String r6 = "SystemUi--QuickSettings"
            android.util.Log.d(r6, r3)
        L73:
            if (r12 == 0) goto Lc2
            long r6 = java.lang.System.currentTimeMillis()
            long r8 = r10.$startScanTime
            long r6 = r6 - r8
            r8 = 500(0x1f4, double:2.47E-321)
            long r8 = r8 - r6
            r6 = 0
            int r10 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r10 <= 0) goto L9c
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r1.L$0 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r1.L$1 = r10
            r1.J$0 = r8
            r1.label = r4
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r8, r1)
            if (r10 != r2) goto L9c
            return r2
        L9c:
            com.oplus.systemui.media.output.OplusMediaOutputShareDevicePage r10 = new com.oplus.systemui.media.output.OplusMediaOutputShareDevicePage
            android.content.Context r11 = r0.getContext()
            com.oplus.systemui.media.output.OplusMediaOutputPageController r12 = r0.getPageManager()
            com.oplus.systemui.media.output.data.OutputAudioSharingInteractor r1 = r0.getAudioSharingInteractor()
            r10.<init>(r11, r12, r1)
            com.oplus.systemui.media.output.OplusMediaOutputPageController r11 = r0.getPageManager()
            r11.switchPage(r10)
            kotlinx.coroutines.Job r10 = com.oplus.systemui.media.output.OplusMediaOutputDiscoverPage.access$getJob$p(r0)
            if (r10 == 0) goto Lbf
            kotlinx.coroutines.Job$Key r11 = kotlinx.coroutines.Job.Key
            r10.cancel(r5)
        Lbf:
            com.oplus.systemui.media.output.OplusMediaOutputDiscoverPage.access$setJob$p(r0)
        Lc2:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.output.OplusMediaOutputDiscoverPage$startScanningJob$1$1$1.emit(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
