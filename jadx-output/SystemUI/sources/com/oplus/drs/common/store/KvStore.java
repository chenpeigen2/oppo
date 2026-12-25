package com.oplus.drs.common.store;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KvStore {
    public static final ConcurrentHashMap STORES = new ConcurrentHashMap();
    public KvStoreImpl impl;
}
