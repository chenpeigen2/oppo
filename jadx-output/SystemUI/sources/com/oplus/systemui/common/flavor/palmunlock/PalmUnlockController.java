package com.oplus.systemui.common.flavor.palmunlock;

import android.hardware.face.FaceManager;
import android.util.SparseBooleanArray;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.oplus.keyguard.powersave.KeyguardSuperPowerSaveCtrl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PalmUnlockController {
    public void faceAuthCancel() {
    }

    public Object faceAuthStart(FaceAuthUiEvent faceAuthUiEvent, Continuation continuation) {
        return Unit.INSTANCE;
    }

    public void handleFaceEnrollmentsChanged(int i, SparseBooleanArray sparseBooleanArray) {
    }

    public boolean isPalmEnrolled(int i) {
        return false;
    }

    public boolean isPalmUnlockFillLightValid() {
        return false;
    }

    public boolean isPalmUnlockStayOnValid() {
        return false;
    }

    public boolean isPalmUnlockValid() {
        return false;
    }

    public boolean isPalmUnlocked() {
        return false;
    }

    public boolean isRequestPalmUnlockOnly() {
        return false;
    }

    public boolean needSkipOccluded(FaceAuthUiEvent faceAuthUiEvent) {
        return false;
    }

    public void onFaceAuthenticationSucceeded(FaceManager.AuthenticationResult authenticationResult) {
    }

    public void requestStartListenFaceWhenRunning(FaceAuthUiEvent faceAuthUiEvent, boolean z, boolean z2) {
    }

    public void resetMode() {
    }

    public boolean shouldFilterOutAuthVibrate() {
        return false;
    }

    public void switchPalmUnlockWhenSuperPowerChanged(KeyguardSuperPowerSaveCtrl keyguardSuperPowerSaveCtrl) {
    }
}
