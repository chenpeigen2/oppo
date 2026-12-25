package com.android.systemui.inputdevice.data.repository;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.inputdevice.data.repository.InputDeviceRepository;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class InputDeviceRepository$deviceChange$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ InputDeviceRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputDeviceRepository$deviceChange$1(InputDeviceRepository inputDeviceRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = inputDeviceRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        InputDeviceRepository$deviceChange$1 inputDeviceRepository$deviceChange$1 = new InputDeviceRepository$deviceChange$1(this.this$0, continuation);
        inputDeviceRepository$deviceChange$1.L$0 = obj;
        return inputDeviceRepository$deviceChange$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InputDeviceRepository$deviceChange$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Object, java.util.Set] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
            ?? set = ArraysKt___ArraysKt.toSet(this.this$0.inputManager.getInputDeviceIds());
            ref$ObjectRefM.element = set;
            InputDeviceRepository inputDeviceRepository = this.this$0;
            InputDeviceRepository$deviceChange$1$listener$1 inputDeviceRepository$deviceChange$1$listener$1 = new InputDeviceRepository$deviceChange$1$listener$1();
            inputDeviceRepository$deviceChange$1$listener$1.$connectedDevices = ref$ObjectRefM;
            inputDeviceRepository$deviceChange$1$listener$1.this$0 = inputDeviceRepository;
            inputDeviceRepository$deviceChange$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            Pair pair = TuplesKt.to(set, InputDeviceRepository.FreshStart.INSTANCE);
            inputDeviceRepository.getClass();
            ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, pair, InputDeviceRepository.TAG, "updated state");
            this.this$0.inputManager.registerInputDeviceListener(inputDeviceRepository$deviceChange$1$listener$1, this.this$0.backgroundHandler);
            InputDeviceRepository inputDeviceRepository2 = this.this$0;
            InputDeviceRepository$deviceChange$1$$ExternalSyntheticLambda0 inputDeviceRepository$deviceChange$1$$ExternalSyntheticLambda0 = new InputDeviceRepository$deviceChange$1$$ExternalSyntheticLambda0();
            inputDeviceRepository$deviceChange$1$$ExternalSyntheticLambda0.f$0 = inputDeviceRepository2;
            inputDeviceRepository$deviceChange$1$$ExternalSyntheticLambda0.f$1 = inputDeviceRepository$deviceChange$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefM);
            this.L$2 = SpillingKt.nullOutSpilledVariable(inputDeviceRepository$deviceChange$1$listener$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, inputDeviceRepository$deviceChange$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
