package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DeviceEntryIconViewModel$animatedBurnInOffsets$1 extends SuspendLambda implements Function3 {
    /* synthetic */ float F$0;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DeviceEntryIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryIconViewModel$animatedBurnInOffsets$1(DeviceEntryIconViewModel deviceEntryIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = deviceEntryIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        DeviceEntryIconViewModel$animatedBurnInOffsets$1 deviceEntryIconViewModel$animatedBurnInOffsets$1 = new DeviceEntryIconViewModel$animatedBurnInOffsets$1(this.this$0, (Continuation) obj3);
        deviceEntryIconViewModel$animatedBurnInOffsets$1.L$0 = (BurnInOffsets) obj;
        deviceEntryIconViewModel$animatedBurnInOffsets$1.F$0 = fFloatValue;
        return deviceEntryIconViewModel$animatedBurnInOffsets$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BurnInOffsets burnInOffsets = (BurnInOffsets) this.L$0;
        float f = this.F$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new BurnInOffsets(this.this$0.intEvaluator.evaluate(f, Boxing.boxInt(0), Boxing.boxInt(burnInOffsets.getX())).intValue(), this.this$0.intEvaluator.evaluate(f, Boxing.boxInt(0), Boxing.boxInt(burnInOffsets.getY())).intValue(), this.this$0.floatEvaluator.evaluate(f, (Number) Boxing.boxInt(0), (Number) Boxing.boxFloat(burnInOffsets.getProgress())).floatValue());
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
