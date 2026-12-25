package com.google.common.cache;

import com.google.common.base.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface LoadingCache extends Cache, Function {
    Object get(Object obj);
}
