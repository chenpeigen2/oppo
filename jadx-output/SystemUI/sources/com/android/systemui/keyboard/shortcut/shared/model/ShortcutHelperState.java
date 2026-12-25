package com.android.systemui.keyboard.shortcut.shared.model;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ShortcutHelperState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Active implements ShortcutHelperState {
        public final int deviceId;
        public final int displayId;

        public Active(int i, int i2) {
            this.deviceId = i;
            this.displayId = i2;
        }

        public final Active copy(int i, int i2) {
            return new Active(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Active)) {
                return false;
            }
            Active active = (Active) obj;
            return this.deviceId == active.deviceId && this.displayId == active.displayId;
        }

        public final int getDeviceId() {
            return this.deviceId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.displayId) + (Integer.hashCode(this.deviceId) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("Active(deviceId=", this.deviceId, this.displayId, ", displayId=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Inactive implements ShortcutHelperState {
        public static final Inactive INSTANCE = new Inactive();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Inactive);
        }

        public final int hashCode() {
            return 1595827114;
        }

        public String toString() {
            return WifiNetworkModelKt.TYPE_INACTIVE;
        }
    }
}
