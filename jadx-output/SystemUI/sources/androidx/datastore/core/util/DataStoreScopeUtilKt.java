package androidx.datastore.core.util;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DataStoreScopeUtilKt {
    public static final CoroutineContext getContextFromScope(CoroutineScope coroutineScope) {
        return coroutineScope.getCoroutineContext().get(Job.Key) == null ? coroutineScope.getCoroutineContext().plus(JobKt.Job(null)) : coroutineScope.getCoroutineContext();
    }
}
