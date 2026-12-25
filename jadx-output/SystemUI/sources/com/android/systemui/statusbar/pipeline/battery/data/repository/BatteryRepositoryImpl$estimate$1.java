package com.android.systemui.statusbar.pipeline.battery.data.repository;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class BatteryRepositoryImpl$estimate$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ BatteryRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryRepositoryImpl$estimate$1(BatteryRepositoryImpl batteryRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = batteryRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BatteryRepositoryImpl$estimate$1 batteryRepositoryImpl$estimate$1 = new BatteryRepositoryImpl$estimate$1(this.this$0, continuation);
        batteryRepositoryImpl$estimate$1.L$0 = obj;
        return batteryRepositoryImpl$estimate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BatteryRepositoryImpl$estimate$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003f A[PHI: r10
  0x003f: PHI (r10v1 java.lang.Object) = (r10v5 java.lang.Object), (r10v0 java.lang.Object) binds: [B:14:0x003c, B:11:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053 A[PHI: r2
  0x0053: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v5 java.lang.String) binds: [B:17:0x0050, B:10:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0069 -> B:13:0x0030). Please report as a decompilation issue!!! */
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
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r9.label
            r3 = 0
            r4 = 3
            r5 = 1
            r6 = 2
            if (r2 == 0) goto L2d
            if (r2 == r5) goto L29
            if (r2 == r6) goto L21
            if (r2 != r4) goto L1b
            java.lang.Object r2 = r9.L$1
            java.lang.String r2 = (java.lang.String) r2
            goto L2d
        L1b:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r3
        L21:
            java.lang.Object r2 = r9.L$1
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L53
        L29:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L3f
        L2d:
            kotlin.ResultKt.throwOnFailure(r10)
        L30:
            com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepositoryImpl r10 = r9.this$0
            r9.L$0 = r0
            r9.L$1 = r3
            r9.label = r5
            java.lang.Object r10 = com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepositoryImpl.access$fetchEstimate(r10, r9)
            if (r10 != r1) goto L3f
            goto L6b
        L3f:
            r2 = r10
            java.lang.String r2 = (java.lang.String) r2
            r9.L$0 = r0
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r9.L$1 = r10
            r9.label = r6
            java.lang.Object r10 = r0.emit(r2, r9)
            if (r10 != r1) goto L53
            goto L6b
        L53:
            kotlin.time.Duration$Companion r10 = kotlin.time.Duration.Companion
            kotlin.time.DurationUnit r10 = kotlin.time.DurationUnit.MINUTES
            long r7 = kotlin.time.DurationKt.toDuration(r6, r10)
            r9.L$0 = r0
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r9.L$1 = r10
            r9.label = r4
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r7, r9)
            if (r10 != r1) goto L30
        L6b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepositoryImpl$estimate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
