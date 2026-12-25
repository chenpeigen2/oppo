package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.StringHelpersKt;
import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.WedgeAffinity;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SelectionMovementDeletionContext {
    public static final Companion Companion = new Companion();
    private final TextFieldCharSequence initialValue;
    private final SelectionWedgeAffinity initialWedgeAffinity;
    public final boolean isFromSoftKeyboard;
    public long selection;
    private final TransformedTextFieldState state;
    private final String text;
    private final TextLayoutResult textLayoutResult;
    private final TextFieldPreparedSelectionState textPreparedSelectionState;
    public final float visibleTextLayoutHeight;
    private WedgeAffinity wedgeAffinity;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SelectionMovementDeletionContext(TransformedTextFieldState transformedTextFieldState, TextLayoutResult textLayoutResult, boolean z, float f, TextFieldPreparedSelectionState textFieldPreparedSelectionState) {
        this.state = transformedTextFieldState;
        this.textLayoutResult = textLayoutResult;
        this.isFromSoftKeyboard = z;
        this.visibleTextLayoutHeight = f;
        this.textPreparedSelectionState = textFieldPreparedSelectionState;
        Snapshot.Companion companion = Snapshot.Companion;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            TextFieldCharSequence visualText = transformedTextFieldState.getVisualText();
            this.initialValue = visualText;
            this.initialWedgeAffinity = transformedTextFieldState.getSelectionWedgeAffinity();
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            this.selection = visualText.m813getSelectiond9O1mEE();
            this.text = visualText.getText().toString();
        } catch (Throwable th) {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }

    public final SelectionMovementDeletionContext collapseLeftOr(Function1 function1) {
        this.textPreparedSelectionState.cachedX = Float.NaN;
        if (this.text.length() > 0) {
            if (TextRange.m4215getCollapsedimpl(this.selection)) {
                function1.invoke(this);
                return this;
            }
            boolean zIsLtr = isLtr();
            long j = this.selection;
            if (zIsLtr) {
                int iM4218getMinimpl = TextRange.m4218getMinimpl(j);
                this.selection = TextRangeKt.TextRange(iM4218getMinimpl, iM4218getMinimpl);
                return this;
            }
            int iM4217getMaximpl = TextRange.m4217getMaximpl(j);
            this.selection = TextRangeKt.TextRange(iM4217getMaximpl, iM4217getMaximpl);
        }
        return this;
    }

    public final SelectionMovementDeletionContext collapseRightOr(Function1 function1) {
        this.textPreparedSelectionState.cachedX = Float.NaN;
        if (this.text.length() > 0) {
            if (TextRange.m4215getCollapsedimpl(this.selection)) {
                function1.invoke(this);
                return this;
            }
            boolean zIsLtr = isLtr();
            long j = this.selection;
            if (zIsLtr) {
                int iM4217getMaximpl = TextRange.m4217getMaximpl(j);
                this.selection = TextRangeKt.TextRange(iM4217getMaximpl, iM4217getMaximpl);
                return this;
            }
            int iM4218getMinimpl = TextRange.m4218getMinimpl(j);
            this.selection = TextRangeKt.TextRange(iM4218getMinimpl, iM4218getMinimpl);
        }
        return this;
    }

    public final SelectionMovementDeletionContext deleteMovement() {
        if (this.text.length() > 0) {
            boolean zM4215getCollapsedimpl = TextRange.m4215getCollapsedimpl(this.initialValue.m813getSelectiond9O1mEE());
            TransformedTextFieldState transformedTextFieldState = this.state;
            if (zM4215getCollapsedimpl) {
                transformedTextFieldState.m887replaceTextM8tDOmk("", TextRangeKt.TextRange((int) (this.initialValue.m813getSelectiond9O1mEE() >> 32), (int) (this.selection & 4294967295L)), TextFieldEditUndoBehavior.MergeIfPossible, (12 & 8) != 0 ? true : !this.isFromSoftKeyboard);
            } else {
                transformedTextFieldState.deleteSelectedText();
            }
            this.selection = this.state.getVisualText().m813getSelectiond9O1mEE();
            this.wedgeAffinity = WedgeAffinity.Start;
        }
        return this;
    }

    public final SelectionMovementDeletionContext deselect() {
        this.textPreparedSelectionState.cachedX = Float.NaN;
        if (this.text.length() > 0) {
            long j = this.selection;
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (j & 4294967295L);
            this.selection = TextRangeKt.TextRange(i, i);
        }
        return this;
    }

    public final TextFieldCharSequence getInitialValue() {
        return this.initialValue;
    }

    public final SelectionWedgeAffinity getInitialWedgeAffinity() {
        return this.initialWedgeAffinity;
    }

    public final int getNextCharacterIndex() {
        String str = this.text;
        long j = this.selection;
        TextRange.Companion companion = TextRange.Companion;
        return StringHelpers_androidKt.findFollowingBreak(str, (int) (j & 4294967295L));
    }

    public final int getPrecedingCharacterIndex() {
        String str = this.text;
        long j = this.selection;
        TextRange.Companion companion = TextRange.Companion;
        return StringHelpers_androidKt.findPrecedingBreak(str, (int) (j & 4294967295L));
    }

    /* renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m895getSelectiond9O1mEE() {
        return this.selection;
    }

    public final WedgeAffinity getWedgeAffinity() {
        return this.wedgeAffinity;
    }

    public final boolean isLtr() {
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        if (textLayoutResult != null) {
            long j = this.selection;
            TextRange.Companion companion = TextRange.Companion;
            ResolvedTextDirection paragraphDirection = textLayoutResult.getParagraphDirection((int) (j & 4294967295L));
            return paragraphDirection == null || paragraphDirection == ResolvedTextDirection.Ltr;
        }
        return true;
    }

    public final int jumpByLinesOffset(TextLayoutResult textLayoutResult, int i) {
        long j = this.selection;
        TextRange.Companion companion = TextRange.Companion;
        int i2 = (int) (j & 4294967295L);
        if (Float.isNaN(this.textPreparedSelectionState.getCachedX())) {
            this.textPreparedSelectionState.setCachedX(textLayoutResult.getCursorRect(i2).getLeft());
        }
        int lineForOffset = textLayoutResult.getLineForOffset(i2) + i;
        if (lineForOffset < 0) {
            return Integer.MIN_VALUE;
        }
        if (lineForOffset >= textLayoutResult.getLineCount()) {
            return Integer.MAX_VALUE;
        }
        float lineBottom = textLayoutResult.getLineBottom(lineForOffset) - 1.0f;
        float cachedX = this.textPreparedSelectionState.getCachedX();
        if ((isLtr() && cachedX >= textLayoutResult.getLineRight(lineForOffset)) || (!isLtr() && cachedX <= textLayoutResult.getLineLeft(lineForOffset))) {
            return textLayoutResult.getLineEnd(lineForOffset);
        }
        return textLayoutResult.m4204getOffsetForPositionk4lQ0M((Float.floatToRawIntBits(cachedX) << 32) | (4294967295L & Float.floatToRawIntBits(lineBottom)));
    }

    public final int jumpByPagesOffset(int i) {
        long jM813getSelectiond9O1mEE = this.initialValue.m813getSelectiond9O1mEE();
        TextRange.Companion companion = TextRange.Companion;
        int i2 = (int) (jM813getSelectiond9O1mEE & 4294967295L);
        if (this.textLayoutResult != null) {
            float f = this.visibleTextLayoutHeight;
            if (!Float.isNaN(f)) {
                Rect rectTranslate = this.textLayoutResult.getCursorRect(i2).translate(0.0f, f * i);
                float lineBottom = this.textLayoutResult.getLineBottom(this.textLayoutResult.getLineForVerticalPosition(rectTranslate.getTop()));
                float fAbs = Math.abs(rectTranslate.getTop() - lineBottom);
                float fAbs2 = Math.abs(rectTranslate.getBottom() - lineBottom);
                TextLayoutResult textLayoutResult = this.textLayoutResult;
                return fAbs > fAbs2 ? textLayoutResult.m4204getOffsetForPositionk4lQ0M(rectTranslate.m2856getTopLeftF1C5BW0()) : textLayoutResult.m4204getOffsetForPositionk4lQ0M(rectTranslate.m2849getBottomLeftF1C5BW0());
            }
        }
        return i2;
    }

    public final SelectionMovementDeletionContext moveCursorDownByLine() {
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        int iJumpByLinesOffset = textLayoutResult != null ? jumpByLinesOffset(textLayoutResult, 1) : Integer.MAX_VALUE;
        if (iJumpByLinesOffset == Integer.MAX_VALUE) {
            this.textPreparedSelectionState.cachedX = Float.NaN;
        }
        if (this.text.length() > 0) {
            long jM895getSelectiond9O1mEE = m895getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM895getSelectiond9O1mEE & 4294967295L);
            int length = this.text.length();
            if (iJumpByLinesOffset > length) {
                iJumpByLinesOffset = length;
            }
            long jCalculateNextCursorPositionAndWedgeAffinity = TextPreparedSelectionKt.calculateNextCursorPositionAndWedgeAffinity(iJumpByLinesOffset, i, this.state);
            int i2 = (int) (jCalculateNextCursorPositionAndWedgeAffinity >> 32);
            WedgeAffinity wedgeAffinityM892component2impl = CursorAndWedgeAffinity.m892component2impl(jCalculateNextCursorPositionAndWedgeAffinity);
            if (i2 != i || !TextRange.m4215getCollapsedimpl(m895getSelectiond9O1mEE())) {
                m896setSelection5zctL8(TextRangeKt.TextRange(i2, i2));
            }
            if (wedgeAffinityM892component2impl != null) {
                setWedgeAffinity(wedgeAffinityM892component2impl);
            }
        }
        return this;
    }

    public final SelectionMovementDeletionContext moveCursorDownByPage() {
        if (this.text.length() > 0) {
            long jM895getSelectiond9O1mEE = m895getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM895getSelectiond9O1mEE & 4294967295L);
            long jCalculateNextCursorPositionAndWedgeAffinity = TextPreparedSelectionKt.calculateNextCursorPositionAndWedgeAffinity(jumpByPagesOffset(1), i, this.state);
            int i2 = (int) (jCalculateNextCursorPositionAndWedgeAffinity >> 32);
            WedgeAffinity wedgeAffinityM892component2impl = CursorAndWedgeAffinity.m892component2impl(jCalculateNextCursorPositionAndWedgeAffinity);
            if (i2 != i || !TextRange.m4215getCollapsedimpl(m895getSelectiond9O1mEE())) {
                m896setSelection5zctL8(TextRangeKt.TextRange(i2, i2));
            }
            if (wedgeAffinityM892component2impl != null) {
                setWedgeAffinity(wedgeAffinityM892component2impl);
            }
        }
        return this;
    }

    public final SelectionMovementDeletionContext moveCursorLeftByChar() {
        return isLtr() ? moveCursorPrevByChar() : moveCursorNextByChar();
    }

    public final SelectionMovementDeletionContext moveCursorLeftByWord() {
        return isLtr() ? moveCursorPrevByWord() : moveCursorNextByWord();
    }

    public final SelectionMovementDeletionContext moveCursorNextByChar() {
        this.textPreparedSelectionState.cachedX = Float.NaN;
        if (this.text.length() > 0) {
            long jM895getSelectiond9O1mEE = m895getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM895getSelectiond9O1mEE & 4294967295L);
            long jCalculateNextCursorPositionAndWedgeAffinity = TextPreparedSelectionKt.calculateNextCursorPositionAndWedgeAffinity(StringHelpers_androidKt.findFollowingBreak(this.text, (int) (4294967295L & this.selection)), i, this.state);
            int i2 = (int) (jCalculateNextCursorPositionAndWedgeAffinity >> 32);
            WedgeAffinity wedgeAffinityM892component2impl = CursorAndWedgeAffinity.m892component2impl(jCalculateNextCursorPositionAndWedgeAffinity);
            if (i2 != i || !TextRange.m4215getCollapsedimpl(m895getSelectiond9O1mEE())) {
                m896setSelection5zctL8(TextRangeKt.TextRange(i2, i2));
            }
            if (wedgeAffinityM892component2impl != null) {
                setWedgeAffinity(wedgeAffinityM892component2impl);
            }
        }
        return this;
    }

    public final SelectionMovementDeletionContext moveCursorNextByParagraph() {
        this.textPreparedSelectionState.cachedX = Float.NaN;
        if (this.text.length() > 0) {
            long jM895getSelectiond9O1mEE = m895getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM895getSelectiond9O1mEE & 4294967295L);
            int iFindParagraphEnd = StringHelpersKt.findParagraphEnd(this.text, TextRange.m4217getMaximpl(this.selection));
            if (iFindParagraphEnd == TextRange.m4217getMaximpl(this.selection) && iFindParagraphEnd != this.text.length()) {
                iFindParagraphEnd = StringHelpersKt.findParagraphEnd(this.text, iFindParagraphEnd + 1);
            }
            long jCalculateNextCursorPositionAndWedgeAffinity = TextPreparedSelectionKt.calculateNextCursorPositionAndWedgeAffinity(iFindParagraphEnd, i, this.state);
            int i2 = (int) (jCalculateNextCursorPositionAndWedgeAffinity >> 32);
            WedgeAffinity wedgeAffinityM892component2impl = CursorAndWedgeAffinity.m892component2impl(jCalculateNextCursorPositionAndWedgeAffinity);
            if (i2 != i || !TextRange.m4215getCollapsedimpl(m895getSelectiond9O1mEE())) {
                m896setSelection5zctL8(TextRangeKt.TextRange(i2, i2));
            }
            if (wedgeAffinityM892component2impl != null) {
                setWedgeAffinity(wedgeAffinityM892component2impl);
            }
        }
        return this;
    }

    public final SelectionMovementDeletionContext moveCursorNextByWord() {
        int length;
        this.textPreparedSelectionState.cachedX = Float.NaN;
        if (this.text.length() > 0) {
            long jM895getSelectiond9O1mEE = m895getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM895getSelectiond9O1mEE & 4294967295L);
            TextLayoutResult textLayoutResult = this.textLayoutResult;
            if (textLayoutResult != null) {
                int i2 = (int) (this.selection & 4294967295L);
                while (true) {
                    if (i2 < this.initialValue.getLength()) {
                        int length2 = this.text.length() - 1;
                        if (i2 <= length2) {
                            length2 = i2;
                        }
                        long jM4206getWordBoundaryjx7JFs = textLayoutResult.m4206getWordBoundaryjx7JFs(length2);
                        TextRange.Companion companion2 = TextRange.Companion;
                        int i3 = (int) (jM4206getWordBoundaryjx7JFs & 4294967295L);
                        if (i3 > i2) {
                            length = i3;
                            break;
                        }
                        i2++;
                    } else {
                        length = this.initialValue.getLength();
                        break;
                    }
                }
            } else {
                length = this.text.length();
            }
            long jCalculateNextCursorPositionAndWedgeAffinity = TextPreparedSelectionKt.calculateNextCursorPositionAndWedgeAffinity(length, i, this.state);
            int i4 = (int) (jCalculateNextCursorPositionAndWedgeAffinity >> 32);
            WedgeAffinity wedgeAffinityM892component2impl = CursorAndWedgeAffinity.m892component2impl(jCalculateNextCursorPositionAndWedgeAffinity);
            if (i4 != i || !TextRange.m4215getCollapsedimpl(m895getSelectiond9O1mEE())) {
                m896setSelection5zctL8(TextRangeKt.TextRange(i4, i4));
            }
            if (wedgeAffinityM892component2impl != null) {
                setWedgeAffinity(wedgeAffinityM892component2impl);
            }
        }
        return this;
    }

    public final SelectionMovementDeletionContext moveCursorPrevByChar() {
        this.textPreparedSelectionState.cachedX = Float.NaN;
        if (this.text.length() > 0) {
            long jM895getSelectiond9O1mEE = m895getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM895getSelectiond9O1mEE & 4294967295L);
            long jCalculateNextCursorPositionAndWedgeAffinity = TextPreparedSelectionKt.calculateNextCursorPositionAndWedgeAffinity(StringHelpers_androidKt.findPrecedingBreak(this.text, (int) (4294967295L & this.selection)), i, this.state);
            int i2 = (int) (jCalculateNextCursorPositionAndWedgeAffinity >> 32);
            WedgeAffinity wedgeAffinityM892component2impl = CursorAndWedgeAffinity.m892component2impl(jCalculateNextCursorPositionAndWedgeAffinity);
            if (i2 != i || !TextRange.m4215getCollapsedimpl(m895getSelectiond9O1mEE())) {
                m896setSelection5zctL8(TextRangeKt.TextRange(i2, i2));
            }
            if (wedgeAffinityM892component2impl != null) {
                setWedgeAffinity(wedgeAffinityM892component2impl);
            }
        }
        return this;
    }

    public final SelectionMovementDeletionContext moveCursorPrevByCodePointOrEmoji() {
        this.textPreparedSelectionState.cachedX = Float.NaN;
        if (this.text.length() > 0) {
            long jM895getSelectiond9O1mEE = m895getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM895getSelectiond9O1mEE & 4294967295L);
            long jCalculateNextCursorPositionAndWedgeAffinity = TextPreparedSelectionKt.calculateNextCursorPositionAndWedgeAffinity(StringHelpers_androidKt.findCodePointOrEmojiStartBefore(this.text, (int) (4294967295L & this.selection), -1), i, this.state);
            int i2 = (int) (jCalculateNextCursorPositionAndWedgeAffinity >> 32);
            WedgeAffinity wedgeAffinityM892component2impl = CursorAndWedgeAffinity.m892component2impl(jCalculateNextCursorPositionAndWedgeAffinity);
            if (i2 != i || !TextRange.m4215getCollapsedimpl(m895getSelectiond9O1mEE())) {
                m896setSelection5zctL8(TextRangeKt.TextRange(i2, i2));
            }
            if (wedgeAffinityM892component2impl != null) {
                setWedgeAffinity(wedgeAffinityM892component2impl);
            }
        }
        return this;
    }

    public final SelectionMovementDeletionContext moveCursorPrevByParagraph() {
        this.textPreparedSelectionState.cachedX = Float.NaN;
        if (this.text.length() > 0) {
            long jM895getSelectiond9O1mEE = m895getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM895getSelectiond9O1mEE & 4294967295L);
            int iFindParagraphStart = StringHelpersKt.findParagraphStart(this.text, TextRange.m4218getMinimpl(this.selection));
            if (iFindParagraphStart == TextRange.m4218getMinimpl(this.selection) && iFindParagraphStart != 0) {
                iFindParagraphStart = StringHelpersKt.findParagraphStart(this.text, iFindParagraphStart - 1);
            }
            long jCalculateNextCursorPositionAndWedgeAffinity = TextPreparedSelectionKt.calculateNextCursorPositionAndWedgeAffinity(iFindParagraphStart, i, this.state);
            int i2 = (int) (jCalculateNextCursorPositionAndWedgeAffinity >> 32);
            WedgeAffinity wedgeAffinityM892component2impl = CursorAndWedgeAffinity.m892component2impl(jCalculateNextCursorPositionAndWedgeAffinity);
            if (i2 != i || !TextRange.m4215getCollapsedimpl(m895getSelectiond9O1mEE())) {
                m896setSelection5zctL8(TextRangeKt.TextRange(i2, i2));
            }
            if (wedgeAffinityM892component2impl != null) {
                setWedgeAffinity(wedgeAffinityM892component2impl);
            }
        }
        return this;
    }

    public final SelectionMovementDeletionContext moveCursorPrevByWord() {
        this.textPreparedSelectionState.cachedX = Float.NaN;
        if (this.text.length() > 0) {
            long jM895getSelectiond9O1mEE = m895getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM895getSelectiond9O1mEE & 4294967295L);
            TextLayoutResult textLayoutResult = this.textLayoutResult;
            int i2 = 0;
            if (textLayoutResult != null) {
                int i3 = (int) (4294967295L & this.selection);
                while (true) {
                    if (i3 <= 0) {
                        break;
                    }
                    int length = this.text.length() - 1;
                    if (i3 <= length) {
                        length = i3;
                    }
                    long jM4206getWordBoundaryjx7JFs = textLayoutResult.m4206getWordBoundaryjx7JFs(length);
                    TextRange.Companion companion2 = TextRange.Companion;
                    int i4 = (int) (jM4206getWordBoundaryjx7JFs >> 32);
                    if (i4 < i3) {
                        i2 = i4;
                        break;
                    }
                    i3--;
                }
            }
            long jCalculateNextCursorPositionAndWedgeAffinity = TextPreparedSelectionKt.calculateNextCursorPositionAndWedgeAffinity(i2, i, this.state);
            int i5 = (int) (jCalculateNextCursorPositionAndWedgeAffinity >> 32);
            WedgeAffinity wedgeAffinityM892component2impl = CursorAndWedgeAffinity.m892component2impl(jCalculateNextCursorPositionAndWedgeAffinity);
            if (i5 != i || !TextRange.m4215getCollapsedimpl(m895getSelectiond9O1mEE())) {
                m896setSelection5zctL8(TextRangeKt.TextRange(i5, i5));
            }
            if (wedgeAffinityM892component2impl != null) {
                setWedgeAffinity(wedgeAffinityM892component2impl);
            }
        }
        return this;
    }

    public final SelectionMovementDeletionContext moveCursorRightByChar() {
        return isLtr() ? moveCursorNextByChar() : moveCursorPrevByChar();
    }

    public final SelectionMovementDeletionContext moveCursorRightByWord() {
        return isLtr() ? moveCursorNextByWord() : moveCursorPrevByWord();
    }

    public final SelectionMovementDeletionContext moveCursorToEnd() {
        this.textPreparedSelectionState.cachedX = Float.NaN;
        if (this.text.length() > 0) {
            long jM895getSelectiond9O1mEE = m895getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM895getSelectiond9O1mEE & 4294967295L);
            long jCalculateNextCursorPositionAndWedgeAffinity = TextPreparedSelectionKt.calculateNextCursorPositionAndWedgeAffinity(this.text.length(), i, this.state);
            int i2 = (int) (jCalculateNextCursorPositionAndWedgeAffinity >> 32);
            WedgeAffinity wedgeAffinityM892component2impl = CursorAndWedgeAffinity.m892component2impl(jCalculateNextCursorPositionAndWedgeAffinity);
            if (i2 != i || !TextRange.m4215getCollapsedimpl(m895getSelectiond9O1mEE())) {
                m896setSelection5zctL8(TextRangeKt.TextRange(i2, i2));
            }
            if (wedgeAffinityM892component2impl != null) {
                setWedgeAffinity(wedgeAffinityM892component2impl);
            }
        }
        return this;
    }

    public final SelectionMovementDeletionContext moveCursorToHome() {
        this.textPreparedSelectionState.cachedX = Float.NaN;
        if (this.text.length() > 0) {
            long jM895getSelectiond9O1mEE = m895getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM895getSelectiond9O1mEE & 4294967295L);
            long jCalculateNextCursorPositionAndWedgeAffinity = TextPreparedSelectionKt.calculateNextCursorPositionAndWedgeAffinity(0, i, this.state);
            int i2 = (int) (jCalculateNextCursorPositionAndWedgeAffinity >> 32);
            WedgeAffinity wedgeAffinityM892component2impl = CursorAndWedgeAffinity.m892component2impl(jCalculateNextCursorPositionAndWedgeAffinity);
            if (i2 != i || !TextRange.m4215getCollapsedimpl(m895getSelectiond9O1mEE())) {
                m896setSelection5zctL8(TextRangeKt.TextRange(i2, i2));
            }
            if (wedgeAffinityM892component2impl != null) {
                setWedgeAffinity(wedgeAffinityM892component2impl);
            }
        }
        return this;
    }

    public final SelectionMovementDeletionContext moveCursorToLineEnd() {
        this.textPreparedSelectionState.cachedX = Float.NaN;
        if (this.text.length() > 0) {
            long jM895getSelectiond9O1mEE = m895getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM895getSelectiond9O1mEE & 4294967295L);
            TextLayoutResult textLayoutResult = this.textLayoutResult;
            long jCalculateNextCursorPositionAndWedgeAffinity = TextPreparedSelectionKt.calculateNextCursorPositionAndWedgeAffinity(textLayoutResult != null ? textLayoutResult.getLineEnd(textLayoutResult.getLineForOffset(TextRange.m4217getMaximpl(this.selection))) : this.text.length(), i, this.state);
            int i2 = (int) (jCalculateNextCursorPositionAndWedgeAffinity >> 32);
            WedgeAffinity wedgeAffinityM892component2impl = CursorAndWedgeAffinity.m892component2impl(jCalculateNextCursorPositionAndWedgeAffinity);
            if (i2 != i || !TextRange.m4215getCollapsedimpl(m895getSelectiond9O1mEE())) {
                m896setSelection5zctL8(TextRangeKt.TextRange(i2, i2));
            }
            if (wedgeAffinityM892component2impl != null) {
                setWedgeAffinity(wedgeAffinityM892component2impl);
            }
        }
        return this;
    }

    public final SelectionMovementDeletionContext moveCursorToLineLeftSide() {
        return isLtr() ? moveCursorToLineStart() : moveCursorToLineEnd();
    }

    public final SelectionMovementDeletionContext moveCursorToLineRightSide() {
        return isLtr() ? moveCursorToLineEnd() : moveCursorToLineStart();
    }

    public final SelectionMovementDeletionContext moveCursorToLineStart() {
        this.textPreparedSelectionState.cachedX = Float.NaN;
        if (this.text.length() > 0) {
            long jM895getSelectiond9O1mEE = m895getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM895getSelectiond9O1mEE & 4294967295L);
            TextLayoutResult textLayoutResult = this.textLayoutResult;
            long jCalculateNextCursorPositionAndWedgeAffinity = TextPreparedSelectionKt.calculateNextCursorPositionAndWedgeAffinity(textLayoutResult != null ? textLayoutResult.getLineStart(textLayoutResult.getLineForOffset(TextRange.m4218getMinimpl(this.selection))) : 0, i, this.state);
            int i2 = (int) (jCalculateNextCursorPositionAndWedgeAffinity >> 32);
            WedgeAffinity wedgeAffinityM892component2impl = CursorAndWedgeAffinity.m892component2impl(jCalculateNextCursorPositionAndWedgeAffinity);
            if (i2 != i || !TextRange.m4215getCollapsedimpl(m895getSelectiond9O1mEE())) {
                m896setSelection5zctL8(TextRangeKt.TextRange(i2, i2));
            }
            if (wedgeAffinityM892component2impl != null) {
                setWedgeAffinity(wedgeAffinityM892component2impl);
            }
        }
        return this;
    }

    public final SelectionMovementDeletionContext moveCursorUpByLine() {
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        int iJumpByLinesOffset = textLayoutResult != null ? jumpByLinesOffset(textLayoutResult, -1) : Integer.MIN_VALUE;
        if (iJumpByLinesOffset == Integer.MIN_VALUE) {
            this.textPreparedSelectionState.cachedX = Float.NaN;
        }
        if (this.text.length() > 0) {
            long jM895getSelectiond9O1mEE = m895getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM895getSelectiond9O1mEE & 4294967295L);
            if (iJumpByLinesOffset < 0) {
                iJumpByLinesOffset = 0;
            }
            long jCalculateNextCursorPositionAndWedgeAffinity = TextPreparedSelectionKt.calculateNextCursorPositionAndWedgeAffinity(iJumpByLinesOffset, i, this.state);
            int i2 = (int) (jCalculateNextCursorPositionAndWedgeAffinity >> 32);
            WedgeAffinity wedgeAffinityM892component2impl = CursorAndWedgeAffinity.m892component2impl(jCalculateNextCursorPositionAndWedgeAffinity);
            if (i2 != i || !TextRange.m4215getCollapsedimpl(m895getSelectiond9O1mEE())) {
                m896setSelection5zctL8(TextRangeKt.TextRange(i2, i2));
            }
            if (wedgeAffinityM892component2impl != null) {
                setWedgeAffinity(wedgeAffinityM892component2impl);
            }
        }
        return this;
    }

    public final SelectionMovementDeletionContext moveCursorUpByPage() {
        if (this.text.length() > 0) {
            long jM895getSelectiond9O1mEE = m895getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            int i = (int) (jM895getSelectiond9O1mEE & 4294967295L);
            long jCalculateNextCursorPositionAndWedgeAffinity = TextPreparedSelectionKt.calculateNextCursorPositionAndWedgeAffinity(jumpByPagesOffset(-1), i, this.state);
            int i2 = (int) (jCalculateNextCursorPositionAndWedgeAffinity >> 32);
            WedgeAffinity wedgeAffinityM892component2impl = CursorAndWedgeAffinity.m892component2impl(jCalculateNextCursorPositionAndWedgeAffinity);
            if (i2 != i || !TextRange.m4215getCollapsedimpl(m895getSelectiond9O1mEE())) {
                m896setSelection5zctL8(TextRangeKt.TextRange(i2, i2));
            }
            if (wedgeAffinityM892component2impl != null) {
                setWedgeAffinity(wedgeAffinityM892component2impl);
            }
        }
        return this;
    }

    public final SelectionMovementDeletionContext selectAll() {
        this.textPreparedSelectionState.cachedX = Float.NaN;
        if (this.text.length() > 0) {
            this.selection = TextRangeKt.TextRange(0, this.text.length());
        }
        return this;
    }

    public final SelectionMovementDeletionContext selectMovement() {
        if (this.text.length() > 0) {
            long jM813getSelectiond9O1mEE = this.initialValue.m813getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            this.selection = TextRangeKt.TextRange((int) (jM813getSelectiond9O1mEE >> 32), (int) (this.selection & 4294967295L));
        }
        return this;
    }

    /* renamed from: setSelection-5zc-tL8, reason: not valid java name */
    public final void m896setSelection5zctL8(long j) {
        this.selection = j;
    }

    public final void setWedgeAffinity(WedgeAffinity wedgeAffinity) {
        this.wedgeAffinity = wedgeAffinity;
    }
}
