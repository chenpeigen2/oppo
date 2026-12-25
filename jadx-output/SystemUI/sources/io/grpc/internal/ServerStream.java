package io.grpc.internal;

import io.grpc.Attributes;
import io.grpc.Compressor;
import io.grpc.Decompressor;
import io.grpc.Metadata;
import io.grpc.Status;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ServerStream extends Stream {
    void cancel(Status status);

    void close(Status status, Metadata metadata);

    Attributes getAttributes();

    String getAuthority();

    @Override // io.grpc.internal.Stream
    /* synthetic */ void setCompressor(Compressor compressor);

    void setDecompressor(Decompressor decompressor);

    void setListener(ServerStreamListener serverStreamListener);

    @Override // io.grpc.internal.Stream
    /* synthetic */ void setMessageCompression(boolean z);

    StatsTraceContext statsTraceContext();

    int streamId();

    void writeHeaders(Metadata metadata, boolean z);
}
