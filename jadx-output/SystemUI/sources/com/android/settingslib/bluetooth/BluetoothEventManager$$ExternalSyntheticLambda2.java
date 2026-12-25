package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.util.Log;
import com.oplus.compatui.FantasyWindowDBConstants;
import java.lang.invoke.VarHandle;
import java.sql.Timestamp;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BluetoothEventManager$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ BluetoothEventManager f$0;
    public /* synthetic */ LocalBluetoothLeBroadcast f$1;
    public /* synthetic */ CachedBluetoothDevice f$2;
    public /* synthetic */ int f$3;

    @Override // java.lang.Runnable
    public final void run() {
        BluetoothEventManager bluetoothEventManager = this.f$0;
        LocalBluetoothLeBroadcast localBluetoothLeBroadcast = this.f$1;
        CachedBluetoothDevice cachedBluetoothDevice = this.f$2;
        int i = this.f$3;
        LocalBluetoothManager localBluetoothManager = bluetoothEventManager.mBtManager;
        if (!"com.android.systemui".equals(localBluetoothLeBroadcast.mContext.getPackageName())) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, not a valid caller");
            return;
        }
        List list = BluetoothUtils.BLUETOOTH_DEVICE_CLASS_HEADSET;
        if (!(cachedBluetoothDevice == null ? false : cachedBluetoothDevice.getProfiles().stream().anyMatch(new BluetoothUtils$$ExternalSyntheticLambda7(1)))) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, not a media device");
            return;
        }
        Timestamp bondTimestamp = cachedBluetoothDevice.getBondTimestamp();
        if (bondTimestamp != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - bondTimestamp.getTime();
            if (jCurrentTimeMillis <= 30000) {
                Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, just bond within " + jCurrentTimeMillis);
                return;
            }
        }
        if (!localBluetoothLeBroadcast.isEnabled(null)) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, not broadcasting");
            return;
        }
        BluetoothDevice device = cachedBluetoothDevice.getDevice();
        if (device == null) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, null device");
            return;
        }
        if (BluetoothUtils.hasConnectedBroadcastSourceForBtDevice(device, localBluetoothManager)) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, already has source");
            return;
        }
        String fastPairCustomizedField = BluetoothUtils.getFastPairCustomizedField(device, "REJOIN_LE_BROADCAST_ID");
        if (localBluetoothLeBroadcast.getLatestBroadcastId() != -1 && Objects.equals(fastPairCustomizedField, String.valueOf(localBluetoothLeBroadcast.getLatestBroadcastId()))) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, auto rejoin device");
            return;
        }
        Stream<LocalBluetoothProfile> stream = cachedBluetoothDevice.getProfiles().stream();
        BluetoothUtils$$ExternalSyntheticLambda11 bluetoothUtils$$ExternalSyntheticLambda11 = new BluetoothUtils$$ExternalSyntheticLambda11();
        bluetoothUtils$$ExternalSyntheticLambda11.f$0 = cachedBluetoothDevice;
        VarHandle.storeStoreFence();
        boolean zAnyMatch = stream.anyMatch(bluetoothUtils$$ExternalSyntheticLambda11);
        if (zAnyMatch && i != 29) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, lea sink, not the assistant profile");
            return;
        }
        Stream<LocalBluetoothProfile> stream2 = cachedBluetoothDevice.getProfiles().stream();
        LocalBluetoothLeBroadcast$$ExternalSyntheticLambda1 localBluetoothLeBroadcast$$ExternalSyntheticLambda1 = new LocalBluetoothLeBroadcast$$ExternalSyntheticLambda1();
        localBluetoothLeBroadcast$$ExternalSyntheticLambda1.f$0 = i;
        localBluetoothLeBroadcast$$ExternalSyntheticLambda1.f$1 = cachedBluetoothDevice;
        VarHandle.storeStoreFence();
        boolean zNoneMatch = stream2.noneMatch(localBluetoothLeBroadcast$$ExternalSyntheticLambda1);
        if (!zAnyMatch && !zNoneMatch) {
            Log.d("LocalBluetoothLeBroadcast", "Skip handleProfileConnected, classic sink, not the first profile");
            return;
        }
        Intent intent = new Intent("com.android.settings.action.BLUETOOTH_LE_AUDIO_SHARING_DEVICE_CONNECTED");
        intent.putExtra("BLUETOOTH_DEVICE", device);
        intent.setPackage(FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS);
        Log.d("LocalBluetoothLeBroadcast", "notify device connected, device = " + device.getAnonymizedAddress());
        localBluetoothLeBroadcast.mContext.sendBroadcast(intent);
    }
}
