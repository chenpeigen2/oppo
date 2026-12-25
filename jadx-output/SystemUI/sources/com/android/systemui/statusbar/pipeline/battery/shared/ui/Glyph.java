package com.android.systemui.statusbar.pipeline.battery.shared.ui;

import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface Glyph {
    default void draw(DrawScope drawScope, BatteryColors batteryColors) {
        DrawScope.m3251drawPathLG529CI$default(drawScope, getPath(), batteryColors.mo6786getGlyph0d7_KjU(), null, 0, 60);
    }

    float getHeight();

    Path getPath();

    float getWidth();
}
