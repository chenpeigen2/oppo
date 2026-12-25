package com.android.systemui.display.ui.viewmodel;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ConnectingDisplayViewModel$applyConnectionChoice$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ConnectingDisplayViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectingDisplayViewModel$applyConnectionChoice$1(ConnectingDisplayViewModel connectingDisplayViewModel, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = connectingDisplayViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ConnectingDisplayViewModel.access$applyConnectionChoice(this.this$0, null, false, this);
    }
}
