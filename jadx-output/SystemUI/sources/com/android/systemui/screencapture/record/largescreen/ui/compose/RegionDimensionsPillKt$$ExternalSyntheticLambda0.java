package com.android.systemui.screencapture.record.largescreen.ui.compose;

import android.content.res.Resources;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RegionDimensionsPillKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        int i = this.f$0;
        int i2 = this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1965737059, iIntValue, -1, "com.android.systemui.screencapture.record.largescreen.ui.compose.RegionDimensionsPill.<anonymous> (RegionDimensionsPill.kt:46)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.screen_capture_region_dimensions, new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}, composer, 0);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextKt.m1734TextNvy7gAk(strStringResource, PaddingKt.m465paddingVpY3zN4(Modifier.Companion, Dp.m4514constructorimpl(16.0f), Dp.m4514constructorimpl(12.0f)), materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), null, materialTheme.getTypography(composer, 0).getTitleMedium().m4236getFontSizeXSAIIZE(), null, FontWeight.Companion.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1572912, 3072, 253864);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
