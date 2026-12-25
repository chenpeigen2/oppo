package com.android.systemui.unfold.domain.interactor;

import com.android.systemui.display.data.repository.DeviceStateRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DisplaySwitchState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Corrupted implements DisplaySwitchState {
        private final DeviceStateRepository.DeviceState newDeviceState;

        public Corrupted(DeviceStateRepository.DeviceState deviceState) {
            this.newDeviceState = deviceState;
        }

        public final DeviceStateRepository.DeviceState component1() {
            return this.newDeviceState;
        }

        public final Corrupted copy(DeviceStateRepository.DeviceState deviceState) {
            return new Corrupted(deviceState);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Corrupted) && this.newDeviceState == ((Corrupted) obj).newDeviceState;
        }

        @Override // com.android.systemui.unfold.domain.interactor.DisplaySwitchState
        public DeviceStateRepository.DeviceState getNewDeviceState() {
            return this.newDeviceState;
        }

        public final int hashCode() {
            return this.newDeviceState.hashCode();
        }

        public String toString() {
            return "Corrupted(newDeviceState=" + this.newDeviceState + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Idle implements DisplaySwitchState {
        private final DeviceStateRepository.DeviceState newDeviceState;
        public final boolean timedOut;

        public Idle(DeviceStateRepository.DeviceState deviceState, boolean z) {
            this.newDeviceState = deviceState;
            this.timedOut = z;
        }

        public final DeviceStateRepository.DeviceState component1() {
            return this.newDeviceState;
        }

        public final Idle copy(DeviceStateRepository.DeviceState deviceState, boolean z) {
            return new Idle(deviceState, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Idle)) {
                return false;
            }
            Idle idle = (Idle) obj;
            return this.newDeviceState == idle.newDeviceState && this.timedOut == idle.timedOut;
        }

        @Override // com.android.systemui.unfold.domain.interactor.DisplaySwitchState
        public DeviceStateRepository.DeviceState getNewDeviceState() {
            return this.newDeviceState;
        }

        public final boolean getTimedOut() {
            return this.timedOut;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.timedOut) + (this.newDeviceState.hashCode() * 31);
        }

        public String toString() {
            return "Idle(newDeviceState=" + this.newDeviceState + ", timedOut=" + this.timedOut + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Switching implements DisplaySwitchState {
        private final DeviceStateRepository.DeviceState newDeviceState;

        public Switching(DeviceStateRepository.DeviceState deviceState) {
            this.newDeviceState = deviceState;
        }

        public final DeviceStateRepository.DeviceState component1() {
            return this.newDeviceState;
        }

        public final Switching copy(DeviceStateRepository.DeviceState deviceState) {
            return new Switching(deviceState);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Switching) && this.newDeviceState == ((Switching) obj).newDeviceState;
        }

        @Override // com.android.systemui.unfold.domain.interactor.DisplaySwitchState
        public DeviceStateRepository.DeviceState getNewDeviceState() {
            return this.newDeviceState;
        }

        public final int hashCode() {
            return this.newDeviceState.hashCode();
        }

        public String toString() {
            return "Switching(newDeviceState=" + this.newDeviceState + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Unknown implements DisplaySwitchState {
        public static final Unknown INSTANCE = new Unknown();
        private static final DeviceStateRepository.DeviceState newDeviceState = DeviceStateRepository.DeviceState.UNKNOWN;

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Unknown);
        }

        @Override // com.android.systemui.unfold.domain.interactor.DisplaySwitchState
        public DeviceStateRepository.DeviceState getNewDeviceState() {
            return newDeviceState;
        }

        public final int hashCode() {
            return 1214830871;
        }

        public String toString() {
            return "Unknown";
        }
    }

    DeviceStateRepository.DeviceState getNewDeviceState();
}
