package com.android.systemui.inputmethod.ui.composable;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LayoutSpecsDefaults {
    public static final LayoutSpecsDefaults INSTANCE = new LayoutSpecsDefaults();

    public final LayoutSpecs base(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1009619611, i, -1, "com.android.systemui.inputmethod.ui.composable.LayoutSpecsDefaults.base (ImeSwitcherMenuList.kt:430)");
        }
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        LayoutSpecs layoutSpecs = new LayoutSpecs(null, 0.0f, 0.0f, null, null, materialTheme.getTypography(composer, 0).getTitleMedium(), materialTheme.getTypography(composer, 0).getTitleSmall(), 16287);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return layoutSpecs;
    }

    public final LayoutSpecs largeScreen(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1448963007, i, -1, "com.android.systemui.inputmethod.ui.composable.LayoutSpecsDefaults.largeScreen (ImeSwitcherMenuList.kt:437)");
        }
        float fM4514constructorimpl = Dp.m4514constructorimpl(8.0f);
        PaddingValues paddingValuesM461PaddingValuesa9UjIt4 = PaddingKt.m461PaddingValuesa9UjIt4(Dp.m4514constructorimpl(24.0f), fM4514constructorimpl, Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(8.0f));
        float fM4514constructorimpl2 = Dp.m4514constructorimpl(52.0f);
        float fM4514constructorimpl3 = Dp.m4514constructorimpl(52.0f);
        PaddingValues paddingValuesM460PaddingValuesYgX7TsA$default = PaddingKt.m460PaddingValuesYgX7TsA$default(Dp.m4514constructorimpl(14.0f), 0.0f, 2);
        PaddingValues paddingValuesM459PaddingValuesYgX7TsA = PaddingKt.m459PaddingValuesYgX7TsA(Dp.m4514constructorimpl(14.0f), Dp.m4514constructorimpl(4.0f));
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        LayoutSpecs layoutSpecs = new LayoutSpecs(paddingValuesM461PaddingValuesa9UjIt4, fM4514constructorimpl2, fM4514constructorimpl3, paddingValuesM460PaddingValuesYgX7TsA$default, paddingValuesM459PaddingValuesYgX7TsA, materialTheme.getTypography(composer, 0).getTitleSmall(), materialTheme.getTypography(composer, 0).getLabelMedium(), 15232);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return layoutSpecs;
    }
}
