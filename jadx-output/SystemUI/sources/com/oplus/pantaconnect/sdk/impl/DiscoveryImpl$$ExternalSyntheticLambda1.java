package com.oplus.pantaconnect.sdk.impl;

import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DiscoveryImpl$$ExternalSyntheticLambda1 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DiscoveryImpl f$0;

    public /* synthetic */ DiscoveryImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.$r8$classId;
        DiscoveryImpl discoveryImpl = this.f$0;
        switch (i) {
            case 0:
                return DiscoveryImpl.stopDiscovery$lambda$5(discoveryImpl);
            default:
                return DiscoveryImpl.stopAdvertising$lambda$7(discoveryImpl);
        }
    }
}
