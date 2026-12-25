package com.oplus.pantaconnect.sdk.extensions.networkmgr;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SocketOptions implements Options {
    private final String deviceId;
    private final String ip;
    private final int port;

    public /* synthetic */ SocketOptions(String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ SocketOptions copy$default(SocketOptions socketOptions, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = socketOptions.deviceId;
        }
        if ((i2 & 2) != 0) {
            str2 = socketOptions.ip;
        }
        if ((i2 & 4) != 0) {
            i = socketOptions.port;
        }
        return socketOptions.copy(str, str2, i);
    }

    public final String component1() {
        return this.deviceId;
    }

    public final String component2() {
        return this.ip;
    }

    public final int component3() {
        return this.port;
    }

    public final SocketOptions copy(String str, String str2, int i) {
        return new SocketOptions(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SocketOptions)) {
            return false;
        }
        SocketOptions socketOptions = (SocketOptions) obj;
        return Intrinsics.areEqual(this.deviceId, socketOptions.deviceId) && Intrinsics.areEqual(this.ip, socketOptions.ip) && this.port == socketOptions.port;
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.networkmgr.Options
    public String getDeviceId() {
        return this.deviceId;
    }

    public final String getIp() {
        return this.ip;
    }

    public final int getPort() {
        return this.port;
    }

    public int hashCode() {
        return Integer.hashCode(this.port) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.deviceId.hashCode() * 31, 31, this.ip);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SocketOptions(deviceId=");
        sb.append(this.deviceId);
        sb.append(", ip=");
        sb.append(this.ip);
        sb.append(", port=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.port, ')');
    }

    public SocketOptions(String str) {
        this(str, null, 0, 6, null);
    }

    public SocketOptions(String str, String str2) {
        this(str, str2, 0, 4, null);
    }

    public SocketOptions(String str, String str2, int i) {
        this.deviceId = str;
        this.ip = str2;
        this.port = i;
    }

    public SocketOptions() {
        this(null, null, 0, 7, null);
    }
}
