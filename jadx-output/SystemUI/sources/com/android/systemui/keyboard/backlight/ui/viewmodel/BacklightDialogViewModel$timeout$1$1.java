package com.android.systemui.keyboard.backlight.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BacklightDialogViewModel$timeout$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Object $emitAfterTimeout;
    final /* synthetic */ Object $it;
    final /* synthetic */ long $timeoutMillis;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BacklightDialogViewModel$timeout$1$1(Object obj, long j, Object obj2, Continuation continuation) {
        super(2, continuation);
        this.$it = obj;
        this.$timeoutMillis = j;
        this.$emitAfterTimeout = obj2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BacklightDialogViewModel$timeout$1$1 backlightDialogViewModel$timeout$1$1 = new BacklightDialogViewModel$timeout$1$1(this.$it, this.$timeoutMillis, this.$emitAfterTimeout, continuation);
        backlightDialogViewModel$timeout$1$1.L$0 = obj;
        return backlightDialogViewModel$timeout$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BacklightDialogViewModel$timeout$1$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r0.emit(r8, r7) != r1) goto L21;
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
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L28
            if (r2 == r5) goto L24
            if (r2 == r4) goto L20
            if (r2 != r3) goto L19
            kotlin.ResultKt.throwOnFailure(r8)
            goto L56
        L19:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L20:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L45
        L24:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L38
        L28:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.$it
            r7.L$0 = r0
            r7.label = r5
            java.lang.Object r8 = r0.emit(r8, r7)
            if (r8 != r1) goto L38
            goto L55
        L38:
            long r5 = r7.$timeoutMillis
            r7.L$0 = r0
            r7.label = r4
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r7)
            if (r8 != r1) goto L45
            goto L55
        L45:
            java.lang.Object r8 = r7.$emitAfterTimeout
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r2
            r7.label = r3
            java.lang.Object r7 = r0.emit(r8, r7)
            if (r7 != r1) goto L56
        L55:
            return r1
        L56:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.backlight.ui.viewmodel.BacklightDialogViewModel$timeout$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
