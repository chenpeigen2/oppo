package com.oplus.systemui.keyguard.anim.transition;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface WallpaperAnimController {
    default void onConfigChanged() {
    }

    void onSystemWallpaperChange(int i, String str);

    default void onVisibilityChanged() {
    }

    default void onWallpaperSurfaceChanged(int i, String str) {
    }

    void screenOffEvent();

    void screenOnEvent();

    void unlockEventEnd();

    void unlockEventStart();

    void unlockNoAnimEvent();
}
