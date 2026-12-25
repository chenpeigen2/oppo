package com.android.systemui.qs.shared.ui;

import com.android.compose.animation.scene.ValueKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettings$SharedValues {
    public static final QuickSettings$SharedValues INSTANCE = new QuickSettings$SharedValues();
    private static final ValueKey TilesSquishiness = new ValueKey("QuickSettingsTileSquishiness");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SquishinessValues {
        public static final SquishinessValues INSTANCE = new SquishinessValues();

        public final float getDefault() {
            return 1.0f;
        }

        public final float getGoneSceneStarting() {
            return 0.3f;
        }

        public final float getLockscreenSceneStarting() {
            return 0.3f;
        }

        public final float getOccludedSceneStarting() {
            return 0.3f;
        }
    }

    public final ValueKey getTilesSquishiness() {
        return TilesSquishiness;
    }
}
