package androidx.compose.ui.text.platform.extensions;

import android.graphics.Typeface;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import kotlin.ULong;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextPaintExtensions_androidKt {
    public static final SpanStyle applySpanStyle(AndroidTextPaint androidTextPaint, SpanStyle spanStyle, Function4 function4, Density density, boolean z) {
        long jM4584getTypeUIouoOA = TextUnit.m4584getTypeUIouoOA(spanStyle.m4190getFontSizeXSAIIZE());
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4598getSpUIouoOA())) {
            androidTextPaint.setTextSize(density.mo238toPxR2X_6o(spanStyle.m4190getFontSizeXSAIIZE()));
        } else if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4597getEmUIouoOA())) {
            androidTextPaint.setTextSize(TextUnit.m4585getValueimpl(spanStyle.m4190getFontSizeXSAIIZE()) * androidTextPaint.getTextSize());
        }
        if (hasFontAttributes(spanStyle)) {
            FontFamily fontFamily = spanStyle.getFontFamily();
            FontWeight fontWeight = spanStyle.getFontWeight();
            if (fontWeight == null) {
                fontWeight = FontWeight.Companion.getNormal();
            }
            FontStyle fontStyleM4191getFontStyle4Lr2A7w = spanStyle.m4191getFontStyle4Lr2A7w();
            FontStyle fontStyleM4274boximpl = FontStyle.m4274boximpl(fontStyleM4191getFontStyle4Lr2A7w != null ? fontStyleM4191getFontStyle4Lr2A7w.value : FontStyle.Companion.m4279getNormal_LCdwA());
            FontSynthesis fontSynthesisM4192getFontSynthesisZQGJjVo = spanStyle.m4192getFontSynthesisZQGJjVo();
            androidTextPaint.setTypeface((Typeface) function4.invoke(fontFamily, fontWeight, fontStyleM4274boximpl, FontSynthesis.m4280boximpl(fontSynthesisM4192getFontSynthesisZQGJjVo != null ? fontSynthesisM4192getFontSynthesisZQGJjVo.value : FontSynthesis.Companion.m4282getAllGVVA2EU())));
        }
        if (spanStyle.getLocaleList() != null && !Intrinsics.areEqual(spanStyle.getLocaleList(), LocaleList.Companion.getCurrent())) {
            LocaleListHelperMethods.INSTANCE.setTextLocales(androidTextPaint, spanStyle.getLocaleList());
        }
        if (spanStyle.getFontFeatureSettings() != null && !Intrinsics.areEqual(spanStyle.getFontFeatureSettings(), "")) {
            androidTextPaint.setFontFeatureSettings(spanStyle.getFontFeatureSettings());
        }
        if (spanStyle.getTextGeometricTransform() != null && !Intrinsics.areEqual(spanStyle.getTextGeometricTransform(), TextGeometricTransform.Companion.getNone$ui_text())) {
            androidTextPaint.setTextScaleX(spanStyle.getTextGeometricTransform().getScaleX() * androidTextPaint.getTextScaleX());
            androidTextPaint.setTextSkewX(spanStyle.getTextGeometricTransform().getSkewX() + androidTextPaint.getTextSkewX());
        }
        androidTextPaint.m4376setColor8_81llA(spanStyle.m4189getColor0d7_KjU());
        androidTextPaint.m4374setBrush12SF9DM(spanStyle.getBrush(), Size.Companion.m2878getUnspecifiedNHjbRc(), spanStyle.getAlpha());
        androidTextPaint.setShadow(spanStyle.getShadow());
        androidTextPaint.setTextDecoration(spanStyle.getTextDecoration());
        androidTextPaint.setDrawStyle(spanStyle.getDrawStyle());
        if (TextUnitType.m4595equalsimpl0(TextUnit.m4584getTypeUIouoOA(spanStyle.m4193getLetterSpacingXSAIIZE()), companion.m4598getSpUIouoOA()) && TextUnit.m4585getValueimpl(spanStyle.m4193getLetterSpacingXSAIIZE()) != 0.0f) {
            float textScaleX = androidTextPaint.getTextScaleX() * androidTextPaint.getTextSize();
            float fMo238toPxR2X_6o = density.mo238toPxR2X_6o(spanStyle.m4193getLetterSpacingXSAIIZE());
            if (textScaleX != 0.0f) {
                androidTextPaint.setLetterSpacing(fMo238toPxR2X_6o / textScaleX);
            }
        } else if (TextUnitType.m4595equalsimpl0(TextUnit.m4584getTypeUIouoOA(spanStyle.m4193getLetterSpacingXSAIIZE()), companion.m4597getEmUIouoOA())) {
            androidTextPaint.setLetterSpacing(TextUnit.m4585getValueimpl(spanStyle.m4193getLetterSpacingXSAIIZE()));
        }
        long jM4193getLetterSpacingXSAIIZE = spanStyle.m4193getLetterSpacingXSAIIZE();
        long jM4187getBackground0d7_KjU = spanStyle.m4187getBackground0d7_KjU();
        BaselineShift baselineShiftM4188getBaselineShift5SSeXJ0 = spanStyle.m4188getBaselineShift5SSeXJ0();
        boolean z2 = false;
        boolean z3 = z && TextUnitType.m4595equalsimpl0(TextUnit.m4584getTypeUIouoOA(jM4193getLetterSpacingXSAIIZE), companion.m4598getSpUIouoOA()) && TextUnit.m4585getValueimpl(jM4193getLetterSpacingXSAIIZE) != 0.0f;
        Color.Companion companion2 = Color.Companion;
        boolean z4 = (ULong.m10838equalsimpl0(jM4187getBackground0d7_KjU, companion2.m3028getUnspecified0d7_KjU()) || ULong.m10838equalsimpl0(jM4187getBackground0d7_KjU, companion2.m3027getTransparent0d7_KjU())) ? false : true;
        if (baselineShiftM4188getBaselineShift5SSeXJ0 != null) {
            if (Float.compare(baselineShiftM4188getBaselineShift5SSeXJ0.multiplier, BaselineShift.Companion.m4394getNoney9eOQZs()) != 0) {
                z2 = true;
            }
        }
        if (!z3 && !z4 && !z2) {
            return null;
        }
        if (!z3) {
            jM4193getLetterSpacingXSAIIZE = TextUnit.Companion.m4589getUnspecifiedXSAIIZE();
        }
        long j = jM4193getLetterSpacingXSAIIZE;
        if (!z4) {
            jM4187getBackground0d7_KjU = companion2.m3028getUnspecified0d7_KjU();
        }
        return new SpanStyle(0L, 0L, null, null, null, null, null, j, z2 ? baselineShiftM4188getBaselineShift5SSeXJ0 : null, null, null, jM4187getBackground0d7_KjU, null, null, 63103);
    }

    public static final boolean hasFontAttributes(SpanStyle spanStyle) {
        return (spanStyle.getFontFamily() == null && spanStyle.m4191getFontStyle4Lr2A7w() == null && spanStyle.getFontWeight() == null) ? false : true;
    }

    public static final void setTextMotion(AndroidTextPaint androidTextPaint, TextMotion textMotion) {
        if (textMotion == null) {
            textMotion = TextMotion.Companion.getStatic();
        }
        androidTextPaint.setFlags(textMotion.getSubpixelTextPositioning$ui_text() ? androidTextPaint.getFlags() | 128 : androidTextPaint.getFlags() & (-129));
        int iM4473getLinearity4e0Vf04$ui_text = textMotion.m4473getLinearity4e0Vf04$ui_text();
        TextMotion.Linearity.Companion companion = TextMotion.Linearity.Companion;
        if (iM4473getLinearity4e0Vf04$ui_text == companion.m4476getLinear4e0Vf04()) {
            androidTextPaint.setFlags(androidTextPaint.getFlags() | 64);
            androidTextPaint.setHinting(0);
        } else if (iM4473getLinearity4e0Vf04$ui_text == companion.m4475getFontHinting4e0Vf04()) {
            androidTextPaint.getFlags();
            androidTextPaint.setHinting(1);
        } else if (iM4473getLinearity4e0Vf04$ui_text != companion.m4477getNone4e0Vf04()) {
            androidTextPaint.getFlags();
        } else {
            androidTextPaint.getFlags();
            androidTextPaint.setHinting(0);
        }
    }
}
