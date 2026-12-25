package com.android.systemui.statusbar.policy;

import com.android.systemui.Dumpable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface FlashlightController extends CallbackController, Dumpable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public interface FlashlightListener {
        void onFlashlightAvailabilityChanged(boolean z);

        void onFlashlightChanged(boolean z);

        void onFlashlightError();

        default void onFlashlightLevelChanged(int i) {
        }

        default void onFlashlightTorchValueChanged(int i) {
        }

        default void onNightLightStateChanged(boolean z) {
        }
    }

    int getFlashlightLevel();

    void setFlashlight(boolean z);

    default void setFlashlightColorTemperature(int i) {
    }

    default void setFlashlightFromUser(boolean z) {
    }

    void setFlashlightTorchValue(int i);

    default void setFlashlightWithUsageTrack(boolean z) {
    }

    void setMemoryFlashLevel(int i);
}
