package com.android.systemui.volume.domain.model;

import android.graphics.drawable.Drawable;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface AudioOutputDevice {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Bluetooth implements AudioOutputDevice {
        private final CachedBluetoothDevice cachedBluetoothDevice;
        private final Drawable icon;
        private final String name;

        public Bluetooth(String str, Drawable drawable, CachedBluetoothDevice cachedBluetoothDevice) {
            this.name = str;
            this.icon = drawable;
            this.cachedBluetoothDevice = cachedBluetoothDevice;
        }

        public final String component1() {
            return this.name;
        }

        public final Drawable component2() {
            return this.icon;
        }

        public final CachedBluetoothDevice component3() {
            return this.cachedBluetoothDevice;
        }

        public final Bluetooth copy(String str, Drawable drawable, CachedBluetoothDevice cachedBluetoothDevice) {
            return new Bluetooth(str, drawable, cachedBluetoothDevice);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Bluetooth)) {
                return false;
            }
            Bluetooth bluetooth = (Bluetooth) obj;
            return Intrinsics.areEqual(this.name, bluetooth.name) && Intrinsics.areEqual(this.icon, bluetooth.icon) && Intrinsics.areEqual(this.cachedBluetoothDevice, bluetooth.cachedBluetoothDevice);
        }

        public final CachedBluetoothDevice getCachedBluetoothDevice() {
            return this.cachedBluetoothDevice;
        }

        @Override // com.android.systemui.volume.domain.model.AudioOutputDevice
        public Drawable getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.volume.domain.model.AudioOutputDevice
        public String getName() {
            return this.name;
        }

        public final int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            Drawable drawable = this.icon;
            return this.cachedBluetoothDevice.hashCode() + ((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31);
        }

        public String toString() {
            return "Bluetooth(name=" + this.name + ", icon=" + this.icon + ", cachedBluetoothDevice=" + this.cachedBluetoothDevice + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BuiltIn implements AudioOutputDevice {
        private final Drawable icon;
        private final String name;

        public BuiltIn(String str, Drawable drawable) {
            this.name = str;
            this.icon = drawable;
        }

        public final String component1() {
            return this.name;
        }

        public final Drawable component2() {
            return this.icon;
        }

        public final BuiltIn copy(String str, Drawable drawable) {
            return new BuiltIn(str, drawable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BuiltIn)) {
                return false;
            }
            BuiltIn builtIn = (BuiltIn) obj;
            return Intrinsics.areEqual(this.name, builtIn.name) && Intrinsics.areEqual(this.icon, builtIn.icon);
        }

        @Override // com.android.systemui.volume.domain.model.AudioOutputDevice
        public Drawable getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.volume.domain.model.AudioOutputDevice
        public String getName() {
            return this.name;
        }

        public final int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            Drawable drawable = this.icon;
            return iHashCode + (drawable == null ? 0 : drawable.hashCode());
        }

        public String toString() {
            return "BuiltIn(name=" + this.name + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Remote implements AudioOutputDevice {
        private final Drawable icon;
        private final String name;

        public Remote(String str, Drawable drawable) {
            this.name = str;
            this.icon = drawable;
        }

        public final String component1() {
            return this.name;
        }

        public final Drawable component2() {
            return this.icon;
        }

        public final Remote copy(String str, Drawable drawable) {
            return new Remote(str, drawable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Remote)) {
                return false;
            }
            Remote remote = (Remote) obj;
            return Intrinsics.areEqual(this.name, remote.name) && Intrinsics.areEqual(this.icon, remote.icon);
        }

        @Override // com.android.systemui.volume.domain.model.AudioOutputDevice
        public Drawable getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.volume.domain.model.AudioOutputDevice
        public String getName() {
            return this.name;
        }

        public final int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            Drawable drawable = this.icon;
            return iHashCode + (drawable == null ? 0 : drawable.hashCode());
        }

        public String toString() {
            return "Remote(name=" + this.name + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Unavailable implements AudioOutputDevice {
        public static final Unavailable INSTANCE = new Unavailable();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Unavailable);
        }

        @Override // com.android.systemui.volume.domain.model.AudioOutputDevice
        public Drawable getIcon() {
            throw new IllegalStateException("Unsupported for unavailable device");
        }

        @Override // com.android.systemui.volume.domain.model.AudioOutputDevice
        public String getName() {
            throw new IllegalStateException("Unsupported for unavailable device");
        }

        public final int hashCode() {
            return -465251659;
        }

        public String toString() {
            return WifiNetworkModelKt.TYPE_UNAVAILABLE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Unknown implements AudioOutputDevice {
        public static final Unknown INSTANCE = new Unknown();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Unknown);
        }

        @Override // com.android.systemui.volume.domain.model.AudioOutputDevice
        public Drawable getIcon() {
            throw new IllegalStateException("Unsupported for unknown device");
        }

        @Override // com.android.systemui.volume.domain.model.AudioOutputDevice
        public String getName() {
            throw new IllegalStateException("Unsupported for unknown device");
        }

        public final int hashCode() {
            return -25976529;
        }

        public String toString() {
            return "Unknown";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Wired implements AudioOutputDevice {
        private final Drawable icon;
        private final String name;

        public Wired(String str, Drawable drawable) {
            this.name = str;
            this.icon = drawable;
        }

        public final String component1() {
            return this.name;
        }

        public final Drawable component2() {
            return this.icon;
        }

        public final Wired copy(String str, Drawable drawable) {
            return new Wired(str, drawable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Wired)) {
                return false;
            }
            Wired wired = (Wired) obj;
            return Intrinsics.areEqual(this.name, wired.name) && Intrinsics.areEqual(this.icon, wired.icon);
        }

        @Override // com.android.systemui.volume.domain.model.AudioOutputDevice
        public Drawable getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.volume.domain.model.AudioOutputDevice
        public String getName() {
            return this.name;
        }

        public final int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            Drawable drawable = this.icon;
            return iHashCode + (drawable == null ? 0 : drawable.hashCode());
        }

        public String toString() {
            return "Wired(name=" + this.name + ", icon=" + this.icon + ")";
        }
    }

    Drawable getIcon();

    String getName();
}
