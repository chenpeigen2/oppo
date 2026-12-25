package com.oplus.systemui.palmunlock.utils;

import android.hardware.face.OplusFaceManager;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.oplusos.systemui.common.util.LogUtil;
import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusFaceManagerHelper$Cmd {
    public static final OplusFaceManagerHelper$Cmd INSTANCE = new OplusFaceManagerHelper$Cmd();

    public static void sendSensorValueToFaceBsp(OplusFaceManager oplusFaceManager, int i, int i2) {
        try {
            byte[] bArr = new byte[4];
            ByteBuffer.wrap(bArr).putInt(i2);
            if (oplusFaceManager != null) {
                oplusFaceManager.sendFaceCmd(4, i, bArr);
            }
        } catch (Exception e) {
            Log.e("OpFaceMgrHelper", "sendSensorValueToFaceBsp: ", e);
        }
    }

    public final void sendCmdPalmAuthCancel(OplusFaceManager oplusFaceManager, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("sendCmdPalmAuthCancel() called palmPossible = ", "OpFaceMgrHelper-->", "SystemUi--Keyguard", z);
        }
        if (z) {
            sendSensorValueToFaceBsp(oplusFaceManager, 2, 0);
        }
    }

    public final void sendCmdPalmAuthStart(OplusFaceManager oplusFaceManager, boolean z, boolean z2, FaceAuthUiEvent faceAuthUiEvent) {
        int i = 1;
        if (faceAuthUiEvent != FaceAuthUiEvent.FACE_AUTH_TRIGGERED_GESTURE_HAND_UP || !z2) {
            if (z && z2) {
                i = 2;
            } else if (!z2) {
                i = -1;
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("sendCmdPalmAuthStart() called , facePossible = ", ", palmPossible = ", ", faceAuthUiEvent = ", z, z2);
            sbM.append(faceAuthUiEvent);
            sbM.append(", value = ");
            sbM.append(i);
            Log.d("SystemUi--Keyguard", "OpFaceMgrHelper-->".concat(sbM.toString()));
        }
        if (i != -1) {
            sendSensorValueToFaceBsp(oplusFaceManager, 2, i);
        }
    }

    public final void sendCmdScreenState(OplusFaceManager oplusFaceManager, boolean z) {
        sendSensorValueToFaceBsp(oplusFaceManager, 4, !z ? 1 : 0);
    }
}
