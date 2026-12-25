package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.focus.FocusRequester;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel;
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
final class PreCaptureUIKt$PreCaptureUI$4$6$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ FocusRequester $focusRequester;
    final /* synthetic */ PreCaptureViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreCaptureUIKt$PreCaptureUI$4$6$1(PreCaptureViewModel preCaptureViewModel, FocusRequester focusRequester, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = preCaptureViewModel;
        this.$focusRequester = focusRequester;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PreCaptureUIKt$PreCaptureUI$4$6$1(this.$viewModel, this.$focusRequester, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PreCaptureUIKt$PreCaptureUI$4$6$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (this.$viewModel.getCaptureRegion() == ScreenCaptureRegion.APP_WINDOW) {
            FocusRequester.m2779requestFocus3ESFkO8$default(this.$focusRequester);
        }
        return Unit.INSTANCE;
    }
}
