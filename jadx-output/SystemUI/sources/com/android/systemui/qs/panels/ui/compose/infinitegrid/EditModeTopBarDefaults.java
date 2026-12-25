package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditModeTopBarDefaults {
    public static final EditModeTopBarDefaults INSTANCE = new EditModeTopBarDefaults();

    public final TopAppBarColors editModeTopAppBarColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(350883427, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarDefaults.editModeTopAppBarColors (EditModeTopBar.kt:253)");
        }
        TopAppBarDefaults topAppBarDefaults = TopAppBarDefaults.INSTANCE;
        Color.Companion companion = Color.Companion;
        long jM3027getTransparent0d7_KjU = companion.m3027getTransparent0d7_KjU();
        long jM3027getTransparent0d7_KjU2 = companion.m3027getTransparent0d7_KjU();
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        TopAppBarColors topAppBarColorsM1885topAppBarColors5tl4gsc = topAppBarDefaults.m1885topAppBarColors5tl4gsc(jM3027getTransparent0d7_KjU, jM3027getTransparent0d7_KjU2, 0L, materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), 0L, materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), composer, 54, 20);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return topAppBarColorsM1885topAppBarColors5tl4gsc;
    }

    public final MenuItemColors menuItemColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2132057770, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarDefaults.menuItemColors (EditModeTopBar.kt:243)");
        }
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        long jM1172getOnSurface0d7_KjU = materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU();
        long jM1173getOnSurfaceVariant0d7_KjU = materialTheme.getColorScheme(composer, 0).m1173getOnSurfaceVariant0d7_KjU();
        Color.Companion companion = Color.Companion;
        MenuItemColors menuItemColors = new MenuItemColors(jM1172getOnSurface0d7_KjU, jM1173getOnSurfaceVariant0d7_KjU, companion.m3027getTransparent0d7_KjU(), companion.m3027getTransparent0d7_KjU(), companion.m3027getTransparent0d7_KjU(), companion.m3027getTransparent0d7_KjU());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return menuItemColors;
    }
}
