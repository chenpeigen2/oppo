package com.android.systemui.brightness.domain.interactor;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenBrightnessInteractorImpl$setTemporaryBrightness$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenBrightnessInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenBrightnessInteractorImpl$setTemporaryBrightness$1(ScreenBrightnessInteractorImpl screenBrightnessInteractorImpl, Continuation continuation) {
        super(continuation);
        this.this$0 = screenBrightnessInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo5534setTemporaryBrightnessmbjqfMo(0, this);
    }
}
