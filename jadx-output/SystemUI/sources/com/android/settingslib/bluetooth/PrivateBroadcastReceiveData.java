package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PrivateBroadcastReceiveData implements Parcelable {
    public final int broadcastId;
    private final String programInfo;
    private final Set<Integer> selectedChannelIndex;
    private final BluetoothDevice sink;
    public final int sourceId;
    private final LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState state;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<PrivateBroadcastReceiveData> CREATOR = new PrivateBroadcastReceiveData$Companion$CREATOR$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean isValid(PrivateBroadcastReceiveData privateBroadcastReceiveData) {
            if (privateBroadcastReceiveData.getSink() == null || privateBroadcastReceiveData.getSourceId() == -1 || privateBroadcastReceiveData.getBroadcastId() == -1) {
                return false;
            }
            return privateBroadcastReceiveData.getState() == LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState.STREAMING || privateBroadcastReceiveData.getState() == LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState.PAUSED || privateBroadcastReceiveData.getState() == LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState.DECRYPTION_FAILED || privateBroadcastReceiveData.getState() == LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState.PAUSED_BY_RECEIVER;
        }
    }

    public PrivateBroadcastReceiveData(BluetoothDevice bluetoothDevice, int i, int i2, String str, LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState, Set<Integer> set) {
        this.sink = bluetoothDevice;
        this.sourceId = i;
        this.broadcastId = i2;
        this.programInfo = str;
        this.state = localBluetoothLeBroadcastSourceState;
        this.selectedChannelIndex = set;
    }

    public final BluetoothDevice component1() {
        return this.sink;
    }

    public final String component4() {
        return this.programInfo;
    }

    public final LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState component5() {
        return this.state;
    }

    public final Set<Integer> component6() {
        return this.selectedChannelIndex;
    }

    public final PrivateBroadcastReceiveData copy(BluetoothDevice bluetoothDevice, int i, int i2, String str, LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState, Set<Integer> set) {
        return new PrivateBroadcastReceiveData(bluetoothDevice, i, i2, str, localBluetoothLeBroadcastSourceState, set);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivateBroadcastReceiveData)) {
            return false;
        }
        PrivateBroadcastReceiveData privateBroadcastReceiveData = (PrivateBroadcastReceiveData) obj;
        return Intrinsics.areEqual(this.sink, privateBroadcastReceiveData.sink) && this.sourceId == privateBroadcastReceiveData.sourceId && this.broadcastId == privateBroadcastReceiveData.broadcastId && Intrinsics.areEqual(this.programInfo, privateBroadcastReceiveData.programInfo) && this.state == privateBroadcastReceiveData.state && Intrinsics.areEqual(this.selectedChannelIndex, privateBroadcastReceiveData.selectedChannelIndex);
    }

    public final int getBroadcastId() {
        return this.broadcastId;
    }

    public final String getProgramInfo() {
        return this.programInfo;
    }

    public final Set<Integer> getSelectedChannelIndex() {
        return this.selectedChannelIndex;
    }

    public final BluetoothDevice getSink() {
        return this.sink;
    }

    public final int getSourceId() {
        return this.sourceId;
    }

    public final LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState getState() {
        return this.state;
    }

    public final int hashCode() {
        BluetoothDevice bluetoothDevice = this.sink;
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.broadcastId, MonoSpline$$ExternalSyntheticOutline0.m(this.sourceId, (bluetoothDevice == null ? 0 : bluetoothDevice.hashCode()) * 31, 31), 31), 31, this.programInfo);
        LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState = this.state;
        return this.selectedChannelIndex.hashCode() + ((iM + (localBluetoothLeBroadcastSourceState != null ? localBluetoothLeBroadcastSourceState.hashCode() : 0)) * 31);
    }

    public String toString() {
        BluetoothDevice bluetoothDevice = this.sink;
        int i = this.sourceId;
        int i2 = this.broadcastId;
        String str = this.programInfo;
        LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState = this.state;
        Set<Integer> set = this.selectedChannelIndex;
        StringBuilder sb = new StringBuilder("PrivateBroadcastReceiveData(sink=");
        sb.append(bluetoothDevice);
        sb.append(", sourceId=");
        sb.append(i);
        sb.append(", broadcastId=");
        BluetoothUtils$$ExternalSyntheticOutline0.m(i2, ", programInfo=", str, ", state=", sb);
        sb.append(localBluetoothLeBroadcastSourceState);
        sb.append(", selectedChannelIndex=");
        sb.append(set);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.sink, i);
        parcel.writeInt(this.sourceId);
        parcel.writeInt(this.broadcastId);
        parcel.writeString(this.programInfo);
        parcel.writeSerializable(this.state);
        parcel.writeSerializable(new HashSet(this.selectedChannelIndex));
    }
}
