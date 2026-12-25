package com.oplus.pantaconnect.agents;

import com.google.protobuf.MessageLiteOrBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface AdvertisingParamsOrBuilder extends MessageLiteOrBuilder {
    InternalAgentClient getClient();

    InternalDiscoverableDeviceLevel getDiscoverableDeviceLevel();

    int getDiscoverableDeviceLevelValue();

    ExtensionArgs getExtension();

    StrategyType getStrategy();

    int getStrategyValue();

    boolean hasClient();

    boolean hasExtension();
}
