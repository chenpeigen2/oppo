package com.android.systemui.screencapture.common.data.repository;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureIconRepositoryImpl$loadIcon$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenCaptureIconRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureIconRepositoryImpl$loadIcon$1(ScreenCaptureIconRepositoryImpl screenCaptureIconRepositoryImpl, Continuation continuation) {
        super(continuation);
        this.this$0 = screenCaptureIconRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo6577loadIconBWLJW6A = this.this$0.mo6577loadIconBWLJW6A(null, 0, false, this);
        return objMo6577loadIconBWLJW6A == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo6577loadIconBWLJW6A : new Result(objMo6577loadIconBWLJW6A);
    }
}
