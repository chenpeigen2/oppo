package com.google.common.cache;

import com.google.common.base.Function;
import com.google.common.cache.LocalCache;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LocalCache$LoadingValueReference$$ExternalSyntheticLambda0 implements Function {
    public /* synthetic */ LocalCache.LoadingValueReference f$0;

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        this.f$0.set(obj);
        return obj;
    }
}
