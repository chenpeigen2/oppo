package com.android.systemui.statusbar.pipeline.wifi.shared.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WifiScanEntry {
    private final String ssid;

    public WifiScanEntry(String str) {
        this.ssid = str;
    }

    public final String component1() {
        return this.ssid;
    }

    public final WifiScanEntry copy(String str) {
        return new WifiScanEntry(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WifiScanEntry) && Intrinsics.areEqual(this.ssid, ((WifiScanEntry) obj).ssid);
    }

    public final String getSsid() {
        return this.ssid;
    }

    public final int hashCode() {
        return this.ssid.hashCode();
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("WifiScanEntry(ssid=", this.ssid, ")");
    }
}
