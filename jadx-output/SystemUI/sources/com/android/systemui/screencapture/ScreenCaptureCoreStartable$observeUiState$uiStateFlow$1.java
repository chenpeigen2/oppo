package com.android.systemui.screencapture;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ScreenCaptureCoreStartable$observeUiState$uiStateFlow$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScreenCaptureCoreStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureCoreStartable$observeUiState$uiStateFlow$1(ScreenCaptureCoreStartable screenCaptureCoreStartable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureCoreStartable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenCaptureCoreStartable$observeUiState$uiStateFlow$1 screenCaptureCoreStartable$observeUiState$uiStateFlow$1 = new ScreenCaptureCoreStartable$observeUiState$uiStateFlow$1(this.this$0, continuation);
        screenCaptureCoreStartable$observeUiState$uiStateFlow$1.L$0 = obj;
        return screenCaptureCoreStartable$observeUiState$uiStateFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureCoreStartable$observeUiState$uiStateFlow$1) create((ScreenCaptureUiState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenCaptureUiState screenCaptureUiState = (ScreenCaptureUiState) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.screenCaptureTracingInteractor.beginVisibilityChangeSection(screenCaptureUiState);
        return Unit.INSTANCE;
    }
}
