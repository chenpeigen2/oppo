package com.android.systemui.common.data.datastore;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface DataStoreWrapper {
    Object edit(Function1 function1, Continuation continuation);

    Flow getData();
}
