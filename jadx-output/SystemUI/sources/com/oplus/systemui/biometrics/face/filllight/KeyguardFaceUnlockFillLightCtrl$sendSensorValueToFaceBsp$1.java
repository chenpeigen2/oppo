package com.oplus.systemui.biometrics.face.filllight;

import android.hardware.face.OplusFaceManager;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardFaceUnlockFillLightCtrl$sendSensorValueToFaceBsp$1 implements Runnable {
    public /* synthetic */ float $value;
    public /* synthetic */ KeyguardFaceUnlockFillLightCtrl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.this$0.mOplusFaceManager == null) {
                this.this$0.mOplusFaceManager = new OplusFaceManager(this.this$0.mContext);
            }
            byte[] bArr = new byte[4];
            ByteBuffer.wrap(bArr).putInt((int) this.$value);
            OplusFaceManager oplusFaceManager = this.this$0.mOplusFaceManager;
            if (oplusFaceManager != null) {
                oplusFaceManager.sendFaceCmd(4, 0, bArr);
            }
        } catch (Exception e) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->".concat("sendSensorValueToFaceBsp Exception " + e));
            }
        }
    }
}
