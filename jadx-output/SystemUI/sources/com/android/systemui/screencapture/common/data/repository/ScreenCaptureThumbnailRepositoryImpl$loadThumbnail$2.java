package com.android.systemui.screencapture.common.data.repository;

import android.graphics.Bitmap;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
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
final class ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $taskId;
    int label;
    final /* synthetic */ ScreenCaptureThumbnailRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$2(ScreenCaptureThumbnailRepositoryImpl screenCaptureThumbnailRepositoryImpl, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureThumbnailRepositoryImpl;
        this.$taskId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$2(this.this$0, this.$taskId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Bitmap bitmapAccess$getLatestThumbnail = ScreenCaptureThumbnailRepositoryImpl.access$getLatestThumbnail(this.this$0, this.$taskId);
        return new Result(bitmapAccess$getLatestThumbnail != null ? Result.m10817constructorimpl(bitmapAccess$getLatestThumbnail) : Result.m10817constructorimpl(ResultKt.createFailure(new IllegalStateException(ListPopupWindow$$ExternalSyntheticOutline0.m(this.$taskId, "Could not get thumbnail for task ")))));
    }
}
