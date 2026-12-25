package androidx.compose.ui.text.platform.extensions;

import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.RelativeSizeSpan;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.Bullet;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.android.style.LineHeightSpan;
import androidx.compose.ui.text.android.style.LineHeightStyleSpan;
import androidx.compose.ui.text.android.style.TextDecorationSpan;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.platform.style.CustomBulletSpan;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt;
import kotlin.text.StringsKt___StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SpannableExtensions_androidKt {
    public static final void flattenFontStylesAndApply(SpanStyle spanStyle, List<AnnotatedString.Range> list, Function3 function3) {
        if (list.size() <= 1) {
            if (list.isEmpty()) {
                return;
            }
            SpanStyle spanStyleMerge = (SpanStyle) list.get(0).getItem();
            if (spanStyle != null) {
                spanStyleMerge = spanStyle.merge(spanStyleMerge);
            }
            function3.invoke(spanStyleMerge, Integer.valueOf(list.get(0).getStart()), Integer.valueOf(list.get(0).getEnd()));
            return;
        }
        int size = list.size();
        int i = size * 2;
        int[] iArr = new int[i];
        List<AnnotatedString.Range> list2 = list;
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            AnnotatedString.Range range = list.get(i2);
            iArr[i2] = range.getStart();
            iArr[i2 + size] = range.getEnd();
        }
        ArraysKt___ArraysJvmKt.sort(iArr);
        int iFirst = ArraysKt___ArraysKt.first(iArr);
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = iArr[i3];
            if (i4 != iFirst) {
                int size3 = list2.size();
                SpanStyle spanStyleMerge2 = spanStyle;
                for (int i5 = 0; i5 < size3; i5++) {
                    AnnotatedString.Range range2 = list.get(i5);
                    if (range2.getStart() != range2.getEnd() && AnnotatedStringKt.intersect(iFirst, i4, range2.getStart(), range2.getEnd())) {
                        SpanStyle spanStyle2 = (SpanStyle) range2.getItem();
                        spanStyleMerge2 = spanStyleMerge2 == null ? spanStyle2 : spanStyleMerge2.merge(spanStyle2);
                    }
                }
                if (spanStyleMerge2 != null) {
                    function3.invoke(spanStyleMerge2, Integer.valueOf(iFirst), Integer.valueOf(i4));
                }
                iFirst = i4;
            }
        }
    }

    /* renamed from: resolveBulletTextUnitToPx-o2QH7mI, reason: not valid java name */
    public static final float m4377resolveBulletTextUnitToPxo2QH7mI(long j, float f, Density density) {
        if (TextUnit.m4583equalsimpl0(j, TextUnit.Companion.m4589getUnspecifiedXSAIIZE())) {
            return f;
        }
        long jM4584getTypeUIouoOA = TextUnit.m4584getTypeUIouoOA(j);
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4598getSpUIouoOA())) {
            return density.mo238toPxR2X_6o(j);
        }
        if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4597getEmUIouoOA())) {
            return TextUnit.m4585getValueimpl(j) * f;
        }
        return Float.NaN;
    }

    /* renamed from: resolveLineHeightInPx-o2QH7mI, reason: not valid java name */
    public static final float m4378resolveLineHeightInPxo2QH7mI(long j, float f, Density density) {
        float fM4585getValueimpl;
        long jM4584getTypeUIouoOA = TextUnit.m4584getTypeUIouoOA(j);
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4598getSpUIouoOA())) {
            if (density.getFontScale() <= 1.05d) {
                return density.mo238toPxR2X_6o(j);
            }
            fM4585getValueimpl = TextUnit.m4585getValueimpl(j) / TextUnit.m4585getValueimpl(density.mo242toSpkPz2Gy4(f));
        } else {
            if (!TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4597getEmUIouoOA())) {
                return Float.NaN;
            }
            fM4585getValueimpl = TextUnit.m4585getValueimpl(j);
        }
        return fM4585getValueimpl * f;
    }

    /* renamed from: setBackground-RPmYEkk, reason: not valid java name */
    public static final void m4379setBackgroundRPmYEkk(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            setSpan(spannable, new BackgroundColorSpan(ColorKt.m3041toArgb8_81llA(j)), i, i2);
        }
    }

    public static final void setBulletSpans(Spannable spannable, List<? extends AnnotatedString.Range> list, float f, Density density, TextIndent textIndent) {
        Density density2 = density;
        float fM4585getValueimpl = 0.0f;
        if (textIndent != null) {
            long jM4584getTypeUIouoOA = TextUnit.m4584getTypeUIouoOA(textIndent.m4470getFirstLineXSAIIZE());
            TextUnitType.Companion companion = TextUnitType.Companion;
            if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4598getSpUIouoOA())) {
                fM4585getValueimpl = density2.mo238toPxR2X_6o(textIndent.m4470getFirstLineXSAIIZE());
            } else if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4597getEmUIouoOA())) {
                fM4585getValueimpl = TextUnit.m4585getValueimpl(textIndent.m4470getFirstLineXSAIIZE()) * f;
            }
        }
        float f2 = fM4585getValueimpl;
        int size = list.size();
        int i = 0;
        while (i < size) {
            AnnotatedString.Range range = list.get(i);
            Object item = range.getItem();
            Bullet bullet = item instanceof Bullet ? (Bullet) item : null;
            if (bullet != null) {
                float fM4377resolveBulletTextUnitToPxo2QH7mI = m4377resolveBulletTextUnitToPxo2QH7mI(bullet.m4126getWidthXSAIIZE(), f, density2);
                float fM4377resolveBulletTextUnitToPxo2QH7mI2 = m4377resolveBulletTextUnitToPxo2QH7mI(bullet.m4124getHeightXSAIIZE(), f, density2);
                float fM4377resolveBulletTextUnitToPxo2QH7mI3 = m4377resolveBulletTextUnitToPxo2QH7mI(bullet.m4125getPaddingXSAIIZE(), f, density2);
                if (!Float.isNaN(fM4377resolveBulletTextUnitToPxo2QH7mI) && !Float.isNaN(fM4377resolveBulletTextUnitToPxo2QH7mI2) && !Float.isNaN(fM4377resolveBulletTextUnitToPxo2QH7mI3)) {
                    setSpan(spannable, new CustomBulletSpan(bullet.getShape(), fM4377resolveBulletTextUnitToPxo2QH7mI, fM4377resolveBulletTextUnitToPxo2QH7mI2, fM4377resolveBulletTextUnitToPxo2QH7mI3, bullet.getBrush(), bullet.getAlpha(), bullet.getDrawStyle(), density2, f2), range.getStart(), range.getEnd());
                }
            }
            i++;
            density2 = density;
        }
    }

    /* renamed from: setColor-RPmYEkk, reason: not valid java name */
    public static final void m4380setColorRPmYEkk(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            setSpan(spannable, new ForegroundColorSpan(ColorKt.m3041toArgb8_81llA(j)), i, i2);
        }
    }

    /* renamed from: setFontSize-KmRG4DE, reason: not valid java name */
    public static final void m4381setFontSizeKmRG4DE(Spannable spannable, long j, Density density, int i, int i2) {
        long jM4584getTypeUIouoOA = TextUnit.m4584getTypeUIouoOA(j);
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4598getSpUIouoOA())) {
            setSpan(spannable, new AbsoluteSizeSpan(MathKt.roundToInt(density.mo238toPxR2X_6o(j)), false), i, i2);
        } else if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4597getEmUIouoOA())) {
            setSpan(spannable, new RelativeSizeSpan(TextUnit.m4585getValueimpl(j)), i, i2);
        }
    }

    /* renamed from: setLineHeight-KmRG4DE, reason: not valid java name */
    public static final void m4382setLineHeightKmRG4DE(Spannable spannable, long j, float f, Density density, LineHeightStyle lineHeightStyle) {
        float fM4378resolveLineHeightInPxo2QH7mI = m4378resolveLineHeightInPxo2QH7mI(j, f, density);
        if (Float.isNaN(fM4378resolveLineHeightInPxo2QH7mI)) {
            return;
        }
        setSpan(spannable, new LineHeightStyleSpan(fM4378resolveLineHeightInPxo2QH7mI, 0, (spannable.length() == 0 || StringsKt___StringsKt.last(spannable) == '\n') ? spannable.length() + 1 : spannable.length(), (lineHeightStyle.m4434getTrimEVpEnUU() & 1) > 0, (lineHeightStyle.m4434getTrimEVpEnUU() & 16) > 0, lineHeightStyle.m4432getAlignmentPIaL0Z0(), lineHeightStyle.m4433getModelzQqcRY()), 0, spannable.length());
    }

    /* renamed from: setLineHeight-r9BaKPg, reason: not valid java name */
    public static final void m4383setLineHeightr9BaKPg(Spannable spannable, long j, float f, Density density) {
        float fM4378resolveLineHeightInPxo2QH7mI = m4378resolveLineHeightInPxo2QH7mI(j, f, density);
        if (Float.isNaN(fM4378resolveLineHeightInPxo2QH7mI)) {
            return;
        }
        LineHeightSpan lineHeightSpan = new LineHeightSpan();
        lineHeightSpan.lineHeight = fM4378resolveLineHeightInPxo2QH7mI;
        VarHandle.storeStoreFence();
        setSpan(spannable, lineHeightSpan, 0, spannable.length());
    }

    public static final void setLocaleList(Spannable spannable, LocaleList localeList, int i, int i2) {
        if (localeList != null) {
            setSpan(spannable, LocaleListHelperMethods.INSTANCE.localeSpan(localeList), i, i2);
        }
    }

    public static final void setSpan(Spannable spannable, Object obj, int i, int i2) {
        spannable.setSpan(obj, i, i2, 33);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0222  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void setSpanStyles(android.text.Spannable r30, androidx.compose.ui.text.TextStyle r31, java.util.List<? extends androidx.compose.ui.text.AnnotatedString.Range> r32, androidx.compose.ui.unit.Density r33, kotlin.jvm.functions.Function4 r34) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt.setSpanStyles(android.text.Spannable, androidx.compose.ui.text.TextStyle, java.util.List, androidx.compose.ui.unit.Density, kotlin.jvm.functions.Function4):void");
    }

    public static final void setTextDecoration(Spannable spannable, TextDecoration textDecoration, int i, int i2) {
        if (textDecoration != null) {
            TextDecoration.Companion companion = TextDecoration.Companion;
            boolean zContains = textDecoration.contains(companion.getUnderline());
            boolean zContains2 = textDecoration.contains(companion.getLineThrough());
            TextDecorationSpan textDecorationSpan = new TextDecorationSpan();
            textDecorationSpan.isUnderlineText = zContains;
            textDecorationSpan.isStrikethroughText = zContains2;
            VarHandle.storeStoreFence();
            setSpan(spannable, textDecorationSpan, i, i2);
        }
    }

    public static final void setTextIndent(Spannable spannable, TextIndent textIndent, float f, Density density) {
        if (textIndent != null) {
            if ((TextUnit.m4583equalsimpl0(textIndent.m4470getFirstLineXSAIIZE(), TextUnitKt.getSp(0)) && TextUnit.m4583equalsimpl0(textIndent.m4471getRestLineXSAIIZE(), TextUnitKt.getSp(0))) || (textIndent.m4470getFirstLineXSAIIZE() & 1095216660480L) == 0 || (textIndent.m4471getRestLineXSAIIZE() & 1095216660480L) == 0) {
                return;
            }
            long jM4584getTypeUIouoOA = TextUnit.m4584getTypeUIouoOA(textIndent.m4470getFirstLineXSAIIZE());
            TextUnitType.Companion companion = TextUnitType.Companion;
            float fM4585getValueimpl = 0.0f;
            float fMo238toPxR2X_6o = TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4598getSpUIouoOA()) ? density.mo238toPxR2X_6o(textIndent.m4470getFirstLineXSAIIZE()) : TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4597getEmUIouoOA()) ? TextUnit.m4585getValueimpl(textIndent.m4470getFirstLineXSAIIZE()) * f : 0.0f;
            long jM4584getTypeUIouoOA2 = TextUnit.m4584getTypeUIouoOA(textIndent.m4471getRestLineXSAIIZE());
            if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA2, companion.m4598getSpUIouoOA())) {
                fM4585getValueimpl = density.mo238toPxR2X_6o(textIndent.m4471getRestLineXSAIIZE());
            } else if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA2, companion.m4597getEmUIouoOA())) {
                fM4585getValueimpl = TextUnit.m4585getValueimpl(textIndent.m4471getRestLineXSAIIZE()) * f;
            }
            setSpan(spannable, new LeadingMarginSpan.Standard((int) Math.ceil(fMo238toPxR2X_6o), (int) Math.ceil(fM4585getValueimpl)), 0, spannable.length());
        }
    }
}
