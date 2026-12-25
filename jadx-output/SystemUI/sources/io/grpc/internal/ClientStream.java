package io.grpc.internal;

import io.grpc.Attributes;
import io.grpc.Compressor;
import io.grpc.Deadline;
import io.grpc.DecompressorRegistry;
import io.grpc.Status;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ClientStream extends Stream {
    void cancel(Status status);

    Attributes getAttributes();

    void setAuthority(String str);

    @Override // io.grpc.internal.Stream
    /* synthetic */ void setCompressor(Compressor compressor);

    void setDeadline(Deadline deadline);

    void setDecompressorRegistry(DecompressorRegistry decompressorRegistry);

    void setFullStreamDecompression(boolean z);

    void setMaxInboundMessageSize(int i);

    void setMaxOutboundMessageSize(int i);

    @Override // io.grpc.internal.Stream
    /* synthetic */ void setMessageCompression(boolean z);
}
