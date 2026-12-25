package com.oplus.systemui.keyguard.domain.interactor;

import android.content.Context;
import android.util.Log;
import com.android.systemui.keyguard.domain.interactor.OplusKeyguardTransitionInteractorEx;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.power.shared.model.WakefulnessState;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardTransitionInteractorExImpl extends OplusKeyguardTransitionInteractorEx {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusKeyguardTransitionInteractorExImpl";
    private final Context context;
    private final Lazy mBiometricUnlockController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusKeyguardTransitionInteractorExImpl(Context context, Lazy lazy) {
        this.context = context;
        this.mBiometricUnlockController = lazy;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.OplusKeyguardTransitionInteractorEx
    public boolean isInterceptOccludeTransitionWhileFingerprint(WakefulnessModel wakefulnessModel) {
        boolean z = false;
        if (!SmoothTransitionController.Companion.isPanoramicAodEnable(this.context) || ((BiometricUnlockController) this.mBiometricUnlockController.get()).isWakeAndUnlock()) {
            return false;
        }
        if (wakefulnessModel.getInternalWakefulnessState() == WakefulnessState.STARTING_TO_WAKE && wakefulnessModel.getLastWakeReason() == WakeSleepReason.OTHER && wakefulnessModel.getLastWakeReason().getPowerManagerWakeReason() == 98) {
            z = true;
        }
        if (z && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardTransitionInteractorExImpl-->isInterceptOccludeTransitionWhileFingerprint = true");
        }
        return z;
    }
}
