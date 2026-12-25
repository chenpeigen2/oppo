package androidx.compose.foundation.text;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.ParagraphKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldDelegateKt {
    private static final String EmptyTextReplacement = StringsKt__StringsJVMKt.repeat("H", 10);

    public static final long computeSizeForDefaultText(TextStyle textStyle, Density density, FontFamily.Resolver resolver, String str, int i) {
        AndroidParagraph androidParagraph = (AndroidParagraph) ParagraphKt.m4146ParagraphUl8oQg4(str, textStyle, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15), density, resolver, (64 & 32) != 0 ? CollectionsKt__CollectionsKt.emptyList() : CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), i, TextOverflow.Companion.m4484getClipgIe3tQ8());
        return (TextDelegateKt.ceilToIntPx(androidParagraph.getMinIntrinsicWidth()) << 32) | (TextDelegateKt.ceilToIntPx(androidParagraph.getHeight()) & 4294967295L);
    }

    public static final Rect focusedRectInRoot(TextLayoutResult textLayoutResult, LayoutCoordinates layoutCoordinates, int i, Function0 function0) {
        Rect boundingBox = i < textLayoutResult.getLayoutInput().getText().getLength() ? textLayoutResult.getBoundingBox(i) : i != 0 ? textLayoutResult.getBoundingBox(i - 1) : new Rect(0.0f, 0.0f, 1.0f, (int) (((IntSize) function0.invoke()).packedValue & 4294967295L));
        long jMo3831localToRootMKHz9U = layoutCoordinates.mo3831localToRootMKHz9U((Float.floatToRawIntBits(boundingBox.getTop()) & 4294967295L) | (Float.floatToRawIntBits(boundingBox.getLeft()) << 32));
        return RectKt.m2861Recttz77jQw((Float.floatToRawIntBits(Float.intBitsToFloat((int) (jMo3831localToRootMKHz9U >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (jMo3831localToRootMKHz9U & 4294967295L))) & 4294967295L), (Float.floatToRawIntBits(boundingBox.getBottom() - boundingBox.getTop()) & 4294967295L) | (Float.floatToRawIntBits(boundingBox.getRight() - boundingBox.getLeft()) << 32));
    }

    public static final String getEmptyTextReplacement() {
        return EmptyTextReplacement;
    }
}
