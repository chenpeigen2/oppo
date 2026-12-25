package com.android.systemui.statusbar.quickactions.av.ui.compose;

import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ListItemColors;
import androidx.compose.material3.ListItemDefaults;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ColorsKt {
    public static final ListItemColors itemColors(boolean z, Composer composer, int i) {
        ListItemColors listItemColorsM1399copy5r9EGqc;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1172934685, i, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.itemColors (Colors.kt:25)");
        }
        ColorScheme colorScheme = MaterialTheme.INSTANCE.getColorScheme(composer, 0);
        if (z) {
            composer.startReplaceGroup(-956572169);
            ListItemColors listItemColorsColors = ListItemDefaults.INSTANCE.colors(composer, 0);
            listItemColorsM1399copy5r9EGqc = listItemColorsColors.m1399copy5r9EGqc(colorScheme.m1180getPrimary0d7_KjU(), colorScheme.m1164getOnPrimary0d7_KjU(), (488 & 4) != 0 ? listItemColorsColors.m1420getLeadingIconColor0d7_KjU() : colorScheme.m1164getOnPrimary0d7_KjU(), listItemColorsColors.m1421getOverlineColor0d7_KjU(), (488 & 16) != 0 ? listItemColorsColors.m1430getSupportingTextColor0d7_KjU() : colorScheme.m1164getOnPrimary0d7_KjU(), listItemColorsColors.m1432getTrailingIconColor0d7_KjU(), listItemColorsColors.m1405getDisabledHeadlineColor0d7_KjU(), listItemColorsColors.m1407getDisabledLeadingIconColor0d7_KjU(), listItemColorsColors.m1411getDisabledTrailingIconColor0d7_KjU());
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-956266137);
            ListItemColors listItemColorsColors2 = ListItemDefaults.INSTANCE.colors(composer, 0);
            listItemColorsM1399copy5r9EGqc = listItemColorsColors2.m1399copy5r9EGqc(colorScheme.m1191getSurfaceContainer0d7_KjU(), colorScheme.m1172getOnSurface0d7_KjU(), (488 & 4) != 0 ? listItemColorsColors2.m1420getLeadingIconColor0d7_KjU() : colorScheme.m1172getOnSurface0d7_KjU(), listItemColorsColors2.m1421getOverlineColor0d7_KjU(), (488 & 16) != 0 ? listItemColorsColors2.m1430getSupportingTextColor0d7_KjU() : colorScheme.m1173getOnSurfaceVariant0d7_KjU(), listItemColorsColors2.m1432getTrailingIconColor0d7_KjU(), listItemColorsColors2.m1405getDisabledHeadlineColor0d7_KjU(), listItemColorsColors2.m1407getDisabledLeadingIconColor0d7_KjU(), listItemColorsColors2.m1411getDisabledTrailingIconColor0d7_KjU());
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return listItemColorsM1399copy5r9EGqc;
    }
}
