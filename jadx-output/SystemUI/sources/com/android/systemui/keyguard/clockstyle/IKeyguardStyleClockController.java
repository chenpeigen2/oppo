package com.android.systemui.keyguard.clockstyle;

import android.os.Bundle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface IKeyguardStyleClockController {
    default int getClockTop() {
        return 0;
    }

    default int getClockTopImmersed() {
        return 0;
    }

    default String getConfigName() {
        return "";
    }

    default Float getDeepSceneViewContainerTranslationY() {
        return Float.valueOf(0.0f);
    }

    default int getKeyguardStyleClockHeight() {
        return 0;
    }

    default int getKeyguardStyleClockHeightImmersed() {
        return 0;
    }

    default String getPkgForCurrentClock() {
        return "";
    }

    default int getSmallClockBottomPositionForNotification() {
        return 0;
    }

    default int getStyleClockBottomPositionForNotification() {
        return 0;
    }

    default int getStyleClockBottomPositionImmersed() {
        return 0;
    }

    default boolean isConfigPackageAsGalleryClock() {
        return false;
    }

    default void requestLiveClockMirrorRedraw() {
    }

    default void setDualClockCityAndTimeZone(Bundle bundle) {
    }

    default void setKeyguardStyleForegroundTranslationY(float f) {
    }

    default void upgradeGraffitiThemeIfNeeded() {
    }
}
