package com.oplus.systemui.statusbar.pipeline.wifi.ui.viewmodel;

import com.oplus.systemui.statusbar.pipeline.wifi.shared.OplusWifiModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusWifiViewModel$wifiLeftResId$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ OplusWifiViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWifiViewModel$wifiLeftResId$1(OplusWifiViewModel oplusWifiViewModel, Continuation continuation) {
        super(4, continuation);
        this.this$0 = oplusWifiViewModel;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        OplusWifiViewModel$wifiLeftResId$1 oplusWifiViewModel$wifiLeftResId$1 = new OplusWifiViewModel$wifiLeftResId$1(this.this$0, (Continuation) obj4);
        oplusWifiViewModel$wifiLeftResId$1.L$0 = (OplusWifiModel) obj;
        oplusWifiViewModel$wifiLeftResId$1.Z$0 = zBooleanValue;
        oplusWifiViewModel$wifiLeftResId$1.Z$1 = zBooleanValue2;
        return oplusWifiViewModel$wifiLeftResId$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.L$0
            com.oplus.systemui.statusbar.pipeline.wifi.shared.OplusWifiModel r0 = (com.oplus.systemui.statusbar.pipeline.wifi.shared.OplusWifiModel) r0
            boolean r1 = r4.Z$0
            boolean r2 = r4.Z$1
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r4.label
            if (r3 != 0) goto L59
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r5 = r0.getWifiDouble()
            if (r5 == 0) goto L22
            com.oplus.systemui.statusbar.pipeline.wifi.data.OplusWifiIconSets r4 = com.oplus.systemui.statusbar.pipeline.wifi.data.OplusWifiIconSets.INSTANCE
            r5 = 2131236933(0x7f081845, float:1.8090102E38)
            int r4 = r4.mapWifiSmallIconRes(r5, r2)
            goto L54
        L22:
            r5 = 0
            if (r2 == 0) goto L27
        L25:
            r4 = r5
            goto L54
        L27:
            boolean r2 = r0.isPassPointAp
            if (r2 == 0) goto L32
            com.oplus.systemui.statusbar.pipeline.wifi.ui.viewmodel.OplusWifiViewModel r4 = r4.this$0
            int r4 = com.oplus.systemui.statusbar.pipeline.wifi.ui.viewmodel.OplusWifiViewModel.access$getPassPointIcon(r4)
            goto L54
        L32:
            if (r1 == 0) goto L47
            int r4 = r0.getWifiStandard()
            r2 = 6
            if (r4 != r2) goto L47
            boolean r4 = com.oplusos.systemui.common.feature.CustomizeFeatureOption.sIsSupportShowWifi6E
            if (r4 == 0) goto L43
            r4 = 2131236931(0x7f081843, float:1.8090098E38)
            goto L54
        L43:
            r4 = 2131236930(0x7f081842, float:1.8090096E38)
            goto L54
        L47:
            if (r1 == 0) goto L25
            int r4 = r0.getWifiStandard()
            r0 = 8
            if (r4 != r0) goto L25
            r4 = 2131236932(0x7f081844, float:1.80901E38)
        L54:
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
            return r4
        L59:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.pipeline.wifi.ui.viewmodel.OplusWifiViewModel$wifiLeftResId$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
