package com.android.systemui.screencapture;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.screencapture.ScreenCaptureCoreStartable;
import com.android.systemui.screencapture.common.ScreenCaptureComponent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ScreenCaptureCoreStartable$observeUiState$componentFlow$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScreenCaptureCoreStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureCoreStartable$observeUiState$componentFlow$1(ScreenCaptureCoreStartable screenCaptureCoreStartable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureCoreStartable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenCaptureCoreStartable$observeUiState$componentFlow$1 screenCaptureCoreStartable$observeUiState$componentFlow$1 = new ScreenCaptureCoreStartable$observeUiState$componentFlow$1(this.this$0, continuation);
        screenCaptureCoreStartable$observeUiState$componentFlow$1.L$0 = obj;
        return screenCaptureCoreStartable$observeUiState$componentFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureCoreStartable$observeUiState$componentFlow$1) create((ScreenCaptureComponent) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenCaptureComponent screenCaptureComponent = (ScreenCaptureComponent) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (screenCaptureComponent != null) {
            this.this$0.getClass();
            CoroutineTracingKt.launchInTraced(FlowKt.mapLatest(screenCaptureComponent.screenCaptureOverlayStateInteractor().isVisible(), new ScreenCaptureCoreStartable.AnonymousClass3(screenCaptureComponent, null)), "ScreenCaptureOverlayStateInteractor#show", screenCaptureComponent.coroutineScope());
        }
        return Unit.INSTANCE;
    }
}
