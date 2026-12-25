package com.oplus.systemui.notification.lockscreen.lightos;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface CapsuleLightOSController {
    default void changeBindDirection(boolean z) {
    }

    void init();

    default boolean interceptRequestImmersiveState(int i) {
        return false;
    }

    default void onAnimEnd() {
    }

    default void onAnimStart(boolean z) {
    }

    default void onCapsuleContainerDrag(float f) {
    }

    default void onCapsuleContainerFling(float f) {
    }

    default void resetLightOSViewState() {
    }

    default void updateAnimProgress(float f, boolean z) {
    }
}
