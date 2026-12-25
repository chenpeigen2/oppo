package com.android.systemui.inputdevice.data.repository;

import android.annotation.SuppressLint;
import android.hardware.input.InputManager;
import android.os.Handler;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InputDeviceRepository {
    public static final Companion Companion = new Companion();
    public static final String TAG = "InputDeviceRepository";
    private final Handler backgroundHandler;
    private final CoroutineScope backgroundScope;

    @SuppressLint({"SharedFlowCreation"})
    private final Flow deviceChange;
    private final InputManager inputManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class DeviceAdded implements DeviceChange {
        public final int deviceId;

        public DeviceAdded(int i) {
            this.deviceId = i;
        }

        public final DeviceAdded copy(int i) {
            return new DeviceAdded(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DeviceAdded) && this.deviceId == ((DeviceAdded) obj).deviceId;
        }

        public final int getDeviceId() {
            return this.deviceId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.deviceId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.deviceId, "DeviceAdded(deviceId=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DeviceChange {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class DeviceRemoved implements DeviceChange {
        public final int deviceId;

        public DeviceRemoved(int i) {
            this.deviceId = i;
        }

        public final DeviceRemoved copy(int i) {
            return new DeviceRemoved(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DeviceRemoved) && this.deviceId == ((DeviceRemoved) obj).deviceId;
        }

        public final int getDeviceId() {
            return this.deviceId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.deviceId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.deviceId, "DeviceRemoved(deviceId=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FreshStart implements DeviceChange {
        public static final FreshStart INSTANCE = new FreshStart();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof FreshStart);
        }

        public final int hashCode() {
            return -375358235;
        }

        public String toString() {
            return "FreshStart";
        }
    }

    public InputDeviceRepository(Handler handler, CoroutineScope coroutineScope, InputManager inputManager) {
        this.backgroundHandler = handler;
        this.backgroundScope = coroutineScope;
        this.inputManager = inputManager;
        this.deviceChange = FlowKt.shareIn(FlowConflatedKt.conflatedCallbackFlow(new InputDeviceRepository$deviceChange$1(this, null)), coroutineScope, SharingStarted.Companion.getLazily(), 1);
    }

    public final Flow getDeviceChange() {
        return this.deviceChange;
    }
}
