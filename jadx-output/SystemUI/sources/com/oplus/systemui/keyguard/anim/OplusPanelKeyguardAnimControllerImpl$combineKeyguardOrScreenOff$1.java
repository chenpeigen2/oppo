package com.oplus.systemui.keyguard.anim;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusPanelKeyguardAnimControllerImpl$combineKeyguardOrScreenOff$1 extends SuspendLambda implements Function4 {
    final /* synthetic */ float $defValue;
    /* synthetic */ float F$0;
    /* synthetic */ int I$0;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusPanelKeyguardAnimControllerImpl$combineKeyguardOrScreenOff$1(float f, Continuation continuation) {
        super(4, continuation);
        this.$defValue = f;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        float fFloatValue = ((Number) obj3).floatValue();
        OplusPanelKeyguardAnimControllerImpl$combineKeyguardOrScreenOff$1 oplusPanelKeyguardAnimControllerImpl$combineKeyguardOrScreenOff$1 = new OplusPanelKeyguardAnimControllerImpl$combineKeyguardOrScreenOff$1(this.$defValue, (Continuation) obj4);
        oplusPanelKeyguardAnimControllerImpl$combineKeyguardOrScreenOff$1.I$0 = iIntValue;
        oplusPanelKeyguardAnimControllerImpl$combineKeyguardOrScreenOff$1.Z$0 = zBooleanValue;
        oplusPanelKeyguardAnimControllerImpl$combineKeyguardOrScreenOff$1.F$0 = fFloatValue;
        return oplusPanelKeyguardAnimControllerImpl$combineKeyguardOrScreenOff$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        boolean z = this.Z$0;
        float f = this.F$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return (i == 1 || z) ? Boxing.boxFloat(f) : Boxing.boxFloat(this.$defValue);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
