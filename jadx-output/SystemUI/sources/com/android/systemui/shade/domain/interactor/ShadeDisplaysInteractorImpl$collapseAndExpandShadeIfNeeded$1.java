package com.android.systemui.shade.domain.interactor;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ShadeDisplaysInteractorImpl$collapseAndExpandShadeIfNeeded$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ShadeDisplaysInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadeDisplaysInteractorImpl$collapseAndExpandShadeIfNeeded$1(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = shadeDisplaysInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ShadeDisplaysInteractorImpl.access$collapseAndExpandShadeIfNeeded(this.this$0, 0, null, this);
    }
}
