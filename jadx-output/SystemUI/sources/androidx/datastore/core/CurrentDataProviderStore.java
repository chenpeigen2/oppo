package androidx.datastore.core;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CurrentDataProviderStore extends DataStore {
    Object currentData(Continuation continuation);

    @Override // androidx.datastore.core.DataStore
    /* synthetic */ Flow getData();

    @Override // androidx.datastore.core.DataStore
    /* synthetic */ Object updateData(Function2 function2, Continuation continuation);
}
