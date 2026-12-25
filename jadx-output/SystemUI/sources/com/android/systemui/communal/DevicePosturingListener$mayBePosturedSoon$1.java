package com.android.systemui.communal;

import com.android.systemui.util.kotlin.BooleanFlowOperators;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DevicePosturingListener$mayBePosturedSoon$1 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ DevicePosturingListener this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicePosturingListener$mayBePosturedSoon$1(DevicePosturingListener devicePosturingListener, Continuation continuation) {
        super(2, continuation);
        this.this$0 = devicePosturingListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DevicePosturingListener$mayBePosturedSoon$1 devicePosturingListener$mayBePosturedSoon$1 = new DevicePosturingListener$mayBePosturedSoon$1(this.this$0, continuation);
        devicePosturingListener$mayBePosturedSoon$1.Z$0 = ((Boolean) obj).booleanValue();
        return devicePosturingListener$mayBePosturedSoon$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((DevicePosturingListener$mayBePosturedSoon$1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return z ? BooleanFlowOperators.allOf(this.this$0.posturingInteractor.getMayBePostured(), this.this$0.powerInteractor.isAwake()) : FlowKt.flowOf(Boxing.boxBoolean(false));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
