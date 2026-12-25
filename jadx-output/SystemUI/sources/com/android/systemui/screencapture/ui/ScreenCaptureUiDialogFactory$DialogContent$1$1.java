package com.android.systemui.screencapture.ui;

import androidx.compose.runtime.MutableState;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureUiViewModel;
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
final class ScreenCaptureUiDialogFactory$DialogContent$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableState $parametersState$delegate;
    final /* synthetic */ ScreenCaptureUiViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureUiDialogFactory$DialogContent$1$1(ScreenCaptureUiViewModel screenCaptureUiViewModel, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = screenCaptureUiViewModel;
        this.$parametersState$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenCaptureUiDialogFactory$DialogContent$1$1(this.$viewModel, this.$parametersState$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureUiDialogFactory$DialogContent$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenCaptureUiParameters parameters;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ScreenCaptureUiState state = this.$viewModel.getState();
        ScreenCaptureUiState.Visible visible = state instanceof ScreenCaptureUiState.Visible ? (ScreenCaptureUiState.Visible) state : null;
        if (visible != null && (parameters = visible.getParameters()) != null) {
            this.$parametersState$delegate.setValue(parameters);
        }
        return Unit.INSTANCE;
    }
}
