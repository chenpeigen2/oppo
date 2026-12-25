package androidx.compose.ui.platform;

import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.style.ResolvedTextDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AccessibilityIterators$LineTextSegmentIterator extends AccessibilityIterators$AbstractTextSegmentIterator {
    private static AccessibilityIterators$LineTextSegmentIterator lineInstance;
    public TextLayoutResult layoutResult;
    public static final Companion Companion = new Companion();
    private static final ResolvedTextDirection DirectionStart = ResolvedTextDirection.Rtl;
    private static final ResolvedTextDirection DirectionEnd = ResolvedTextDirection.Ltr;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AccessibilityIterators$LineTextSegmentIterator getInstance() {
            if (AccessibilityIterators$LineTextSegmentIterator.lineInstance == null) {
                AccessibilityIterators$LineTextSegmentIterator.lineInstance = new AccessibilityIterators$LineTextSegmentIterator();
            }
            return AccessibilityIterators$LineTextSegmentIterator.lineInstance;
        }
    }

    @Override // androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator, androidx.compose.ui.platform.AccessibilityIterators$TextSegmentIterator
    public int[] following(int i) {
        int lineForOffset;
        if (getText().length() <= 0 || i >= getText().length()) {
            return null;
        }
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (i < 0) {
            if (textLayoutResult == null) {
                textLayoutResult = null;
            }
            lineForOffset = textLayoutResult.getLineForOffset(0);
        } else {
            if (textLayoutResult == null) {
                textLayoutResult = null;
            }
            int lineForOffset2 = textLayoutResult.getLineForOffset(i);
            lineForOffset = getLineEdgeIndex(lineForOffset2, DirectionStart) == i ? lineForOffset2 : lineForOffset2 + 1;
        }
        TextLayoutResult textLayoutResult2 = this.layoutResult;
        if (textLayoutResult2 == null) {
            textLayoutResult2 = null;
        }
        if (lineForOffset >= textLayoutResult2.getLineCount()) {
            return null;
        }
        return getRange(getLineEdgeIndex(lineForOffset, DirectionStart), getLineEdgeIndex(lineForOffset, DirectionEnd) + 1);
    }

    public final int getLineEdgeIndex(int i, ResolvedTextDirection resolvedTextDirection) {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            textLayoutResult = null;
        }
        int lineStart = textLayoutResult.getLineStart(i);
        TextLayoutResult textLayoutResult2 = this.layoutResult;
        if (textLayoutResult2 == null) {
            textLayoutResult2 = null;
        }
        ResolvedTextDirection paragraphDirection = textLayoutResult2.getParagraphDirection(lineStart);
        TextLayoutResult textLayoutResult3 = this.layoutResult;
        if (resolvedTextDirection != paragraphDirection) {
            return (textLayoutResult3 != null ? textLayoutResult3 : null).getLineStart(i);
        }
        return (textLayoutResult3 != null ? textLayoutResult3 : null).multiParagraph.getLineEnd(i, false) - 1;
    }

    public final void initialize(String str, TextLayoutResult textLayoutResult) {
        setText(str);
        this.layoutResult = textLayoutResult;
    }

    @Override // androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator, androidx.compose.ui.platform.AccessibilityIterators$TextSegmentIterator
    public int[] preceding(int i) {
        int lineForOffset;
        if (getText().length() <= 0 || i <= 0) {
            return null;
        }
        int length = getText().length();
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (i > length) {
            if (textLayoutResult == null) {
                textLayoutResult = null;
            }
            lineForOffset = textLayoutResult.getLineForOffset(getText().length());
        } else {
            if (textLayoutResult == null) {
                textLayoutResult = null;
            }
            int lineForOffset2 = textLayoutResult.getLineForOffset(i);
            lineForOffset = getLineEdgeIndex(lineForOffset2, DirectionEnd) + 1 == i ? lineForOffset2 : lineForOffset2 - 1;
        }
        if (lineForOffset < 0) {
            return null;
        }
        return getRange(getLineEdgeIndex(lineForOffset, DirectionStart), getLineEdgeIndex(lineForOffset, DirectionEnd) + 1);
    }
}
