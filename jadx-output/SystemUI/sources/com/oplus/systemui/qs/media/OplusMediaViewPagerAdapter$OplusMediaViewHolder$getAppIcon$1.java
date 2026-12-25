package com.oplus.systemui.qs.media;

import com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class OplusMediaViewPagerAdapter$OplusMediaViewHolder$getAppIcon$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OplusMediaViewPagerAdapter.OplusMediaViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusMediaViewPagerAdapter$OplusMediaViewHolder$getAppIcon$1(OplusMediaViewPagerAdapter.OplusMediaViewHolder oplusMediaViewHolder, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = oplusMediaViewHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return OplusMediaViewPagerAdapter.OplusMediaViewHolder.access$getAppIcon(this.this$0, null, this);
    }
}
