package com.android.systemui.lowlight;

import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class LowLightBehaviorCoreStartable$isLowLightFromSensor$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LowLightBehaviorCoreStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LowLightBehaviorCoreStartable$isLowLightFromSensor$1(LowLightBehaviorCoreStartable lowLightBehaviorCoreStartable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lowLightBehaviorCoreStartable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LowLightBehaviorCoreStartable$isLowLightFromSensor$1 lowLightBehaviorCoreStartable$isLowLightFromSensor$1 = new LowLightBehaviorCoreStartable$isLowLightFromSensor$1(this.this$0, continuation);
        lowLightBehaviorCoreStartable$isLowLightFromSensor$1.L$0 = obj;
        return lowLightBehaviorCoreStartable$isLowLightFromSensor$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LowLightBehaviorCoreStartable$isLowLightFromSensor$1) create((AmbientLightModeMonitor) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AmbientLightModeMonitor ambientLightModeMonitor = (AmbientLightModeMonitor) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (ambientLightModeMonitor != null) {
            LowLightBehaviorCoreStartable lowLightBehaviorCoreStartable = this.this$0;
            Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new LowLightBehaviorCoreStartable$isLowLightFromSensor$1$1$1(ambientLightModeMonitor, null));
            LowLightBehaviorCoreStartable$special$$inlined$map$2 lowLightBehaviorCoreStartable$special$$inlined$map$2 = new LowLightBehaviorCoreStartable$special$$inlined$map$2(1);
            lowLightBehaviorCoreStartable$special$$inlined$map$2.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
            VarHandle.storeStoreFence();
            LowLightBehaviorCoreStartable$special$$inlined$map$2 lowLightBehaviorCoreStartable$special$$inlined$map$22 = new LowLightBehaviorCoreStartable$special$$inlined$map$2(2);
            lowLightBehaviorCoreStartable$special$$inlined$map$22.$this_unsafeTransform$inlined = lowLightBehaviorCoreStartable$special$$inlined$map$2;
            VarHandle.storeStoreFence();
            StateFlow stateFlowStateIn = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(lowLightBehaviorCoreStartable$special$$inlined$map$22), new LowLightBehaviorCoreStartable$isLowLightFromSensor$1$1$4(lowLightBehaviorCoreStartable, null)), lowLightBehaviorCoreStartable.scope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 1), Boxing.boxBoolean(false));
            if (stateFlowStateIn != null) {
                return stateFlowStateIn;
            }
        }
        return StateFlowKt.MutableStateFlow(Boxing.boxBoolean(false));
    }
}
