package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class SliderKt$rememberViewModel$1$2$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SliderHapticsViewModel $hapticsViewModel;
    final /* synthetic */ MutableFloatState $lastValue$delegate;
    final /* synthetic */ float $value;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$rememberViewModel$1$2$1$1(float f, SliderHapticsViewModel sliderHapticsViewModel, MutableFloatState mutableFloatState, Continuation continuation) {
        super(2, continuation);
        this.$value = f;
        this.$hapticsViewModel = sliderHapticsViewModel;
        this.$lastValue$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SliderKt$rememberViewModel$1$2$1$1(this.$value, this.$hapticsViewModel, this.$lastValue$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SliderKt$rememberViewModel$1$2$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        float fRint = (float) Math.rint(this.$value);
        MutableFloatState mutableFloatState = this.$lastValue$delegate;
        int i = SliderKt.$r8$clinit;
        if (fRint != ((SnapshotMutableFloatStateImpl) mutableFloatState).getFloatValue()) {
            ((SnapshotMutableFloatStateImpl) this.$lastValue$delegate).setFloatValue(fRint);
            this.$hapticsViewModel.onValueChange(fRint);
        }
        return Unit.INSTANCE;
    }
}
