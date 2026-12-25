package com.oplus.systemui.qs.tiles;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OplusBluetoothTile$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ OplusBluetoothTile f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        OplusBluetoothTile oplusBluetoothTile = this.f$0;
        boolean z = this.f$1;
        int i = OplusBluetoothTile.$r8$clinit;
        oplusBluetoothTile.mController.setBluetoothEnabled(z);
    }
}
