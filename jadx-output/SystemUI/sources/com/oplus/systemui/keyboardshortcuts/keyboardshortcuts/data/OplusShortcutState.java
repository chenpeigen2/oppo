package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusShortcutState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Active extends OplusShortcutState {
        public final int deviceId;

        public Active(int i) {
            this.deviceId = i;
        }

        public final Active copy(int i) {
            return new Active(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Active) && this.deviceId == ((Active) obj).deviceId;
        }

        public final int getDeviceId() {
            return this.deviceId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.deviceId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.deviceId, "Active(deviceId=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Inactive extends OplusShortcutState {
        public static final Inactive INSTANCE = new Inactive();
    }
}
