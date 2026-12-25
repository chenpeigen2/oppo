package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextAnnotatorScope$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ AnnotatedString.Range f$1;
    public /* synthetic */ SpanStyle f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AnnotatedString.Range range;
        Ref$BooleanRef ref$BooleanRef = this.f$0;
        AnnotatedString.Range range2 = this.f$1;
        SpanStyle spanStyle = this.f$2;
        AnnotatedString.Range range3 = (AnnotatedString.Range) obj;
        if (ref$BooleanRef.element && (range3.getItem() instanceof SpanStyle) && range3.getStart() == range2.getStart() && range3.getEnd() == range2.getEnd()) {
            if (spanStyle == null) {
                spanStyle = new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65535);
            }
            range = new AnnotatedString.Range(spanStyle, range3.getStart(), range3.getEnd());
        } else {
            range = range3;
        }
        ref$BooleanRef.element = Intrinsics.areEqual(range2, range3);
        return range;
    }
}
