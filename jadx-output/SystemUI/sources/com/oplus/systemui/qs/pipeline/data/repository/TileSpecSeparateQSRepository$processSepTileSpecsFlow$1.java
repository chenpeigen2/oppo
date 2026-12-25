package com.oplus.systemui.qs.pipeline.data.repository;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class TileSpecSeparateQSRepository$processSepTileSpecsFlow$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TileSpecSeparateQSRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileSpecSeparateQSRepository$processSepTileSpecsFlow$1(TileSpecSeparateQSRepository tileSpecSeparateQSRepository, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = tileSpecSeparateQSRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return TileSpecSeparateQSRepository.access$processSepTileSpecsFlow(this.this$0, 0, null, this);
    }
}
