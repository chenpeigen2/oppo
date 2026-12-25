package androidx.compose.ui.text;

import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextStyleKt {
    public static final TextStyle lerp(TextStyle textStyle, TextStyle textStyle2, float f) {
        return new TextStyle(SpanStyleKt.lerp(textStyle.toSpanStyle(), textStyle2.toSpanStyle(), f), ParagraphStyleKt.lerp(textStyle.toParagraphStyle(), textStyle2.toParagraphStyle(), f));
    }

    public static final TextStyle resolveDefaults(TextStyle textStyle, LayoutDirection layoutDirection) {
        return new TextStyle(SpanStyleKt.resolveSpanStyleDefaults(textStyle.getSpanStyle$ui_text()), ParagraphStyleKt.resolveParagraphStyleDefaults(textStyle.getParagraphStyle$ui_text(), layoutDirection), textStyle.getPlatformStyle());
    }

    /* renamed from: resolveTextDirection-IhaHGbI, reason: not valid java name */
    public static final int m4250resolveTextDirectionIhaHGbI(LayoutDirection layoutDirection, int i) {
        TextDirection.Companion companion = TextDirection.Companion;
        if (i == companion.m4461getContents_7Xco()) {
            int iOrdinal = layoutDirection.ordinal();
            if (iOrdinal == 0) {
                return companion.m4462getContentOrLtrs_7Xco();
            }
            if (iOrdinal == 1) {
                return companion.m4463getContentOrRtls_7Xco();
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return 0;
        }
        if (i != companion.m4466getUnspecifieds_7Xco()) {
            return i;
        }
        int iOrdinal2 = layoutDirection.ordinal();
        if (iOrdinal2 == 0) {
            return companion.m4464getLtrs_7Xco();
        }
        if (iOrdinal2 == 1) {
            return companion.m4465getRtls_7Xco();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0;
    }
}
