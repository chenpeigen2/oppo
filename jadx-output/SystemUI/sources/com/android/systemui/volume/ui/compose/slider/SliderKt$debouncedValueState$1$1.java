package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotMutableLongStateImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class SliderKt$debouncedValueState$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableLongState $debounceStartTimestamp$delegate;
    final /* synthetic */ MutableFloatState $debouncedValue$delegate;
    final /* synthetic */ InteractionSource $interactionSource;
    final /* synthetic */ SliderState $sliderState;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.ui.compose.slider.SliderKt$debouncedValueState$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ MutableLongState $debounceStartTimestamp$delegate;
        public /* synthetic */ MutableFloatState $debouncedValue$delegate;
        public /* synthetic */ SliderState $sliderState;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            if (((Interaction) obj) instanceof DragInteraction.Stop) {
                MutableLongState mutableLongState = this.$debounceStartTimestamp$delegate;
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i = SliderKt.$r8$clinit;
                ((SnapshotMutableLongStateImpl) mutableLongState).setLongValue(jCurrentTimeMillis);
                ((SnapshotMutableFloatStateImpl) this.$debouncedValue$delegate).setFloatValue(this.$sliderState.getValue());
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$debouncedValueState$1$1(InteractionSource interactionSource, SliderState sliderState, MutableLongState mutableLongState, MutableFloatState mutableFloatState, Continuation continuation) {
        super(2, continuation);
        this.$interactionSource = interactionSource;
        this.$sliderState = sliderState;
        this.$debounceStartTimestamp$delegate = mutableLongState;
        this.$debouncedValue$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SliderKt$debouncedValueState$1$1(this.$interactionSource, this.$sliderState, this.$debounceStartTimestamp$delegate, this.$debouncedValue$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SliderKt$debouncedValueState$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow interactions = ((MutableInteractionSourceImpl) this.$interactionSource).getInteractions();
            SliderState sliderState = this.$sliderState;
            MutableLongState mutableLongState = this.$debounceStartTimestamp$delegate;
            MutableFloatState mutableFloatState = this.$debouncedValue$delegate;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$sliderState = sliderState;
            anonymousClass1.$debounceStartTimestamp$delegate = mutableLongState;
            anonymousClass1.$debouncedValue$delegate = mutableFloatState;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (interactions.collect(anonymousClass1, this) == coroutine_suspended) {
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
