package com.android.compose.theme.typography;

import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.compose.theme.typography.TypefaceTokens;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TypeScaleTokens {
    private final FontFamily bodyLargeFont;
    public final long bodyLargeLineHeight = TextUnitKt.getSp(24.0d);
    public final long bodyLargeSize = TextUnitKt.getSp(16);
    public final long bodyLargeTracking = TextUnitKt.getSp(0.0d);
    private final FontWeight bodyLargeWeight;
    private final FontFamily bodyMediumFont;
    public final long bodyMediumLineHeight;
    public final long bodyMediumSize;
    public final long bodyMediumTracking;
    private final FontWeight bodyMediumWeight;
    private final FontFamily bodySmallFont;
    public final long bodySmallLineHeight;
    public final long bodySmallSize;
    public final long bodySmallTracking;
    private final FontWeight bodySmallWeight;
    private final FontFamily displayLargeFont;
    public final long displayLargeLineHeight;
    public final long displayLargeSize;
    public final long displayLargeTracking;
    private final FontWeight displayLargeWeight;
    private final FontFamily displayMediumFont;
    public final long displayMediumLineHeight;
    public final long displayMediumSize;
    public final long displayMediumTracking;
    private final FontWeight displayMediumWeight;
    private final FontFamily displaySmallFont;
    public final long displaySmallLineHeight;
    public final long displaySmallSize;
    public final long displaySmallTracking;
    private final FontWeight displaySmallWeight;
    private final FontFamily headlineLargeFont;
    public final long headlineLargeLineHeight;
    public final long headlineLargeSize;
    public final long headlineLargeTracking;
    private final FontWeight headlineLargeWeight;
    private final FontFamily headlineMediumFont;
    public final long headlineMediumLineHeight;
    public final long headlineMediumSize;
    public final long headlineMediumTracking;
    private final FontWeight headlineMediumWeight;
    private final FontFamily headlineSmallFont;
    public final long headlineSmallLineHeight;
    public final long headlineSmallSize;
    public final long headlineSmallTracking;
    private final FontWeight headlineSmallWeight;
    private final FontFamily labelLargeFont;
    public final long labelLargeLineHeight;
    public final long labelLargeSize;
    public final long labelLargeTracking;
    private final FontWeight labelLargeWeight;
    private final FontFamily labelMediumFont;
    public final long labelMediumLineHeight;
    public final long labelMediumSize;
    public final long labelMediumTracking;
    private final FontWeight labelMediumWeight;
    private final FontFamily labelSmallFont;
    public final long labelSmallLineHeight;
    public final long labelSmallSize;
    public final long labelSmallTracking;
    private final FontWeight labelSmallWeight;
    private final FontFamily titleLargeFont;
    public final long titleLargeLineHeight;
    public final long titleLargeSize;
    public final long titleLargeTracking;
    private final FontWeight titleLargeWeight;
    private final FontFamily titleMediumFont;
    public final long titleMediumLineHeight;
    public final long titleMediumSize;
    public final long titleMediumTracking;
    private final FontWeight titleMediumWeight;
    private final FontFamily titleSmallFont;
    public final long titleSmallLineHeight;
    public final long titleSmallSize;
    public final long titleSmallTracking;
    private final FontWeight titleSmallWeight;

    public TypeScaleTokens(TypefaceTokens typefaceTokens) {
        this.bodyLargeFont = typefaceTokens.getPlain();
        TypefaceTokens.Companion companion = TypefaceTokens.Companion;
        this.bodyLargeWeight = companion.getWeightRegular();
        this.bodyMediumFont = typefaceTokens.getPlain();
        this.bodyMediumLineHeight = TextUnitKt.getSp(20.0d);
        this.bodyMediumSize = TextUnitKt.getSp(14);
        this.bodyMediumTracking = TextUnitKt.getSp(0.0d);
        this.bodyMediumWeight = companion.getWeightRegular();
        this.bodySmallFont = typefaceTokens.getPlain();
        this.bodySmallLineHeight = TextUnitKt.getSp(16.0d);
        this.bodySmallSize = TextUnitKt.getSp(12);
        this.bodySmallTracking = TextUnitKt.getSp(0.1d);
        this.bodySmallWeight = companion.getWeightRegular();
        this.displayLargeFont = typefaceTokens.getBrand();
        this.displayLargeLineHeight = TextUnitKt.getSp(64.0d);
        this.displayLargeSize = TextUnitKt.getSp(57);
        this.displayLargeTracking = TextUnitKt.getSp(0.0d);
        this.displayLargeWeight = companion.getWeightRegular();
        this.displayMediumFont = typefaceTokens.getBrand();
        this.displayMediumLineHeight = TextUnitKt.getSp(52.0d);
        this.displayMediumSize = TextUnitKt.getSp(45);
        this.displayMediumTracking = TextUnitKt.getSp(0.0d);
        this.displayMediumWeight = companion.getWeightRegular();
        this.displaySmallFont = typefaceTokens.getBrand();
        this.displaySmallLineHeight = TextUnitKt.getSp(44.0d);
        this.displaySmallSize = TextUnitKt.getSp(36);
        this.displaySmallTracking = TextUnitKt.getSp(0.0d);
        this.displaySmallWeight = companion.getWeightRegular();
        this.headlineLargeFont = typefaceTokens.getBrand();
        this.headlineLargeLineHeight = TextUnitKt.getSp(40.0d);
        this.headlineLargeSize = TextUnitKt.getSp(32);
        this.headlineLargeTracking = TextUnitKt.getSp(0.0d);
        this.headlineLargeWeight = companion.getWeightRegular();
        this.headlineMediumFont = typefaceTokens.getBrand();
        this.headlineMediumLineHeight = TextUnitKt.getSp(36.0d);
        this.headlineMediumSize = TextUnitKt.getSp(28);
        this.headlineMediumTracking = TextUnitKt.getSp(0.0d);
        this.headlineMediumWeight = companion.getWeightRegular();
        this.headlineSmallFont = typefaceTokens.getBrand();
        this.headlineSmallLineHeight = TextUnitKt.getSp(32.0d);
        this.headlineSmallSize = TextUnitKt.getSp(24);
        this.headlineSmallTracking = TextUnitKt.getSp(0.0d);
        this.headlineSmallWeight = companion.getWeightRegular();
        this.labelLargeFont = typefaceTokens.getPlain();
        this.labelLargeLineHeight = TextUnitKt.getSp(20.0d);
        this.labelLargeSize = TextUnitKt.getSp(14);
        this.labelLargeTracking = TextUnitKt.getSp(0.0d);
        this.labelLargeWeight = companion.getWeightMedium();
        this.labelMediumFont = typefaceTokens.getPlain();
        this.labelMediumLineHeight = TextUnitKt.getSp(16.0d);
        this.labelMediumSize = TextUnitKt.getSp(12);
        this.labelMediumTracking = TextUnitKt.getSp(0.1d);
        this.labelMediumWeight = companion.getWeightMedium();
        this.labelSmallFont = typefaceTokens.getPlain();
        this.labelSmallLineHeight = TextUnitKt.getSp(16.0d);
        this.labelSmallSize = TextUnitKt.getSp(11);
        this.labelSmallTracking = TextUnitKt.getSp(0.1d);
        this.labelSmallWeight = companion.getWeightMedium();
        this.titleLargeFont = typefaceTokens.getBrand();
        this.titleLargeLineHeight = TextUnitKt.getSp(28.0d);
        this.titleLargeSize = TextUnitKt.getSp(22);
        this.titleLargeTracking = TextUnitKt.getSp(0.0d);
        this.titleLargeWeight = companion.getWeightRegular();
        this.titleMediumFont = typefaceTokens.getPlain();
        this.titleMediumLineHeight = TextUnitKt.getSp(24.0d);
        this.titleMediumSize = TextUnitKt.getSp(16);
        this.titleMediumTracking = TextUnitKt.getSp(0.0d);
        this.titleMediumWeight = companion.getWeightMedium();
        this.titleSmallFont = typefaceTokens.getPlain();
        this.titleSmallLineHeight = TextUnitKt.getSp(20.0d);
        this.titleSmallSize = TextUnitKt.getSp(14);
        this.titleSmallTracking = TextUnitKt.getSp(0.0d);
        this.titleSmallWeight = companion.getWeightMedium();
    }

    public final FontFamily getBodyLargeFont() {
        return this.bodyLargeFont;
    }

    /* renamed from: getBodyLargeLineHeight-XSAIIZE, reason: not valid java name */
    public final long m5018getBodyLargeLineHeightXSAIIZE() {
        return this.bodyLargeLineHeight;
    }

    /* renamed from: getBodyLargeSize-XSAIIZE, reason: not valid java name */
    public final long m5019getBodyLargeSizeXSAIIZE() {
        return this.bodyLargeSize;
    }

    /* renamed from: getBodyLargeTracking-XSAIIZE, reason: not valid java name */
    public final long m5020getBodyLargeTrackingXSAIIZE() {
        return this.bodyLargeTracking;
    }

    public final FontWeight getBodyLargeWeight() {
        return this.bodyLargeWeight;
    }

    public final FontFamily getBodyMediumFont() {
        return this.bodyMediumFont;
    }

    /* renamed from: getBodyMediumLineHeight-XSAIIZE, reason: not valid java name */
    public final long m5021getBodyMediumLineHeightXSAIIZE() {
        return this.bodyMediumLineHeight;
    }

    /* renamed from: getBodyMediumSize-XSAIIZE, reason: not valid java name */
    public final long m5022getBodyMediumSizeXSAIIZE() {
        return this.bodyMediumSize;
    }

    /* renamed from: getBodyMediumTracking-XSAIIZE, reason: not valid java name */
    public final long m5023getBodyMediumTrackingXSAIIZE() {
        return this.bodyMediumTracking;
    }

    public final FontWeight getBodyMediumWeight() {
        return this.bodyMediumWeight;
    }

    public final FontFamily getBodySmallFont() {
        return this.bodySmallFont;
    }

    /* renamed from: getBodySmallLineHeight-XSAIIZE, reason: not valid java name */
    public final long m5024getBodySmallLineHeightXSAIIZE() {
        return this.bodySmallLineHeight;
    }

    /* renamed from: getBodySmallSize-XSAIIZE, reason: not valid java name */
    public final long m5025getBodySmallSizeXSAIIZE() {
        return this.bodySmallSize;
    }

    /* renamed from: getBodySmallTracking-XSAIIZE, reason: not valid java name */
    public final long m5026getBodySmallTrackingXSAIIZE() {
        return this.bodySmallTracking;
    }

    public final FontWeight getBodySmallWeight() {
        return this.bodySmallWeight;
    }

    public final FontFamily getDisplayLargeFont() {
        return this.displayLargeFont;
    }

    /* renamed from: getDisplayLargeLineHeight-XSAIIZE, reason: not valid java name */
    public final long m5027getDisplayLargeLineHeightXSAIIZE() {
        return this.displayLargeLineHeight;
    }

    /* renamed from: getDisplayLargeSize-XSAIIZE, reason: not valid java name */
    public final long m5028getDisplayLargeSizeXSAIIZE() {
        return this.displayLargeSize;
    }

    /* renamed from: getDisplayLargeTracking-XSAIIZE, reason: not valid java name */
    public final long m5029getDisplayLargeTrackingXSAIIZE() {
        return this.displayLargeTracking;
    }

    public final FontWeight getDisplayLargeWeight() {
        return this.displayLargeWeight;
    }

    public final FontFamily getDisplayMediumFont() {
        return this.displayMediumFont;
    }

    /* renamed from: getDisplayMediumLineHeight-XSAIIZE, reason: not valid java name */
    public final long m5030getDisplayMediumLineHeightXSAIIZE() {
        return this.displayMediumLineHeight;
    }

    /* renamed from: getDisplayMediumSize-XSAIIZE, reason: not valid java name */
    public final long m5031getDisplayMediumSizeXSAIIZE() {
        return this.displayMediumSize;
    }

    /* renamed from: getDisplayMediumTracking-XSAIIZE, reason: not valid java name */
    public final long m5032getDisplayMediumTrackingXSAIIZE() {
        return this.displayMediumTracking;
    }

    public final FontWeight getDisplayMediumWeight() {
        return this.displayMediumWeight;
    }

    public final FontFamily getDisplaySmallFont() {
        return this.displaySmallFont;
    }

    /* renamed from: getDisplaySmallLineHeight-XSAIIZE, reason: not valid java name */
    public final long m5033getDisplaySmallLineHeightXSAIIZE() {
        return this.displaySmallLineHeight;
    }

    /* renamed from: getDisplaySmallSize-XSAIIZE, reason: not valid java name */
    public final long m5034getDisplaySmallSizeXSAIIZE() {
        return this.displaySmallSize;
    }

    /* renamed from: getDisplaySmallTracking-XSAIIZE, reason: not valid java name */
    public final long m5035getDisplaySmallTrackingXSAIIZE() {
        return this.displaySmallTracking;
    }

    public final FontWeight getDisplaySmallWeight() {
        return this.displaySmallWeight;
    }

    public final FontFamily getHeadlineLargeFont() {
        return this.headlineLargeFont;
    }

    /* renamed from: getHeadlineLargeLineHeight-XSAIIZE, reason: not valid java name */
    public final long m5036getHeadlineLargeLineHeightXSAIIZE() {
        return this.headlineLargeLineHeight;
    }

    /* renamed from: getHeadlineLargeSize-XSAIIZE, reason: not valid java name */
    public final long m5037getHeadlineLargeSizeXSAIIZE() {
        return this.headlineLargeSize;
    }

    /* renamed from: getHeadlineLargeTracking-XSAIIZE, reason: not valid java name */
    public final long m5038getHeadlineLargeTrackingXSAIIZE() {
        return this.headlineLargeTracking;
    }

    public final FontWeight getHeadlineLargeWeight() {
        return this.headlineLargeWeight;
    }

    public final FontFamily getHeadlineMediumFont() {
        return this.headlineMediumFont;
    }

    /* renamed from: getHeadlineMediumLineHeight-XSAIIZE, reason: not valid java name */
    public final long m5039getHeadlineMediumLineHeightXSAIIZE() {
        return this.headlineMediumLineHeight;
    }

    /* renamed from: getHeadlineMediumSize-XSAIIZE, reason: not valid java name */
    public final long m5040getHeadlineMediumSizeXSAIIZE() {
        return this.headlineMediumSize;
    }

    /* renamed from: getHeadlineMediumTracking-XSAIIZE, reason: not valid java name */
    public final long m5041getHeadlineMediumTrackingXSAIIZE() {
        return this.headlineMediumTracking;
    }

    public final FontWeight getHeadlineMediumWeight() {
        return this.headlineMediumWeight;
    }

    public final FontFamily getHeadlineSmallFont() {
        return this.headlineSmallFont;
    }

    /* renamed from: getHeadlineSmallLineHeight-XSAIIZE, reason: not valid java name */
    public final long m5042getHeadlineSmallLineHeightXSAIIZE() {
        return this.headlineSmallLineHeight;
    }

    /* renamed from: getHeadlineSmallSize-XSAIIZE, reason: not valid java name */
    public final long m5043getHeadlineSmallSizeXSAIIZE() {
        return this.headlineSmallSize;
    }

    /* renamed from: getHeadlineSmallTracking-XSAIIZE, reason: not valid java name */
    public final long m5044getHeadlineSmallTrackingXSAIIZE() {
        return this.headlineSmallTracking;
    }

    public final FontWeight getHeadlineSmallWeight() {
        return this.headlineSmallWeight;
    }

    public final FontFamily getLabelLargeFont() {
        return this.labelLargeFont;
    }

    /* renamed from: getLabelLargeLineHeight-XSAIIZE, reason: not valid java name */
    public final long m5045getLabelLargeLineHeightXSAIIZE() {
        return this.labelLargeLineHeight;
    }

    /* renamed from: getLabelLargeSize-XSAIIZE, reason: not valid java name */
    public final long m5046getLabelLargeSizeXSAIIZE() {
        return this.labelLargeSize;
    }

    /* renamed from: getLabelLargeTracking-XSAIIZE, reason: not valid java name */
    public final long m5047getLabelLargeTrackingXSAIIZE() {
        return this.labelLargeTracking;
    }

    public final FontWeight getLabelLargeWeight() {
        return this.labelLargeWeight;
    }

    public final FontFamily getLabelMediumFont() {
        return this.labelMediumFont;
    }

    /* renamed from: getLabelMediumLineHeight-XSAIIZE, reason: not valid java name */
    public final long m5048getLabelMediumLineHeightXSAIIZE() {
        return this.labelMediumLineHeight;
    }

    /* renamed from: getLabelMediumSize-XSAIIZE, reason: not valid java name */
    public final long m5049getLabelMediumSizeXSAIIZE() {
        return this.labelMediumSize;
    }

    /* renamed from: getLabelMediumTracking-XSAIIZE, reason: not valid java name */
    public final long m5050getLabelMediumTrackingXSAIIZE() {
        return this.labelMediumTracking;
    }

    public final FontWeight getLabelMediumWeight() {
        return this.labelMediumWeight;
    }

    public final FontFamily getLabelSmallFont() {
        return this.labelSmallFont;
    }

    /* renamed from: getLabelSmallLineHeight-XSAIIZE, reason: not valid java name */
    public final long m5051getLabelSmallLineHeightXSAIIZE() {
        return this.labelSmallLineHeight;
    }

    /* renamed from: getLabelSmallSize-XSAIIZE, reason: not valid java name */
    public final long m5052getLabelSmallSizeXSAIIZE() {
        return this.labelSmallSize;
    }

    /* renamed from: getLabelSmallTracking-XSAIIZE, reason: not valid java name */
    public final long m5053getLabelSmallTrackingXSAIIZE() {
        return this.labelSmallTracking;
    }

    public final FontWeight getLabelSmallWeight() {
        return this.labelSmallWeight;
    }

    public final FontFamily getTitleLargeFont() {
        return this.titleLargeFont;
    }

    /* renamed from: getTitleLargeLineHeight-XSAIIZE, reason: not valid java name */
    public final long m5054getTitleLargeLineHeightXSAIIZE() {
        return this.titleLargeLineHeight;
    }

    /* renamed from: getTitleLargeSize-XSAIIZE, reason: not valid java name */
    public final long m5055getTitleLargeSizeXSAIIZE() {
        return this.titleLargeSize;
    }

    /* renamed from: getTitleLargeTracking-XSAIIZE, reason: not valid java name */
    public final long m5056getTitleLargeTrackingXSAIIZE() {
        return this.titleLargeTracking;
    }

    public final FontWeight getTitleLargeWeight() {
        return this.titleLargeWeight;
    }

    public final FontFamily getTitleMediumFont() {
        return this.titleMediumFont;
    }

    /* renamed from: getTitleMediumLineHeight-XSAIIZE, reason: not valid java name */
    public final long m5057getTitleMediumLineHeightXSAIIZE() {
        return this.titleMediumLineHeight;
    }

    /* renamed from: getTitleMediumSize-XSAIIZE, reason: not valid java name */
    public final long m5058getTitleMediumSizeXSAIIZE() {
        return this.titleMediumSize;
    }

    /* renamed from: getTitleMediumTracking-XSAIIZE, reason: not valid java name */
    public final long m5059getTitleMediumTrackingXSAIIZE() {
        return this.titleMediumTracking;
    }

    public final FontWeight getTitleMediumWeight() {
        return this.titleMediumWeight;
    }

    public final FontFamily getTitleSmallFont() {
        return this.titleSmallFont;
    }

    /* renamed from: getTitleSmallLineHeight-XSAIIZE, reason: not valid java name */
    public final long m5060getTitleSmallLineHeightXSAIIZE() {
        return this.titleSmallLineHeight;
    }

    /* renamed from: getTitleSmallSize-XSAIIZE, reason: not valid java name */
    public final long m5061getTitleSmallSizeXSAIIZE() {
        return this.titleSmallSize;
    }

    /* renamed from: getTitleSmallTracking-XSAIIZE, reason: not valid java name */
    public final long m5062getTitleSmallTrackingXSAIIZE() {
        return this.titleSmallTracking;
    }

    public final FontWeight getTitleSmallWeight() {
        return this.titleSmallWeight;
    }
}
