package com.android.compose.theme.typography;

import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TypographyTokens {
    private final TextStyle bodyLarge;
    private final TextStyle bodyLargeEmphasized;
    private final TextStyle bodyMedium;
    private final TextStyle bodyMediumEmphasized;
    private final TextStyle bodySmall;
    private final TextStyle bodySmallEmphasized;
    private final TextStyle displayLarge;
    private final TextStyle displayLargeEmphasized;
    private final TextStyle displayMedium;
    private final TextStyle displayMediumEmphasized;
    private final TextStyle displaySmall;
    private final TextStyle displaySmallEmphasized;
    private final TextStyle headlineLarge;
    private final TextStyle headlineLargeEmphasized;
    private final TextStyle headlineMedium;
    private final TextStyle headlineMediumEmphasized;
    private final TextStyle headlineSmall;
    private final TextStyle headlineSmallEmphasized;
    private final TextStyle labelLarge;
    private final TextStyle labelLargeEmphasized;
    private final TextStyle labelMedium;
    private final TextStyle labelMediumEmphasized;
    private final TextStyle labelSmall;
    private final TextStyle labelSmallEmphasized;
    private final TextStyle titleLarge;
    private final TextStyle titleLargeEmphasized;
    private final TextStyle titleMedium;
    private final TextStyle titleMediumEmphasized;
    private final TextStyle titleSmall;
    private final TextStyle titleSmallEmphasized;

    public TypographyTokens(TypeScaleTokens typeScaleTokens, VariableFontTypeScaleEmphasizedTokens variableFontTypeScaleEmphasizedTokens) {
        FontFamily bodyLargeFont = typeScaleTokens.getBodyLargeFont();
        FontWeight bodyLargeWeight = typeScaleTokens.getBodyLargeWeight();
        this.bodyLarge = new TextStyle(0L, typeScaleTokens.m5019getBodyLargeSizeXSAIIZE(), bodyLargeWeight, null, bodyLargeFont, typeScaleTokens.m5020getBodyLargeTrackingXSAIIZE(), 0L, 0, 0, typeScaleTokens.m5018getBodyLargeLineHeightXSAIIZE(), null, null, 16645977);
        FontFamily bodyMediumFont = typeScaleTokens.getBodyMediumFont();
        FontWeight bodyMediumWeight = typeScaleTokens.getBodyMediumWeight();
        this.bodyMedium = new TextStyle(0L, typeScaleTokens.m5022getBodyMediumSizeXSAIIZE(), bodyMediumWeight, null, bodyMediumFont, typeScaleTokens.m5023getBodyMediumTrackingXSAIIZE(), 0L, 0, 0, typeScaleTokens.m5021getBodyMediumLineHeightXSAIIZE(), null, null, 16645977);
        FontFamily bodySmallFont = typeScaleTokens.getBodySmallFont();
        FontWeight bodySmallWeight = typeScaleTokens.getBodySmallWeight();
        this.bodySmall = new TextStyle(0L, typeScaleTokens.m5025getBodySmallSizeXSAIIZE(), bodySmallWeight, null, bodySmallFont, typeScaleTokens.m5026getBodySmallTrackingXSAIIZE(), 0L, 0, 0, typeScaleTokens.m5024getBodySmallLineHeightXSAIIZE(), null, null, 16645977);
        FontFamily displayLargeFont = typeScaleTokens.getDisplayLargeFont();
        FontWeight displayLargeWeight = typeScaleTokens.getDisplayLargeWeight();
        this.displayLarge = new TextStyle(0L, typeScaleTokens.m5028getDisplayLargeSizeXSAIIZE(), displayLargeWeight, null, displayLargeFont, typeScaleTokens.m5029getDisplayLargeTrackingXSAIIZE(), 0L, 0, 0, typeScaleTokens.m5027getDisplayLargeLineHeightXSAIIZE(), null, null, 16645977);
        FontFamily displayMediumFont = typeScaleTokens.getDisplayMediumFont();
        FontWeight displayMediumWeight = typeScaleTokens.getDisplayMediumWeight();
        this.displayMedium = new TextStyle(0L, typeScaleTokens.m5031getDisplayMediumSizeXSAIIZE(), displayMediumWeight, null, displayMediumFont, typeScaleTokens.m5032getDisplayMediumTrackingXSAIIZE(), 0L, 0, 0, typeScaleTokens.m5030getDisplayMediumLineHeightXSAIIZE(), null, null, 16645977);
        FontFamily displaySmallFont = typeScaleTokens.getDisplaySmallFont();
        FontWeight displaySmallWeight = typeScaleTokens.getDisplaySmallWeight();
        this.displaySmall = new TextStyle(0L, typeScaleTokens.m5034getDisplaySmallSizeXSAIIZE(), displaySmallWeight, null, displaySmallFont, typeScaleTokens.m5035getDisplaySmallTrackingXSAIIZE(), 0L, 0, 0, typeScaleTokens.m5033getDisplaySmallLineHeightXSAIIZE(), null, null, 16645977);
        FontFamily headlineLargeFont = typeScaleTokens.getHeadlineLargeFont();
        FontWeight headlineLargeWeight = typeScaleTokens.getHeadlineLargeWeight();
        this.headlineLarge = new TextStyle(0L, typeScaleTokens.m5037getHeadlineLargeSizeXSAIIZE(), headlineLargeWeight, null, headlineLargeFont, typeScaleTokens.m5038getHeadlineLargeTrackingXSAIIZE(), 0L, 0, 0, typeScaleTokens.m5036getHeadlineLargeLineHeightXSAIIZE(), null, null, 16645977);
        FontFamily headlineMediumFont = typeScaleTokens.getHeadlineMediumFont();
        FontWeight headlineMediumWeight = typeScaleTokens.getHeadlineMediumWeight();
        this.headlineMedium = new TextStyle(0L, typeScaleTokens.m5040getHeadlineMediumSizeXSAIIZE(), headlineMediumWeight, null, headlineMediumFont, typeScaleTokens.m5041getHeadlineMediumTrackingXSAIIZE(), 0L, 0, 0, typeScaleTokens.m5039getHeadlineMediumLineHeightXSAIIZE(), null, null, 16645977);
        FontFamily headlineSmallFont = typeScaleTokens.getHeadlineSmallFont();
        FontWeight headlineSmallWeight = typeScaleTokens.getHeadlineSmallWeight();
        this.headlineSmall = new TextStyle(0L, typeScaleTokens.m5043getHeadlineSmallSizeXSAIIZE(), headlineSmallWeight, null, headlineSmallFont, typeScaleTokens.m5044getHeadlineSmallTrackingXSAIIZE(), 0L, 0, 0, typeScaleTokens.m5042getHeadlineSmallLineHeightXSAIIZE(), null, null, 16645977);
        FontFamily labelLargeFont = typeScaleTokens.getLabelLargeFont();
        FontWeight labelLargeWeight = typeScaleTokens.getLabelLargeWeight();
        this.labelLarge = new TextStyle(0L, typeScaleTokens.m5046getLabelLargeSizeXSAIIZE(), labelLargeWeight, null, labelLargeFont, typeScaleTokens.m5047getLabelLargeTrackingXSAIIZE(), 0L, 0, 0, typeScaleTokens.m5045getLabelLargeLineHeightXSAIIZE(), null, null, 16645977);
        FontFamily labelMediumFont = typeScaleTokens.getLabelMediumFont();
        FontWeight labelMediumWeight = typeScaleTokens.getLabelMediumWeight();
        this.labelMedium = new TextStyle(0L, typeScaleTokens.m5049getLabelMediumSizeXSAIIZE(), labelMediumWeight, null, labelMediumFont, typeScaleTokens.m5050getLabelMediumTrackingXSAIIZE(), 0L, 0, 0, typeScaleTokens.m5048getLabelMediumLineHeightXSAIIZE(), null, null, 16645977);
        FontFamily labelSmallFont = typeScaleTokens.getLabelSmallFont();
        FontWeight labelSmallWeight = typeScaleTokens.getLabelSmallWeight();
        this.labelSmall = new TextStyle(0L, typeScaleTokens.m5052getLabelSmallSizeXSAIIZE(), labelSmallWeight, null, labelSmallFont, typeScaleTokens.m5053getLabelSmallTrackingXSAIIZE(), 0L, 0, 0, typeScaleTokens.m5051getLabelSmallLineHeightXSAIIZE(), null, null, 16645977);
        FontFamily titleLargeFont = typeScaleTokens.getTitleLargeFont();
        FontWeight titleLargeWeight = typeScaleTokens.getTitleLargeWeight();
        this.titleLarge = new TextStyle(0L, typeScaleTokens.m5055getTitleLargeSizeXSAIIZE(), titleLargeWeight, null, titleLargeFont, typeScaleTokens.m5056getTitleLargeTrackingXSAIIZE(), 0L, 0, 0, typeScaleTokens.m5054getTitleLargeLineHeightXSAIIZE(), null, null, 16645977);
        FontFamily titleMediumFont = typeScaleTokens.getTitleMediumFont();
        FontWeight titleMediumWeight = typeScaleTokens.getTitleMediumWeight();
        this.titleMedium = new TextStyle(0L, typeScaleTokens.m5058getTitleMediumSizeXSAIIZE(), titleMediumWeight, null, titleMediumFont, typeScaleTokens.m5059getTitleMediumTrackingXSAIIZE(), 0L, 0, 0, typeScaleTokens.m5057getTitleMediumLineHeightXSAIIZE(), null, null, 16645977);
        FontFamily titleSmallFont = typeScaleTokens.getTitleSmallFont();
        FontWeight titleSmallWeight = typeScaleTokens.getTitleSmallWeight();
        this.titleSmall = new TextStyle(0L, typeScaleTokens.m5061getTitleSmallSizeXSAIIZE(), titleSmallWeight, null, titleSmallFont, typeScaleTokens.m5062getTitleSmallTrackingXSAIIZE(), 0L, 0, 0, typeScaleTokens.m5060getTitleSmallLineHeightXSAIIZE(), null, null, 16645977);
        FontFamily displayLargeFont2 = variableFontTypeScaleEmphasizedTokens.getDisplayLargeFont();
        long jM5073getDisplayLargeSizeXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5073getDisplayLargeSizeXSAIIZE();
        long jM5072getDisplayLargeLineHeightXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5072getDisplayLargeLineHeightXSAIIZE();
        long jM5074getDisplayLargeTrackingXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5074getDisplayLargeTrackingXSAIIZE();
        FontWeight.Companion companion = FontWeight.Companion;
        this.displayLargeEmphasized = new TextStyle(0L, jM5073getDisplayLargeSizeXSAIIZE, companion.getMedium(), null, displayLargeFont2, jM5074getDisplayLargeTrackingXSAIIZE, 0L, 0, 0, jM5072getDisplayLargeLineHeightXSAIIZE, null, null, 16645977);
        FontFamily displayMediumFont2 = variableFontTypeScaleEmphasizedTokens.getDisplayMediumFont();
        long jM5076getDisplayMediumSizeXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5076getDisplayMediumSizeXSAIIZE();
        long jM5075getDisplayMediumLineHeightXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5075getDisplayMediumLineHeightXSAIIZE();
        this.displayMediumEmphasized = new TextStyle(0L, jM5076getDisplayMediumSizeXSAIIZE, companion.getMedium(), null, displayMediumFont2, variableFontTypeScaleEmphasizedTokens.m5077getDisplayMediumTrackingXSAIIZE(), 0L, 0, 0, jM5075getDisplayMediumLineHeightXSAIIZE, null, null, 16645977);
        FontFamily displaySmallFont2 = variableFontTypeScaleEmphasizedTokens.getDisplaySmallFont();
        long jM5079getDisplaySmallSizeXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5079getDisplaySmallSizeXSAIIZE();
        long jM5078getDisplaySmallLineHeightXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5078getDisplaySmallLineHeightXSAIIZE();
        this.displaySmallEmphasized = new TextStyle(0L, jM5079getDisplaySmallSizeXSAIIZE, companion.getMedium(), null, displaySmallFont2, variableFontTypeScaleEmphasizedTokens.m5080getDisplaySmallTrackingXSAIIZE(), 0L, 0, 0, jM5078getDisplaySmallLineHeightXSAIIZE, null, null, 16645977);
        FontFamily headlineLargeFont2 = variableFontTypeScaleEmphasizedTokens.getHeadlineLargeFont();
        long jM5082getHeadlineLargeSizeXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5082getHeadlineLargeSizeXSAIIZE();
        long jM5081getHeadlineLargeLineHeightXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5081getHeadlineLargeLineHeightXSAIIZE();
        this.headlineLargeEmphasized = new TextStyle(0L, jM5082getHeadlineLargeSizeXSAIIZE, companion.getMedium(), null, headlineLargeFont2, variableFontTypeScaleEmphasizedTokens.m5083getHeadlineLargeTrackingXSAIIZE(), 0L, 0, 0, jM5081getHeadlineLargeLineHeightXSAIIZE, null, null, 16645977);
        FontFamily headlineMediumFont2 = variableFontTypeScaleEmphasizedTokens.getHeadlineMediumFont();
        long jM5085getHeadlineMediumSizeXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5085getHeadlineMediumSizeXSAIIZE();
        long jM5084getHeadlineMediumLineHeightXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5084getHeadlineMediumLineHeightXSAIIZE();
        this.headlineMediumEmphasized = new TextStyle(0L, jM5085getHeadlineMediumSizeXSAIIZE, companion.getMedium(), null, headlineMediumFont2, variableFontTypeScaleEmphasizedTokens.m5086getHeadlineMediumTrackingXSAIIZE(), 0L, 0, 0, jM5084getHeadlineMediumLineHeightXSAIIZE, null, null, 16645977);
        FontFamily headlineSmallFont2 = variableFontTypeScaleEmphasizedTokens.getHeadlineSmallFont();
        long jM5088getHeadlineSmallSizeXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5088getHeadlineSmallSizeXSAIIZE();
        long jM5087getHeadlineSmallLineHeightXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5087getHeadlineSmallLineHeightXSAIIZE();
        this.headlineSmallEmphasized = new TextStyle(0L, jM5088getHeadlineSmallSizeXSAIIZE, companion.getMedium(), null, headlineSmallFont2, variableFontTypeScaleEmphasizedTokens.m5089getHeadlineSmallTrackingXSAIIZE(), 0L, 0, 0, jM5087getHeadlineSmallLineHeightXSAIIZE, null, null, 16645977);
        FontFamily titleLargeFont2 = variableFontTypeScaleEmphasizedTokens.getTitleLargeFont();
        long jM5100getTitleLargeSizeXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5100getTitleLargeSizeXSAIIZE();
        long jM5099getTitleLargeLineHeightXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5099getTitleLargeLineHeightXSAIIZE();
        this.titleLargeEmphasized = new TextStyle(0L, jM5100getTitleLargeSizeXSAIIZE, companion.getMedium(), null, titleLargeFont2, variableFontTypeScaleEmphasizedTokens.m5101getTitleLargeTrackingXSAIIZE(), 0L, 0, 0, jM5099getTitleLargeLineHeightXSAIIZE, null, null, 16645977);
        FontFamily titleMediumFont2 = variableFontTypeScaleEmphasizedTokens.getTitleMediumFont();
        long jM5103getTitleMediumSizeXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5103getTitleMediumSizeXSAIIZE();
        long jM5102getTitleMediumLineHeightXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5102getTitleMediumLineHeightXSAIIZE();
        this.titleMediumEmphasized = new TextStyle(0L, jM5103getTitleMediumSizeXSAIIZE, companion.getSemiBold(), null, titleMediumFont2, variableFontTypeScaleEmphasizedTokens.m5104getTitleMediumTrackingXSAIIZE(), 0L, 0, 0, jM5102getTitleMediumLineHeightXSAIIZE, null, null, 16645977);
        FontFamily titleSmallFont2 = variableFontTypeScaleEmphasizedTokens.getTitleSmallFont();
        long jM5106getTitleSmallSizeXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5106getTitleSmallSizeXSAIIZE();
        long jM5105getTitleSmallLineHeightXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5105getTitleSmallLineHeightXSAIIZE();
        this.titleSmallEmphasized = new TextStyle(0L, jM5106getTitleSmallSizeXSAIIZE, companion.getSemiBold(), null, titleSmallFont2, variableFontTypeScaleEmphasizedTokens.m5107getTitleSmallTrackingXSAIIZE(), 0L, 0, 0, jM5105getTitleSmallLineHeightXSAIIZE, null, null, 16645977);
        FontFamily bodyLargeFont2 = variableFontTypeScaleEmphasizedTokens.getBodyLargeFont();
        long jM5064getBodyLargeSizeXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5064getBodyLargeSizeXSAIIZE();
        long jM5063getBodyLargeLineHeightXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5063getBodyLargeLineHeightXSAIIZE();
        this.bodyLargeEmphasized = new TextStyle(0L, jM5064getBodyLargeSizeXSAIIZE, companion.getMedium(), null, bodyLargeFont2, variableFontTypeScaleEmphasizedTokens.m5065getBodyLargeTrackingXSAIIZE(), 0L, 0, 0, jM5063getBodyLargeLineHeightXSAIIZE, null, null, 16645977);
        FontFamily bodyMediumFont2 = variableFontTypeScaleEmphasizedTokens.getBodyMediumFont();
        long jM5067getBodyMediumSizeXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5067getBodyMediumSizeXSAIIZE();
        long jM5066getBodyMediumLineHeightXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5066getBodyMediumLineHeightXSAIIZE();
        this.bodyMediumEmphasized = new TextStyle(0L, jM5067getBodyMediumSizeXSAIIZE, companion.getMedium(), null, bodyMediumFont2, variableFontTypeScaleEmphasizedTokens.m5068getBodyMediumTrackingXSAIIZE(), 0L, 0, 0, jM5066getBodyMediumLineHeightXSAIIZE, null, null, 16645977);
        FontFamily bodySmallFont2 = variableFontTypeScaleEmphasizedTokens.getBodySmallFont();
        long jM5070getBodySmallSizeXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5070getBodySmallSizeXSAIIZE();
        long jM5069getBodySmallLineHeightXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5069getBodySmallLineHeightXSAIIZE();
        this.bodySmallEmphasized = new TextStyle(0L, jM5070getBodySmallSizeXSAIIZE, companion.getMedium(), null, bodySmallFont2, variableFontTypeScaleEmphasizedTokens.m5071getBodySmallTrackingXSAIIZE(), 0L, 0, 0, jM5069getBodySmallLineHeightXSAIIZE, null, null, 16645977);
        FontFamily labelLargeFont2 = variableFontTypeScaleEmphasizedTokens.getLabelLargeFont();
        long jM5091getLabelLargeSizeXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5091getLabelLargeSizeXSAIIZE();
        long jM5090getLabelLargeLineHeightXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5090getLabelLargeLineHeightXSAIIZE();
        this.labelLargeEmphasized = new TextStyle(0L, jM5091getLabelLargeSizeXSAIIZE, companion.getSemiBold(), null, labelLargeFont2, variableFontTypeScaleEmphasizedTokens.m5092getLabelLargeTrackingXSAIIZE(), 0L, 0, 0, jM5090getLabelLargeLineHeightXSAIIZE, null, null, 16645977);
        FontFamily labelMediumFont2 = variableFontTypeScaleEmphasizedTokens.getLabelMediumFont();
        long jM5094getLabelMediumSizeXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5094getLabelMediumSizeXSAIIZE();
        long jM5093getLabelMediumLineHeightXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5093getLabelMediumLineHeightXSAIIZE();
        this.labelMediumEmphasized = new TextStyle(0L, jM5094getLabelMediumSizeXSAIIZE, companion.getSemiBold(), null, labelMediumFont2, variableFontTypeScaleEmphasizedTokens.m5095getLabelMediumTrackingXSAIIZE(), 0L, 0, 0, jM5093getLabelMediumLineHeightXSAIIZE, null, null, 16645977);
        FontFamily labelSmallFont2 = variableFontTypeScaleEmphasizedTokens.getLabelSmallFont();
        long jM5097getLabelSmallSizeXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5097getLabelSmallSizeXSAIIZE();
        long jM5096getLabelSmallLineHeightXSAIIZE = variableFontTypeScaleEmphasizedTokens.m5096getLabelSmallLineHeightXSAIIZE();
        this.labelSmallEmphasized = new TextStyle(0L, jM5097getLabelSmallSizeXSAIIZE, companion.getSemiBold(), null, labelSmallFont2, variableFontTypeScaleEmphasizedTokens.m5098getLabelSmallTrackingXSAIIZE(), 0L, 0, 0, jM5096getLabelSmallLineHeightXSAIIZE, null, null, 16645977);
    }

    public final TextStyle getBodyLarge() {
        return this.bodyLarge;
    }

    public final TextStyle getBodyLargeEmphasized() {
        return this.bodyLargeEmphasized;
    }

    public final TextStyle getBodyMedium() {
        return this.bodyMedium;
    }

    public final TextStyle getBodyMediumEmphasized() {
        return this.bodyMediumEmphasized;
    }

    public final TextStyle getBodySmall() {
        return this.bodySmall;
    }

    public final TextStyle getBodySmallEmphasized() {
        return this.bodySmallEmphasized;
    }

    public final TextStyle getDisplayLarge() {
        return this.displayLarge;
    }

    public final TextStyle getDisplayLargeEmphasized() {
        return this.displayLargeEmphasized;
    }

    public final TextStyle getDisplayMedium() {
        return this.displayMedium;
    }

    public final TextStyle getDisplayMediumEmphasized() {
        return this.displayMediumEmphasized;
    }

    public final TextStyle getDisplaySmall() {
        return this.displaySmall;
    }

    public final TextStyle getDisplaySmallEmphasized() {
        return this.displaySmallEmphasized;
    }

    public final TextStyle getHeadlineLarge() {
        return this.headlineLarge;
    }

    public final TextStyle getHeadlineLargeEmphasized() {
        return this.headlineLargeEmphasized;
    }

    public final TextStyle getHeadlineMedium() {
        return this.headlineMedium;
    }

    public final TextStyle getHeadlineMediumEmphasized() {
        return this.headlineMediumEmphasized;
    }

    public final TextStyle getHeadlineSmall() {
        return this.headlineSmall;
    }

    public final TextStyle getHeadlineSmallEmphasized() {
        return this.headlineSmallEmphasized;
    }

    public final TextStyle getLabelLarge() {
        return this.labelLarge;
    }

    public final TextStyle getLabelLargeEmphasized() {
        return this.labelLargeEmphasized;
    }

    public final TextStyle getLabelMedium() {
        return this.labelMedium;
    }

    public final TextStyle getLabelMediumEmphasized() {
        return this.labelMediumEmphasized;
    }

    public final TextStyle getLabelSmall() {
        return this.labelSmall;
    }

    public final TextStyle getLabelSmallEmphasized() {
        return this.labelSmallEmphasized;
    }

    public final TextStyle getTitleLarge() {
        return this.titleLarge;
    }

    public final TextStyle getTitleLargeEmphasized() {
        return this.titleLargeEmphasized;
    }

    public final TextStyle getTitleMedium() {
        return this.titleMedium;
    }

    public final TextStyle getTitleMediumEmphasized() {
        return this.titleMediumEmphasized;
    }

    public final TextStyle getTitleSmall() {
        return this.titleSmall;
    }

    public final TextStyle getTitleSmallEmphasized() {
        return this.titleSmallEmphasized;
    }
}
