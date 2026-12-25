package com.oplus.keyguard;

import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class VFXController$closeSOAVFX$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VFXController this$0;

    public /* synthetic */ VFXController$closeSOAVFX$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.hideVFX();
                this.this$0.closeVFX();
                break;
            case 1:
                VFXController vFXController = this.this$0;
                vFXController.getClass();
                vFXController.updateVFX(null, 2, VFXController.getAnimationProgress(0.0f), this.this$0.mDefaultCenter, 0.0f, 0.0f, KeyguardVFXController.ANIMATION_SOA, null, false);
                break;
            case 2:
                if (this.this$0.mSOAState.get() == 3) {
                    KgdLogUtil.i("KeyguardVFXController", "timeout and run closeSOAVFX");
                    VFXController vFXController2 = this.this$0;
                    KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                    VFXController$closeSOAVFX$1 vFXController$closeSOAVFX$1 = new VFXController$closeSOAVFX$1(0);
                    vFXController$closeSOAVFX$1.this$0 = vFXController2;
                    VarHandle.storeStoreFence();
                    companion.runOnAnimThread(vFXController$closeSOAVFX$1);
                    break;
                }
                break;
            default:
                if (this.this$0.mSOAState.get() == 3) {
                    VFXController.access$removeShowVFXTimeoutCallbacks(this.this$0);
                    KeyguardThreadUtil.Companion.getAnimHandler().postDelayed(this.this$0.mShowVFXTimeout, 3000L);
                    break;
                }
                break;
        }
    }
}
