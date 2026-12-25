package androidx.compose.foundation.text;

import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLinkStyles;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextLinkScope$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ TextLinkScope$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextLinkStyles styles;
        SpanStyle spanStyle;
        switch (this.$r8$classId) {
            case 0:
                AnnotatedString.Range range = (AnnotatedString.Range) obj;
                if (!(range.getItem() instanceof LinkAnnotation) || (styles = ((LinkAnnotation) range.getItem()).getStyles()) == null || (styles.getStyle() == null && styles.getFocusedStyle() == null && styles.getHoveredStyle() == null && styles.getPressedStyle() == null)) {
                    return CollectionsKt__CollectionsKt.arrayListOf(range);
                }
                TextLinkStyles styles2 = ((LinkAnnotation) range.getItem()).getStyles();
                if (styles2 == null || (spanStyle = styles2.getStyle()) == null) {
                    spanStyle = new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65535);
                }
                return CollectionsKt__CollectionsKt.arrayListOf(range, new AnnotatedString.Range(spanStyle, range.getStart(), range.getEnd()));
            default:
                SemanticsPropertyKey linkTestMarker = SemanticsProperties.INSTANCE.getLinkTestMarker();
                Unit unit = Unit.INSTANCE;
                ((SemanticsPropertyReceiver) obj).set(linkTestMarker, unit);
                return unit;
        }
    }
}
