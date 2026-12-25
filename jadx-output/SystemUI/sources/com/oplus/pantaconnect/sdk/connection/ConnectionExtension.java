package com.oplus.pantaconnect.sdk.connection;

import com.google.protobuf.ByteString;
import com.oplus.pantaconnect.agents.ConnectParams;
import com.oplus.pantaconnect.agents.ExtensionArgs;
import com.oplus.pantaconnect.sdk.RequestScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ConnectionExtension {
    ConnectParams connectionOptions();

    long getConnectionId();

    RequestScope getRequestScope();

    String getType();

    void setAgentExtension(ExtensionArgs extensionArgs);

    void setConnectionInfo(ByteString byteString);
}
