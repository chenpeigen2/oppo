package com.oplus.systemui.qs.receiver;

import android.content.IntentFilter;
import com.oplusos.systemui.common.receiver.AbstractReceiver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BluetoothStateReceiver extends AbstractReceiver {
    public static final BluetoothStateReceiver INSTANCE = new BluetoothStateReceiver();

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public void beforeRegister(IntentFilter intentFilter) {
        intentFilter.setPriority(1000);
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{"android.bluetooth.adapter.action.STATE_CHANGED", "android.bluetooth.device.action.PAIRING_REQUEST"};
    }
}
