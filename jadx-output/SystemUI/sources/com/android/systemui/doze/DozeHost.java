package com.android.systemui.doze;

import com.android.systemui.keyguard.shared.model.HelpFingerprintAuthenticationStatus;
import com.android.systemui.statusbar.phone.DozeServiceHost$$ExternalSyntheticLambda2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DozeHost {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface Callback {
        default void onAlwaysOnSuppressedChanged(boolean z) {
        }

        default void onFingerprintPulseWhileScreenOff(HelpFingerprintAuthenticationStatus helpFingerprintAuthenticationStatus) {
        }

        default void onNotificationAlerted(DozeServiceHost$$ExternalSyntheticLambda2 dozeServiceHost$$ExternalSyntheticLambda2) {
        }

        default void onPowerSaveChanged() {
        }
    }

    void setAnimateWakeup(boolean z);

    default void setAodDimmingScrim(float f) {
    }

    default void setAodWallpaperDimmingScrim(float f) {
    }

    void setDozeScreenBrightness(float f);

    void setPulsePending(boolean z);
}
