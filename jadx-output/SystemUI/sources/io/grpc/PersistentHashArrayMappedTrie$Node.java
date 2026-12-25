package io.grpc;

import io.grpc.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface PersistentHashArrayMappedTrie$Node {
    Object get(Context.Key key, int i, int i2);

    PersistentHashArrayMappedTrie$Node put(int i, Object obj, int i2, Object obj2);

    int size();
}
