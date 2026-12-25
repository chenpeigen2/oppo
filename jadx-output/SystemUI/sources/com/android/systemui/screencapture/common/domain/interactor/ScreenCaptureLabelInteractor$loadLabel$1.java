package com.android.systemui.screencapture.common.domain.interactor;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureLabelInteractor$loadLabel$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenCaptureLabelInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureLabelInteractor$loadLabel$1(ScreenCaptureLabelInteractor screenCaptureLabelInteractor, Continuation continuation) {
        super(continuation);
        this.this$0 = screenCaptureLabelInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM6581loadLabelgIAlus = this.this$0.m6581loadLabelgIAlus(null, this);
        return objM6581loadLabelgIAlus == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM6581loadLabelgIAlus : new Result(objM6581loadLabelgIAlus);
    }
}
