package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import platform.test.motion.compose.values.MotionTestValueKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileMotionTestKeys {
    public static final TileMotionTestKeys INSTANCE = new TileMotionTestKeys();
    private static final MotionTestValueKey Squishness = new MotionTestValueKey("tile_squishiness");

    private TileMotionTestKeys() {
    }

    public final MotionTestValueKey getSquishness() {
        return Squishness;
    }
}
