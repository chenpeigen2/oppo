package com.oplus.systemui.plugins.qs.customize.viewmodel.interactor;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class TileRestoreInteractor$updateTilesOnlyMainUser$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TileRestoreInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileRestoreInteractor$updateTilesOnlyMainUser$1(TileRestoreInteractor tileRestoreInteractor, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = tileRestoreInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return TileRestoreInteractor.access$updateTilesOnlyMainUser(this.this$0, false, this);
    }
}
