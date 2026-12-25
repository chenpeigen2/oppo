package com.android.systemui.screencapture.record.camera.domain.interactor;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenRecordCameraInteractor$connect$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenRecordCameraInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordCameraInteractor$connect$1(ScreenRecordCameraInteractor screenRecordCameraInteractor, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = screenRecordCameraInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ScreenRecordCameraInteractor.access$connect(this.this$0, this);
    }
}
