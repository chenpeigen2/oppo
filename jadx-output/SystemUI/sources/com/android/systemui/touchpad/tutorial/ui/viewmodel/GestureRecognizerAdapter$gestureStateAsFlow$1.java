package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class GestureRecognizerAdapter$gestureStateAsFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ GestureRecognizer $recognizer;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureRecognizerAdapter$gestureStateAsFlow$1(GestureRecognizer gestureRecognizer, Continuation continuation) {
        super(2, continuation);
        this.$recognizer = gestureRecognizer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        GestureRecognizerAdapter$gestureStateAsFlow$1 gestureRecognizerAdapter$gestureStateAsFlow$1 = new GestureRecognizerAdapter$gestureStateAsFlow$1(this.$recognizer, continuation);
        gestureRecognizerAdapter$gestureStateAsFlow$1.L$0 = obj;
        return gestureRecognizerAdapter$gestureStateAsFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GestureRecognizerAdapter$gestureStateAsFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            GestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda0 gestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda0 = new GestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda0();
            gestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda0.f$0 = producerScope;
            VarHandle.storeStoreFence();
            this.$recognizer.addGestureStateCallback(gestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda0);
            GestureRecognizer gestureRecognizer = this.$recognizer;
            GestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda1 gestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda1 = new GestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda1();
            gestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda1.f$0 = gestureRecognizer;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(gestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda0);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, gestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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
