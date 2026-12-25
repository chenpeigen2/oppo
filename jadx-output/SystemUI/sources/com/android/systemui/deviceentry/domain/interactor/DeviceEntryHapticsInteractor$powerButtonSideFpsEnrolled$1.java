package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.biometrics.shared.model.FingerprintSensorType;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DeviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1 extends SuspendLambda implements Function4 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        DeviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1 deviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1 = new DeviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1(4, (Continuation) obj4);
        deviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1.L$0 = (FlowCollector) obj;
        deviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1.L$1 = (FingerprintSensorType) obj2;
        deviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1.Z$0 = zBooleanValue;
        return deviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        if (r0.emit(r8, r7) == r3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005f, code lost:
    
        if (r0.emit(r8, r7) == r3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        return r3;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r7.L$1
            com.android.systemui.biometrics.shared.model.FingerprintSensorType r1 = (com.android.systemui.biometrics.shared.model.FingerprintSensorType) r1
            boolean r2 = r7.Z$0
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r7.label
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L24
            if (r4 == r6) goto L20
            if (r4 != r5) goto L19
            goto L20
        L19:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L20:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L62
        L24:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.biometrics.shared.model.FingerprintSensorType r8 = com.android.systemui.biometrics.shared.model.FingerprintSensorType.POWER_BUTTON
            if (r1 != r8) goto L46
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r4
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r7.L$1 = r1
            r7.Z$0 = r2
            r7.label = r6
            java.lang.Object r7 = r0.emit(r8, r7)
            if (r7 != r3) goto L62
            goto L61
        L46:
            r8 = 0
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r4
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r7.L$1 = r1
            r7.Z$0 = r2
            r7.label = r5
            java.lang.Object r7 = r0.emit(r8, r7)
            if (r7 != r3) goto L62
        L61:
            return r3
        L62:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
