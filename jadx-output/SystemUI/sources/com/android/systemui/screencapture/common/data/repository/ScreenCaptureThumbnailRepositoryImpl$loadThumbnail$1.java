package com.android.systemui.screencapture.common.data.repository;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenCaptureThumbnailRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$1(ScreenCaptureThumbnailRepositoryImpl screenCaptureThumbnailRepositoryImpl, Continuation continuation) {
        super(continuation);
        this.this$0 = screenCaptureThumbnailRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo6579loadThumbnailgIAlus = this.this$0.mo6579loadThumbnailgIAlus(0, this);
        return objMo6579loadThumbnailgIAlus == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo6579loadThumbnailgIAlus : new Result(objMo6579loadThumbnailgIAlus);
    }
}
