package com.android.systemui.deviceentry.ui.binder;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class LiftToRunFaceAuthBinder$listenForPickupSensor$1 extends SuspendLambda implements Function4 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ LiftToRunFaceAuthBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiftToRunFaceAuthBinder$listenForPickupSensor$1(LiftToRunFaceAuthBinder liftToRunFaceAuthBinder, Continuation continuation) {
        super(4, continuation);
        this.this$0 = liftToRunFaceAuthBinder;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        LiftToRunFaceAuthBinder$listenForPickupSensor$1 liftToRunFaceAuthBinder$listenForPickupSensor$1 = new LiftToRunFaceAuthBinder$listenForPickupSensor$1(this.this$0, (Continuation) obj4);
        liftToRunFaceAuthBinder$listenForPickupSensor$1.Z$0 = zBooleanValue;
        liftToRunFaceAuthBinder$listenForPickupSensor$1.Z$1 = zBooleanValue2;
        return liftToRunFaceAuthBinder$listenForPickupSensor$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean((z2 || z) && this.this$0.deviceEntryFaceAuthInteractor.isFaceAuthEnabledAndEnrolled());
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
