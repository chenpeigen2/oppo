package com.oplus.systemui.media.controls.pipeline;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class OplusMediaDataManagerExImpl$onMetaDataChanged$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OplusMediaDataManagerExImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusMediaDataManagerExImpl$onMetaDataChanged$1(OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = oplusMediaDataManagerExImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return OplusMediaDataManagerExImpl.access$onMetaDataChanged(this.this$0, null, null, this);
    }
}
