package androidx.compose.material3;

import androidx.car.app.navigation.model.Maneuver;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.material3.tokens.TypographyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.text.TextStyle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class TypographyKt {
    private static final ProvidableCompositionLocal<Typography> LocalTypography = CompositionLocalKt.staticCompositionLocalOf(new TypographyKt$$ExternalSyntheticLambda0());
    private static final TypographyTokens typographyTokens = new TypographyTokens(null);

    public static final TextStyle fromToken(Typography typography, TypographyKeyTokens typographyKeyTokens) {
        switch (typographyKeyTokens.ordinal()) {
            case 0:
                return typography.getBodyLarge();
            case 1:
                return typography.getBodyMedium();
            case 2:
                return typography.getBodySmall();
            case 3:
                return typography.getDisplayLarge();
            case 4:
                return typography.getDisplayMedium();
            case 5:
                return typography.getDisplaySmall();
            case 6:
                return typography.getHeadlineLarge();
            case 7:
                return typography.getHeadlineMedium();
            case 8:
                return typography.getHeadlineSmall();
            case 9:
                return typography.getLabelLarge();
            case 10:
                return typography.getLabelMedium();
            case 11:
                return typography.getLabelSmall();
            case 12:
                return typography.getTitleLarge();
            case 13:
                return typography.getTitleMedium();
            case 14:
                return typography.getTitleSmall();
            case 15:
                return typography.getBodyLargeEmphasized();
            case 16:
                return typography.getBodyMediumEmphasized();
            case 17:
                return typography.getBodySmallEmphasized();
            case 18:
                return typography.getDisplayLargeEmphasized();
            case 19:
                return typography.getDisplayMediumEmphasized();
            case 20:
                return typography.getDisplaySmallEmphasized();
            case 21:
                return typography.getHeadlineLargeEmphasized();
            case 22:
                return typography.getHeadlineMediumEmphasized();
            case 23:
                return typography.getHeadlineSmallEmphasized();
            case 24:
                return typography.getLabelLargeEmphasized();
            case 25:
                return typography.getLabelMediumEmphasized();
            case 26:
                return typography.getLabelSmallEmphasized();
            case 27:
                return typography.getTitleLargeEmphasized();
            case 28:
                return typography.getTitleMediumEmphasized();
            case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                return typography.getTitleSmallEmphasized();
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
    }

    public static final ProvidableCompositionLocal<Typography> getLocalTypography() {
        return LocalTypography;
    }

    public static final TextStyle getValue(TypographyKeyTokens typographyKeyTokens, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1049072145, i, -1, "androidx.compose.material3.<get-value> (Typography.kt:734)");
        }
        TextStyle textStyleFromToken = fromToken(MaterialTheme.INSTANCE.getTypography(composer, 6), typographyKeyTokens);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return textStyleFromToken;
    }
}
