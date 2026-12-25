package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableCollection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AggregateFuture$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ CollectionFuture$ListFuture f$0;
    public /* synthetic */ ImmutableCollection f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.decrementCountAndMaybeComplete(this.f$1);
    }
}
