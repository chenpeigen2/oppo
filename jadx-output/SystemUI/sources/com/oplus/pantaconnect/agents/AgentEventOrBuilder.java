package com.oplus.pantaconnect.agents;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import com.oplus.pantaconnect.agents.AgentEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface AgentEventOrBuilder extends MessageLiteOrBuilder {
    InternalAgentClient getClient();

    String getDisplayName();

    ByteString getDisplayNameBytes();

    int getErrorCode();

    ExtensionArgs getExtension();

    InternalPayloadBuffer getPayload();

    AgentEvent.EventType getType();

    int getTypeValue();

    boolean hasClient();

    boolean hasExtension();

    boolean hasPayload();
}
