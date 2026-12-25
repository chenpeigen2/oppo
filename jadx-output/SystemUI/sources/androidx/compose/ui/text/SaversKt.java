package androidx.compose.ui.text;

import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.Locale;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SaversKt {
    private static final Saver AnnotatedStringSaver;
    private static final Saver AnnotationRangeListSaver;
    private static final Saver AnnotationRangeSaver;
    private static final Saver BaselineShiftSaver;
    private static final Saver ClickableSaver;
    private static final NonNullValueClassSaver ColorSaver;
    private static final Saver FontStyleSaver;
    private static final Saver FontSynthesisSaver;
    private static final Saver FontWeightSaver;
    private static final NonNullValueClassSaver HyphensSaver;
    private static final NonNullValueClassSaver LineHeightStyleAlignmentSaver;
    private static final NonNullValueClassSaver LineHeightStyleModeSaver;
    private static final Saver LineHeightStyleSaver;
    private static final NonNullValueClassSaver LineHeightStyleTrimSaver;
    private static final Saver LinkSaver;
    private static final Saver LocaleListSaver;
    private static final Saver LocaleSaver;
    private static final NonNullValueClassSaver OffsetSaver;
    private static final Saver ParagraphStyleSaver;
    private static final Saver ShadowSaver;
    private static final Saver SpanStyleSaver;
    private static final NonNullValueClassSaver TextAlignSaver;
    private static final Saver TextDecorationSaver;
    private static final NonNullValueClassSaver TextDirectionSaver;
    private static final Saver TextGeometricTransformSaver;
    private static final Saver TextIndentSaver;
    private static final Saver TextLinkStylesSaver;
    private static final Saver TextRangeSaver;
    private static final NonNullValueClassSaver TextUnitSaver;
    private static final NonNullValueClassSaver TextUnitTypeSaver;
    private static final Saver UrlAnnotationSaver;
    private static final Saver VerbatimTtsAnnotationSaver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.ui.text.SaversKt$NonNullValueClassSaver$1, reason: invalid class name */
    public final class AnonymousClass1 implements NonNullValueClassSaver {
        public /* synthetic */ Function1 $restore;
        public /* synthetic */ Function2 $save;

        @Override // androidx.compose.ui.text.NonNullValueClassSaver, androidx.compose.runtime.saveable.Saver
        public final Object restore(Object obj) {
            return this.$restore.invoke(obj);
        }

        @Override // androidx.compose.ui.text.NonNullValueClassSaver, androidx.compose.runtime.saveable.Saver
        public final Object save(SaverScope saverScope, Object obj) {
            return this.$save.invoke(saverScope, obj);
        }
    }

    /* renamed from: $r8$lambda$9Lt-3kLpaW5zRqYNs-CjcVpu8Vc, reason: not valid java name */
    public static AnnotatedString m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(Object obj) {
        List list = (List) obj;
        Object obj2 = list.get(1);
        Saver saver = AnnotationRangeListSaver;
        List list2 = ((!Intrinsics.areEqual(obj2, Boolean.FALSE) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (List) saver.restore(obj2) : null;
        Object obj3 = list.get(0);
        String str = obj3 != null ? (String) obj3 : null;
        str.getClass();
        return new AnnotatedString((List<? extends AnnotatedString.Range>) list2, str);
    }

    /* renamed from: $r8$lambda$9_QWrArFynXCxL-dzQMK8Uow2z4, reason: not valid java name */
    public static Object m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(SaverScope saverScope, LineHeightStyle lineHeightStyle) {
        float fM4432getAlignmentPIaL0Z0 = lineHeightStyle.m4432getAlignmentPIaL0Z0();
        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
        alignment.topRatio = fM4432getAlignmentPIaL0Z0;
        VarHandle.storeStoreFence();
        Object objSave = save(alignment, LineHeightStyleAlignmentSaver, saverScope);
        int iM4434getTrimEVpEnUU = lineHeightStyle.m4434getTrimEVpEnUU();
        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
        trim.value = iM4434getTrimEVpEnUU;
        VarHandle.storeStoreFence();
        Object objSave2 = save(trim, LineHeightStyleTrimSaver, saverScope);
        int iM4433getModelzQqcRY = lineHeightStyle.m4433getModelzQqcRY();
        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
        mode.value = iM4433getModelzQqcRY;
        VarHandle.storeStoreFence();
        return CollectionsKt__CollectionsKt.arrayListOf(objSave, objSave2, save(mode, LineHeightStyleModeSaver, saverScope));
    }

    public static Object $r8$lambda$DkEaEKXSs3Ki_DJIrtNZPaii1iU(SaverScope saverScope, TextLinkStyles textLinkStyles) {
        SpanStyle style = textLinkStyles.getStyle();
        Saver saver = SpanStyleSaver;
        return CollectionsKt__CollectionsKt.arrayListOf(save(style, saver, saverScope), save(textLinkStyles.getFocusedStyle(), saver, saverScope), save(textLinkStyles.getHoveredStyle(), saver, saverScope), save(textLinkStyles.getPressedStyle(), saver, saverScope));
    }

    public static TextLinkStyles $r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(Object obj) {
        List list = (List) obj;
        Object obj2 = list.get(0);
        Saver saver = SpanStyleSaver;
        Boolean bool = Boolean.FALSE;
        SpanStyle spanStyle = null;
        SpanStyle spanStyle2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (SpanStyle) saver.restore(obj2) : null;
        Object obj3 = list.get(1);
        SpanStyle spanStyle3 = ((!Intrinsics.areEqual(obj3, bool) || (saver instanceof NonNullValueClassSaver)) && obj3 != null) ? (SpanStyle) saver.restore(obj3) : null;
        Object obj4 = list.get(2);
        SpanStyle spanStyle4 = ((!Intrinsics.areEqual(obj4, bool) || (saver instanceof NonNullValueClassSaver)) && obj4 != null) ? (SpanStyle) saver.restore(obj4) : null;
        Object obj5 = list.get(3);
        if ((!Intrinsics.areEqual(obj5, bool) || (saver instanceof NonNullValueClassSaver)) && obj5 != null) {
            spanStyle = (SpanStyle) saver.restore(obj5);
        }
        return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, spanStyle);
    }

    public static LineHeightStyle $r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(Object obj) {
        List list = (List) obj;
        Object obj2 = list.get(0);
        LineHeightStyle.Alignment.Companion companion = LineHeightStyle.Alignment.Companion;
        NonNullValueClassSaver nonNullValueClassSaver = LineHeightStyleAlignmentSaver;
        Boolean bool = Boolean.FALSE;
        LineHeightStyle.Mode mode = null;
        LineHeightStyle.Alignment alignment = ((Intrinsics.areEqual(obj2, bool) && nonNullValueClassSaver == null) || obj2 == null) ? null : (LineHeightStyle.Alignment) ((AnonymousClass1) nonNullValueClassSaver).$restore.invoke(obj2);
        alignment.getClass();
        float f = alignment.topRatio;
        Object obj3 = list.get(1);
        NonNullValueClassSaver nonNullValueClassSaver2 = LineHeightStyleTrimSaver;
        LineHeightStyle.Trim trim = ((Intrinsics.areEqual(obj3, bool) && nonNullValueClassSaver2 == null) || obj3 == null) ? null : (LineHeightStyle.Trim) ((AnonymousClass1) nonNullValueClassSaver2).$restore.invoke(obj3);
        trim.getClass();
        int i = trim.value;
        Object obj4 = list.get(2);
        NonNullValueClassSaver nonNullValueClassSaver3 = LineHeightStyleModeSaver;
        if ((!Intrinsics.areEqual(obj4, bool) || nonNullValueClassSaver3 != null) && obj4 != null) {
            mode = (LineHeightStyle.Mode) ((AnonymousClass1) nonNullValueClassSaver3).$restore.invoke(obj4);
        }
        mode.getClass();
        return new LineHeightStyle(f, i, mode.value);
    }

    public static AnnotatedString.Range $r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(Object obj) {
        List list = (List) obj;
        Object obj2 = list.get(0);
        ParagraphStyle paragraphStyle = null;
        clickable = null;
        LinkAnnotation.Clickable clickable = null;
        url = null;
        LinkAnnotation.Url url = null;
        urlAnnotation = null;
        UrlAnnotation urlAnnotation = null;
        verbatimTtsAnnotation = null;
        VerbatimTtsAnnotation verbatimTtsAnnotation = null;
        spanStyle = null;
        SpanStyle spanStyle = null;
        paragraphStyle = null;
        AnnotationType annotationType = obj2 != null ? (AnnotationType) obj2 : null;
        annotationType.getClass();
        Object obj3 = list.get(2);
        Integer num = obj3 != null ? (Integer) obj3 : null;
        num.getClass();
        int iIntValue = num.intValue();
        Object obj4 = list.get(3);
        Integer num2 = obj4 != null ? (Integer) obj4 : null;
        num2.getClass();
        int iIntValue2 = num2.intValue();
        Object obj5 = list.get(4);
        String str = obj5 != null ? (String) obj5 : null;
        str.getClass();
        switch (annotationType.ordinal()) {
            case 0:
                Object obj6 = list.get(1);
                Saver saver = ParagraphStyleSaver;
                if ((!Intrinsics.areEqual(obj6, Boolean.FALSE) || (saver instanceof NonNullValueClassSaver)) && obj6 != null) {
                    paragraphStyle = (ParagraphStyle) saver.restore(obj6);
                }
                paragraphStyle.getClass();
                return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str);
            case 1:
                Object obj7 = list.get(1);
                Saver saver2 = SpanStyleSaver;
                if ((!Intrinsics.areEqual(obj7, Boolean.FALSE) || (saver2 instanceof NonNullValueClassSaver)) && obj7 != null) {
                    spanStyle = (SpanStyle) saver2.restore(obj7);
                }
                spanStyle.getClass();
                return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str);
            case 2:
                Object obj8 = list.get(1);
                Saver saver3 = VerbatimTtsAnnotationSaver;
                if ((!Intrinsics.areEqual(obj8, Boolean.FALSE) || (saver3 instanceof NonNullValueClassSaver)) && obj8 != null) {
                    verbatimTtsAnnotation = (VerbatimTtsAnnotation) saver3.restore(obj8);
                }
                verbatimTtsAnnotation.getClass();
                return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str);
            case 3:
                Object obj9 = list.get(1);
                Saver saver4 = UrlAnnotationSaver;
                if ((!Intrinsics.areEqual(obj9, Boolean.FALSE) || (saver4 instanceof NonNullValueClassSaver)) && obj9 != null) {
                    urlAnnotation = (UrlAnnotation) saver4.restore(obj9);
                }
                urlAnnotation.getClass();
                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str);
            case 4:
                Object obj10 = list.get(1);
                Saver saver5 = LinkSaver;
                if ((!Intrinsics.areEqual(obj10, Boolean.FALSE) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                    url = (LinkAnnotation.Url) saver5.restore(obj10);
                }
                url.getClass();
                return new AnnotatedString.Range(url, iIntValue, iIntValue2, str);
            case 5:
                Object obj11 = list.get(1);
                Saver saver6 = ClickableSaver;
                if ((!Intrinsics.areEqual(obj11, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj11 != null) {
                    clickable = (LinkAnnotation.Clickable) saver6.restore(obj11);
                }
                clickable.getClass();
                return new AnnotatedString.Range(clickable, iIntValue, iIntValue2, str);
            case 6:
                Object obj12 = list.get(1);
                String str2 = obj12 != null ? (String) obj12 : null;
                str2.getClass();
                return new AnnotatedString.Range(new StringAnnotation(StringAnnotation.m4196constructorimpl(str2)), iIntValue, iIntValue2, str);
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
    }

    /* renamed from: $r8$lambda$WCDbPWUfYlM_G-BXQf0-_zfyuQk, reason: not valid java name */
    public static LinkAnnotation.Url m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(Object obj) {
        List list = (List) obj;
        Object obj2 = list.get(0);
        String str = obj2 != null ? (String) obj2 : null;
        str.getClass();
        Object obj3 = list.get(1);
        Saver saver = TextLinkStylesSaver;
        return new LinkAnnotation.Url(str, ((!Intrinsics.areEqual(obj3, Boolean.FALSE) || (saver instanceof NonNullValueClassSaver)) && obj3 != null) ? (TextLinkStyles) saver.restore(obj3) : null, null);
    }

    /* renamed from: $r8$lambda$gXIqj5qpNkGc4rtyOFC1-jDf22k, reason: not valid java name */
    public static Object m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(SaverScope saverScope, AnnotatedString.Range range) {
        AnnotationType annotationType;
        Object objSave;
        Object item = range.getItem();
        if (item instanceof ParagraphStyle) {
            annotationType = AnnotationType.Paragraph;
        } else if (item instanceof SpanStyle) {
            annotationType = AnnotationType.Span;
        } else if (item instanceof VerbatimTtsAnnotation) {
            annotationType = AnnotationType.VerbatimTts;
        } else if (item instanceof UrlAnnotation) {
            annotationType = AnnotationType.Url;
        } else if (item instanceof LinkAnnotation.Url) {
            annotationType = AnnotationType.Link;
        } else if (item instanceof LinkAnnotation.Clickable) {
            annotationType = AnnotationType.Clickable;
        } else {
            if (!(item instanceof StringAnnotation)) {
                throw new UnsupportedOperationException();
            }
            annotationType = AnnotationType.String;
        }
        switch (annotationType.ordinal()) {
            case 0:
                objSave = save((ParagraphStyle) range.getItem(), ParagraphStyleSaver, saverScope);
                break;
            case 1:
                objSave = save((SpanStyle) range.getItem(), SpanStyleSaver, saverScope);
                break;
            case 2:
                objSave = save((VerbatimTtsAnnotation) range.getItem(), VerbatimTtsAnnotationSaver, saverScope);
                break;
            case 3:
                objSave = save((UrlAnnotation) range.getItem(), UrlAnnotationSaver, saverScope);
                break;
            case 4:
                objSave = save((LinkAnnotation.Url) range.getItem(), LinkSaver, saverScope);
                break;
            case 5:
                objSave = save((LinkAnnotation.Clickable) range.getItem(), ClickableSaver, saverScope);
                break;
            case 6:
                objSave = save(((StringAnnotation) range.getItem()).m4197unboximpl());
                break;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
        return CollectionsKt__CollectionsKt.arrayListOf(save(annotationType), objSave, save(Integer.valueOf(range.getStart())), save(Integer.valueOf(range.getEnd())), save(range.getTag()));
    }

    public static List $r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(Object obj) {
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = list.get(i);
            Saver saver = AnnotationRangeSaver;
            AnnotatedString.Range range = null;
            if ((!Intrinsics.areEqual(obj2, Boolean.FALSE) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) {
                range = (AnnotatedString.Range) saver.restore(obj2);
            }
            range.getClass();
            arrayList.add(range);
        }
        return arrayList;
    }

    /* renamed from: $r8$lambda$wMZ4-b3qLWvwGdmRM_auBcG267s, reason: not valid java name */
    public static Object m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(SaverScope saverScope, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(save((AnnotatedString.Range) list.get(i), AnnotationRangeSaver, saverScope));
        }
        return arrayList;
    }

    public static LinkAnnotation.Clickable $r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(Object obj) {
        List list = (List) obj;
        Object obj2 = list.get(0);
        String str = obj2 != null ? (String) obj2 : null;
        str.getClass();
        Object obj3 = list.get(1);
        Saver saver = TextLinkStylesSaver;
        return new LinkAnnotation.Clickable(str, ((!Intrinsics.areEqual(obj3, Boolean.FALSE) || (saver instanceof NonNullValueClassSaver)) && obj3 != null) ? (TextLinkStyles) saver.restore(obj3) : null, null);
    }

    static {
        final int i = 0;
        final int i2 = 2;
        AnnotatedStringSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            arrayList.add(SaversKt.save(localeList.get(i3), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i2) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            Object obj13 = list7.get(i3);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i3 = 7;
        final int i4 = 13;
        AnnotationRangeListSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i3) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i4) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i5 = 19;
        final int i6 = 25;
        AnnotationRangeSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i5) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i6) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i7 = 26;
        final int i8 = 27;
        VerbatimTtsAnnotationSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i7) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i8) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i9 = 28;
        UrlAnnotationSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i9) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i9) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i10 = 5;
        LinkSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i10) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i11 = 16;
        final int i12 = 21;
        ClickableSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i11) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i12) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i13 = 1;
        ParagraphStyleSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i8) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i14;
                int i15;
                int i16;
                TextMotion textMotion;
                switch (i13) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        Color.Companion companion = Color.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (Color) saver.restore(obj2) : null;
                        color.getClass();
                        long j = color.value;
                        Object obj3 = list.get(1);
                        TextUnit.Companion companion2 = TextUnit.Companion;
                        Saver saver2 = SaversKt.getSaver(companion2);
                        TextUnit textUnit = ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) ? (TextUnit) saver2.restore(obj3) : null;
                        textUnit.getClass();
                        long j2 = textUnit.packedValue;
                        Object obj4 = list.get(2);
                        Saver saver3 = SaversKt.getSaver(FontWeight.Companion);
                        FontWeight fontWeight = ((!Intrinsics.areEqual(obj4, bool) || (saver3 instanceof NonNullValueClassSaver)) && obj4 != null) ? (FontWeight) saver3.restore(obj4) : null;
                        Object obj5 = list.get(3);
                        Saver saver4 = SaversKt.getSaver(FontStyle.Companion);
                        FontStyle fontStyle = ((!Intrinsics.areEqual(obj5, bool) || (saver4 instanceof NonNullValueClassSaver)) && obj5 != null) ? (FontStyle) saver4.restore(obj5) : null;
                        Object obj6 = list.get(4);
                        Saver saver5 = SaversKt.getSaver(FontSynthesis.Companion);
                        FontSynthesis fontSynthesis = ((!Intrinsics.areEqual(obj6, bool) || (saver5 instanceof NonNullValueClassSaver)) && obj6 != null) ? (FontSynthesis) saver5.restore(obj6) : null;
                        Object obj7 = list.get(6);
                        String str = obj7 != null ? (String) obj7 : null;
                        Object obj8 = list.get(7);
                        Saver saver6 = SaversKt.getSaver(companion2);
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj8, bool) || (saver6 instanceof NonNullValueClassSaver)) && obj8 != null) ? (TextUnit) saver6.restore(obj8) : null;
                        textUnit2.getClass();
                        long j3 = textUnit2.packedValue;
                        Object obj9 = list.get(8);
                        Saver saver7 = SaversKt.getSaver(BaselineShift.Companion);
                        BaselineShift baselineShift = ((!Intrinsics.areEqual(obj9, bool) || (saver7 instanceof NonNullValueClassSaver)) && obj9 != null) ? (BaselineShift) saver7.restore(obj9) : null;
                        Object obj10 = list.get(9);
                        Saver saver8 = SaversKt.getSaver(TextGeometricTransform.Companion);
                        TextGeometricTransform textGeometricTransform = ((!Intrinsics.areEqual(obj10, bool) || (saver8 instanceof NonNullValueClassSaver)) && obj10 != null) ? (TextGeometricTransform) saver8.restore(obj10) : null;
                        Object obj11 = list.get(10);
                        Saver saver9 = SaversKt.getSaver(LocaleList.Companion);
                        LocaleList localeList = ((!Intrinsics.areEqual(obj11, bool) || (saver9 instanceof NonNullValueClassSaver)) && obj11 != null) ? (LocaleList) saver9.restore(obj11) : null;
                        Object obj12 = list.get(11);
                        Saver saver10 = SaversKt.getSaver(companion);
                        Color color2 = ((!Intrinsics.areEqual(obj12, bool) || (saver10 instanceof NonNullValueClassSaver)) && obj12 != null) ? (Color) saver10.restore(obj12) : null;
                        color2.getClass();
                        long j4 = color2.value;
                        Object obj13 = list.get(12);
                        Saver saver11 = SaversKt.getSaver(TextDecoration.Companion);
                        TextDecoration textDecoration = ((!Intrinsics.areEqual(obj13, bool) || (saver11 instanceof NonNullValueClassSaver)) && obj13 != null) ? (TextDecoration) saver11.restore(obj13) : null;
                        Object obj14 = list.get(13);
                        Saver saver12 = SaversKt.getSaver(Shadow.Companion);
                        return new SpanStyle(j, j2, fontWeight, fontStyle, fontSynthesis, null, str, j3, baselineShift, textGeometricTransform, localeList, j4, textDecoration, ((!Intrinsics.areEqual(obj14, bool) || (saver12 instanceof NonNullValueClassSaver)) && obj14 != null) ? (Shadow) saver12.restore(obj14) : null, 49184);
                    default:
                        List list2 = (List) obj;
                        Object obj15 = list2.get(0);
                        Saver saver13 = SaversKt.getSaver(TextAlign.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        TextAlign textAlign = ((!Intrinsics.areEqual(obj15, bool2) || (saver13 instanceof NonNullValueClassSaver)) && obj15 != null) ? (TextAlign) saver13.restore(obj15) : null;
                        textAlign.getClass();
                        int i17 = textAlign.value;
                        Object obj16 = list2.get(1);
                        Saver saver14 = SaversKt.getSaver(TextDirection.Companion);
                        TextDirection textDirection = ((!Intrinsics.areEqual(obj16, bool2) || (saver14 instanceof NonNullValueClassSaver)) && obj16 != null) ? (TextDirection) saver14.restore(obj16) : null;
                        textDirection.getClass();
                        int i18 = textDirection.value;
                        Object obj17 = list2.get(2);
                        Saver saver15 = SaversKt.getSaver(TextUnit.Companion);
                        TextUnit textUnit3 = ((!Intrinsics.areEqual(obj17, bool2) || (saver15 instanceof NonNullValueClassSaver)) && obj17 != null) ? (TextUnit) saver15.restore(obj17) : null;
                        textUnit3.getClass();
                        long j5 = textUnit3.packedValue;
                        Object obj18 = list2.get(3);
                        Saver saver16 = SaversKt.getSaver(TextIndent.Companion);
                        TextIndent textIndent = ((!Intrinsics.areEqual(obj18, bool2) || (saver16 instanceof NonNullValueClassSaver)) && obj18 != null) ? (TextIndent) saver16.restore(obj18) : null;
                        Object obj19 = list2.get(4);
                        Saver saver17 = Savers_androidKt.getSaver(PlatformParagraphStyle.Companion);
                        PlatformParagraphStyle platformParagraphStyle = ((!Intrinsics.areEqual(obj19, bool2) || (saver17 instanceof NonNullValueClassSaver)) && obj19 != null) ? (PlatformParagraphStyle) saver17.restore(obj19) : null;
                        Object obj20 = list2.get(5);
                        Saver saver18 = SaversKt.getSaver(LineHeightStyle.Companion);
                        LineHeightStyle lineHeightStyle = ((!Intrinsics.areEqual(obj20, bool2) || (saver18 instanceof NonNullValueClassSaver)) && obj20 != null) ? (LineHeightStyle) saver18.restore(obj20) : null;
                        Object obj21 = list2.get(6);
                        Saver saver19 = Savers_androidKt.getSaver(LineBreak.Companion);
                        LineBreak lineBreak = ((!Intrinsics.areEqual(obj21, bool2) || (saver19 instanceof NonNullValueClassSaver)) && obj21 != null) ? (LineBreak) saver19.restore(obj21) : null;
                        lineBreak.getClass();
                        int i19 = lineBreak.mask;
                        Object obj22 = list2.get(7);
                        Saver saver20 = SaversKt.getSaver(Hyphens.Companion);
                        Hyphens hyphens = ((!Intrinsics.areEqual(obj22, bool2) || (saver20 instanceof NonNullValueClassSaver)) && obj22 != null) ? (Hyphens) saver20.restore(obj22) : null;
                        hyphens.getClass();
                        int i20 = hyphens.value;
                        Object obj23 = list2.get(8);
                        Saver saver21 = Savers_androidKt.getSaver(TextMotion.Companion);
                        if ((!Intrinsics.areEqual(obj23, bool2) || (saver21 instanceof NonNullValueClassSaver)) && obj23 != null) {
                            i14 = i20;
                            i15 = i19;
                            i16 = i18;
                            textMotion = (TextMotion) saver21.restore(obj23);
                        } else {
                            i14 = i20;
                            i15 = i19;
                            i16 = i18;
                            textMotion = null;
                        }
                        return new ParagraphStyle(i17, i16, j5, textIndent, platformParagraphStyle, lineHeightStyle, i15, i14, textMotion);
                }
            }
        });
        SpanStyleSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i13) {
                    case 0:
                        return SaversKt.$r8$lambda$DkEaEKXSs3Ki_DJIrtNZPaii1iU((SaverScope) obj, (TextLinkStyles) obj2);
                    default:
                        SaverScope saverScope = (SaverScope) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM2994boximpl = Color.m2994boximpl(spanStyle.m4189getColor0d7_KjU());
                        Color.Companion companion = Color.Companion;
                        Object objSave = SaversKt.save(colorM2994boximpl, SaversKt.getSaver(companion), saverScope);
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(spanStyle.m4190getFontSizeXSAIIZE());
                        TextUnit.Companion companion2 = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave, SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion2), saverScope), SaversKt.save(spanStyle.getFontWeight(), SaversKt.getSaver(FontWeight.Companion), saverScope), SaversKt.save(spanStyle.m4191getFontStyle4Lr2A7w(), SaversKt.getSaver(FontStyle.Companion), saverScope), SaversKt.save(spanStyle.m4192getFontSynthesisZQGJjVo(), SaversKt.getSaver(FontSynthesis.Companion), saverScope), SaversKt.save(-1), SaversKt.save(spanStyle.getFontFeatureSettings()), SaversKt.save(TextUnit.m4582boximpl(spanStyle.m4193getLetterSpacingXSAIIZE()), SaversKt.getSaver(companion2), saverScope), SaversKt.save(spanStyle.m4188getBaselineShift5SSeXJ0(), SaversKt.getSaver(BaselineShift.Companion), saverScope), SaversKt.save(spanStyle.getTextGeometricTransform(), SaversKt.getSaver(TextGeometricTransform.Companion), saverScope), SaversKt.save(spanStyle.getLocaleList(), SaversKt.getSaver(LocaleList.Companion), saverScope), SaversKt.save(Color.m2994boximpl(spanStyle.m4187getBackground0d7_KjU()), SaversKt.getSaver(companion), saverScope), SaversKt.save(spanStyle.getTextDecoration(), SaversKt.getSaver(TextDecoration.Companion), saverScope), SaversKt.save(spanStyle.getShadow(), SaversKt.getSaver(Shadow.Companion), saverScope));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i14;
                int i15;
                int i16;
                TextMotion textMotion;
                switch (i) {
                    case 0:
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        Color.Companion companion = Color.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (Color) saver.restore(obj2) : null;
                        color.getClass();
                        long j = color.value;
                        Object obj3 = list.get(1);
                        TextUnit.Companion companion2 = TextUnit.Companion;
                        Saver saver2 = SaversKt.getSaver(companion2);
                        TextUnit textUnit = ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) ? (TextUnit) saver2.restore(obj3) : null;
                        textUnit.getClass();
                        long j2 = textUnit.packedValue;
                        Object obj4 = list.get(2);
                        Saver saver3 = SaversKt.getSaver(FontWeight.Companion);
                        FontWeight fontWeight = ((!Intrinsics.areEqual(obj4, bool) || (saver3 instanceof NonNullValueClassSaver)) && obj4 != null) ? (FontWeight) saver3.restore(obj4) : null;
                        Object obj5 = list.get(3);
                        Saver saver4 = SaversKt.getSaver(FontStyle.Companion);
                        FontStyle fontStyle = ((!Intrinsics.areEqual(obj5, bool) || (saver4 instanceof NonNullValueClassSaver)) && obj5 != null) ? (FontStyle) saver4.restore(obj5) : null;
                        Object obj6 = list.get(4);
                        Saver saver5 = SaversKt.getSaver(FontSynthesis.Companion);
                        FontSynthesis fontSynthesis = ((!Intrinsics.areEqual(obj6, bool) || (saver5 instanceof NonNullValueClassSaver)) && obj6 != null) ? (FontSynthesis) saver5.restore(obj6) : null;
                        Object obj7 = list.get(6);
                        String str = obj7 != null ? (String) obj7 : null;
                        Object obj8 = list.get(7);
                        Saver saver6 = SaversKt.getSaver(companion2);
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj8, bool) || (saver6 instanceof NonNullValueClassSaver)) && obj8 != null) ? (TextUnit) saver6.restore(obj8) : null;
                        textUnit2.getClass();
                        long j3 = textUnit2.packedValue;
                        Object obj9 = list.get(8);
                        Saver saver7 = SaversKt.getSaver(BaselineShift.Companion);
                        BaselineShift baselineShift = ((!Intrinsics.areEqual(obj9, bool) || (saver7 instanceof NonNullValueClassSaver)) && obj9 != null) ? (BaselineShift) saver7.restore(obj9) : null;
                        Object obj10 = list.get(9);
                        Saver saver8 = SaversKt.getSaver(TextGeometricTransform.Companion);
                        TextGeometricTransform textGeometricTransform = ((!Intrinsics.areEqual(obj10, bool) || (saver8 instanceof NonNullValueClassSaver)) && obj10 != null) ? (TextGeometricTransform) saver8.restore(obj10) : null;
                        Object obj11 = list.get(10);
                        Saver saver9 = SaversKt.getSaver(LocaleList.Companion);
                        LocaleList localeList = ((!Intrinsics.areEqual(obj11, bool) || (saver9 instanceof NonNullValueClassSaver)) && obj11 != null) ? (LocaleList) saver9.restore(obj11) : null;
                        Object obj12 = list.get(11);
                        Saver saver10 = SaversKt.getSaver(companion);
                        Color color2 = ((!Intrinsics.areEqual(obj12, bool) || (saver10 instanceof NonNullValueClassSaver)) && obj12 != null) ? (Color) saver10.restore(obj12) : null;
                        color2.getClass();
                        long j4 = color2.value;
                        Object obj13 = list.get(12);
                        Saver saver11 = SaversKt.getSaver(TextDecoration.Companion);
                        TextDecoration textDecoration = ((!Intrinsics.areEqual(obj13, bool) || (saver11 instanceof NonNullValueClassSaver)) && obj13 != null) ? (TextDecoration) saver11.restore(obj13) : null;
                        Object obj14 = list.get(13);
                        Saver saver12 = SaversKt.getSaver(Shadow.Companion);
                        return new SpanStyle(j, j2, fontWeight, fontStyle, fontSynthesis, null, str, j3, baselineShift, textGeometricTransform, localeList, j4, textDecoration, ((!Intrinsics.areEqual(obj14, bool) || (saver12 instanceof NonNullValueClassSaver)) && obj14 != null) ? (Shadow) saver12.restore(obj14) : null, 49184);
                    default:
                        List list2 = (List) obj;
                        Object obj15 = list2.get(0);
                        Saver saver13 = SaversKt.getSaver(TextAlign.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        TextAlign textAlign = ((!Intrinsics.areEqual(obj15, bool2) || (saver13 instanceof NonNullValueClassSaver)) && obj15 != null) ? (TextAlign) saver13.restore(obj15) : null;
                        textAlign.getClass();
                        int i17 = textAlign.value;
                        Object obj16 = list2.get(1);
                        Saver saver14 = SaversKt.getSaver(TextDirection.Companion);
                        TextDirection textDirection = ((!Intrinsics.areEqual(obj16, bool2) || (saver14 instanceof NonNullValueClassSaver)) && obj16 != null) ? (TextDirection) saver14.restore(obj16) : null;
                        textDirection.getClass();
                        int i18 = textDirection.value;
                        Object obj17 = list2.get(2);
                        Saver saver15 = SaversKt.getSaver(TextUnit.Companion);
                        TextUnit textUnit3 = ((!Intrinsics.areEqual(obj17, bool2) || (saver15 instanceof NonNullValueClassSaver)) && obj17 != null) ? (TextUnit) saver15.restore(obj17) : null;
                        textUnit3.getClass();
                        long j5 = textUnit3.packedValue;
                        Object obj18 = list2.get(3);
                        Saver saver16 = SaversKt.getSaver(TextIndent.Companion);
                        TextIndent textIndent = ((!Intrinsics.areEqual(obj18, bool2) || (saver16 instanceof NonNullValueClassSaver)) && obj18 != null) ? (TextIndent) saver16.restore(obj18) : null;
                        Object obj19 = list2.get(4);
                        Saver saver17 = Savers_androidKt.getSaver(PlatformParagraphStyle.Companion);
                        PlatformParagraphStyle platformParagraphStyle = ((!Intrinsics.areEqual(obj19, bool2) || (saver17 instanceof NonNullValueClassSaver)) && obj19 != null) ? (PlatformParagraphStyle) saver17.restore(obj19) : null;
                        Object obj20 = list2.get(5);
                        Saver saver18 = SaversKt.getSaver(LineHeightStyle.Companion);
                        LineHeightStyle lineHeightStyle = ((!Intrinsics.areEqual(obj20, bool2) || (saver18 instanceof NonNullValueClassSaver)) && obj20 != null) ? (LineHeightStyle) saver18.restore(obj20) : null;
                        Object obj21 = list2.get(6);
                        Saver saver19 = Savers_androidKt.getSaver(LineBreak.Companion);
                        LineBreak lineBreak = ((!Intrinsics.areEqual(obj21, bool2) || (saver19 instanceof NonNullValueClassSaver)) && obj21 != null) ? (LineBreak) saver19.restore(obj21) : null;
                        lineBreak.getClass();
                        int i19 = lineBreak.mask;
                        Object obj22 = list2.get(7);
                        Saver saver20 = SaversKt.getSaver(Hyphens.Companion);
                        Hyphens hyphens = ((!Intrinsics.areEqual(obj22, bool2) || (saver20 instanceof NonNullValueClassSaver)) && obj22 != null) ? (Hyphens) saver20.restore(obj22) : null;
                        hyphens.getClass();
                        int i20 = hyphens.value;
                        Object obj23 = list2.get(8);
                        Saver saver21 = Savers_androidKt.getSaver(TextMotion.Companion);
                        if ((!Intrinsics.areEqual(obj23, bool2) || (saver21 instanceof NonNullValueClassSaver)) && obj23 != null) {
                            i14 = i20;
                            i15 = i19;
                            i16 = i18;
                            textMotion = (TextMotion) saver21.restore(obj23);
                        } else {
                            i14 = i20;
                            i15 = i19;
                            i16 = i18;
                            textMotion = null;
                        }
                        return new ParagraphStyle(i17, i16, j5, textIndent, platformParagraphStyle, lineHeightStyle, i15, i14, textMotion);
                }
            }
        });
        TextLinkStylesSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        return SaversKt.$r8$lambda$DkEaEKXSs3Ki_DJIrtNZPaii1iU((SaverScope) obj, (TextLinkStyles) obj2);
                    default:
                        SaverScope saverScope = (SaverScope) obj;
                        SpanStyle spanStyle = (SpanStyle) obj2;
                        Color colorM2994boximpl = Color.m2994boximpl(spanStyle.m4189getColor0d7_KjU());
                        Color.Companion companion = Color.Companion;
                        Object objSave = SaversKt.save(colorM2994boximpl, SaversKt.getSaver(companion), saverScope);
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(spanStyle.m4190getFontSizeXSAIIZE());
                        TextUnit.Companion companion2 = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(objSave, SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion2), saverScope), SaversKt.save(spanStyle.getFontWeight(), SaversKt.getSaver(FontWeight.Companion), saverScope), SaversKt.save(spanStyle.m4191getFontStyle4Lr2A7w(), SaversKt.getSaver(FontStyle.Companion), saverScope), SaversKt.save(spanStyle.m4192getFontSynthesisZQGJjVo(), SaversKt.getSaver(FontSynthesis.Companion), saverScope), SaversKt.save(-1), SaversKt.save(spanStyle.getFontFeatureSettings()), SaversKt.save(TextUnit.m4582boximpl(spanStyle.m4193getLetterSpacingXSAIIZE()), SaversKt.getSaver(companion2), saverScope), SaversKt.save(spanStyle.m4188getBaselineShift5SSeXJ0(), SaversKt.getSaver(BaselineShift.Companion), saverScope), SaversKt.save(spanStyle.getTextGeometricTransform(), SaversKt.getSaver(TextGeometricTransform.Companion), saverScope), SaversKt.save(spanStyle.getLocaleList(), SaversKt.getSaver(LocaleList.Companion), saverScope), SaversKt.save(Color.m2994boximpl(spanStyle.m4187getBackground0d7_KjU()), SaversKt.getSaver(companion), saverScope), SaversKt.save(spanStyle.getTextDecoration(), SaversKt.getSaver(TextDecoration.Companion), saverScope), SaversKt.save(spanStyle.getShadow(), SaversKt.getSaver(Shadow.Companion), saverScope));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i13) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i14 = 3;
        TextDecorationSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i13) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i14) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        Function2 function2 = new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i2) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        };
        final int i15 = 4;
        TextGeometricTransformSaver = SaverKt.Saver(function2, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i15) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        TextIndentSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i14) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i10) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        Function2 function22 = new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i15) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        };
        final int i16 = 6;
        FontWeightSaver = SaverKt.Saver(function22, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i16) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        BaselineShiftSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i16) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i3) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i17 = 8;
        TextRangeSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i17) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i17) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i18 = 9;
        ShadowSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i18) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i18) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        ColorSaver = NonNullValueClassSaver(SaversKt$ColorSaver$1.INSTANCE, SaversKt$ColorSaver$2.INSTANCE);
        final int i19 = 10;
        TextAlignSaver = NonNullValueClassSaver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i19) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i19) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i20 = 11;
        TextDirectionSaver = NonNullValueClassSaver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i20) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i20) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i21 = 12;
        HyphensSaver = NonNullValueClassSaver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i21) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i21) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i22 = 14;
        FontStyleSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i4) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i22) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        Function2 function23 = new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i22) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        };
        final int i23 = 15;
        FontSynthesisSaver = SaverKt.Saver(function23, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i23) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i24 = 15;
        TextUnitSaver = NonNullValueClassSaver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i24) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i11) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i25 = 17;
        final int i26 = 17;
        TextUnitTypeSaver = NonNullValueClassSaver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i25) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i26) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i27 = 18;
        final int i28 = 18;
        OffsetSaver = NonNullValueClassSaver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i27) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i28) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i29 = 20;
        LocaleListSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i29) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i5) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i30 = 20;
        LocaleSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i12) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            arrayList.add(SaversKt.save(localeList.get(i32), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i30) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i32 = 0; i32 < size; i32++) {
                            Object obj13 = list7.get(i32);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i31 = 22;
        final int i32 = 22;
        LineHeightStyleSaver = SaverKt.Saver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i31) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i322 = 0; i322 < size; i322++) {
                            arrayList.add(SaversKt.save(localeList.get(i322), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i32) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i322 = 0; i322 < size; i322++) {
                            Object obj13 = list7.get(i322);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i33 = 23;
        final int i34 = 23;
        LineHeightStyleAlignmentSaver = NonNullValueClassSaver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i33) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i322 = 0; i322 < size; i322++) {
                            arrayList.add(SaversKt.save(localeList.get(i322), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i34) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i322 = 0; i322 < size; i322++) {
                            Object obj13 = list7.get(i322);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        final int i35 = 24;
        final int i36 = 24;
        LineHeightStyleTrimSaver = NonNullValueClassSaver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i35) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i322 = 0; i322 < size; i322++) {
                            arrayList.add(SaversKt.save(localeList.get(i322), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i36) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i322 = 0; i322 < size; i322++) {
                            Object obj13 = list7.get(i322);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
        LineHeightStyleModeSaver = NonNullValueClassSaver(new Function2() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                switch (i6) {
                    case 0:
                        AnnotatedString annotatedString = (AnnotatedString) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(annotatedString.getText()), SaversKt.save(annotatedString.getAnnotations$ui_text(), SaversKt.AnnotationRangeListSaver, saverScope));
                    case 1:
                        return Integer.valueOf(((TextDecoration) obj2).getMask());
                    case 2:
                        TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
                    case 3:
                        TextIndent textIndent = (TextIndent) obj2;
                        TextUnit textUnitM4582boximpl = TextUnit.m4582boximpl(textIndent.m4470getFirstLineXSAIIZE());
                        TextUnit.Companion companion = TextUnit.Companion;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textUnitM4582boximpl, SaversKt.getSaver(companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(textIndent.m4471getRestLineXSAIIZE()), SaversKt.getSaver(companion), saverScope));
                    case 4:
                        return Integer.valueOf(((FontWeight) obj2).getWeight());
                    case 5:
                        LinkAnnotation.Url url = (LinkAnnotation.Url) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(url.getUrl()), SaversKt.save(url.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 6:
                        return Float.valueOf(((BaselineShift) obj2).multiplier);
                    case 7:
                        return SaversKt.m4183$r8$lambda$wMZ4b3qLWvwGdmRM_auBcG267s(saverScope, (List) obj2);
                    case 8:
                        TextRange textRange = (TextRange) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Integer.valueOf((int) (textRange.packedValue >> 32))), SaversKt.save(Integer.valueOf((int) (textRange.packedValue & 4294967295L))));
                    case 9:
                        Shadow shadow = (Shadow) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Color.m2994boximpl(shadow.m3147getColor0d7_KjU()), SaversKt.getSaver(Color.Companion), saverScope), SaversKt.save(Offset.m2828boximpl(shadow.m3148getOffsetF1C5BW0()), SaversKt.getSaver(Offset.Companion), saverScope), SaversKt.save(Float.valueOf(shadow.getBlurRadius())));
                    case 10:
                        return Integer.valueOf(((TextAlign) obj2).value);
                    case 11:
                        return Integer.valueOf(((TextDirection) obj2).value);
                    case 12:
                        return Integer.valueOf(((Hyphens) obj2).value);
                    case 13:
                        return SaversKt.save(Integer.valueOf(((FontStyle) obj2).value));
                    case 14:
                        return Integer.valueOf(((FontSynthesis) obj2).value);
                    case 15:
                        TextUnit textUnit = (TextUnit) obj2;
                        return textUnit != null ? TextUnit.m4583equalsimpl0(textUnit.packedValue, TextUnit.Companion.m4589getUnspecifiedXSAIIZE()) : false ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(TextUnit.m4585getValueimpl(textUnit.packedValue))), SaversKt.save(TextUnitType.m4594boximpl(TextUnit.m4584getTypeUIouoOA(textUnit.packedValue)), SaversKt.getSaver(TextUnitType.Companion), saverScope));
                    case 16:
                        LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(clickable.getTag()), SaversKt.save(clickable.getStyles(), SaversKt.TextLinkStylesSaver, saverScope));
                    case 17:
                        long j = ((TextUnitType) obj2).type;
                        TextUnitType.Companion companion2 = TextUnitType.Companion;
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4597getEmUIouoOA())) {
                            return 0;
                        }
                        if (TextUnitType.m4595equalsimpl0(j, companion2.m4598getSpUIouoOA())) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case 18:
                        Offset offset = (Offset) obj2;
                        return offset == null ? false : Offset.m2831equalsimpl0(offset.packedValue, Offset.Companion.m2842getUnspecifiedF1C5BW0()) ? Boolean.FALSE : CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue >> 32)))), SaversKt.save(Float.valueOf(Float.intBitsToFloat((int) (offset.packedValue & 4294967295L)))));
                    case 19:
                        return SaversKt.m4182$r8$lambda$gXIqj5qpNkGc4rtyOFC1jDf22k(saverScope, (AnnotatedString.Range) obj2);
                    case 20:
                        List<Locale> localeList = ((LocaleList) obj2).getLocaleList();
                        ArrayList arrayList = new ArrayList(localeList.size());
                        int size = localeList.size();
                        for (int i322 = 0; i322 < size; i322++) {
                            arrayList.add(SaversKt.save(localeList.get(i322), SaversKt.getSaver(Locale.Companion), saverScope));
                        }
                        return arrayList;
                    case 21:
                        return ((Locale) obj2).toLanguageTag();
                    case 22:
                        return SaversKt.m4179$r8$lambda$9_QWrArFynXCxLdzQMK8Uow2z4(saverScope, (LineHeightStyle) obj2);
                    case 23:
                        return Float.valueOf(((LineHeightStyle.Alignment) obj2).topRatio);
                    case 24:
                        return Integer.valueOf(((LineHeightStyle.Trim) obj2).value);
                    case 25:
                        return Integer.valueOf(((LineHeightStyle.Mode) obj2).value);
                    case 26:
                        return SaversKt.save(((VerbatimTtsAnnotation) obj2).getVerbatim());
                    case 27:
                        ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), SaversKt.getSaver(TextAlign.Companion), saverScope), SaversKt.save(TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), SaversKt.getSaver(TextDirection.Companion), saverScope), SaversKt.save(TextUnit.m4582boximpl(paragraphStyle.m4159getLineHeightXSAIIZE()), SaversKt.getSaver(TextUnit.Companion), saverScope), SaversKt.save(paragraphStyle.getTextIndent(), SaversKt.getSaver(TextIndent.Companion), saverScope), SaversKt.save(paragraphStyle.getPlatformStyle(), Savers_androidKt.getSaver(PlatformParagraphStyle.Companion), saverScope), SaversKt.save(paragraphStyle.getLineHeightStyle(), SaversKt.getSaver(LineHeightStyle.Companion), saverScope), SaversKt.save(LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), Savers_androidKt.getSaver(LineBreak.Companion), saverScope), SaversKt.save(Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), SaversKt.getSaver(Hyphens.Companion), saverScope), SaversKt.save(paragraphStyle.getTextMotion(), Savers_androidKt.getSaver(TextMotion.Companion), saverScope));
                    default:
                        return SaversKt.save(((UrlAnnotation) obj2).getUrl());
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextUnit textUnit = null;
                textUnitType = null;
                TextUnitType textUnitType = null;
                textUnit = null;
                switch (i7) {
                    case 0:
                        return SaversKt.m4181$r8$lambda$WCDbPWUfYlM_GBXQf0_zfyuQk(obj);
                    case 1:
                        return SaversKt.$r8$lambda$HXOt7zfz4ybarwBfIvQiKuW62HA(obj);
                    case 2:
                        return SaversKt.m4178$r8$lambda$9Lt3kLpaW5zRqYNsCjcVpu8Vc(obj);
                    case 3:
                        return new TextDecoration(((Integer) obj).intValue());
                    case 4:
                        List list = (List) obj;
                        return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
                    case 5:
                        List list2 = (List) obj;
                        Object obj2 = list2.get(0);
                        TextUnit.Companion companion = TextUnit.Companion;
                        Saver saver = SaversKt.getSaver(companion);
                        Boolean bool = Boolean.FALSE;
                        TextUnit textUnit2 = ((!Intrinsics.areEqual(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saver.restore(obj2) : null;
                        textUnit2.getClass();
                        long j = textUnit2.packedValue;
                        Object obj3 = list2.get(1);
                        Saver saver2 = SaversKt.getSaver(companion);
                        if ((!Intrinsics.areEqual(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                            textUnit = (TextUnit) saver2.restore(obj3);
                        }
                        textUnit.getClass();
                        return new TextIndent(j, textUnit.packedValue);
                    case 6:
                        return new FontWeight(((Integer) obj).intValue());
                    case 7:
                        return BaselineShift.m4389boximpl(((Float) obj).floatValue());
                    case 8:
                        List list3 = (List) obj;
                        Object obj4 = list3.get(0);
                        Integer num = obj4 != null ? (Integer) obj4 : null;
                        num.getClass();
                        int iIntValue = num.intValue();
                        Object obj5 = list3.get(1);
                        Integer num2 = obj5 != null ? (Integer) obj5 : null;
                        num2.getClass();
                        return TextRange.m4211boximpl(TextRangeKt.TextRange(iIntValue, num2.intValue()));
                    case 9:
                        List list4 = (List) obj;
                        Object obj6 = list4.get(0);
                        Saver saver3 = SaversKt.getSaver(Color.Companion);
                        Boolean bool2 = Boolean.FALSE;
                        Color color = ((!Intrinsics.areEqual(obj6, bool2) || (saver3 instanceof NonNullValueClassSaver)) && obj6 != null) ? (Color) saver3.restore(obj6) : null;
                        color.getClass();
                        long j2 = color.value;
                        Object obj7 = list4.get(1);
                        Saver saver4 = SaversKt.getSaver(Offset.Companion);
                        Offset offset = ((!Intrinsics.areEqual(obj7, bool2) || (saver4 instanceof NonNullValueClassSaver)) && obj7 != null) ? (Offset) saver4.restore(obj7) : null;
                        offset.getClass();
                        long j3 = offset.packedValue;
                        Object obj8 = list4.get(2);
                        Float f = obj8 != null ? (Float) obj8 : null;
                        f.getClass();
                        return new Shadow(j2, j3, f.floatValue());
                    case 10:
                        return TextAlign.m4450boximpl(((Integer) obj).intValue());
                    case 11:
                        return TextDirection.m4459boximpl(((Integer) obj).intValue());
                    case 12:
                        return Hyphens.m4401boximpl(((Integer) obj).intValue());
                    case 13:
                        return SaversKt.$r8$lambda$vutp54oh3TM1_3Uuqt3Q743DXDw(obj);
                    case 14:
                        return FontStyle.m4274boximpl(((Integer) obj).intValue());
                    case 15:
                        return FontSynthesis.m4280boximpl(((Integer) obj).intValue());
                    case 16:
                        Boolean bool3 = Boolean.FALSE;
                        if (Intrinsics.areEqual(obj, bool3)) {
                            return TextUnit.m4582boximpl(TextUnit.Companion.m4589getUnspecifiedXSAIIZE());
                        }
                        List list5 = (List) obj;
                        Object obj9 = list5.get(0);
                        Float f2 = obj9 != null ? (Float) obj9 : null;
                        f2.getClass();
                        float fFloatValue = f2.floatValue();
                        Object obj10 = list5.get(1);
                        Saver saver5 = SaversKt.getSaver(TextUnitType.Companion);
                        if ((!Intrinsics.areEqual(obj10, bool3) || (saver5 instanceof NonNullValueClassSaver)) && obj10 != null) {
                            textUnitType = (TextUnitType) saver5.restore(obj10);
                        }
                        textUnitType.getClass();
                        return TextUnit.m4582boximpl(TextUnitKt.pack(fFloatValue, textUnitType.type));
                    case 17:
                        return Intrinsics.areEqual(obj, (Object) 0) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4597getEmUIouoOA()) : Intrinsics.areEqual(obj, (Object) 1) ? TextUnitType.m4594boximpl(TextUnitType.Companion.m4598getSpUIouoOA()) : TextUnitType.m4594boximpl(TextUnitType.Companion.m4599getUnspecifiedUIouoOA());
                    case 18:
                        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                            return Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
                        }
                        List list6 = (List) obj;
                        Object obj11 = list6.get(0);
                        Float f3 = obj11 != null ? (Float) obj11 : null;
                        f3.getClass();
                        float fFloatValue2 = f3.floatValue();
                        Object obj12 = list6.get(1);
                        (obj12 != null ? (Float) obj12 : null).getClass();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r2.floatValue()) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    case 19:
                        List list7 = (List) obj;
                        ArrayList arrayList = new ArrayList(list7.size());
                        int size = list7.size();
                        for (int i322 = 0; i322 < size; i322++) {
                            Object obj13 = list7.get(i322);
                            Saver saver6 = SaversKt.getSaver(Locale.Companion);
                            Locale locale = ((!Intrinsics.areEqual(obj13, Boolean.FALSE) || (saver6 instanceof NonNullValueClassSaver)) && obj13 != null) ? (Locale) saver6.restore(obj13) : null;
                            locale.getClass();
                            arrayList.add(locale);
                        }
                        return new LocaleList(arrayList);
                    case 20:
                        return new Locale((String) obj);
                    case 21:
                        return SaversKt.$r8$lambda$yEku4rOwAcdsRfbBJxAM5k6KqXA(obj);
                    case 22:
                        return SaversKt.$r8$lambda$NjQSGOn0iGNliZ0cff_ssVeRheo(obj);
                    case 23:
                        float fFloatValue3 = ((Float) obj).floatValue();
                        LineHeightStyle.Alignment.m4435constructorimpl(fFloatValue3);
                        LineHeightStyle.Alignment alignment = new LineHeightStyle.Alignment();
                        alignment.topRatio = fFloatValue3;
                        VarHandle.storeStoreFence();
                        return alignment;
                    case 24:
                        int iIntValue2 = ((Integer) obj).intValue();
                        LineHeightStyle.Trim trim = new LineHeightStyle.Trim();
                        trim.value = iIntValue2;
                        VarHandle.storeStoreFence();
                        return trim;
                    case 25:
                        return SaversKt.$r8$lambda$OOkdeQ9pjT2CdETJtOZbk6L2F6U(obj);
                    case 26:
                        int iIntValue3 = ((Integer) obj).intValue();
                        LineHeightStyle.Mode mode = new LineHeightStyle.Mode();
                        mode.value = iIntValue3;
                        VarHandle.storeStoreFence();
                        return mode;
                    case 27:
                        String str = obj != null ? (String) obj : null;
                        str.getClass();
                        return new VerbatimTtsAnnotation(str);
                    default:
                        String str2 = obj != null ? (String) obj : null;
                        str2.getClass();
                        return new UrlAnnotation(str2);
                }
            }
        });
    }

    public static final AnonymousClass1 NonNullValueClassSaver(Function2 function2, Function1 function1) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$save = function2;
        anonymousClass1.$restore = function1;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final Saver getAnnotatedStringSaver() {
        return AnnotatedStringSaver;
    }

    private static /* synthetic */ void getAnnotationRangeSaver$annotations() {
    }

    public static final Saver getFontStyleSaver() {
        return FontStyleSaver;
    }

    public static final Saver getFontSynthesisSaver() {
        return FontSynthesisSaver;
    }

    public static final Saver getParagraphStyleSaver() {
        return ParagraphStyleSaver;
    }

    public static final Saver getSaver(TextDecoration.Companion companion) {
        return TextDecorationSaver;
    }

    public static final Saver getSpanStyleSaver() {
        return SpanStyleSaver;
    }

    public static final Saver getTextLinkStylesSaver() {
        return TextLinkStylesSaver;
    }

    public static final NonNullValueClassSaver getTextUnitTypeSaver() {
        return TextUnitTypeSaver;
    }

    private static /* synthetic */ void getUrlAnnotationSaver$annotations() {
    }

    public static final <T extends Saver, Original, Saveable> Object save(Original original, T t, SaverScope saverScope) {
        Object objSave;
        return (original == null || (objSave = t.save(saverScope, original)) == null) ? Boolean.FALSE : objSave;
    }

    public static final Saver getSaver(TextGeometricTransform.Companion companion) {
        return TextGeometricTransformSaver;
    }

    public static final Saver getSaver(TextIndent.Companion companion) {
        return TextIndentSaver;
    }

    public static final Saver getSaver(FontWeight.Companion companion) {
        return FontWeightSaver;
    }

    public static final Saver getSaver(BaselineShift.Companion companion) {
        return BaselineShiftSaver;
    }

    public static final Saver getSaver(TextRange.Companion companion) {
        return TextRangeSaver;
    }

    public static final Saver getSaver(Shadow.Companion companion) {
        return ShadowSaver;
    }

    public static final Saver getSaver(Color.Companion companion) {
        return ColorSaver;
    }

    public static final Saver getSaver(TextAlign.Companion companion) {
        return TextAlignSaver;
    }

    public static final Saver getSaver(TextDirection.Companion companion) {
        return TextDirectionSaver;
    }

    public static final Saver getSaver(Hyphens.Companion companion) {
        return HyphensSaver;
    }

    public static final Saver getSaver(FontStyle.Companion companion) {
        return FontStyleSaver;
    }

    public static final <T> T save(T t) {
        return t;
    }

    public static final Saver getSaver(FontSynthesis.Companion companion) {
        return FontSynthesisSaver;
    }

    public static final Saver getSaver(TextUnit.Companion companion) {
        return TextUnitSaver;
    }

    public static final Saver getSaver(TextUnitType.Companion companion) {
        return TextUnitTypeSaver;
    }

    public static final Saver getSaver(Offset.Companion companion) {
        return OffsetSaver;
    }

    public static final Saver getSaver(LocaleList.Companion companion) {
        return LocaleListSaver;
    }

    public static final Saver getSaver(Locale.Companion companion) {
        return LocaleSaver;
    }

    public static final Saver getSaver(LineHeightStyle.Companion companion) {
        return LineHeightStyleSaver;
    }
}
