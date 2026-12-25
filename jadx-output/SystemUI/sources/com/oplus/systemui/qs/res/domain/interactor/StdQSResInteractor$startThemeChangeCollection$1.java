package com.oplus.systemui.qs.res.domain.interactor;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class StdQSResInteractor$startThemeChangeCollection$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StdQSResInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StdQSResInteractor$startThemeChangeCollection$1(StdQSResInteractor stdQSResInteractor, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = stdQSResInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return StdQSResInteractor.access$startThemeChangeCollection(this.this$0, this);
    }
}
