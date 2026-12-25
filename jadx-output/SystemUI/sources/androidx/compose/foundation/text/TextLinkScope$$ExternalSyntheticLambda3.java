package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLinkStyles;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextLinkScope$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ TextLinkScope f$0;
    public /* synthetic */ AnnotatedString.Range f$1;
    public /* synthetic */ LinkStateInteractionSourceObserver f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SpanStyle spanStyleMerge;
        TextLinkStyles styles;
        SpanStyle spanStyleMerge2;
        TextLinkStyles styles2;
        SpanStyle spanStyleMerge3;
        TextLinkStyles styles3;
        AnnotatedString.Range range = this.f$1;
        LinkStateInteractionSourceObserver linkStateInteractionSourceObserver = this.f$2;
        TextAnnotatorScope textAnnotatorScope = (TextAnnotatorScope) obj;
        TextLinkStyles styles4 = ((LinkAnnotation) range.getItem()).getStyles();
        SpanStyle pressedStyle = null;
        SpanStyle style = styles4 != null ? styles4.getStyle() : null;
        SpanStyle focusedStyle = (!linkStateInteractionSourceObserver.isFocused() || (styles3 = ((LinkAnnotation) range.getItem()).getStyles()) == null) ? null : styles3.getFocusedStyle();
        if (style != null && (spanStyleMerge3 = style.merge(focusedStyle)) != null) {
            focusedStyle = spanStyleMerge3;
        }
        SpanStyle hoveredStyle = (!linkStateInteractionSourceObserver.isHovered() || (styles2 = ((LinkAnnotation) range.getItem()).getStyles()) == null) ? null : styles2.getHoveredStyle();
        if (focusedStyle != null && (spanStyleMerge2 = focusedStyle.merge(hoveredStyle)) != null) {
            hoveredStyle = spanStyleMerge2;
        }
        if (linkStateInteractionSourceObserver.isPressed() && (styles = ((LinkAnnotation) range.getItem()).getStyles()) != null) {
            pressedStyle = styles.getPressedStyle();
        }
        if (hoveredStyle != null && (spanStyleMerge = hoveredStyle.merge(pressedStyle)) != null) {
            pressedStyle = spanStyleMerge;
        }
        textAnnotatorScope.replaceStyle(range, pressedStyle);
        return Unit.INSTANCE;
    }
}
