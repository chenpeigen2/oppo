package androidx.tracing;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EventMetadataCloseable {
    public AutoCloseable closeable;
    public EventMetadata metadata;
    public PropagationToken propagationToken;

    public EventMetadataCloseable(EventMetadata eventMetadata, AutoCloseable autoCloseable, PropagationToken propagationToken) {
        this.metadata = eventMetadata;
        this.closeable = autoCloseable;
        this.propagationToken = propagationToken;
    }
}
