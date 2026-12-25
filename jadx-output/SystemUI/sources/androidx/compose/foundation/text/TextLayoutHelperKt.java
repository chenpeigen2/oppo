package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextLayoutHelperKt {
    /* renamed from: canReuse-7_7YC6M, reason: not valid java name */
    public static final boolean m780canReuse7_7YC6M(TextLayoutResult textLayoutResult, AnnotatedString annotatedString, TextStyle textStyle, List<AnnotatedString.Range> list, int i, boolean z, int i2, Density density, LayoutDirection layoutDirection, FontFamily.Resolver resolver, long j) {
        TextLayoutInput layoutInput = textLayoutResult.getLayoutInput();
        if (textLayoutResult.getMultiParagraph().getIntrinsics().getHasStaleResolvedFonts() || !Intrinsics.areEqual(layoutInput.getText(), annotatedString) || !layoutInput.getStyle().hasSameLayoutAffectingAttributes(textStyle) || !Intrinsics.areEqual(layoutInput.getPlaceholders(), list) || layoutInput.getMaxLines() != i || layoutInput.getSoftWrap() != z || layoutInput.m4202getOverflowgIe3tQ8() != i2 || !Intrinsics.areEqual(layoutInput.getDensity(), density) || layoutInput.getLayoutDirection() != layoutDirection || !Intrinsics.areEqual(layoutInput.getFontFamilyResolver(), resolver) || Constraints.m4500getMinWidthimpl(j) != Constraints.m4500getMinWidthimpl(layoutInput.m4201getConstraintsmsEJaDk())) {
            return false;
        }
        if (z || i2 == TextOverflow.Companion.m4485getEllipsisgIe3tQ8()) {
            return Constraints.m4498getMaxWidthimpl(j) == Constraints.m4498getMaxWidthimpl(layoutInput.m4201getConstraintsmsEJaDk()) && Constraints.m4497getMaxHeightimpl(j) == Constraints.m4497getMaxHeightimpl(layoutInput.m4201getConstraintsmsEJaDk());
        }
        return true;
    }

    public static final float getLineHeight(TextLayoutResult textLayoutResult, int i) {
        if (i < 0 || textLayoutResult.getLayoutInput().getText().getLength() == 0) {
            return 0.0f;
        }
        int iMin = Math.min(textLayoutResult.getMultiParagraph().getLineForOffset(i), Math.min(textLayoutResult.getMultiParagraph().getMaxLines() - 1, textLayoutResult.getMultiParagraph().getLineCount() - 1));
        if (i > textLayoutResult.getMultiParagraph().getLineEnd(iMin, false)) {
            return 0.0f;
        }
        return textLayoutResult.getMultiParagraph().getLineHeight(iMin);
    }

    /* renamed from: isPositionInsideSelection-uaM50fQ, reason: not valid java name */
    public static final boolean m781isPositionInsideSelectionuaM50fQ(TextLayoutResult textLayoutResult, long j, TextRange textRange) {
        if (textRange != null) {
            long j2 = textRange.packedValue;
            if (!TextRange.m4215getCollapsedimpl(j2)) {
                int iM4204getOffsetForPositionk4lQ0M = textLayoutResult.m4204getOffsetForPositionk4lQ0M(j);
                int iM4218getMinimpl = TextRange.m4218getMinimpl(j2);
                if (iM4204getOffsetForPositionk4lQ0M < TextRange.m4217getMaximpl(j2) && iM4218getMinimpl <= iM4204getOffsetForPositionk4lQ0M && textLayoutResult.getBoundingBox(iM4204getOffsetForPositionk4lQ0M).m2847containsk4lQ0M(j)) {
                    return true;
                }
                int i = iM4204getOffsetForPositionk4lQ0M - 1;
                int iM4218getMinimpl2 = TextRange.m4218getMinimpl(j2);
                if (i < TextRange.m4217getMaximpl(j2) && iM4218getMinimpl2 <= i && textLayoutResult.getBoundingBox(i).m2847containsk4lQ0M(j)) {
                    return true;
                }
            }
        }
        return false;
    }
}
