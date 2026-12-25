package com.oplus.systemui.viewdialog.ui.binder;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class ViewDialogContentBinder$collectCancelAnimationEvent$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ViewDialogContentBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewDialogContentBinder$collectCancelAnimationEvent$1(ViewDialogContentBinder viewDialogContentBinder, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = viewDialogContentBinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ViewDialogContentBinder.access$collectCancelAnimationEvent(this.this$0, null, null, this);
    }
}
