package com.oplus.systemui.qs.detail.flashlight.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class FlashlightDetailViewModel$verticalMaxProgress$1 extends SuspendLambda implements Function3 {
    /* synthetic */ int I$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ FlashlightDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashlightDetailViewModel$verticalMaxProgress$1(FlashlightDetailViewModel flashlightDetailViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = flashlightDetailViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        FlashlightDetailViewModel$verticalMaxProgress$1 flashlightDetailViewModel$verticalMaxProgress$1 = new FlashlightDetailViewModel$verticalMaxProgress$1(this.this$0, (Continuation) obj3);
        flashlightDetailViewModel$verticalMaxProgress$1.I$0 = iIntValue;
        flashlightDetailViewModel$verticalMaxProgress$1.Z$0 = zBooleanValue;
        return flashlightDetailViewModel$verticalMaxProgress$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.getClass();
        return Boxing.boxFloat(FlashlightDetailViewModel.resolveVerticalMax(i, z));
    }
}
