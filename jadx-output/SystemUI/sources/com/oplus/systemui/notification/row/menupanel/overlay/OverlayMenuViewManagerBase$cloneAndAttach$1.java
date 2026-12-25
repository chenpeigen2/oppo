package com.oplus.systemui.notification.row.menupanel.overlay;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OverlayMenuViewManagerBase$cloneAndAttach$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OverlayMenuViewManagerBase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayMenuViewManagerBase$cloneAndAttach$1(OverlayMenuViewManagerBase overlayMenuViewManagerBase, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = overlayMenuViewManagerBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return OverlayMenuViewManagerBase.access$cloneAndAttach(this.this$0, null, null, 0, this);
    }
}
