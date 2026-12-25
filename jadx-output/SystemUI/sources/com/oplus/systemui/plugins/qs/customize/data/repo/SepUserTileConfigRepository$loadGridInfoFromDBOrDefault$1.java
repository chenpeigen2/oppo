package com.oplus.systemui.plugins.qs.customize.data.repo;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class SepUserTileConfigRepository$loadGridInfoFromDBOrDefault$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SepUserTileConfigRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SepUserTileConfigRepository$loadGridInfoFromDBOrDefault$1(SepUserTileConfigRepository sepUserTileConfigRepository, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = sepUserTileConfigRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SepUserTileConfigRepository.access$loadGridInfoFromDBOrDefault(this.this$0, 0, this);
    }
}
