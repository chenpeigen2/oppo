package androidx.compose.ui.text;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.ShadowKt;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.FontWeightKt;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDrawStyleKt;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextGeometricTransformKt;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.util.MathHelpersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SpanStyleKt {
    public static final long DefaultBackgroundColor;
    private static final TextForegroundStyle DefaultColorForegroundStyle;
    public static final long DefaultFontSize = TextUnitKt.getSp(14);
    public static final long DefaultLetterSpacing = TextUnitKt.getSp(0);

    static {
        Color.Companion companion = Color.Companion;
        DefaultBackgroundColor = companion.m3027getTransparent0d7_KjU();
        DefaultColorForegroundStyle = TextForegroundStyle.Companion.m4468from8_81llA(companion.m3018getBlack0d7_KjU());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* renamed from: fastMerge-dSHsh3o, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.text.SpanStyle m4194fastMergedSHsh3o(androidx.compose.ui.text.SpanStyle r24, long r25, androidx.compose.ui.graphics.Brush r27, float r28, long r29, androidx.compose.ui.text.font.FontWeight r31, androidx.compose.ui.text.font.FontStyle r32, androidx.compose.ui.text.font.FontSynthesis r33, androidx.compose.ui.text.font.FontFamily r34, java.lang.String r35, long r36, androidx.compose.ui.text.style.BaselineShift r38, androidx.compose.ui.text.style.TextGeometricTransform r39, androidx.compose.ui.text.intl.LocaleList r40, long r41, androidx.compose.ui.text.style.TextDecoration r43, androidx.compose.ui.graphics.Shadow r44, androidx.compose.ui.text.PlatformSpanStyle r45, androidx.compose.ui.graphics.drawscope.DrawStyle r46) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.SpanStyleKt.m4194fastMergedSHsh3o(androidx.compose.ui.text.SpanStyle, long, androidx.compose.ui.graphics.Brush, float, long, androidx.compose.ui.text.font.FontWeight, androidx.compose.ui.text.font.FontStyle, androidx.compose.ui.text.font.FontSynthesis, androidx.compose.ui.text.font.FontFamily, java.lang.String, long, androidx.compose.ui.text.style.BaselineShift, androidx.compose.ui.text.style.TextGeometricTransform, androidx.compose.ui.text.intl.LocaleList, long, androidx.compose.ui.text.style.TextDecoration, androidx.compose.ui.graphics.Shadow, androidx.compose.ui.text.PlatformSpanStyle, androidx.compose.ui.graphics.drawscope.DrawStyle):androidx.compose.ui.text.SpanStyle");
    }

    public static final SpanStyle lerp(SpanStyle spanStyle, SpanStyle spanStyle2, float f) {
        PlatformSpanStyle platformSpanStyleLerp;
        TextForegroundStyle textForegroundStyleLerp = TextDrawStyleKt.lerp(spanStyle.getTextForegroundStyle$ui_text(), spanStyle2.getTextForegroundStyle$ui_text(), f);
        FontFamily fontFamily = (FontFamily) lerpDiscrete(f, spanStyle.getFontFamily(), spanStyle2.getFontFamily());
        long jM4195lerpTextUnitInheritableC3pnCVY = m4195lerpTextUnitInheritableC3pnCVY(spanStyle.m4190getFontSizeXSAIIZE(), spanStyle2.m4190getFontSizeXSAIIZE(), f);
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.Companion.getNormal();
        }
        FontWeight fontWeight2 = spanStyle2.getFontWeight();
        if (fontWeight2 == null) {
            fontWeight2 = FontWeight.Companion.getNormal();
        }
        FontWeight fontWeightLerp = FontWeightKt.lerp(fontWeight, fontWeight2, f);
        FontStyle fontStyle = (FontStyle) lerpDiscrete(f, spanStyle.m4191getFontStyle4Lr2A7w(), spanStyle2.m4191getFontStyle4Lr2A7w());
        FontSynthesis fontSynthesis = (FontSynthesis) lerpDiscrete(f, spanStyle.m4192getFontSynthesisZQGJjVo(), spanStyle2.m4192getFontSynthesisZQGJjVo());
        String str = (String) lerpDiscrete(f, spanStyle.getFontFeatureSettings(), spanStyle2.getFontFeatureSettings());
        long jM4195lerpTextUnitInheritableC3pnCVY2 = m4195lerpTextUnitInheritableC3pnCVY(spanStyle.m4193getLetterSpacingXSAIIZE(), spanStyle2.m4193getLetterSpacingXSAIIZE(), f);
        BaselineShift baselineShiftM4188getBaselineShift5SSeXJ0 = spanStyle.m4188getBaselineShift5SSeXJ0();
        float f2 = baselineShiftM4188getBaselineShift5SSeXJ0 != null ? baselineShiftM4188getBaselineShift5SSeXJ0.multiplier : 0.0f;
        BaselineShift baselineShiftM4188getBaselineShift5SSeXJ02 = spanStyle2.m4188getBaselineShift5SSeXJ0();
        float fLerp = MathHelpersKt.lerp(f2, baselineShiftM4188getBaselineShift5SSeXJ02 != null ? baselineShiftM4188getBaselineShift5SSeXJ02.multiplier : 0.0f, f);
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = TextGeometricTransform.Companion.getNone$ui_text();
        }
        TextGeometricTransform textGeometricTransform2 = spanStyle2.getTextGeometricTransform();
        if (textGeometricTransform2 == null) {
            textGeometricTransform2 = TextGeometricTransform.Companion.getNone$ui_text();
        }
        TextGeometricTransform textGeometricTransformLerp = TextGeometricTransformKt.lerp(textGeometricTransform, textGeometricTransform2, f);
        LocaleList localeList = (LocaleList) lerpDiscrete(f, spanStyle.getLocaleList(), spanStyle2.getLocaleList());
        long jM3038lerpjxsXWHM = ColorKt.m3038lerpjxsXWHM(spanStyle.m4187getBackground0d7_KjU(), spanStyle2.m4187getBackground0d7_KjU(), f);
        TextDecoration textDecoration = (TextDecoration) lerpDiscrete(f, spanStyle.getTextDecoration(), spanStyle2.getTextDecoration());
        Shadow shadowNullSafeLerp = nullSafeLerp(spanStyle.getShadow(), spanStyle2.getShadow(), f);
        PlatformSpanStyle platformStyle = spanStyle.getPlatformStyle();
        PlatformSpanStyle platformStyle2 = spanStyle2.getPlatformStyle();
        if (platformStyle == null && platformStyle2 == null) {
            platformSpanStyleLerp = null;
        } else {
            if (platformStyle == null) {
                platformStyle = PlatformSpanStyle.Companion.getDefault();
            }
            if (platformStyle2 == null) {
                platformStyle2 = PlatformSpanStyle.Companion.getDefault();
            }
            platformSpanStyleLerp = AndroidTextStyle_androidKt.lerp(platformStyle, platformStyle2, f);
        }
        return new SpanStyle(textForegroundStyleLerp, jM4195lerpTextUnitInheritableC3pnCVY, fontWeightLerp, fontStyle, fontSynthesis, fontFamily, str, jM4195lerpTextUnitInheritableC3pnCVY2, BaselineShift.m4389boximpl(fLerp), textGeometricTransformLerp, localeList, jM3038lerpjxsXWHM, textDecoration, shadowNullSafeLerp, platformSpanStyleLerp, (DrawStyle) lerpDiscrete(f, spanStyle.getDrawStyle(), spanStyle2.getDrawStyle()));
    }

    public static final Object lerpDiscrete(float f, Object obj, Object obj2) {
        return ((double) f) < 0.5d ? obj : obj2;
    }

    /* renamed from: lerpTextUnitInheritable-C3pnCVY, reason: not valid java name */
    public static final long m4195lerpTextUnitInheritableC3pnCVY(long j, long j2, float f) {
        TextUnit.Companion companion = TextUnit.Companion;
        return ((j & 1095216660480L) == 0 || (1095216660480L & j2) == 0) ? ((TextUnit) lerpDiscrete(f, TextUnit.m4582boximpl(j), TextUnit.m4582boximpl(j2))).packedValue : TextUnitKt.m4592lerpC3pnCVY(j, j2, f);
    }

    public static final Shadow nullSafeLerp(Shadow shadow, Shadow shadow2, float f) {
        if (shadow == null && shadow2 == null) {
            return null;
        }
        if (shadow == null) {
            shadow2.getClass();
            long jM3147getColor0d7_KjU = shadow2.m3147getColor0d7_KjU();
            return ShadowKt.lerp(shadow2.m3146copyqcb84PM(ColorKt.Color(Color.m3002getRedimpl(jM3147getColor0d7_KjU), Color.m3001getGreenimpl(jM3147getColor0d7_KjU), Color.m2999getBlueimpl(jM3147getColor0d7_KjU), 0.0f, Color.m3000getColorSpaceimpl(jM3147getColor0d7_KjU)), shadow2.offset, shadow2.blurRadius), shadow2, f);
        }
        if (shadow2 != null) {
            return ShadowKt.lerp(shadow, shadow2, f);
        }
        long jM3147getColor0d7_KjU2 = shadow.m3147getColor0d7_KjU();
        return ShadowKt.lerp(shadow, shadow.m3146copyqcb84PM(ColorKt.Color(Color.m3002getRedimpl(jM3147getColor0d7_KjU2), Color.m3001getGreenimpl(jM3147getColor0d7_KjU2), Color.m2999getBlueimpl(jM3147getColor0d7_KjU2), 0.0f, Color.m3000getColorSpaceimpl(jM3147getColor0d7_KjU2)), shadow.offset, shadow.blurRadius), f);
    }

    public static final SpanStyle resolveSpanStyleDefaults(SpanStyle spanStyle) {
        TextForegroundStyle textForegroundStyleTakeOrElse = spanStyle.getTextForegroundStyle$ui_text().takeOrElse(new SpanStyleKt$$ExternalSyntheticLambda0());
        long jM4190getFontSizeXSAIIZE = spanStyle.m4190getFontSizeXSAIIZE();
        TextUnit.Companion companion = TextUnit.Companion;
        long jM4190getFontSizeXSAIIZE2 = (jM4190getFontSizeXSAIIZE & 1095216660480L) == 0 ? DefaultFontSize : spanStyle.m4190getFontSizeXSAIIZE();
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.Companion.getNormal();
        }
        FontStyle fontStyleM4191getFontStyle4Lr2A7w = spanStyle.m4191getFontStyle4Lr2A7w();
        FontStyle fontStyleM4274boximpl = FontStyle.m4274boximpl(fontStyleM4191getFontStyle4Lr2A7w != null ? fontStyleM4191getFontStyle4Lr2A7w.value : FontStyle.Companion.m4279getNormal_LCdwA());
        FontSynthesis fontSynthesisM4192getFontSynthesisZQGJjVo = spanStyle.m4192getFontSynthesisZQGJjVo();
        FontSynthesis fontSynthesisM4280boximpl = FontSynthesis.m4280boximpl(fontSynthesisM4192getFontSynthesisZQGJjVo != null ? fontSynthesisM4192getFontSynthesisZQGJjVo.value : FontSynthesis.Companion.m4282getAllGVVA2EU());
        FontFamily fontFamily = spanStyle.getFontFamily();
        if (fontFamily == null) {
            fontFamily = FontFamily.Companion.getDefault();
        }
        String fontFeatureSettings = spanStyle.getFontFeatureSettings();
        if (fontFeatureSettings == null) {
            fontFeatureSettings = "";
        }
        long jM4193getLetterSpacingXSAIIZE = (1095216660480L & spanStyle.m4193getLetterSpacingXSAIIZE()) == 0 ? DefaultLetterSpacing : spanStyle.m4193getLetterSpacingXSAIIZE();
        BaselineShift baselineShiftM4188getBaselineShift5SSeXJ0 = spanStyle.m4188getBaselineShift5SSeXJ0();
        float fM4394getNoney9eOQZs = baselineShiftM4188getBaselineShift5SSeXJ0 != null ? baselineShiftM4188getBaselineShift5SSeXJ0.multiplier : BaselineShift.Companion.m4394getNoney9eOQZs();
        if (Float.isNaN(fM4394getNoney9eOQZs)) {
            fM4394getNoney9eOQZs = BaselineShift.Companion.m4394getNoney9eOQZs();
        }
        BaselineShift baselineShiftM4389boximpl = BaselineShift.m4389boximpl(fM4394getNoney9eOQZs);
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = TextGeometricTransform.Companion.getNone$ui_text();
        }
        TextGeometricTransform textGeometricTransform2 = textGeometricTransform;
        LocaleList localeList = spanStyle.getLocaleList();
        if (localeList == null) {
            localeList = LocaleList.Companion.getCurrent();
        }
        LocaleList localeList2 = localeList;
        long jM4187getBackground0d7_KjU = spanStyle.m4187getBackground0d7_KjU();
        if (jM4187getBackground0d7_KjU == 16) {
            jM4187getBackground0d7_KjU = DefaultBackgroundColor;
        }
        long j = jM4187getBackground0d7_KjU;
        TextDecoration textDecoration = spanStyle.getTextDecoration();
        if (textDecoration == null) {
            textDecoration = TextDecoration.Companion.getNone();
        }
        TextDecoration textDecoration2 = textDecoration;
        Shadow shadow = spanStyle.getShadow();
        if (shadow == null) {
            shadow = Shadow.Companion.getNone();
        }
        Shadow shadow2 = shadow;
        PlatformSpanStyle platformStyle = spanStyle.getPlatformStyle();
        DrawStyle drawStyle = spanStyle.getDrawStyle();
        if (drawStyle == null) {
            drawStyle = Fill.INSTANCE;
        }
        return new SpanStyle(textForegroundStyleTakeOrElse, jM4190getFontSizeXSAIIZE2, fontWeight, fontStyleM4274boximpl, fontSynthesisM4280boximpl, fontFamily, fontFeatureSettings, jM4193getLetterSpacingXSAIIZE, baselineShiftM4389boximpl, textGeometricTransform2, localeList2, j, textDecoration2, shadow2, platformStyle, drawStyle);
    }
}
