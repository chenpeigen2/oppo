package com.oplus.keyguard;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardVFXController$mStateChangedListener$1 implements DeviceStateController.StateChangedListener {
    public /* synthetic */ KeyguardVFXController this$0;

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        KeyguardVFXController keyguardVFXController;
        int i2;
        this.this$0.updateStates();
        KeyguardVFXController keyguardVFXController2 = this.this$0;
        boolean z = keyguardVFXController2.mIsFullScreenEnable;
        boolean z2 = keyguardVFXController2.mFullScreenAOD;
        boolean z3 = keyguardVFXController2.mSleeping;
        boolean z4 = this.this$0.mDreaming;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("SOA fold state: ", i, " mIsFullScreenEnable: ", " mFullScreenAOD: ", z);
        KeyguardLogger$$ExternalSyntheticOutline0.m(" mSleeping: ", " mDreaming: ", sbM, z2, z3);
        OplusChargeAnimController$$ExternalSyntheticOutline0.m("KeyguardVFXController", sbM, z4);
        KeyguardVFXController keyguardVFXController3 = this.this$0;
        if (keyguardVFXController3.mIsFullScreenEnable && !keyguardVFXController3.mFullScreenAOD && keyguardVFXController3.mSleeping && (i2 = (keyguardVFXController = this.this$0).mPrevFoldState) == 0 && i != i2) {
            keyguardVFXController.startVFXAnimation(KeyguardVFXController.ANIMATION_SOA, 0, 1, null, -1, keyguardVFXController.mDefaultCenter, 0.0f, 0.0f, true, false);
            VFXController vFXController = this.this$0.mVFXController;
            if (vFXController != null) {
                KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                VFXController$closeSOAVFX$1 vFXController$closeSOAVFX$1 = new VFXController$closeSOAVFX$1(3);
                vFXController$closeSOAVFX$1.this$0 = vFXController;
                VarHandle.storeStoreFence();
                companion.runOnAnimThread(vFXController$closeSOAVFX$1);
            }
        }
        this.this$0.mPrevFoldState = i;
    }
}
