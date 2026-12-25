package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextAnnotatorScope {
    private final AnnotatedString initialText;
    private AnnotatedString styledText;

    public TextAnnotatorScope(AnnotatedString annotatedString) {
        this.initialText = annotatedString;
        this.styledText = annotatedString;
    }

    public final AnnotatedString getStyledText() {
        return this.styledText;
    }

    public final void replaceStyle(AnnotatedString.Range range, SpanStyle spanStyle) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        AnnotatedString annotatedString = this.initialText;
        TextAnnotatorScope$$ExternalSyntheticLambda0 textAnnotatorScope$$ExternalSyntheticLambda0 = new TextAnnotatorScope$$ExternalSyntheticLambda0();
        textAnnotatorScope$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
        textAnnotatorScope$$ExternalSyntheticLambda0.f$1 = range;
        textAnnotatorScope$$ExternalSyntheticLambda0.f$2 = spanStyle;
        VarHandle.storeStoreFence();
        this.styledText = annotatedString.mapAnnotations(textAnnotatorScope$$ExternalSyntheticLambda0);
    }

    public final void setStyledText(AnnotatedString annotatedString) {
        this.styledText = annotatedString;
    }
}
