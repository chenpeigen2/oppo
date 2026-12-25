package androidx.compose.foundation.text;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.modifiers.MultiParagraphLayoutCache;
import androidx.compose.foundation.text.modifiers.TextAutoSizeLayoutScope;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.TextUnit;
import androidx.customview.widget.ViewDragHelper$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AutoSizeStepBased implements TextAutoSize {
    public long maxFontSize;
    public long minFontSize;
    public long stepSize;

    public static boolean didOverflow(TextLayoutResult textLayoutResult) {
        int iM4202getOverflowgIe3tQ8 = textLayoutResult.getLayoutInput().m4202getOverflowgIe3tQ8();
        TextOverflow.Companion companion = TextOverflow.Companion;
        if (iM4202getOverflowgIe3tQ8 == companion.m4484getClipgIe3tQ8() || iM4202getOverflowgIe3tQ8 == companion.m4488getVisiblegIe3tQ8()) {
            return textLayoutResult.getDidOverflowWidth() || textLayoutResult.getDidOverflowHeight();
        }
        if (iM4202getOverflowgIe3tQ8 != companion.m4487getStartEllipsisgIe3tQ8() && iM4202getOverflowgIe3tQ8 != companion.m4486getMiddleEllipsisgIe3tQ8() && iM4202getOverflowgIe3tQ8 != companion.m4485getEllipsisgIe3tQ8()) {
            ViewDragHelper$$ExternalSyntheticBUOutline0.m("TextOverflow type ", TextOverflow.m4478toStringimpl(textLayoutResult.getLayoutInput().m4202getOverflowgIe3tQ8()), " is not supported.");
            return false;
        }
        int lineCount = textLayoutResult.getLineCount();
        if (lineCount != 0) {
            if (lineCount == 1) {
                return textLayoutResult.isLineEllipsized(0);
            }
            int iM4202getOverflowgIe3tQ82 = textLayoutResult.getLayoutInput().m4202getOverflowgIe3tQ8();
            if (iM4202getOverflowgIe3tQ82 == companion.m4487getStartEllipsisgIe3tQ8() || iM4202getOverflowgIe3tQ82 == companion.m4486getMiddleEllipsisgIe3tQ8()) {
                return textLayoutResult.getDidOverflowWidth() || textLayoutResult.getDidOverflowHeight();
            }
            if (iM4202getOverflowgIe3tQ82 == companion.m4485getEllipsisgIe3tQ8()) {
                return textLayoutResult.isLineEllipsized(textLayoutResult.getLineCount() - 1);
            }
        }
        return false;
    }

    @Override // androidx.compose.foundation.text.TextAutoSize
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof AutoSizeStepBased)) {
            return false;
        }
        AutoSizeStepBased autoSizeStepBased = (AutoSizeStepBased) obj;
        return TextUnit.m4583equalsimpl0(autoSizeStepBased.minFontSize, this.minFontSize) && TextUnit.m4583equalsimpl0(autoSizeStepBased.maxFontSize, this.maxFontSize) && TextUnit.m4583equalsimpl0(autoSizeStepBased.stepSize, this.stepSize);
    }

    @Override // androidx.compose.foundation.text.TextAutoSize
    /* renamed from: getFontSize-Ci0_558, reason: not valid java name */
    public long mo674getFontSizeCi0_558(TextAutoSizeLayoutScope textAutoSizeLayoutScope, long j, AnnotatedString annotatedString) {
        MultiParagraphLayoutCache.TextAutoSizeLayoutScopeImpl textAutoSizeLayoutScopeImpl = (MultiParagraphLayoutCache.TextAutoSizeLayoutScopeImpl) textAutoSizeLayoutScope;
        float fMo238toPxR2X_6o = textAutoSizeLayoutScopeImpl.mo238toPxR2X_6o(this.stepSize);
        float fMo238toPxR2X_6o2 = textAutoSizeLayoutScopeImpl.mo238toPxR2X_6o(this.minFontSize);
        float fMo238toPxR2X_6o3 = textAutoSizeLayoutScopeImpl.mo238toPxR2X_6o(this.maxFontSize);
        float f = (fMo238toPxR2X_6o2 + fMo238toPxR2X_6o3) / 2.0f;
        float f2 = fMo238toPxR2X_6o3;
        float f3 = fMo238toPxR2X_6o2;
        while (f2 - f3 >= fMo238toPxR2X_6o) {
            long j2 = j;
            AnnotatedString annotatedString2 = annotatedString;
            if (didOverflow(textAutoSizeLayoutScopeImpl.mo935performLayout5ZSfY2I(j2, annotatedString2, textAutoSizeLayoutScopeImpl.mo242toSpkPz2Gy4(f)))) {
                f2 = f;
            } else {
                f3 = f;
            }
            f = (f3 + f2) / 2.0f;
            j = j2;
            annotatedString = annotatedString2;
        }
        long j3 = j;
        AnnotatedString annotatedString3 = annotatedString;
        float fFloor = (((float) Math.floor((f3 - fMo238toPxR2X_6o2) / fMo238toPxR2X_6o)) * fMo238toPxR2X_6o) + fMo238toPxR2X_6o2;
        float f4 = fMo238toPxR2X_6o + fFloor;
        if (f4 <= fMo238toPxR2X_6o3 && !didOverflow(textAutoSizeLayoutScopeImpl.mo935performLayout5ZSfY2I(j3, annotatedString3, textAutoSizeLayoutScopeImpl.mo242toSpkPz2Gy4(f4)))) {
            fFloor = f4;
        }
        return textAutoSizeLayoutScopeImpl.mo242toSpkPz2Gy4(fFloor);
    }

    public final int hashCode() {
        long j = this.minFontSize;
        TextUnit.Companion companion = TextUnit.Companion;
        return Long.hashCode(this.stepSize) + ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(j) * 31, 31, this.maxFontSize);
    }
}
