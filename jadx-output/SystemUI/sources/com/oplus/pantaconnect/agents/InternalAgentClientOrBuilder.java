package com.oplus.pantaconnect.agents;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface InternalAgentClientOrBuilder extends MessageLiteOrBuilder {
    String getAgentId();

    ByteString getAgentIdBytes();

    String getAppName();

    ByteString getAppNameBytes();

    String getChannelName();

    ByteString getChannelNameBytes();

    long getConnectionId();

    int getPid();

    String getPkg();

    ByteString getPkgBytes();

    Role getRole();

    int getRoleValue();
}
