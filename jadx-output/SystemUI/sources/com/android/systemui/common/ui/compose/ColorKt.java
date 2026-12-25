package com.android.systemui.common.ui.compose;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import com.android.systemui.common.shared.model.Color;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ColorKt {
    public static final long toColor(Color color, Composer composer, int i) {
        long jColor;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(903599311, i, -1, "com.android.systemui.common.ui.compose.toColor (Color.kt:27)");
        }
        if (color instanceof Color.Loaded) {
            composer.startReplaceGroup(775553499);
            composer.endReplaceGroup();
            jColor = androidx.compose.ui.graphics.ColorKt.Color(((Color.Loaded) color).getColor());
        } else {
            if (!(color instanceof Color.Resource)) {
                throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer, 775548205);
            }
            composer.startReplaceGroup(775556166);
            long jColorResource = ColorResources_androidKt.colorResource(((Color.Resource) color).getColorRes(), composer, 0);
            composer.endReplaceGroup();
            jColor = jColorResource;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jColor;
    }
}
