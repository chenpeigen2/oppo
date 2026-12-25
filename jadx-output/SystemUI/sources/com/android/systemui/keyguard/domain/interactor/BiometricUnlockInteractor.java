package com.android.systemui.keyguard.domain.interactor;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.shared.model.BiometricUnlockMode;
import com.android.systemui.keyguard.shared.model.BiometricUnlockSource;
import com.oplusos.systemui.common.util.LogUtil;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BiometricUnlockInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BiometricUnlockInteractor";
    private final KeyguardRepository keyguardRepository;
    private final StateFlow unlockState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public BiometricUnlockInteractor(KeyguardRepository keyguardRepository) {
        this.keyguardRepository = keyguardRepository;
        this.unlockState = keyguardRepository.getBiometricUnlockState();
    }

    public final StateFlow getUnlockState() {
        return this.unlockState;
    }

    public final void setBiometricUnlockState(int i, BiometricUnlockSource biometricUnlockSource) {
        BiometricUnlockMode biometricUnlockMode;
        switch (i) {
            case 0:
                biometricUnlockMode = BiometricUnlockMode.NONE;
                break;
            case 1:
                biometricUnlockMode = BiometricUnlockMode.WAKE_AND_DISMISS;
                break;
            case 2:
                biometricUnlockMode = BiometricUnlockMode.WAKE_AND_DISMISS_PULSING;
                break;
            case 3:
                biometricUnlockMode = BiometricUnlockMode.SHOW_BOUNCER;
                break;
            case 4:
                biometricUnlockMode = BiometricUnlockMode.ONLY_WAKE;
                break;
            case 5:
                biometricUnlockMode = BiometricUnlockMode.DISMISS;
                break;
            case 6:
                biometricUnlockMode = BiometricUnlockMode.WAKE_AND_DISMISS_FROM_DREAM;
                break;
            case 7:
                biometricUnlockMode = BiometricUnlockMode.DISMISS_BOUNCER;
                break;
            case 8:
                biometricUnlockMode = BiometricUnlockMode.NONE_UNLOCKED;
                break;
            case 9:
                biometricUnlockMode = BiometricUnlockMode.ONLY_WAKE_UNLOCKED;
                break;
            default:
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid BiometricUnlockModel value: "));
                return;
        }
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "setBiometricUnlockState: " + biometricUnlockMode, null, 8);
        this.keyguardRepository.setBiometricUnlockState(biometricUnlockMode, biometricUnlockSource);
    }
}
