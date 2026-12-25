package androidx.compose.ui.text;

import androidx.compose.ui.text.AnnotatedString;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class StringAnnotationKt {
    public static final AnnotatedString.Range unbox(AnnotatedString.Range range) {
        return new AnnotatedString.Range(((StringAnnotation) range.getItem()).m4197unboximpl(), range.getStart(), range.getEnd(), range.getTag());
    }
}
