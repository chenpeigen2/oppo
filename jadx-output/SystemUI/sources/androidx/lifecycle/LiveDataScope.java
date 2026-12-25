package androidx.lifecycle;

import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface LiveDataScope {
    Object emit(Object obj, Continuation continuation);

    Object emitSource(LiveData liveData, Continuation continuation);

    Object getLatestValue();
}
