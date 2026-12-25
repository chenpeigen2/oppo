package com.android.systemui.display.domain.interactor;

import com.android.systemui.display.data.repository.DeviceStateRepository;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class RearDisplayStateInteractorImpl$state$1 extends SuspendLambda implements Function4 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    Object L$3;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        RearDisplayStateInteractorImpl$state$1 rearDisplayStateInteractorImpl$state$1 = new RearDisplayStateInteractorImpl$state$1(4, (Continuation) obj4);
        rearDisplayStateInteractorImpl$state$1.L$0 = (FlowCollector) obj;
        rearDisplayStateInteractorImpl$state$1.L$1 = (DeviceStateRepository.DeviceState) obj2;
        rearDisplayStateInteractorImpl$state$1.L$2 = (Set) obj3;
        return rearDisplayStateInteractorImpl$state$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (r0.emit(r10, r9) == r3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0098, code lost:
    
        if (r0.emit(r10, r9) == r3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009a, code lost:
    
        return r3;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r9.L$1
            com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r1 = (com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState) r1
            java.lang.Object r2 = r9.L$2
            java.util.Set r2 = (java.util.Set) r2
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r9.label
            r5 = 0
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L2a
            if (r4 == r7) goto L22
            if (r4 != r6) goto L1c
            goto L22
        L1c:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r5
        L22:
            java.lang.Object r9 = r9.L$3
            android.view.Display r9 = (android.view.Display) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L9b
        L2a:
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r2
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
        L34:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto L4a
            java.lang.Object r4 = r10.next()
            r8 = r4
            android.view.Display r8 = (android.view.Display) r8
            int r8 = r8.getFlags()
            r8 = r8 & 8192(0x2000, float:1.148E-41)
            if (r8 == 0) goto L34
            r5 = r4
        L4a:
            android.view.Display r5 = (android.view.Display) r5
            com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r10 = com.android.systemui.display.data.repository.DeviceStateRepository.DeviceState.REAR_DISPLAY_OUTER_DEFAULT
            if (r1 == r10) goto L73
            com.android.systemui.display.domain.interactor.RearDisplayStateInteractor$State$Disabled r10 = com.android.systemui.display.domain.interactor.RearDisplayStateInteractor.State.Disabled.INSTANCE
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r9.L$0 = r4
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r9.L$1 = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r9.L$2 = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r9.L$3 = r1
            r9.label = r7
            java.lang.Object r9 = r0.emit(r10, r9)
            if (r9 != r3) goto L9b
            goto L9a
        L73:
            if (r5 == 0) goto L9b
            com.android.systemui.display.domain.interactor.RearDisplayStateInteractor$State$Enabled r10 = new com.android.systemui.display.domain.interactor.RearDisplayStateInteractor$State$Enabled
            r10.<init>(r5)
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r9.L$0 = r4
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r9.L$1 = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r9.L$2 = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r9.L$3 = r1
            r9.label = r6
            java.lang.Object r9 = r0.emit(r10, r9)
            if (r9 != r3) goto L9b
        L9a:
            return r3
        L9b:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.display.domain.interactor.RearDisplayStateInteractorImpl$state$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
