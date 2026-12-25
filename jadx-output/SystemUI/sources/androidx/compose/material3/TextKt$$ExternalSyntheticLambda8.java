package androidx.compose.material3;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.TextLinkStyles;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextKt$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ TextLinkStyles f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextLinkStyles textLinkStyles = this.f$0;
        AnnotatedString.Range range = (AnnotatedString.Range) obj;
        AnnotatedString.Annotation annotation = (AnnotatedString.Annotation) range.getItem();
        if (annotation instanceof LinkAnnotation.Url) {
            LinkAnnotation.Url url = (LinkAnnotation.Url) annotation;
            if (url.getStyles() == null) {
                return AnnotatedString.Range.copy$default(range, url.copy(url.url, textLinkStyles, url.getLinkInteractionListener()), 0, 0, 14);
            }
        }
        if (annotation instanceof LinkAnnotation.Clickable) {
            LinkAnnotation.Clickable clickable = (LinkAnnotation.Clickable) annotation;
            if (clickable.getStyles() == null) {
                return AnnotatedString.Range.copy$default(range, clickable.copy(clickable.tag, textLinkStyles, clickable.getLinkInteractionListener()), 0, 0, 14);
            }
        }
        return range;
    }
}
