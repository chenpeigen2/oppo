package com.android.systemui.communal.posturing.data.repository;

import android.hardware.Sensor;
import com.android.app.tracing.FlowTracing;
import com.android.systemui.communal.posturing.data.model.PositionState;
import com.android.systemui.util.sensors.AsyncSensorManager;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class PosturingRepositoryImpl$positionState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ PosturingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PosturingRepositoryImpl$positionState$1(PosturingRepositoryImpl posturingRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = posturingRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PosturingRepositoryImpl$positionState$1 posturingRepositoryImpl$positionState$1 = new PosturingRepositoryImpl$positionState$1(this.this$0, continuation);
        posturingRepositoryImpl$positionState$1.L$0 = obj;
        return posturingRepositoryImpl$positionState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PosturingRepositoryImpl$positionState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Sensor defaultSensor = this.this$0.sensorManager.getDefaultSensor(1);
            if (defaultSensor == null) {
                producerScope.mo11133trySendJP2dKIU(new PositionState());
                producerScope.close(null);
                return Unit.INSTANCE;
            }
            PosturingRepositoryImpl posturingRepositoryImpl = this.this$0;
            PosturingRepositoryImpl$positionState$1$listener$1 posturingRepositoryImpl$positionState$1$listener$1 = new PosturingRepositoryImpl$positionState$1$listener$1();
            posturingRepositoryImpl$positionState$1$listener$1.this$0 = posturingRepositoryImpl;
            posturingRepositoryImpl$positionState$1$listener$1.$$this$tracedConflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            AsyncSensorManager asyncSensorManager = posturingRepositoryImpl.sensorManager;
            long jM5594getSENSOR_SAMPLING_PERIOD_USUwyO8pc = PostureDetectionAlgorithm.Companion.m5594getSENSOR_SAMPLING_PERIOD_USUwyO8pc();
            Duration.Companion companion = Duration.Companion;
            asyncSensorManager.registerListener(posturingRepositoryImpl$positionState$1$listener$1, defaultSensor, (int) Duration.m11104toLongimpl(jM5594getSENSOR_SAMPLING_PERIOD_USUwyO8pc, DurationUnit.MICROSECONDS), this.this$0.bgHandler);
            FlowTracing flowTracing = FlowTracing.INSTANCE;
            PosturingRepositoryImpl posturingRepositoryImpl2 = this.this$0;
            PosturingRepositoryImpl$positionState$1$$ExternalSyntheticLambda0 posturingRepositoryImpl$positionState$1$$ExternalSyntheticLambda0 = new PosturingRepositoryImpl$positionState$1$$ExternalSyntheticLambda0();
            posturingRepositoryImpl$positionState$1$$ExternalSyntheticLambda0.f$0 = posturingRepositoryImpl2;
            posturingRepositoryImpl$positionState$1$$ExternalSyntheticLambda0.f$1 = posturingRepositoryImpl$positionState$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(defaultSensor);
            this.L$2 = SpillingKt.nullOutSpilledVariable(posturingRepositoryImpl$positionState$1$listener$1);
            this.label = 1;
            if (flowTracing.tracedAwaitClose(producerScope, "positionState", posturingRepositoryImpl$positionState$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
