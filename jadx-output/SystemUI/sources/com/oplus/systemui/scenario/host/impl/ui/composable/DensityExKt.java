package com.oplus.systemui.scenario.host.impl.ui.composable;

import android.content.res.Resources;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import com.oplus.systemui.qs.base.res.util.QSFontUtilsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class DensityExKt {
    public static final long lockDpiToSp(int i, Composer composer, int i2) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1054228929, i2, -1, "com.oplus.systemui.scenario.host.impl.ui.composable.lockDpiToSp (DensityEx.kt:23)");
        }
        Resources resources = (Resources) composer.consume(AndroidCompositionLocals_androidKt.getLocalResources());
        Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
        long jMo242toSpkPz2Gy4 = density.mo242toSpkPz2Gy4(QSFontUtilsKt.lockDpiToPx(resources, i, density.getDensity(), density.getFontScale()));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jMo242toSpkPz2Gy4;
    }
}
