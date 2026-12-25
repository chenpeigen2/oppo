package androidx.compose.ui.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.font.DelegatingFontLoaderForDeprecatedUsage_androidKt;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MultiParagraphIntrinsics implements ParagraphIntrinsics {
    private final AnnotatedString annotatedString;
    private final List<ParagraphIntrinsicInfo> infoList;
    private final Lazy maxIntrinsicWidth$delegate;
    private final Lazy minIntrinsicWidth$delegate;
    private final List<AnnotatedString.Range> placeholders;

    public static float $r8$lambda$VSwqKAPZUGoM32l5XH3Xl8tsgCE(MultiParagraphIntrinsics multiParagraphIntrinsics) {
        ParagraphIntrinsicInfo paragraphIntrinsicInfo;
        ParagraphIntrinsics intrinsics;
        List<ParagraphIntrinsicInfo> list = multiParagraphIntrinsics.infoList;
        if (list.isEmpty()) {
            paragraphIntrinsicInfo = null;
        } else {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo2 = list.get(0);
            float maxIntrinsicWidth = paragraphIntrinsicInfo2.getIntrinsics().getMaxIntrinsicWidth();
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    ParagraphIntrinsicInfo paragraphIntrinsicInfo3 = list.get(i);
                    float maxIntrinsicWidth2 = paragraphIntrinsicInfo3.getIntrinsics().getMaxIntrinsicWidth();
                    if (Float.compare(maxIntrinsicWidth, maxIntrinsicWidth2) < 0) {
                        paragraphIntrinsicInfo2 = paragraphIntrinsicInfo3;
                        maxIntrinsicWidth = maxIntrinsicWidth2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            paragraphIntrinsicInfo = paragraphIntrinsicInfo2;
        }
        ParagraphIntrinsicInfo paragraphIntrinsicInfo4 = paragraphIntrinsicInfo;
        if (paragraphIntrinsicInfo4 == null || (intrinsics = paragraphIntrinsicInfo4.getIntrinsics()) == null) {
            return 0.0f;
        }
        return intrinsics.getMaxIntrinsicWidth();
    }

    /* renamed from: $r8$lambda$Vhx3BYhz27UgWu4V_XSlNK2-u6g, reason: not valid java name */
    public static float m4143$r8$lambda$Vhx3BYhz27UgWu4V_XSlNK2u6g(MultiParagraphIntrinsics multiParagraphIntrinsics) {
        ParagraphIntrinsicInfo paragraphIntrinsicInfo;
        ParagraphIntrinsics intrinsics;
        List<ParagraphIntrinsicInfo> list = multiParagraphIntrinsics.infoList;
        if (list.isEmpty()) {
            paragraphIntrinsicInfo = null;
        } else {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo2 = list.get(0);
            float minIntrinsicWidth = paragraphIntrinsicInfo2.getIntrinsics().getMinIntrinsicWidth();
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    ParagraphIntrinsicInfo paragraphIntrinsicInfo3 = list.get(i);
                    float minIntrinsicWidth2 = paragraphIntrinsicInfo3.getIntrinsics().getMinIntrinsicWidth();
                    if (Float.compare(minIntrinsicWidth, minIntrinsicWidth2) < 0) {
                        paragraphIntrinsicInfo2 = paragraphIntrinsicInfo3;
                        minIntrinsicWidth = minIntrinsicWidth2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            paragraphIntrinsicInfo = paragraphIntrinsicInfo2;
        }
        ParagraphIntrinsicInfo paragraphIntrinsicInfo4 = paragraphIntrinsicInfo;
        if (paragraphIntrinsicInfo4 == null || (intrinsics = paragraphIntrinsicInfo4.getIntrinsics()) == null) {
            return 0.0f;
        }
        return intrinsics.getMinIntrinsicWidth();
    }

    public MultiParagraphIntrinsics(AnnotatedString annotatedString, TextStyle textStyle, List<AnnotatedString.Range> list, Density density, FontFamily.Resolver resolver) {
        int i;
        int i2;
        AnnotatedString annotatedString2 = annotatedString;
        this.annotatedString = annotatedString2;
        this.placeholders = list;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        MultiParagraphIntrinsics$$ExternalSyntheticLambda0 multiParagraphIntrinsics$$ExternalSyntheticLambda0 = new MultiParagraphIntrinsics$$ExternalSyntheticLambda0(0);
        multiParagraphIntrinsics$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.minIntrinsicWidth$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) multiParagraphIntrinsics$$ExternalSyntheticLambda0);
        MultiParagraphIntrinsics$$ExternalSyntheticLambda0 multiParagraphIntrinsics$$ExternalSyntheticLambda02 = new MultiParagraphIntrinsics$$ExternalSyntheticLambda0(1);
        multiParagraphIntrinsics$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.maxIntrinsicWidth$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) multiParagraphIntrinsics$$ExternalSyntheticLambda02);
        ParagraphStyle paragraphStyle = textStyle.toParagraphStyle();
        List<AnnotatedString.Range> listNormalizedParagraphStyles = AnnotatedStringKt.normalizedParagraphStyles(annotatedString2, paragraphStyle);
        ArrayList arrayList = new ArrayList(listNormalizedParagraphStyles.size());
        int size = listNormalizedParagraphStyles.size();
        int i3 = 0;
        while (i3 < size) {
            AnnotatedString.Range range = listNormalizedParagraphStyles.get(i3);
            AnnotatedString annotatedStringAccess$substringWithoutParagraphStyles = AnnotatedStringKt.access$substringWithoutParagraphStyles(annotatedString2, range.getStart(), range.getEnd());
            ParagraphStyle paragraphStyleM4154copyykzQM6k = (ParagraphStyle) range.getItem();
            paragraphStyleM4154copyykzQM6k = paragraphStyleM4154copyykzQM6k.m4163getTextDirections_7Xco() == TextDirection.Companion.m4466getUnspecifieds_7Xco() ? paragraphStyleM4154copyykzQM6k.m4154copyykzQM6k(paragraphStyleM4154copyykzQM6k.textAlign, paragraphStyle.m4163getTextDirections_7Xco(), paragraphStyleM4154copyykzQM6k.lineHeight, paragraphStyleM4154copyykzQM6k.textIndent, paragraphStyleM4154copyykzQM6k.platformStyle, paragraphStyleM4154copyykzQM6k.lineHeightStyle, paragraphStyleM4154copyykzQM6k.lineBreak, paragraphStyleM4154copyykzQM6k.hyphens, paragraphStyleM4154copyykzQM6k.textMotion) : paragraphStyleM4154copyykzQM6k;
            String text = annotatedStringAccess$substringWithoutParagraphStyles.getText();
            TextStyle textStyleMerge = textStyle.merge(paragraphStyleM4154copyykzQM6k);
            List<AnnotatedString.Range> annotations$ui_text = annotatedStringAccess$substringWithoutParagraphStyles.getAnnotations$ui_text();
            List<AnnotatedString.Range> listEmptyList = annotations$ui_text == null ? CollectionsKt__CollectionsKt.emptyList() : annotations$ui_text;
            List<AnnotatedString.Range> placeholders = getPlaceholders();
            int start = range.getStart();
            int end = range.getEnd();
            ParagraphStyle paragraphStyle2 = paragraphStyle;
            ArrayList arrayList2 = new ArrayList(placeholders.size());
            int size2 = placeholders.size();
            List<AnnotatedString.Range> list2 = listNormalizedParagraphStyles;
            int i4 = 0;
            while (i4 < size2) {
                AnnotatedString.Range range2 = placeholders.get(i4);
                int i5 = size2;
                int i6 = i4;
                if (AnnotatedStringKt.intersect(start, end, range2.getStart(), range2.getEnd())) {
                    if (start > range2.getStart() || range2.getEnd() > end) {
                        InlineClassHelperKt.throwIllegalArgumentException("placeholder can not overlap with paragraph.");
                    }
                    i = end;
                    i2 = size;
                    arrayList2.add(new AnnotatedString.Range(range2.getItem(), range2.getStart() - start, range2.getEnd() - start));
                } else {
                    i = end;
                    i2 = size;
                }
                i4 = i6 + 1;
                size2 = i5;
                size = i2;
                end = i;
            }
            arrayList.add(new ParagraphIntrinsicInfo(ParagraphIntrinsicsKt.ParagraphIntrinsics(text, textStyleMerge, listEmptyList, density, resolver, arrayList2), range.getStart(), range.getEnd()));
            i3++;
            annotatedString2 = annotatedString;
            paragraphStyle = paragraphStyle2;
            listNormalizedParagraphStyles = list2;
        }
        this.infoList = arrayList;
    }

    public final AnnotatedString getAnnotatedString() {
        return this.annotatedString;
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public boolean getHasStaleResolvedFonts() {
        List<ParagraphIntrinsicInfo> list = this.infoList;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).getIntrinsics().getHasStaleResolvedFonts()) {
                return true;
            }
        }
        return false;
    }

    public final List<ParagraphIntrinsicInfo> getInfoList$ui_text() {
        return this.infoList;
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public float getMaxIntrinsicWidth() {
        return ((Number) this.maxIntrinsicWidth$delegate.getValue()).floatValue();
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public float getMinIntrinsicWidth() {
        return ((Number) this.minIntrinsicWidth$delegate.getValue()).floatValue();
    }

    public final List<AnnotatedString.Range> getPlaceholders() {
        return this.placeholders;
    }

    @Deprecated
    public MultiParagraphIntrinsics(AnnotatedString annotatedString, TextStyle textStyle, List<AnnotatedString.Range> list, Density density, Font.ResourceLoader resourceLoader) {
        this(annotatedString, textStyle, list, density, DelegatingFontLoaderForDeprecatedUsage_androidKt.createFontFamilyResolver(resourceLoader));
    }
}
