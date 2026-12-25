package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.StringHelpersKt;
import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BaseTextPreparedSelection {
    public static final Companion Companion = new Companion();
    private AnnotatedString annotatedString;
    private final TextLayoutResult layoutResult;
    private final OffsetMapping offsetMapping;
    public final long originalSelection;
    private final AnnotatedString originalText;
    public long selection;
    private final TextPreparedSelectionState state;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BaseTextPreparedSelection(AnnotatedString annotatedString, long j, TextLayoutResult textLayoutResult, OffsetMapping offsetMapping, TextPreparedSelectionState textPreparedSelectionState) {
        this.originalText = annotatedString;
        this.originalSelection = j;
        this.layoutResult = textLayoutResult;
        this.offsetMapping = offsetMapping;
        this.state = textPreparedSelectionState;
        this.selection = j;
        this.annotatedString = annotatedString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <U> BaseTextPreparedSelection apply(U u, boolean z, Function1 function1) {
        if (z) {
            getState().resetCachedX();
        }
        if (getText$foundation().length() > 0) {
            function1.invoke(u);
        }
        return (BaseTextPreparedSelection) u;
    }

    public final BaseTextPreparedSelection collapseLeftOr(Function1 function1) {
        getState().resetCachedX();
        if (getText$foundation().length() > 0) {
            if (TextRange.m4215getCollapsedimpl(this.selection)) {
                function1.invoke(this);
            } else {
                boolean zIsLtr = isLtr();
                long j = this.selection;
                if (zIsLtr) {
                    setCursor(TextRange.m4218getMinimpl(j));
                } else {
                    setCursor(TextRange.m4217getMaximpl(j));
                }
            }
        }
        return this;
    }

    public final BaseTextPreparedSelection collapseRightOr(Function1 function1) {
        getState().resetCachedX();
        if (getText$foundation().length() > 0) {
            if (TextRange.m4215getCollapsedimpl(this.selection)) {
                function1.invoke(this);
            } else {
                boolean zIsLtr = isLtr();
                long j = this.selection;
                if (zIsLtr) {
                    setCursor(TextRange.m4217getMaximpl(j));
                } else {
                    setCursor(TextRange.m4218getMinimpl(j));
                }
            }
        }
        return this;
    }

    public final BaseTextPreparedSelection deselect() {
        getState().resetCachedX();
        if (getText$foundation().length() > 0) {
            long j = this.selection;
            TextRange.Companion companion = TextRange.Companion;
            setCursor((int) (j & 4294967295L));
        }
        return this;
    }

    public final AnnotatedString getAnnotatedString() {
        return this.annotatedString;
    }

    public final TextLayoutResult getLayoutResult() {
        return this.layoutResult;
    }

    public final Integer getLineEndByOffset() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        return Integer.valueOf(this.offsetMapping.transformedToOriginal(textLayoutResult.getLineEnd(textLayoutResult.getLineForOffset(this.offsetMapping.originalToTransformed(TextRange.m4217getMaximpl(this.selection))))));
    }

    public final Integer getLineStartByOffset() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        return Integer.valueOf(this.offsetMapping.transformedToOriginal(textLayoutResult.getLineStart(textLayoutResult.getLineForOffset(this.offsetMapping.originalToTransformed(TextRange.m4218getMinimpl(this.selection))))));
    }

    public final int getNextCharacterIndex() {
        String text = this.annotatedString.getText();
        long j = this.selection;
        TextRange.Companion companion = TextRange.Companion;
        return StringHelpers_androidKt.findFollowingBreak(text, (int) (j & 4294967295L));
    }

    public final Integer getNextWordOffset() {
        int length;
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        int iTransformedEndOffset = transformedEndOffset();
        while (true) {
            if (iTransformedEndOffset < this.originalText.getLength()) {
                int length2 = getText$foundation().length() - 1;
                if (iTransformedEndOffset <= length2) {
                    length2 = iTransformedEndOffset;
                }
                long jM4206getWordBoundaryjx7JFs = textLayoutResult.m4206getWordBoundaryjx7JFs(length2);
                TextRange.Companion companion = TextRange.Companion;
                int i = (int) (jM4206getWordBoundaryjx7JFs & 4294967295L);
                if (i > iTransformedEndOffset) {
                    length = this.offsetMapping.transformedToOriginal(i);
                    break;
                }
                iTransformedEndOffset++;
            } else {
                length = this.originalText.getLength();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final OffsetMapping getOffsetMapping() {
        return this.offsetMapping;
    }

    /* renamed from: getOriginalSelection-d9O1mEE, reason: not valid java name */
    public final long m958getOriginalSelectiond9O1mEE() {
        return this.originalSelection;
    }

    public final AnnotatedString getOriginalText() {
        return this.originalText;
    }

    public final int getPrecedingCharacterIndex() {
        String text = this.annotatedString.getText();
        long j = this.selection;
        TextRange.Companion companion = TextRange.Companion;
        return StringHelpers_androidKt.findPrecedingBreak(text, (int) (j & 4294967295L));
    }

    public final int getPrecedingCodePointOrEmojiStartIndex() {
        String text = this.annotatedString.getText();
        long j = this.selection;
        TextRange.Companion companion = TextRange.Companion;
        return StringHelpers_androidKt.findCodePointOrEmojiStartBefore(text, (int) (j & 4294967295L), -1);
    }

    public final Integer getPreviousWordOffset() {
        int iTransformedToOriginal;
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        int iTransformedEndOffset = transformedEndOffset();
        while (true) {
            if (iTransformedEndOffset <= 0) {
                iTransformedToOriginal = 0;
                break;
            }
            int length = getText$foundation().length() - 1;
            if (iTransformedEndOffset <= length) {
                length = iTransformedEndOffset;
            }
            long jM4206getWordBoundaryjx7JFs = textLayoutResult.m4206getWordBoundaryjx7JFs(length);
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM4206getWordBoundaryjx7JFs >> 32);
            if (i < iTransformedEndOffset) {
                iTransformedToOriginal = this.offsetMapping.transformedToOriginal(i);
                break;
            }
            iTransformedEndOffset--;
        }
        return Integer.valueOf(iTransformedToOriginal);
    }

    /* renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m959getSelectiond9O1mEE() {
        return this.selection;
    }

    public final TextPreparedSelectionState getState() {
        return this.state;
    }

    public final String getText$foundation() {
        return this.annotatedString.getText();
    }

    public final boolean isLtr() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        return (textLayoutResult != null ? textLayoutResult.getParagraphDirection(transformedEndOffset()) : null) != ResolvedTextDirection.Rtl;
    }

    public final int jumpByLinesOffset(TextLayoutResult textLayoutResult, int i) {
        int iTransformedEndOffset = transformedEndOffset();
        if (this.state.getCachedX() == null) {
            this.state.setCachedX(Float.valueOf(textLayoutResult.getCursorRect(iTransformedEndOffset).getLeft()));
        }
        int lineForOffset = textLayoutResult.getLineForOffset(iTransformedEndOffset) + i;
        if (lineForOffset < 0) {
            return 0;
        }
        if (lineForOffset >= textLayoutResult.getLineCount()) {
            return getText$foundation().length();
        }
        float lineBottom = textLayoutResult.getLineBottom(lineForOffset) - 1.0f;
        Float cachedX = this.state.getCachedX();
        cachedX.getClass();
        float fFloatValue = cachedX.floatValue();
        if ((isLtr() && fFloatValue >= textLayoutResult.getLineRight(lineForOffset)) || (!isLtr() && fFloatValue <= textLayoutResult.getLineLeft(lineForOffset))) {
            return textLayoutResult.getLineEnd(lineForOffset);
        }
        return this.offsetMapping.transformedToOriginal(textLayoutResult.m4204getOffsetForPositionk4lQ0M((Float.floatToRawIntBits(cachedX.floatValue()) << 32) | (Float.floatToRawIntBits(lineBottom) & 4294967295L)));
    }

    public final BaseTextPreparedSelection moveCursorDownByLine() {
        TextLayoutResult textLayoutResult;
        if (getText$foundation().length() > 0 && (textLayoutResult = this.layoutResult) != null) {
            setCursor(jumpByLinesOffset(textLayoutResult, 1));
        }
        return this;
    }

    public final BaseTextPreparedSelection moveCursorLeft() {
        int nextCharacterIndex;
        int precedingCharacterIndex;
        getState().resetCachedX();
        if (getText$foundation().length() > 0) {
            if (isLtr()) {
                getState().resetCachedX();
                if (getText$foundation().length() > 0 && (precedingCharacterIndex = getPrecedingCharacterIndex()) != -1) {
                    setCursor(precedingCharacterIndex);
                    return this;
                }
            } else {
                getState().resetCachedX();
                if (getText$foundation().length() > 0 && (nextCharacterIndex = getNextCharacterIndex()) != -1) {
                    setCursor(nextCharacterIndex);
                }
            }
        }
        return this;
    }

    public final BaseTextPreparedSelection moveCursorLeftByWord() {
        Integer nextWordOffset;
        Integer previousWordOffset;
        getState().resetCachedX();
        if (getText$foundation().length() > 0) {
            if (isLtr()) {
                getState().resetCachedX();
                if (getText$foundation().length() > 0 && (previousWordOffset = getPreviousWordOffset()) != null) {
                    setCursor(previousWordOffset.intValue());
                    return this;
                }
            } else {
                getState().resetCachedX();
                if (getText$foundation().length() > 0 && (nextWordOffset = getNextWordOffset()) != null) {
                    setCursor(nextWordOffset.intValue());
                }
            }
        }
        return this;
    }

    public final BaseTextPreparedSelection moveCursorNextByParagraph() {
        getState().resetCachedX();
        if (getText$foundation().length() > 0) {
            int iFindParagraphEnd = StringHelpersKt.findParagraphEnd(getText$foundation(), TextRange.m4217getMaximpl(this.selection));
            if (iFindParagraphEnd == TextRange.m4217getMaximpl(this.selection) && iFindParagraphEnd != getText$foundation().length()) {
                iFindParagraphEnd = StringHelpersKt.findParagraphEnd(getText$foundation(), iFindParagraphEnd + 1);
            }
            setCursor(iFindParagraphEnd);
        }
        return this;
    }

    public final BaseTextPreparedSelection moveCursorPrevByParagraph() {
        getState().resetCachedX();
        if (getText$foundation().length() > 0) {
            int iFindParagraphStart = StringHelpersKt.findParagraphStart(getText$foundation(), TextRange.m4218getMinimpl(this.selection));
            if (iFindParagraphStart == TextRange.m4218getMinimpl(this.selection) && iFindParagraphStart != 0) {
                iFindParagraphStart = StringHelpersKt.findParagraphStart(getText$foundation(), iFindParagraphStart - 1);
            }
            setCursor(iFindParagraphStart);
        }
        return this;
    }

    public final BaseTextPreparedSelection moveCursorRight() {
        int precedingCharacterIndex;
        int nextCharacterIndex;
        getState().resetCachedX();
        if (getText$foundation().length() > 0) {
            if (isLtr()) {
                getState().resetCachedX();
                if (getText$foundation().length() > 0 && (nextCharacterIndex = getNextCharacterIndex()) != -1) {
                    setCursor(nextCharacterIndex);
                    return this;
                }
            } else {
                getState().resetCachedX();
                if (getText$foundation().length() > 0 && (precedingCharacterIndex = getPrecedingCharacterIndex()) != -1) {
                    setCursor(precedingCharacterIndex);
                }
            }
        }
        return this;
    }

    public final BaseTextPreparedSelection moveCursorRightByWord() {
        Integer previousWordOffset;
        Integer nextWordOffset;
        getState().resetCachedX();
        if (getText$foundation().length() > 0) {
            if (isLtr()) {
                getState().resetCachedX();
                if (getText$foundation().length() > 0 && (nextWordOffset = getNextWordOffset()) != null) {
                    setCursor(nextWordOffset.intValue());
                    return this;
                }
            } else {
                getState().resetCachedX();
                if (getText$foundation().length() > 0 && (previousWordOffset = getPreviousWordOffset()) != null) {
                    setCursor(previousWordOffset.intValue());
                }
            }
        }
        return this;
    }

    public final BaseTextPreparedSelection moveCursorToEnd() {
        getState().resetCachedX();
        if (getText$foundation().length() > 0) {
            setCursor(getText$foundation().length());
        }
        return this;
    }

    public final BaseTextPreparedSelection moveCursorToHome() {
        getState().resetCachedX();
        if (getText$foundation().length() > 0) {
            setCursor(0);
        }
        return this;
    }

    public final BaseTextPreparedSelection moveCursorToLineEnd() {
        Integer lineEndByOffset;
        getState().resetCachedX();
        if (getText$foundation().length() > 0 && (lineEndByOffset = getLineEndByOffset()) != null) {
            setCursor(lineEndByOffset.intValue());
        }
        return this;
    }

    public final BaseTextPreparedSelection moveCursorToLineLeftSide() {
        getState().resetCachedX();
        if (getText$foundation().length() > 0) {
            if (isLtr()) {
                moveCursorToLineStart();
            } else {
                moveCursorToLineEnd();
            }
        }
        return this;
    }

    public final BaseTextPreparedSelection moveCursorToLineRightSide() {
        getState().resetCachedX();
        if (getText$foundation().length() > 0) {
            if (isLtr()) {
                moveCursorToLineEnd();
            } else {
                moveCursorToLineStart();
            }
        }
        return this;
    }

    public final BaseTextPreparedSelection moveCursorToLineStart() {
        Integer lineStartByOffset;
        getState().resetCachedX();
        if (getText$foundation().length() > 0 && (lineStartByOffset = getLineStartByOffset()) != null) {
            setCursor(lineStartByOffset.intValue());
        }
        return this;
    }

    public final BaseTextPreparedSelection moveCursorUpByLine() {
        TextLayoutResult textLayoutResult;
        if (getText$foundation().length() > 0 && (textLayoutResult = this.layoutResult) != null) {
            setCursor(jumpByLinesOffset(textLayoutResult, -1));
        }
        return this;
    }

    public final BaseTextPreparedSelection selectAll() {
        getState().resetCachedX();
        if (getText$foundation().length() > 0) {
            this.selection = TextRangeKt.TextRange(0, getText$foundation().length());
        }
        return this;
    }

    public final BaseTextPreparedSelection selectMovement() {
        if (getText$foundation().length() > 0) {
            TextRange.Companion companion = TextRange.Companion;
            this.selection = TextRangeKt.TextRange((int) (this.originalSelection >> 32), (int) (this.selection & 4294967295L));
        }
        return this;
    }

    public final void setAnnotatedString(AnnotatedString annotatedString) {
        this.annotatedString = annotatedString;
    }

    public final void setCursor(int i) {
        this.selection = TextRangeKt.TextRange(i, i);
    }

    /* renamed from: setSelection-5zc-tL8, reason: not valid java name */
    public final void m960setSelection5zctL8(long j) {
        this.selection = j;
    }

    public final int transformedEndOffset() {
        OffsetMapping offsetMapping = this.offsetMapping;
        long j = this.selection;
        TextRange.Companion companion = TextRange.Companion;
        return offsetMapping.originalToTransformed((int) (j & 4294967295L));
    }
}
