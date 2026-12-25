package com.android.systemui.statusbar.chips.screenrecord.domain.interactor;

import com.android.systemui.screenrecord.data.model.ScreenRecordModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ScreenRecordChipInteractor$shouldAssumeIsRecording$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ScreenRecordChipInteractor$shouldAssumeIsRecording$1 screenRecordChipInteractor$shouldAssumeIsRecording$1 = new ScreenRecordChipInteractor$shouldAssumeIsRecording$1(3, (Continuation) obj3);
        screenRecordChipInteractor$shouldAssumeIsRecording$1.L$0 = (FlowCollector) obj;
        screenRecordChipInteractor$shouldAssumeIsRecording$1.L$1 = (ScreenRecordModel) obj2;
        return screenRecordChipInteractor$shouldAssumeIsRecording$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        if (r0.emit(r11, r10) == r2) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r0.emit(r11, r10) != r2) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r10.L$1
            com.android.systemui.screenrecord.data.model.ScreenRecordModel r1 = (com.android.systemui.screenrecord.data.model.ScreenRecordModel) r1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r10.label
            r4 = 0
            r5 = 3
            r6 = 2
            r7 = 1
            if (r3 == 0) goto L29
            if (r3 == r7) goto L25
            if (r3 == r6) goto L21
            if (r3 != r5) goto L1b
            goto L25
        L1b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r4
        L21:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L69
        L25:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L86
        L29:
            kotlin.ResultKt.throwOnFailure(r11)
            boolean r11 = r1 instanceof com.android.systemui.screenrecord.data.model.ScreenRecordModel.DoingNothing
            if (r11 == 0) goto L4a
            r11 = 0
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r11)
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r10.L$0 = r3
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r10.L$1 = r1
            r10.label = r7
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r2) goto L86
            goto L81
        L4a:
            boolean r11 = r1 instanceof com.android.systemui.screenrecord.data.model.ScreenRecordModel.Starting
            if (r11 == 0) goto L82
            r11 = r1
            com.android.systemui.screenrecord.data.model.ScreenRecordModel$Starting r11 = (com.android.systemui.screenrecord.data.model.ScreenRecordModel.Starting) r11
            long r3 = r11.getMillisUntilStarted()
            r8 = 50
            long r3 = r3 - r8
            r10.L$0 = r0
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r10.L$1 = r11
            r10.label = r6
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r3, r10)
            if (r11 != r2) goto L69
            goto L81
        L69:
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r10.L$0 = r3
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r10.L$1 = r1
            r10.label = r5
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r2) goto L86
        L81:
            return r2
        L82:
            boolean r10 = r1 instanceof com.android.systemui.screenrecord.data.model.ScreenRecordModel.Recording
            if (r10 == 0) goto L89
        L86:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L89:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.screenrecord.domain.interactor.ScreenRecordChipInteractor$shouldAssumeIsRecording$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
