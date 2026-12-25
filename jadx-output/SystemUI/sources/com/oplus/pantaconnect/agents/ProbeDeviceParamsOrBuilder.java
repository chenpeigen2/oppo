package com.oplus.pantaconnect.agents;

import com.google.protobuf.MessageLiteOrBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ProbeDeviceParamsOrBuilder extends MessageLiteOrBuilder {
    InternalAgentClient getClient();

    ExtensionArgs getExtension();

    boolean hasClient();

    boolean hasExtension();
}
