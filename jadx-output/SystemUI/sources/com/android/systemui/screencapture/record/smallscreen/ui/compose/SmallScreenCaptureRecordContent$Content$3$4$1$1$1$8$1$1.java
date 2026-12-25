package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.runtime.MutableState;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SmallScreenCaptureRecordContent$Content$3$4$1$1$1$8$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableState $buttonJob$delegate;
    final /* synthetic */ SmallScreenCaptureRecordViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallScreenCaptureRecordContent$Content$3$4$1$1$1$8$1$1(SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = smallScreenCaptureRecordViewModel;
        this.$buttonJob$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SmallScreenCaptureRecordContent$Content$3$4$1$1$1$8$1$1(this.$viewModel, this.$buttonJob$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SmallScreenCaptureRecordContent$Content$3$4$1$1$1$8$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel = this.$viewModel;
            this.label = 1;
            if (smallScreenCaptureRecordViewModel.onPrimaryButtonTapped(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$buttonJob$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
