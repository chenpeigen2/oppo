package androidx.compose.material3;

import androidx.compose.material3.tokens.ScrimTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ScrimDefaults {
    public static final ScrimDefaults INSTANCE = new ScrimDefaults();

    public final long getColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1410314537, i, -1, "androidx.compose.material3.ScrimDefaults.<get-color> (Scrim.kt:86)");
        }
        long value = ColorSchemeKt.getValue(ScrimTokens.INSTANCE.getContainerColor(), composer, 6);
        long jColor = ColorKt.Color(Color.m3002getRedimpl(value), Color.m3001getGreenimpl(value), Color.m2999getBlueimpl(value), 0.32f, Color.m3000getColorSpaceimpl(value));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jColor;
    }
}
