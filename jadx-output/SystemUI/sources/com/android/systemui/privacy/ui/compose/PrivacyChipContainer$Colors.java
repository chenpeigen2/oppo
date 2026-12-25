package com.android.systemui.privacy.ui.compose;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.compose.theme.AndroidColorScheme;
import com.android.compose.theme.AndroidColorSchemeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyChipContainer$Colors {
    public static final PrivacyChipContainer$Colors INSTANCE = new PrivacyChipContainer$Colors();

    public final long getChevronAndText(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1453512437, i, -1, "com.android.systemui.privacy.ui.compose.PrivacyChipContainer.Colors.<get-chevronAndText> (PrivacyChipContainer.kt:134)");
        }
        long jM1172getOnSurface0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jM1172getOnSurface0d7_KjU;
    }

    public final long getContainer(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1029555647, i, -1, "com.android.systemui.privacy.ui.compose.PrivacyChipContainer.Colors.<get-container> (PrivacyChipContainer.kt:131)");
        }
        long jM5006getSurfaceEffect10d7_KjU = ((AndroidColorScheme) composer.consume(AndroidColorSchemeKt.getLocalAndroidColorScheme())).m5006getSurfaceEffect10d7_KjU();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jM5006getSurfaceEffect10d7_KjU;
    }
}
