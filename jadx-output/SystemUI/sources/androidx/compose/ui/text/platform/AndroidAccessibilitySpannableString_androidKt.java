package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TtsAnnotation;
import androidx.compose.ui.text.UrlAnnotation;
import androidx.compose.ui.text.font.AndroidFontUtils_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.GenericFontFamily;
import androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt;
import androidx.compose.ui.text.platform.extensions.TtsAnnotationExtensions_androidKt;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AndroidAccessibilitySpannableString_androidKt {
    public static final SpannableString toAccessibilitySpannableString(AnnotatedString annotatedString, Density density, FontFamily.Resolver resolver, URLSpanCache uRLSpanCache) {
        SpannableString spannableString = new SpannableString(annotatedString.getText());
        List<AnnotatedString.Range> spanStylesOrNull$ui_text = annotatedString.getSpanStylesOrNull$ui_text();
        if (spanStylesOrNull$ui_text != null) {
            int size = spanStylesOrNull$ui_text.size();
            for (int i = 0; i < size; i++) {
                AnnotatedString.Range range = spanStylesOrNull$ui_text.get(i);
                SpanStyle spanStyle = (SpanStyle) range.item;
                int i2 = range.start;
                int i3 = range.end;
                SpanStyle spanStyleM4185copyGSF8kmg = spanStyle.m4185copyGSF8kmg((65534 & 1) != 0 ? spanStyle.m4189getColor0d7_KjU() : 0L, spanStyle.fontSize, spanStyle.fontWeight, spanStyle.fontStyle, spanStyle.fontSynthesis, (65534 & 32) != 0 ? spanStyle.fontFamily : null, spanStyle.fontFeatureSettings, spanStyle.letterSpacing, spanStyle.baselineShift, spanStyle.textGeometricTransform, spanStyle.localeList, spanStyle.background, spanStyle.textDecoration, spanStyle.shadow, spanStyle.platformStyle, spanStyle.drawStyle);
                SpannableExtensions_androidKt.m4380setColorRPmYEkk(spannableString, spanStyleM4185copyGSF8kmg.m4189getColor0d7_KjU(), i2, i3);
                SpannableExtensions_androidKt.m4381setFontSizeKmRG4DE(spannableString, spanStyleM4185copyGSF8kmg.m4190getFontSizeXSAIIZE(), density, i2, i3);
                if (spanStyleM4185copyGSF8kmg.getFontWeight() != null || spanStyleM4185copyGSF8kmg.m4191getFontStyle4Lr2A7w() != null) {
                    FontWeight fontWeight = spanStyleM4185copyGSF8kmg.getFontWeight();
                    if (fontWeight == null) {
                        fontWeight = FontWeight.Companion.getNormal();
                    }
                    FontStyle fontStyleM4191getFontStyle4Lr2A7w = spanStyleM4185copyGSF8kmg.m4191getFontStyle4Lr2A7w();
                    spannableString.setSpan(new StyleSpan(AndroidFontUtils_androidKt.m4254getAndroidTypefaceStyleFO1MlWM(fontWeight, fontStyleM4191getFontStyle4Lr2A7w != null ? fontStyleM4191getFontStyle4Lr2A7w.value : FontStyle.Companion.m4279getNormal_LCdwA())), i2, i3, 33);
                }
                if (spanStyleM4185copyGSF8kmg.getFontFamily() != null) {
                    if (spanStyleM4185copyGSF8kmg.getFontFamily() instanceof GenericFontFamily) {
                        spannableString.setSpan(new TypefaceSpan(((GenericFontFamily) spanStyleM4185copyGSF8kmg.getFontFamily()).getName()), i2, i3, 33);
                    } else {
                        FontFamily fontFamily = spanStyleM4185copyGSF8kmg.getFontFamily();
                        FontSynthesis fontSynthesisM4192getFontSynthesisZQGJjVo = spanStyleM4185copyGSF8kmg.m4192getFontSynthesisZQGJjVo();
                        spannableString.setSpan(Api28Impl.INSTANCE.createTypefaceSpan((Typeface) FontFamily.Resolver.m4261resolveDPcqOEQ$default(resolver, fontFamily, null, 0, fontSynthesisM4192getFontSynthesisZQGJjVo != null ? fontSynthesisM4192getFontSynthesisZQGJjVo.value : FontSynthesis.Companion.m4282getAllGVVA2EU(), 6).getValue()), i2, i3, 33);
                    }
                }
                if (spanStyleM4185copyGSF8kmg.getTextDecoration() != null) {
                    TextDecoration textDecoration = spanStyleM4185copyGSF8kmg.getTextDecoration();
                    TextDecoration.Companion companion = TextDecoration.Companion;
                    if (textDecoration.contains(companion.getUnderline())) {
                        spannableString.setSpan(new UnderlineSpan(), i2, i3, 33);
                    }
                    if (spanStyleM4185copyGSF8kmg.getTextDecoration().contains(companion.getLineThrough())) {
                        spannableString.setSpan(new StrikethroughSpan(), i2, i3, 33);
                    }
                }
                if (spanStyleM4185copyGSF8kmg.getTextGeometricTransform() != null) {
                    spannableString.setSpan(new ScaleXSpan(spanStyleM4185copyGSF8kmg.getTextGeometricTransform().getScaleX()), i2, i3, 33);
                }
                SpannableExtensions_androidKt.setLocaleList(spannableString, spanStyleM4185copyGSF8kmg.getLocaleList(), i2, i3);
                SpannableExtensions_androidKt.m4379setBackgroundRPmYEkk(spannableString, spanStyleM4185copyGSF8kmg.m4187getBackground0d7_KjU(), i2, i3);
            }
        }
        List<AnnotatedString.Range> ttsAnnotations = annotatedString.getTtsAnnotations(0, annotatedString.getLength());
        int size2 = ttsAnnotations.size();
        for (int i4 = 0; i4 < size2; i4++) {
            AnnotatedString.Range range2 = ttsAnnotations.get(i4);
            spannableString.setSpan(TtsAnnotationExtensions_androidKt.toSpan((TtsAnnotation) range2.item), range2.start, range2.end, 33);
        }
        List<AnnotatedString.Range> urlAnnotations = annotatedString.getUrlAnnotations(0, annotatedString.getLength());
        int size3 = urlAnnotations.size();
        for (int i5 = 0; i5 < size3; i5++) {
            AnnotatedString.Range range3 = urlAnnotations.get(i5);
            spannableString.setSpan(uRLSpanCache.toURLSpan((UrlAnnotation) range3.item), range3.start, range3.end, 33);
        }
        List<AnnotatedString.Range> linkAnnotations = annotatedString.getLinkAnnotations(0, annotatedString.getLength());
        int size4 = linkAnnotations.size();
        for (int i6 = 0; i6 < size4; i6++) {
            AnnotatedString.Range range4 = linkAnnotations.get(i6);
            if (range4.getStart() != range4.getEnd()) {
                LinkAnnotation linkAnnotation = (LinkAnnotation) range4.getItem();
                if ((linkAnnotation instanceof LinkAnnotation.Url) && ((LinkAnnotation.Url) linkAnnotation).getLinkInteractionListener() == null) {
                    spannableString.setSpan(uRLSpanCache.toURLSpan(new AnnotatedString.Range((LinkAnnotation.Url) range4.getItem(), range4.getStart(), range4.getEnd())), range4.getStart(), range4.getEnd(), 33);
                } else {
                    spannableString.setSpan(uRLSpanCache.toClickableSpan(range4), range4.getStart(), range4.getEnd(), 33);
                }
            }
        }
        return spannableString;
    }
}
