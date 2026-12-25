package com.oplus.pantaconnect.sdk.impl;

import com.oplus.pantaconnect.sdk.connection.ConnectionCallback;
import com.oplus.pantaconnect.sdk.discovery.AdvertisingOptions;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryCallback;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryOptions;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DiscoveryImpl$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DiscoveryImpl f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ DiscoveryImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return DiscoveryImpl.startAdvertising$lambda$1(this.f$0, this.f$1, (AdvertisingOptions) this.f$2, (ConnectionCallback) this.f$3);
            default:
                return DiscoveryImpl.startDiscovery$lambda$3(this.f$0, this.f$1, (DiscoveryOptions) this.f$2, (DiscoveryCallback) this.f$3);
        }
    }
}
