package com.oplus.systemui.preventmode;

import android.os.Handler;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPreventModeExImpl$mFoldStateListener$1 implements DeviceStateController.StateChangedListener {
    public /* synthetic */ OplusPreventModeExImpl this$0;

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "fold state: ", OplusPreventModeExImpl.TAG);
        OplusSubDisplayUtils.Companion companion = OplusSubDisplayUtils.Companion;
        OplusPreventModeExImpl oplusPreventModeExImpl = this.this$0;
        if (companion.getInstance(oplusPreventModeExImpl.context).getSupportSubDisplay()) {
            if (i != 0) {
                Handler mHandler = oplusPreventModeExImpl.getMHandler();
                if (mHandler != null) {
                    mHandler.removeMessages(2);
                }
                oplusPreventModeExImpl.setMCurrentResult(2);
                return;
            }
            oplusPreventModeExImpl.setMSubDisplayPreventModeEnable(true);
            Handler mHandler2 = oplusPreventModeExImpl.getMHandler();
            if (mHandler2 != null) {
                mHandler2.removeMessages(2);
            }
            Handler mHandler3 = oplusPreventModeExImpl.getMHandler();
            if (mHandler3 != null) {
                mHandler3.sendEmptyMessageDelayed(2, 500L);
            }
        }
    }
}
