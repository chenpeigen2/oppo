package androidx.compose.ui.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.intl.LocaleList;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AnnotatedStringKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final AnnotatedString EmptyAnnotatedString = new AnnotatedString("");

    public static final AnnotatedString AnnotatedString(String str, SpanStyle spanStyle, ParagraphStyle paragraphStyle) {
        return new AnnotatedString(str, (List<AnnotatedString.Range>) CollectionsKt__CollectionsJVMKt.listOf(new AnnotatedString.Range(spanStyle, 0, str.length())), (List<AnnotatedString.Range>) (paragraphStyle == null ? CollectionsKt__CollectionsKt.emptyList() : CollectionsKt__CollectionsJVMKt.listOf(new AnnotatedString.Range(paragraphStyle, 0, str.length()))));
    }

    public static final AnnotatedString access$substringWithoutParagraphStyles(AnnotatedString annotatedString, int i, int i2) {
        String strSubstring = i != i2 ? annotatedString.getText().substring(i, i2) : "";
        List localAnnotations = getLocalAnnotations(annotatedString, i, i2, new AnnotatedStringKt$$ExternalSyntheticLambda3());
        if (localAnnotations == null) {
            localAnnotations = CollectionsKt__CollectionsKt.emptyList();
        }
        return new AnnotatedString(strSubstring, (List<? extends AnnotatedString.Range>) localAnnotations);
    }

    public static final AnnotatedString buildAnnotatedString(Function1 function1) {
        AnnotatedString.Builder builder = new AnnotatedString.Builder();
        function1.invoke(builder);
        return builder.toAnnotatedString();
    }

    public static final AnnotatedString capitalize(AnnotatedString annotatedString, LocaleList localeList) {
        AnnotatedStringKt$$ExternalSyntheticLambda0 annotatedStringKt$$ExternalSyntheticLambda0 = new AnnotatedStringKt$$ExternalSyntheticLambda0(1);
        annotatedStringKt$$ExternalSyntheticLambda0.f$0 = localeList;
        VarHandle.storeStoreFence();
        return JvmAnnotatedString_jvmAndAndroidKt.transform(annotatedString, annotatedStringKt$$ExternalSyntheticLambda0);
    }

    public static final AnnotatedString decapitalize(AnnotatedString annotatedString, LocaleList localeList) {
        AnnotatedStringKt$$ExternalSyntheticLambda0 annotatedStringKt$$ExternalSyntheticLambda0 = new AnnotatedStringKt$$ExternalSyntheticLambda0(0);
        annotatedStringKt$$ExternalSyntheticLambda0.f$0 = localeList;
        VarHandle.storeStoreFence();
        return JvmAnnotatedString_jvmAndAndroidKt.transform(annotatedString, annotatedStringKt$$ExternalSyntheticLambda0);
    }

    public static final AnnotatedString emptyAnnotatedString() {
        return EmptyAnnotatedString;
    }

    public static final List getLocalAnnotations(AnnotatedString annotatedString, int i, int i2, AnnotatedStringKt$$ExternalSyntheticLambda3 annotatedStringKt$$ExternalSyntheticLambda3) {
        List<AnnotatedString.Range> annotations$ui_text;
        if (i == i2 || (annotations$ui_text = annotatedString.getAnnotations$ui_text()) == null) {
            return null;
        }
        int i3 = 0;
        if (i != 0 || i2 < annotatedString.getText().length()) {
            ArrayList arrayList = new ArrayList(annotations$ui_text.size());
            int size = annotations$ui_text.size();
            while (i3 < size) {
                AnnotatedString.Range range = annotations$ui_text.get(i3);
                if ((annotatedStringKt$$ExternalSyntheticLambda3 != null ? ((Boolean) annotatedStringKt$$ExternalSyntheticLambda3.invoke(range.getItem())).booleanValue() : true) && intersect(i, i2, range.getStart(), range.getEnd())) {
                    arrayList.add(new AnnotatedString.Range((AnnotatedString.Annotation) range.getItem(), RangesKt___RangesKt.coerceIn(range.getStart(), i, i2) - i, RangesKt___RangesKt.coerceIn(range.getEnd(), i, i2) - i, range.getTag()));
                }
                i3++;
            }
            return arrayList;
        }
        if (annotatedStringKt$$ExternalSyntheticLambda3 == null) {
            return annotations$ui_text;
        }
        ArrayList arrayList2 = new ArrayList(annotations$ui_text.size());
        int size2 = annotations$ui_text.size();
        while (i3 < size2) {
            AnnotatedString.Range range2 = annotations$ui_text.get(i3);
            if (((Boolean) annotatedStringKt$$ExternalSyntheticLambda3.invoke(range2.getItem())).booleanValue()) {
                arrayList2.add(range2);
            }
            i3++;
        }
        return arrayList2;
    }

    public static final boolean intersect(int i, int i2, int i3, int i4) {
        return ((i < i4) & (i3 < i2)) | (((i == i2) | (i3 == i4)) & (i == i3));
    }

    public static final <T> List<T> mapEachParagraphStyle(AnnotatedString annotatedString, ParagraphStyle paragraphStyle, Function2 function2) {
        List<AnnotatedString.Range> listNormalizedParagraphStyles = normalizedParagraphStyles(annotatedString, paragraphStyle);
        ArrayList arrayList = new ArrayList(listNormalizedParagraphStyles.size());
        int size = listNormalizedParagraphStyles.size();
        for (int i = 0; i < size; i++) {
            AnnotatedString.Range range = listNormalizedParagraphStyles.get(i);
            arrayList.add(function2.invoke(access$substringWithoutParagraphStyles(annotatedString, range.getStart(), range.getEnd()), range));
        }
        return arrayList;
    }

    public static final List<AnnotatedString.Range> normalizedParagraphStyles(AnnotatedString annotatedString, ParagraphStyle paragraphStyle) {
        List listEmptyList;
        List<AnnotatedString.Range> paragraphStylesOrNull$ui_text = annotatedString.getParagraphStylesOrNull$ui_text();
        if (paragraphStylesOrNull$ui_text == null || (listEmptyList = CollectionsKt___CollectionsKt.sortedWith(paragraphStylesOrNull$ui_text, new AnnotatedStringKt$normalizedParagraphStyles$$inlined$sortedBy$1())) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        int size = listEmptyList.size();
        int end = 0;
        for (int i = 0; i < size; i++) {
            AnnotatedString.Range range = (AnnotatedString.Range) listEmptyList.get(i);
            AnnotatedString.Range rangeCopy$default = AnnotatedString.Range.copy$default(range, paragraphStyle.merge((ParagraphStyle) range.getItem()), 0, 0, 14);
            while (end < rangeCopy$default.getStart() && !arrayDeque.isEmpty()) {
                AnnotatedString.Range range2 = (AnnotatedString.Range) arrayDeque.last();
                if (rangeCopy$default.getStart() < range2.getEnd()) {
                    arrayList.add(new AnnotatedString.Range(range2.getItem(), end, rangeCopy$default.getStart()));
                    end = rangeCopy$default.getStart();
                } else {
                    arrayList.add(new AnnotatedString.Range(range2.getItem(), end, range2.getEnd()));
                    end = range2.getEnd();
                    while (!arrayDeque.isEmpty() && end == ((AnnotatedString.Range) arrayDeque.last()).getEnd()) {
                        arrayDeque.removeLast();
                    }
                }
            }
            if (end < rangeCopy$default.getStart()) {
                arrayList.add(new AnnotatedString.Range(paragraphStyle, end, rangeCopy$default.getStart()));
                end = rangeCopy$default.getStart();
            }
            AnnotatedString.Range range3 = (AnnotatedString.Range) arrayDeque.lastOrNull();
            if (range3 == null) {
                arrayDeque.addLast(new AnnotatedString.Range(rangeCopy$default.getItem(), rangeCopy$default.getStart(), rangeCopy$default.getEnd()));
            } else if (range3.getStart() == rangeCopy$default.getStart() && range3.getEnd() == rangeCopy$default.getEnd()) {
                arrayDeque.removeLast();
                arrayDeque.addLast(new AnnotatedString.Range(((ParagraphStyle) range3.getItem()).merge((ParagraphStyle) rangeCopy$default.getItem()), rangeCopy$default.getStart(), rangeCopy$default.getEnd()));
            } else if (range3.getStart() == range3.getEnd()) {
                arrayList.add(new AnnotatedString.Range(range3.getItem(), range3.getStart(), range3.getEnd()));
                arrayDeque.removeLast();
                arrayDeque.addLast(new AnnotatedString.Range(rangeCopy$default.getItem(), rangeCopy$default.getStart(), rangeCopy$default.getEnd()));
            } else {
                if (range3.getEnd() < rangeCopy$default.getEnd()) {
                    Path$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
                arrayDeque.addLast(new AnnotatedString.Range(((ParagraphStyle) range3.getItem()).merge((ParagraphStyle) rangeCopy$default.getItem()), rangeCopy$default.getStart(), rangeCopy$default.getEnd()));
            }
        }
        while (end <= annotatedString.getText().length() && !arrayDeque.isEmpty()) {
            AnnotatedString.Range range4 = (AnnotatedString.Range) arrayDeque.last();
            arrayList.add(new AnnotatedString.Range(range4.getItem(), end, range4.getEnd()));
            end = range4.getEnd();
            while (!arrayDeque.isEmpty() && end == ((AnnotatedString.Range) arrayDeque.last()).getEnd()) {
                arrayDeque.removeLast();
            }
        }
        if (end < annotatedString.getText().length()) {
            arrayList.add(new AnnotatedString.Range(paragraphStyle, end, annotatedString.getText().length()));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new AnnotatedString.Range(paragraphStyle, 0, 0));
        }
        return arrayList;
    }

    public static final AnnotatedString toLowerCase(AnnotatedString annotatedString, LocaleList localeList) {
        AnnotatedStringKt$$ExternalSyntheticLambda0 annotatedStringKt$$ExternalSyntheticLambda0 = new AnnotatedStringKt$$ExternalSyntheticLambda0(3);
        annotatedStringKt$$ExternalSyntheticLambda0.f$0 = localeList;
        VarHandle.storeStoreFence();
        return JvmAnnotatedString_jvmAndAndroidKt.transform(annotatedString, annotatedStringKt$$ExternalSyntheticLambda0);
    }

    public static final AnnotatedString toUpperCase(AnnotatedString annotatedString, LocaleList localeList) {
        AnnotatedStringKt$$ExternalSyntheticLambda0 annotatedStringKt$$ExternalSyntheticLambda0 = new AnnotatedStringKt$$ExternalSyntheticLambda0(2);
        annotatedStringKt$$ExternalSyntheticLambda0.f$0 = localeList;
        VarHandle.storeStoreFence();
        return JvmAnnotatedString_jvmAndAndroidKt.transform(annotatedString, annotatedStringKt$$ExternalSyntheticLambda0);
    }

    public static final <R> R withAnnotation(AnnotatedString.Builder builder, String str, String str2, Function1 function1) {
        int iPushStringAnnotation = builder.pushStringAnnotation(str, str2);
        try {
            return (R) function1.invoke(builder);
        } finally {
            builder.pop(iPushStringAnnotation);
        }
    }

    public static final <R> R withLink(AnnotatedString.Builder builder, LinkAnnotation linkAnnotation, Function1 function1) {
        int iPushLink = builder.pushLink(linkAnnotation);
        try {
            return (R) function1.invoke(builder);
        } finally {
            builder.pop(iPushLink);
        }
    }

    public static final <R> R withStyle(AnnotatedString.Builder builder, SpanStyle spanStyle, Function1 function1) {
        int iPushStyle = builder.pushStyle(spanStyle);
        try {
            return (R) function1.invoke(builder);
        } finally {
            builder.pop(iPushStyle);
        }
    }

    public static final <R> R withAnnotation(AnnotatedString.Builder builder, TtsAnnotation ttsAnnotation, Function1 function1) {
        int iPushTtsAnnotation = builder.pushTtsAnnotation(ttsAnnotation);
        try {
            return (R) function1.invoke(builder);
        } finally {
            builder.pop(iPushTtsAnnotation);
        }
    }

    public static final <R> R withStyle(AnnotatedString.Builder builder, ParagraphStyle paragraphStyle, Function1 function1) {
        int iPushStyle = builder.pushStyle(paragraphStyle);
        try {
            return (R) function1.invoke(builder);
        } finally {
            builder.pop(iPushStyle);
        }
    }

    @Deprecated
    public static final <R> R withAnnotation(AnnotatedString.Builder builder, UrlAnnotation urlAnnotation, Function1 function1) {
        int iPushUrlAnnotation = builder.pushUrlAnnotation(urlAnnotation);
        try {
            return (R) function1.invoke(builder);
        } finally {
            builder.pop(iPushUrlAnnotation);
        }
    }

    public static final AnnotatedString AnnotatedString(String str, ParagraphStyle paragraphStyle) {
        return new AnnotatedString(str, (List<AnnotatedString.Range>) CollectionsKt__CollectionsKt.emptyList(), (List<AnnotatedString.Range>) CollectionsKt__CollectionsJVMKt.listOf(new AnnotatedString.Range(paragraphStyle, 0, str.length())));
    }
}
