package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothLeBroadcastChannel;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BluetoothUtils$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BluetoothUtils$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((LocalBluetoothManager) obj).getProfileManager();
            case 1:
                return Integer.valueOf(((BluetoothLeBroadcastChannel) obj).getChannelIndex());
            case 2:
                return Integer.valueOf(BluetoothUtils.getGroupId((CachedBluetoothDevice) obj));
            case 3:
                return ((LocalBluetoothProfileManager) obj).getLeAudioBroadcastAssistantProfile();
            case 4:
                return ((LocalBluetoothProfileManager) obj).getLeAudioProfile();
            default:
                return ((LocalBluetoothManager) obj).getCachedDeviceManager();
        }
    }
}
