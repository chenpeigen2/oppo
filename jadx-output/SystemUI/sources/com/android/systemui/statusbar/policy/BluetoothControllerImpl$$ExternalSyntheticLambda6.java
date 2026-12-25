package com.android.systemui.statusbar.policy;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.statusbar.policy.bluetooth.data.repository.ConnectionStatusFetchedCallback;
import com.android.systemui.statusbar.policy.bluetooth.data.repository.ConnectionStatusModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class BluetoothControllerImpl$$ExternalSyntheticLambda6 implements ConnectionStatusFetchedCallback {
    public /* synthetic */ BluetoothControllerImpl f$0;

    @Override // com.android.systemui.statusbar.policy.bluetooth.data.repository.ConnectionStatusFetchedCallback
    public final void onConnectionStatusFetched(ConnectionStatusModel connectionStatusModel) {
        BluetoothControllerImpl bluetoothControllerImpl = this.f$0;
        bluetoothControllerImpl.mLogger.logConnectionStatus(connectionStatusModel.getConnectedDevices(), connectionStatusModel.getMaxConnectionState());
        List<CachedBluetoothDevice> connectedDevices = connectionStatusModel.getConnectedDevices();
        int maxConnectionState = connectionStatusModel.getMaxConnectionState();
        synchronized (bluetoothControllerImpl.mConnectedDevices) {
            bluetoothControllerImpl.mConnectedDevices.clear();
            bluetoothControllerImpl.mConnectedDevices.addAll(connectedDevices);
        }
        if (maxConnectionState != bluetoothControllerImpl.mConnectionState) {
            bluetoothControllerImpl.mConnectionState = maxConnectionState;
            bluetoothControllerImpl.mHandler.sendEmptyMessage(2);
        }
        Executor executor = bluetoothControllerImpl.mBackgroundExecutor;
        BluetoothControllerImpl$$ExternalSyntheticLambda0 bluetoothControllerImpl$$ExternalSyntheticLambda0 = new BluetoothControllerImpl$$ExternalSyntheticLambda0(1);
        bluetoothControllerImpl$$ExternalSyntheticLambda0.f$0 = bluetoothControllerImpl;
        VarHandle.storeStoreFence();
        executor.execute(bluetoothControllerImpl$$ExternalSyntheticLambda0);
    }
}
