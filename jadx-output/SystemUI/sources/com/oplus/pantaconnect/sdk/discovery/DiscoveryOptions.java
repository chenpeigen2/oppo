package com.oplus.pantaconnect.sdk.discovery;

import com.oplus.pantaconnect.sdk.carambola;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DiscoveryOptions {
    private String extensionType;
    private final DiscoveryStrategy strategy;

    public DiscoveryOptions(DiscoveryStrategy discoveryStrategy) {
        this.strategy = discoveryStrategy;
        this.extensionType = "";
    }

    public static /* synthetic */ DiscoveryOptions copy$default(DiscoveryOptions discoveryOptions, DiscoveryStrategy discoveryStrategy, int i, Object obj) {
        if ((i & 1) != 0) {
            discoveryStrategy = discoveryOptions.strategy;
        }
        return discoveryOptions.copy(discoveryStrategy);
    }

    public final DiscoveryStrategy component1() {
        return this.strategy;
    }

    public final DiscoveryOptions copy(DiscoveryStrategy discoveryStrategy) {
        return new DiscoveryOptions(discoveryStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DiscoveryOptions) && this.strategy == ((DiscoveryOptions) obj).strategy;
    }

    public final String getExtensionType() {
        return this.extensionType;
    }

    public final DiscoveryStrategy getStrategy() {
        return this.strategy;
    }

    public int hashCode() {
        return this.strategy.hashCode();
    }

    public final void setExtensionType(String str) {
        this.extensionType = str;
    }

    public String toString() {
        StringBuilder sbCarambola = carambola.carambola("DiscoveryOptions(strategy=");
        sbCarambola.append(this.strategy);
        sbCarambola.append(')');
        return sbCarambola.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DiscoveryOptions() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ DiscoveryOptions(DiscoveryStrategy discoveryStrategy, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? DiscoveryStrategy.BASED_CONNECT : discoveryStrategy);
    }
}
