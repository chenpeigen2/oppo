package com.oplus.pantaconnect.sdk.discovery;

import com.google.protobuf.ByteString;
import com.oplus.pantaconnect.sdk.RequestScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface DiscoveryExtension {
    ByteString advertisingOptions();

    ByteString discoveryOptions();

    RequestScope getRequestScope();

    String getType();
}
