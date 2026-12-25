package com.oplus.pantaconnect.sdk.discovery;

import com.oplus.pantaconnect.sdk.carambola;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AdvertisingOptions {
    private final DiscoverableDeviceLevel discoverableDeviceLevel;
    private String extensionType;
    private final DiscoveryStrategy strategy;

    public /* synthetic */ AdvertisingOptions(DiscoveryStrategy discoveryStrategy, DiscoverableDeviceLevel discoverableDeviceLevel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? DiscoveryStrategy.BASED_CONNECT : discoveryStrategy, (i & 2) != 0 ? DiscoverableDeviceLevel.ALL : discoverableDeviceLevel);
    }

    public static /* synthetic */ AdvertisingOptions copy$default(AdvertisingOptions advertisingOptions, DiscoveryStrategy discoveryStrategy, DiscoverableDeviceLevel discoverableDeviceLevel, int i, Object obj) {
        if ((i & 1) != 0) {
            discoveryStrategy = advertisingOptions.strategy;
        }
        if ((i & 2) != 0) {
            discoverableDeviceLevel = advertisingOptions.discoverableDeviceLevel;
        }
        return advertisingOptions.copy(discoveryStrategy, discoverableDeviceLevel);
    }

    public final DiscoveryStrategy component1() {
        return this.strategy;
    }

    public final DiscoverableDeviceLevel component2() {
        return this.discoverableDeviceLevel;
    }

    public final AdvertisingOptions copy(DiscoveryStrategy discoveryStrategy, DiscoverableDeviceLevel discoverableDeviceLevel) {
        return new AdvertisingOptions(discoveryStrategy, discoverableDeviceLevel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdvertisingOptions)) {
            return false;
        }
        AdvertisingOptions advertisingOptions = (AdvertisingOptions) obj;
        return this.strategy == advertisingOptions.strategy && this.discoverableDeviceLevel == advertisingOptions.discoverableDeviceLevel;
    }

    public final DiscoverableDeviceLevel getDiscoverableDeviceLevel() {
        return this.discoverableDeviceLevel;
    }

    public final String getExtensionType() {
        return this.extensionType;
    }

    public final DiscoveryStrategy getStrategy() {
        return this.strategy;
    }

    public int hashCode() {
        return this.discoverableDeviceLevel.hashCode() + (this.strategy.hashCode() * 31);
    }

    public final void setExtensionType(String str) {
        this.extensionType = str;
    }

    public String toString() {
        StringBuilder sbCarambola = carambola.carambola("AdvertisingOptions(strategy=");
        sbCarambola.append(this.strategy);
        sbCarambola.append(", discoverableDeviceLevel=");
        sbCarambola.append(this.discoverableDeviceLevel);
        sbCarambola.append(')');
        return sbCarambola.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdvertisingOptions(DiscoveryStrategy discoveryStrategy) {
        this(discoveryStrategy, null, 2, 0 == true ? 1 : 0);
    }

    public AdvertisingOptions(DiscoveryStrategy discoveryStrategy, DiscoverableDeviceLevel discoverableDeviceLevel) {
        this.strategy = discoveryStrategy;
        this.discoverableDeviceLevel = discoverableDeviceLevel;
        this.extensionType = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdvertisingOptions() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
