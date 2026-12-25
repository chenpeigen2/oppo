package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothProfile;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BluetoothProfileListenerProxy$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BluetoothProfileListenerProxy f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ BluetoothProfile f$2;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.listener.onServiceConnected(this.f$1, this.f$2);
    }
}
