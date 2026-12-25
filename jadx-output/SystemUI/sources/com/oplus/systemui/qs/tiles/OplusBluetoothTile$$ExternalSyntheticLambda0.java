package com.oplus.systemui.qs.tiles;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusBluetoothTile$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ OplusBluetoothTile f$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusBluetoothTile oplusBluetoothTile = this.f$0;
        OplusQSDetailInteractor oplusQSDetailInteractor = oplusBluetoothTile.mDetailInteractor;
        int bluetoothState = oplusBluetoothTile.mController.getBluetoothState();
        if (bluetoothState != 10) {
            return;
        }
        boolean zIsShowing = oplusQSDetailInteractor.isShowing();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, "OplusBluetoothTile", KeyguardLogger$$ExternalSyntheticOutline0.m("mRecheckRunnable:", zIsShowing, ",", bluetoothState));
        }
        oplusQSDetailInteractor.updateSwitchState(false);
    }
}
