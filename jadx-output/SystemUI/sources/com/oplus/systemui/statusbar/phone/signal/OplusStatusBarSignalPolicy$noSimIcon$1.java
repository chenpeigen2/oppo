package com.oplus.systemui.statusbar.phone.signal;

import com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusStatusBarSignalPolicy$noSimIcon$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ OplusStatusBarSignalPolicy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusStatusBarSignalPolicy$noSimIcon$1(OplusStatusBarSignalPolicy oplusStatusBarSignalPolicy, Continuation continuation) {
        super(4, continuation);
        this.this$0 = oplusStatusBarSignalPolicy;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        OplusStatusBarSignalPolicy$noSimIcon$1 oplusStatusBarSignalPolicy$noSimIcon$1 = new OplusStatusBarSignalPolicy$noSimIcon$1(this.this$0, (Continuation) obj4);
        oplusStatusBarSignalPolicy$noSimIcon$1.L$0 = (SimStateModel) obj;
        oplusStatusBarSignalPolicy$noSimIcon$1.Z$0 = zBooleanValue;
        oplusStatusBarSignalPolicy$noSimIcon$1.Z$1 = zBooleanValue2;
        return oplusStatusBarSignalPolicy$noSimIcon$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel r0 = (com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel) r0
            boolean r1 = r7.Z$0
            boolean r2 = r7.Z$1
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r7.label
            r4 = 0
            if (r3 != 0) goto L9e
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r3 = "noSimIcon simState: "
            r8.<init>(r3)
            r8.append(r0)
            java.lang.String r3 = ", noSubs:"
            r8.append(r3)
            r8.append(r1)
            java.lang.String r3 = " isAirplaneMode:"
            r8.append(r3)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            r3 = 8
            java.lang.String r5 = "Statusbar"
            java.lang.String r6 = "OplusStatusBarSignalPolicy"
            com.oplusos.systemui.common.util.LogUtil.i$default(r5, r6, r8, r4, r3)
            r8 = 0
            if (r2 != 0) goto L96
            boolean r2 = com.oplusos.systemui.common.feature.CustomizeFeatureOption.sIsShowCtaNoSimView
            r3 = 2131236859(0x7f0817fb, float:1.8089952E38)
            if (r2 == 0) goto L5b
            boolean[] r7 = r0.getSimInserted()
            boolean r7 = r7[r8]
            if (r7 != 0) goto L4e
            r7 = r3
            goto L4f
        L4e:
            r7 = r8
        L4f:
            boolean[] r0 = r0.getSimInserted()
            r1 = 1
            boolean r0 = r0[r1]
            if (r0 != 0) goto L59
            goto L98
        L59:
            r3 = r8
            goto L98
        L5b:
            boolean r2 = r0.isNoSim()
            if (r2 == 0) goto L96
            if (r1 == 0) goto L96
            com.oplusos.systemui.common.feature.FeatureOption r1 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r1.getClass()
            boolean r1 = com.oplusos.systemui.common.feature.FeatureOption.isWifiOnly()
            if (r1 != 0) goto L96
            com.oplusos.systemui.common.feature.QSFeatureOption r1 = com.oplusos.systemui.common.feature.QSFeatureOption.INSTANCE
            com.oplus.systemui.statusbar.phone.signal.OplusStatusBarSignalPolicy r7 = r7.this$0
            android.content.Context r7 = com.oplus.systemui.statusbar.phone.signal.OplusStatusBarSignalPolicy.access$getContext$p(r7)
            boolean r7 = r1.isVirtualCommConsumerDevice(r7)
            if (r7 != 0) goto L96
            boolean r7 = r0.isAnySimInserted()
            if (r7 == 0) goto L92
            boolean r7 = com.oplusos.systemui.common.feature.CustomizeFeatureOption.sIsTmoSignalViewLayout
            if (r7 != 0) goto L8f
            boolean r7 = com.oplusos.systemui.common.feature.CustomizeFeatureOption.sIsSprintSignalViewLayout
            if (r7 == 0) goto L8b
            goto L8f
        L8b:
            r3 = 2131236838(0x7f0817e6, float:1.808991E38)
            goto L92
        L8f:
            r3 = 2131237048(0x7f0818b8, float:1.8090335E38)
        L92:
            r7 = r8
            r8 = r3
        L94:
            r3 = r7
            goto L98
        L96:
            r7 = r8
            goto L94
        L98:
            com.oplus.systemui.statusbar.phone.signal.OplusStatusBarSignalPolicy$NoSimIcon r0 = new com.oplus.systemui.statusbar.phone.signal.OplusStatusBarSignalPolicy$NoSimIcon
            r0.<init>(r8, r7, r3)
            return r0
        L9e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.signal.OplusStatusBarSignalPolicy$noSimIcon$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
