package com.android.systemui.screencapture.common.domain.interactor;

import android.graphics.Bitmap;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.screencapture.common.domain.model.ScreenCaptureDisplay;
import kotlin.Result;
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
final class ScreenCaptureThumbnailInteractor$loadThumbnail$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScreenCaptureDisplay $display;
    int label;
    final /* synthetic */ ScreenCaptureThumbnailInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureThumbnailInteractor$loadThumbnail$3(ScreenCaptureThumbnailInteractor screenCaptureThumbnailInteractor, ScreenCaptureDisplay screenCaptureDisplay, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureThumbnailInteractor;
        this.$display = screenCaptureDisplay;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenCaptureThumbnailInteractor$loadThumbnail$3(this.this$0, this.$display, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureThumbnailInteractor$loadThumbnail$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Bitmap bitmapCaptureDisplay = this.this$0.imageCapture.captureDisplay(this.$display.getDisplayId(), null);
        return new Result(bitmapCaptureDisplay != null ? Result.m10817constructorimpl(bitmapCaptureDisplay) : Result.m10817constructorimpl(ResultKt.createFailure(new IllegalStateException(ListPopupWindow$$ExternalSyntheticOutline0.m(this.$display.getDisplayId(), "Couldn't capture thumbnail for display ")))));
    }
}
