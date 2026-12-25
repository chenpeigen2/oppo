package androidx.compose.ui.text.style;

import androidx.compose.ui.text.SpanStyleKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextIndentKt {
    public static final TextIndent lerp(TextIndent textIndent, TextIndent textIndent2, float f) {
        return new TextIndent(SpanStyleKt.m4195lerpTextUnitInheritableC3pnCVY(textIndent.m4470getFirstLineXSAIIZE(), textIndent2.m4470getFirstLineXSAIIZE(), f), SpanStyleKt.m4195lerpTextUnitInheritableC3pnCVY(textIndent.m4471getRestLineXSAIIZE(), textIndent2.m4471getRestLineXSAIIZE(), f));
    }
}
