package com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusMobileIconInteractorImpl$oplusDataConnected$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        OplusMobileIconInteractorImpl$oplusDataConnected$1 oplusMobileIconInteractorImpl$oplusDataConnected$1 = new OplusMobileIconInteractorImpl$oplusDataConnected$1(5, (Continuation) obj5);
        oplusMobileIconInteractorImpl$oplusDataConnected$1.Z$0 = zBooleanValue;
        oplusMobileIconInteractorImpl$oplusDataConnected$1.L$0 = (Integer) obj2;
        oplusMobileIconInteractorImpl$oplusDataConnected$1.Z$1 = zBooleanValue2;
        oplusMobileIconInteractorImpl$oplusDataConnected$1.L$1 = (SubscriptionModel) obj4;
        return oplusMobileIconInteractorImpl$oplusDataConnected$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r6.Z$0
            java.lang.Object r1 = r6.L$0
            java.lang.Integer r1 = (java.lang.Integer) r1
            boolean r2 = r6.Z$1
            java.lang.Object r3 = r6.L$1
            com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel r3 = (com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel) r3
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r6 = r6.label
            r4 = 0
            if (r6 != 0) goto L90
            kotlin.ResultKt.throwOnFailure(r7)
            if (r2 == 0) goto L1b
            r6 = r0
            goto L32
        L1b:
            if (r0 == 0) goto L31
            if (r3 == 0) goto L28
            int r6 = r3.getSubscriptionId()
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
            goto L29
        L28:
            r6 = r4
        L29:
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 == 0) goto L31
            r6 = 1
            goto L32
        L31:
            r6 = 0
        L32:
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r7 == 0) goto L8b
            java.lang.String r7 = "Statusbar"
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r7)
            if (r7 == 0) goto L8b
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r5 = "OplusMobileIconInteractorImpl-->"
            r7.<init>(r5)
            if (r3 == 0) goto L51
            int r3 = r3.getSubscriptionId()
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
        L51:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "oplusDataConnected dataConnected:"
            r3.<init>(r5)
            r3.append(r6)
            java.lang.String r5 = " subId:"
            r3.append(r5)
            r3.append(r4)
            java.lang.String r4 = " isDualSimOpen:"
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = " activeDataSubId:"
            r3.append(r2)
            r3.append(r1)
            java.lang.String r1 = " isDataConnected:"
            r3.append(r1)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            java.lang.String r0 = "SystemUi--Statusbar"
            android.util.Log.d(r0, r7)
        L8b:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            return r6
        L90:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractorImpl$oplusDataConnected$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
