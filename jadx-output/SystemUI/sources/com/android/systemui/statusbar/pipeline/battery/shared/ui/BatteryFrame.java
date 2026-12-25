package com.android.systemui.statusbar.pipeline.battery.shared.ui;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathSvgKt;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BatteryFrame {
    public static final BatteryFrame INSTANCE = new BatteryFrame();
    private static final PathSpec bodyPathSpec;
    private static final PathSpec capPathSpec;
    private static final PathSpec pathSpec;

    static {
        Path Path = AndroidPath_androidKt.Path();
        PathSvgKt.addSvg(Path, "M17.5 0H2C0.895431 0 0 0.895431 0 2V10C0 11.1046 0.89543 12 2 12H17.5C18.6046 12 19.5 11.1046 19.5 10V8H19.9231C20.5178 8 21 7.51785 21 6.92308V5.07692C21 4.48215 20.5178 4 19.9231 4H19.5V2C19.5 0.895431 18.6046 0 17.5 0Z");
        pathSpec = new PathSpec(Path, Dp.m4514constructorimpl(21.0f), Dp.m4514constructorimpl(12.0f));
        Path Path2 = AndroidPath_androidKt.Path();
        Path2.addRoundRect(RoundRectKt.m2867RoundRectZAM2FJo(new Rect(0.0f, 0.0f, 24.0f, 13.0f), (Float.floatToRawIntBits(4.0f) << 32) | (Float.floatToRawIntBits(4.0f) & 4294967295L), (Float.floatToRawIntBits(4.0f) << 32) | (Float.floatToRawIntBits(4.0f) & 4294967295L), (Float.floatToRawIntBits(4.0f) << 32) | (Float.floatToRawIntBits(4.0f) & 4294967295L), (Float.floatToRawIntBits(4.0f) << 32) | (Float.floatToRawIntBits(4.0f) & 4294967295L)), Path.Direction.CounterClockwise);
        bodyPathSpec = new PathSpec(Path2, Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(13.0f));
        Path Path3 = AndroidPath_androidKt.Path();
        PathSvgKt.addSvg(Path3, "M0.3333,-0.0037L0,-0.0037L0,6.0234L0.3333,6.0234C0.9777,6.0234 1.5,5.5011 1.5,4.8567L1.5,1.163C1.5,0.5187 0.9777,-0.0037 0.3333,-0.0037Z");
        capPathSpec = new PathSpec(Path3, Dp.m4514constructorimpl(1.5f), Dp.m4514constructorimpl(6.03f));
    }

    public final PathSpec getBodyPathSpec() {
        return bodyPathSpec;
    }

    public final PathSpec getCapPathSpec() {
        return capPathSpec;
    }

    public final PathSpec getPathSpec() {
        return pathSpec;
    }
}
