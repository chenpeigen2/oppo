package com.oplus.pantaconnect.sdk;

import com.oplus.pantaconnect.sdk.connection.ConnectionExtension;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryExtension;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface SdkExtension {
    ConnectionExtension getConnectionExtension();

    DiscoveryExtension getDiscoveryExtension(String str);
}
