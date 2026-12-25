package androidx.compose.ui.text;

import androidx.compose.ui.text.AnnotatedString;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StringAnnotation implements AnnotatedString.Annotation {
    private final String value;

    /* renamed from: constructor-impl, reason: not valid java name */
    public static String m4196constructorimpl(String str) {
        return str;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof StringAnnotation) && Intrinsics.areEqual(this.value, ((StringAnnotation) obj).value);
    }

    public final String getValue() {
        return this.value;
    }

    public final int hashCode() {
        return this.value.hashCode();
    }

    public final String toString() {
        return "StringAnnotation(value=" + this.value + ')';
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m4197unboximpl() {
        return this.value;
    }
}
