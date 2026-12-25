package com.android.compose.theme.typography;

import androidx.compose.ui.text.font.DeviceFontFamilyName;
import androidx.compose.ui.text.font.DeviceFontFamilyNameFontKt;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontWeight;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TypefaceTokens {
    public static final Companion Companion = new Companion();
    private static final FontWeight WeightMedium;
    private static final FontWeight WeightRegular;
    private final FontFamily bodyLargeEmphasized;
    private final String bodyLargeEmphasizedFont;
    private final FontFamily bodyMediumEmphasized;
    private final String bodyMediumEmphasizedFont;
    private final FontFamily bodySmallEmphasized;
    private final String bodySmallEmphasizedFont;
    private final FontFamily brand;
    private final String brandFont;
    private final FontFamily displayLargeEmphasized;
    private final String displayLargeEmphasizedFont;
    private final FontFamily displayMediumEmphasized;
    private final String displayMediumEmphasizedFont;
    private final FontFamily displaySmallEmphasized;
    private final String displaySmallEmphasizedFont;
    private final FontFamily headlineLargeEmphasized;
    private final String headlineLargeEmphasizedFont;
    private final FontFamily headlineMediumEmphasized;
    private final String headlineMediumEmphasizedFont;
    private final FontFamily headlineSmallEmphasized;
    private final String headlineSmallEmphasizedFont;
    private final FontFamily labelLargeEmphasized;
    private final String labelLargeEmphasizedFont;
    private final FontFamily labelMediumEmphasized;
    private final String labelMediumEmphasizedFont;
    private final FontFamily labelSmallEmphasized;
    private final String labelSmallEmphasizedFont;
    private final FontFamily plain;
    private final String plainFont;
    private final FontFamily titleLargeEmphasized;
    private final String titleLargeEmphasizedFont;
    private final FontFamily titleMediumEmphasized;
    private final String titleMediumEmphasizedFont;
    private final FontFamily titleSmallEmphasized;
    private final String titleSmallEmphasizedFont;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final FontWeight getWeightMedium() {
            return TypefaceTokens.WeightMedium;
        }

        public final FontWeight getWeightRegular() {
            return TypefaceTokens.WeightRegular;
        }
    }

    static {
        FontWeight.Companion companion = FontWeight.Companion;
        WeightMedium = companion.getMedium();
        WeightRegular = companion.getNormal();
    }

    public TypefaceTokens(TypefaceNames typefaceNames) {
        String strM4258constructorimpl = DeviceFontFamilyName.m4258constructorimpl(typefaceNames.getBrand());
        this.brandFont = strM4258constructorimpl;
        String strM4258constructorimpl2 = DeviceFontFamilyName.m4258constructorimpl(typefaceNames.getPlain());
        this.plainFont = strM4258constructorimpl2;
        String strM4258constructorimpl3 = DeviceFontFamilyName.m4258constructorimpl("variable-display-large-emphasized");
        this.displayLargeEmphasizedFont = strM4258constructorimpl3;
        String strM4258constructorimpl4 = DeviceFontFamilyName.m4258constructorimpl("variable-display-medium-emphasized");
        this.displayMediumEmphasizedFont = strM4258constructorimpl4;
        String strM4258constructorimpl5 = DeviceFontFamilyName.m4258constructorimpl("variable-display-small-emphasized");
        this.displaySmallEmphasizedFont = strM4258constructorimpl5;
        String strM4258constructorimpl6 = DeviceFontFamilyName.m4258constructorimpl("variable-headline-large-emphasized");
        this.headlineLargeEmphasizedFont = strM4258constructorimpl6;
        String strM4258constructorimpl7 = DeviceFontFamilyName.m4258constructorimpl("variable-headline-medium-emphasized");
        this.headlineMediumEmphasizedFont = strM4258constructorimpl7;
        String strM4258constructorimpl8 = DeviceFontFamilyName.m4258constructorimpl("variable-headline-small-emphasized");
        this.headlineSmallEmphasizedFont = strM4258constructorimpl8;
        String strM4258constructorimpl9 = DeviceFontFamilyName.m4258constructorimpl("variable-title-large-emphasized");
        this.titleLargeEmphasizedFont = strM4258constructorimpl9;
        String strM4258constructorimpl10 = DeviceFontFamilyName.m4258constructorimpl("variable-title-medium-emphasized");
        this.titleMediumEmphasizedFont = strM4258constructorimpl10;
        String strM4258constructorimpl11 = DeviceFontFamilyName.m4258constructorimpl("variable-title-small-emphasized");
        this.titleSmallEmphasizedFont = strM4258constructorimpl11;
        String strM4258constructorimpl12 = DeviceFontFamilyName.m4258constructorimpl("variable-body-large-emphasized");
        this.bodyLargeEmphasizedFont = strM4258constructorimpl12;
        String strM4258constructorimpl13 = DeviceFontFamilyName.m4258constructorimpl("variable-body-medium-emphasized");
        this.bodyMediumEmphasizedFont = strM4258constructorimpl13;
        String strM4258constructorimpl14 = DeviceFontFamilyName.m4258constructorimpl("variable-body-small-emphasized");
        this.bodySmallEmphasizedFont = strM4258constructorimpl14;
        String strM4258constructorimpl15 = DeviceFontFamilyName.m4258constructorimpl("variable-label-large-emphasized");
        this.labelLargeEmphasizedFont = strM4258constructorimpl15;
        String strM4258constructorimpl16 = DeviceFontFamilyName.m4258constructorimpl("variable-label-medium-emphasized");
        this.labelMediumEmphasizedFont = strM4258constructorimpl16;
        String strM4258constructorimpl17 = DeviceFontFamilyName.m4258constructorimpl("variable-label-small-emphasized");
        this.labelSmallEmphasizedFont = strM4258constructorimpl17;
        FontWeight fontWeight = WeightMedium;
        Font fontM4260Fontvxs03AY$default = DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl, fontWeight, 12);
        FontWeight fontWeight2 = WeightRegular;
        this.brand = FontFamilyKt.FontFamily(fontM4260Fontvxs03AY$default, DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl, fontWeight2, 12));
        this.plain = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl2, fontWeight, 12), DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl2, fontWeight2, 12));
        this.displayLargeEmphasized = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl3, null, 14));
        this.displayMediumEmphasized = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl4, null, 14));
        this.displaySmallEmphasized = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl5, null, 14));
        this.headlineLargeEmphasized = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl6, null, 14));
        this.headlineMediumEmphasized = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl7, null, 14));
        this.headlineSmallEmphasized = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl8, null, 14));
        this.titleLargeEmphasized = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl9, null, 14));
        this.titleMediumEmphasized = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl10, null, 14));
        this.titleSmallEmphasized = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl11, null, 14));
        this.bodyLargeEmphasized = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl12, null, 14));
        this.bodyMediumEmphasized = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl13, null, 14));
        this.bodySmallEmphasized = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl14, null, 14));
        this.labelLargeEmphasized = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl15, null, 14));
        this.labelMediumEmphasized = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl16, null, 14));
        this.labelSmallEmphasized = FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m4260Fontvxs03AY$default(strM4258constructorimpl17, null, 14));
    }

    public final FontFamily getBodyLargeEmphasized() {
        return this.bodyLargeEmphasized;
    }

    public final FontFamily getBodyMediumEmphasized() {
        return this.bodyMediumEmphasized;
    }

    public final FontFamily getBodySmallEmphasized() {
        return this.bodySmallEmphasized;
    }

    public final FontFamily getBrand() {
        return this.brand;
    }

    public final FontFamily getDisplayLargeEmphasized() {
        return this.displayLargeEmphasized;
    }

    public final FontFamily getDisplayMediumEmphasized() {
        return this.displayMediumEmphasized;
    }

    public final FontFamily getDisplaySmallEmphasized() {
        return this.displaySmallEmphasized;
    }

    public final FontFamily getHeadlineLargeEmphasized() {
        return this.headlineLargeEmphasized;
    }

    public final FontFamily getHeadlineMediumEmphasized() {
        return this.headlineMediumEmphasized;
    }

    public final FontFamily getHeadlineSmallEmphasized() {
        return this.headlineSmallEmphasized;
    }

    public final FontFamily getLabelLargeEmphasized() {
        return this.labelLargeEmphasized;
    }

    public final FontFamily getLabelMediumEmphasized() {
        return this.labelMediumEmphasized;
    }

    public final FontFamily getLabelSmallEmphasized() {
        return this.labelSmallEmphasized;
    }

    public final FontFamily getPlain() {
        return this.plain;
    }

    public final FontFamily getTitleLargeEmphasized() {
        return this.titleLargeEmphasized;
    }

    public final FontFamily getTitleMediumEmphasized() {
        return this.titleMediumEmphasized;
    }

    public final FontFamily getTitleSmallEmphasized() {
        return this.titleSmallEmphasized;
    }
}
