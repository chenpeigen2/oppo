package com.oplus.pantaconnect.agents;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ConnectParamsOrBuilder extends MessageLiteOrBuilder {
    InternalAgentClient getClient();

    ConnectType getConnectType();

    int getConnectTypeValue();

    ExtensionArgs getExtension();

    ByteString getExtras();

    OpenConnectionMode getOpenConnectionMode();

    int getOpenConnectionModeValue();

    InternalPairAction getPairAction();

    int getPairActionValue();

    ConnectScheduleStrategyType getScheduleType();

    int getScheduleTypeValue();

    WakeupParams getWakeup();

    boolean hasClient();

    boolean hasExtension();

    boolean hasWakeup();
}
