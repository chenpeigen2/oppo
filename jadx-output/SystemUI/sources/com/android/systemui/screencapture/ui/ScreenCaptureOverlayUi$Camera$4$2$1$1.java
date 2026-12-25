package com.android.systemui.screencapture.ui;

import android.view.Surface;
import androidx.compose.foundation.BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1;
import androidx.compose.foundation.SurfaceCoroutineScope;
import com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureOverlayUi$Camera$4$2$1$1 extends SuspendLambda implements Function5 {
    final /* synthetic */ ScreenCaptureCameraViewModel $viewModel;
    /* synthetic */ int I$0;
    /* synthetic */ int I$1;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureOverlayUi$Camera$4$2$1$1(ScreenCaptureCameraViewModel screenCaptureCameraViewModel, Continuation continuation) {
        super(5, continuation);
        this.$viewModel = screenCaptureCameraViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iIntValue = ((Number) obj3).intValue();
        int iIntValue2 = ((Number) obj4).intValue();
        ScreenCaptureOverlayUi$Camera$4$2$1$1 screenCaptureOverlayUi$Camera$4$2$1$1 = new ScreenCaptureOverlayUi$Camera$4$2$1$1(this.$viewModel, (Continuation) obj5);
        screenCaptureOverlayUi$Camera$4$2$1$1.L$0 = (SurfaceCoroutineScope) obj;
        screenCaptureOverlayUi$Camera$4$2$1$1.L$1 = (Surface) obj2;
        screenCaptureOverlayUi$Camera$4$2$1$1.I$0 = iIntValue;
        screenCaptureOverlayUi$Camera$4$2$1$1.I$1 = iIntValue2;
        return screenCaptureOverlayUi$Camera$4$2$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SurfaceCoroutineScope surfaceCoroutineScope = (SurfaceCoroutineScope) this.L$0;
        Surface surface = (Surface) this.L$1;
        int i = this.I$0;
        int i2 = this.I$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.$viewModel.onSurfaceReady(surface, i, i2);
        ScreenCaptureCameraViewModel screenCaptureCameraViewModel = this.$viewModel;
        ScreenCaptureOverlayUi$$ExternalSyntheticLambda1 screenCaptureOverlayUi$$ExternalSyntheticLambda1 = new ScreenCaptureOverlayUi$$ExternalSyntheticLambda1(1);
        screenCaptureOverlayUi$$ExternalSyntheticLambda1.f$0 = screenCaptureCameraViewModel;
        screenCaptureOverlayUi$$ExternalSyntheticLambda1.f$1 = surface;
        VarHandle.storeStoreFence();
        BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1 baseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1 = (BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1) surfaceCoroutineScope;
        baseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1.onChanged(surface, screenCaptureOverlayUi$$ExternalSyntheticLambda1);
        ScreenCaptureCameraViewModel screenCaptureCameraViewModel2 = this.$viewModel;
        ScreenCaptureOverlayUi$$ExternalSyntheticLambda8 screenCaptureOverlayUi$$ExternalSyntheticLambda8 = new ScreenCaptureOverlayUi$$ExternalSyntheticLambda8(1);
        screenCaptureOverlayUi$$ExternalSyntheticLambda8.f$0 = screenCaptureCameraViewModel2;
        VarHandle.storeStoreFence();
        baseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1.onDestroyed(surface, screenCaptureOverlayUi$$ExternalSyntheticLambda8);
        return Unit.INSTANCE;
    }
}
