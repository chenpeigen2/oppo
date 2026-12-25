package com.android.systemui.screencapture.ui;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraTransformationViewModel;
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
final class ScreenCaptureOverlayUiKt$onUiBoundsChangedWithInsets$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Density $density;
    final /* synthetic */ WindowInsets $insets;
    final /* synthetic */ LayoutDirection $layoutDirection;
    final /* synthetic */ ScreenCaptureCameraTransformationViewModel $this_onUiBoundsChangedWithInsets;
    final /* synthetic */ Rect $windowBounds;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureOverlayUiKt$onUiBoundsChangedWithInsets$1$1(ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel, Rect rect, WindowInsets windowInsets, Density density, LayoutDirection layoutDirection, Continuation continuation) {
        super(2, continuation);
        this.$this_onUiBoundsChangedWithInsets = screenCaptureCameraTransformationViewModel;
        this.$windowBounds = rect;
        this.$insets = windowInsets;
        this.$density = density;
        this.$layoutDirection = layoutDirection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenCaptureOverlayUiKt$onUiBoundsChangedWithInsets$1$1(this.$this_onUiBoundsChangedWithInsets, this.$windowBounds, this.$insets, this.$density, this.$layoutDirection, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureOverlayUiKt$onUiBoundsChangedWithInsets$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel = this.$this_onUiBoundsChangedWithInsets;
        Rect rect = this.$windowBounds;
        screenCaptureCameraTransformationViewModel.onUiBoundsChanged(rect, new Rect(rect.getLeft() + this.$insets.getLeft(this.$density, this.$layoutDirection), this.$windowBounds.getTop() + this.$insets.getTop(this.$density), this.$windowBounds.getRight() - this.$insets.getRight(this.$density, this.$layoutDirection), this.$windowBounds.getBottom() - this.$insets.getBottom(this.$density)));
        return Unit.INSTANCE;
    }
}
