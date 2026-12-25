package androidx.media3.common;

import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceInfo {
    public static final String FIELD_MAX_VOLUME;
    public static final String FIELD_MIN_VOLUME;
    public static final String FIELD_PLAYBACK_TYPE;
    public static final String FIELD_ROUTING_CONTROLLER_ID;
    public static final DeviceInfo UNKNOWN;
    public int maxVolume;
    public int minVolume;
    public int playbackType;
    public String routingControllerId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public int maxVolume;
        public int minVolume;
        public final int playbackType;
        public String routingControllerId;

        public Builder(int i) {
            this.playbackType = i;
        }

        public final DeviceInfo build() {
            Preconditions.checkArgument(this.minVolume <= this.maxVolume);
            DeviceInfo deviceInfo = new DeviceInfo();
            deviceInfo.playbackType = this.playbackType;
            deviceInfo.minVolume = this.minVolume;
            deviceInfo.maxVolume = this.maxVolume;
            deviceInfo.routingControllerId = this.routingControllerId;
            VarHandle.storeStoreFence();
            return deviceInfo;
        }

        public Builder setMaxVolume(int i) {
            this.maxVolume = i;
            return this;
        }

        public Builder setMinVolume(int i) {
            this.minVolume = i;
            return this;
        }

        public Builder setRoutingControllerId(String str) {
            Preconditions.checkArgument(this.playbackType != 0 || str == null);
            this.routingControllerId = str;
            return this;
        }
    }

    static {
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.playbackType = 0;
        deviceInfo.minVolume = 0;
        deviceInfo.maxVolume = 0;
        deviceInfo.routingControllerId = null;
        VarHandle.storeStoreFence();
        UNKNOWN = deviceInfo;
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_PLAYBACK_TYPE = Integer.toString(0, 36);
        FIELD_MIN_VOLUME = Integer.toString(1, 36);
        FIELD_MAX_VOLUME = Integer.toString(2, 36);
        FIELD_ROUTING_CONTROLLER_ID = Integer.toString(3, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) obj;
        return this.playbackType == deviceInfo.playbackType && this.minVolume == deviceInfo.minVolume && this.maxVolume == deviceInfo.maxVolume && Objects.equals(this.routingControllerId, deviceInfo.routingControllerId);
    }

    public final int hashCode() {
        int i = (((((527 + this.playbackType) * 31) + this.minVolume) * 31) + this.maxVolume) * 31;
        String str = this.routingControllerId;
        return i + (str == null ? 0 : str.hashCode());
    }
}
