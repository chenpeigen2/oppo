package com.oplus.pantaconnect.agents;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import com.oplus.pantaconnect.agents.InternalPayloadBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface InternalPayloadBufferOrBuilder extends MessageLiteOrBuilder {
    InternalAgentClient getClient();

    ByteString getData();

    int getId();

    InternalPayloadBuffer.TransferStatus getStatus();

    int getStatusValue();

    long getTotalLength();

    long getTransferredLength();

    InternalPayloadType getType();

    int getTypeValue();

    boolean hasClient();
}
