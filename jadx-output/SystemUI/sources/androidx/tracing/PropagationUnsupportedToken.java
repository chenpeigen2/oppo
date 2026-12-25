package androidx.tracing;

import kotlin.coroutines.CoroutineContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PropagationUnsupportedToken implements PropagationToken, AutoCloseable {
    public static final PropagationUnsupportedToken INSTANCE = new PropagationUnsupportedToken();

    @Override // java.lang.AutoCloseable
    public final void close() {
    }

    @Override // androidx.tracing.PropagationToken
    public CoroutineContext.Element contextElementOrNull() {
        return null;
    }
}
