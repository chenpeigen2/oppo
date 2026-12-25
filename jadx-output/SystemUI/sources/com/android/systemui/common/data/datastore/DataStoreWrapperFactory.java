package com.android.systemui.common.data.datastore;

import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DataStoreWrapperFactory {
    DataStoreWrapper create(String str, int i, CoroutineScope coroutineScope);
}
