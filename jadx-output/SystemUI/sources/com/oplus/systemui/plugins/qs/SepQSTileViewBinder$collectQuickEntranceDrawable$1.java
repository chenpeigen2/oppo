package com.oplus.systemui.plugins.qs;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class SepQSTileViewBinder$collectQuickEntranceDrawable$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SepQSTileViewBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SepQSTileViewBinder$collectQuickEntranceDrawable$1(SepQSTileViewBinder sepQSTileViewBinder, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = sepQSTileViewBinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SepQSTileViewBinder.access$collectQuickEntranceDrawable(this.this$0, null, this);
    }
}
