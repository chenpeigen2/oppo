package com.android.systemui.statusbar.quickactions.screenrecord.ui.compose;

import androidx.compose.runtime.MutableState;
import com.android.systemui.statusbar.quickactions.screenrecord.ui.viewmodel.LargeScreenStopRecordingPopupViewModel2;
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
final class LargeScreenStopRecordingPopupKt$LargeScreenStopRecordingPopup$1$1$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableState $buttonJob$delegate;
    final /* synthetic */ LargeScreenStopRecordingPopupViewModel2 $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LargeScreenStopRecordingPopupKt$LargeScreenStopRecordingPopup$1$1$1$1$1(LargeScreenStopRecordingPopupViewModel2 largeScreenStopRecordingPopupViewModel2, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = largeScreenStopRecordingPopupViewModel2;
        this.$buttonJob$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LargeScreenStopRecordingPopupKt$LargeScreenStopRecordingPopup$1$1$1$1$1(this.$viewModel, this.$buttonJob$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LargeScreenStopRecordingPopupKt$LargeScreenStopRecordingPopup$1$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.$viewModel.onStopButtonTapped();
        this.$buttonJob$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
