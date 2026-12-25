package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class SliderKt$debouncedValueState$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $debounceDuration;
    final /* synthetic */ float $incomingValue;
    final /* synthetic */ boolean $shouldDebounce;
    final /* synthetic */ MutableFloatState $valueState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$debouncedValueState$2$1(boolean z, long j, MutableFloatState mutableFloatState, float f, Continuation continuation) {
        super(2, continuation);
        this.$shouldDebounce = z;
        this.$debounceDuration = j;
        this.$valueState = mutableFloatState;
        this.$incomingValue = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SliderKt$debouncedValueState$2$1(this.$shouldDebounce, this.$debounceDuration, this.$valueState, this.$incomingValue, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SliderKt$debouncedValueState$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$shouldDebounce) {
                long j = this.$debounceDuration;
                this.label = 1;
                if (DelayKt.m11125delayVtjQ1oo(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ((SnapshotMutableFloatStateImpl) this.$valueState).setFloatValue(this.$incomingValue);
        return Unit.INSTANCE;
    }
}
