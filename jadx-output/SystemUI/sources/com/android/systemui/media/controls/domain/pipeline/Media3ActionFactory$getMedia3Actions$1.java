package com.android.systemui.media.controls.domain.pipeline;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class Media3ActionFactory$getMedia3Actions$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Media3ActionFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Media3ActionFactory$getMedia3Actions$1(Media3ActionFactory media3ActionFactory, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = media3ActionFactory;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return Media3ActionFactory.access$getMedia3Actions(this.this$0, null, null, null, this);
    }
}
