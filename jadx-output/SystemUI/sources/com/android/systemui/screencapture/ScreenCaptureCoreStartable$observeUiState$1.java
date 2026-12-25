package com.android.systemui.screencapture;

import com.android.systemui.screencapture.common.ScreenCaptureComponent;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ScreenCaptureCoreStartable$observeUiState$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ScreenCaptureCoreStartable$observeUiState$1 screenCaptureCoreStartable$observeUiState$1 = new ScreenCaptureCoreStartable$observeUiState$1(3, (Continuation) obj3);
        screenCaptureCoreStartable$observeUiState$1.L$0 = (ScreenCaptureUiState) obj;
        screenCaptureCoreStartable$observeUiState$1.L$1 = (ScreenCaptureComponent) obj2;
        return screenCaptureCoreStartable$observeUiState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenCaptureUiState screenCaptureUiState = (ScreenCaptureUiState) this.L$0;
        ScreenCaptureComponent screenCaptureComponent = (ScreenCaptureComponent) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (screenCaptureUiState instanceof ScreenCaptureUiState.Visible) {
            return screenCaptureComponent;
        }
        return null;
    }
}
