package com.android.settingslib.bluetooth;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CachedBluetoothDevice$$ExternalSyntheticLambda13 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((CachedBluetoothDevice) obj).dispatchAttributesChanged();
                break;
            case 1:
                ((CachedBluetoothDevice) obj).refresh();
                break;
            default:
                ((CachedBluetoothDevice.Callback) obj).onDeviceAttributesChanged();
                break;
        }
    }
}
