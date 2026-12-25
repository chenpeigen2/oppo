package androidx.compose.foundation.text.input.internal;

import android.graphics.PointF;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextGranularity;
import androidx.compose.ui.text.TextInclusionStrategy;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class HandwritingGesture_androidKt {
    /* renamed from: access$adjustHandwritingDeleteGestureRange-72CqOWE, reason: not valid java name */
    public static final long m837access$adjustHandwritingDeleteGestureRange72CqOWE(CharSequence charSequence, long j) {
        TextRange.Companion companion = TextRange.Companion;
        int iCharCount = (int) (j >> 32);
        int iCharCount2 = (int) (4294967295L & j);
        int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(charSequence, iCharCount) : 10;
        int iCodePointAt = iCharCount2 < charSequence.length() ? Character.codePointAt(charSequence, iCharCount2) : 10;
        if (isWhitespaceExceptNewline(iCodePointBefore) && (isWhitespace(iCodePointAt) || isPunctuation(iCodePointAt))) {
            do {
                iCharCount -= Character.charCount(iCodePointBefore);
                if (iCharCount == 0) {
                    break;
                }
                iCodePointBefore = Character.codePointBefore(charSequence, iCharCount);
            } while (isWhitespaceExceptNewline(iCodePointBefore));
            return TextRangeKt.TextRange(iCharCount, iCharCount2);
        }
        if (!isWhitespaceExceptNewline(iCodePointAt) || (!isWhitespace(iCodePointBefore) && !isPunctuation(iCodePointBefore))) {
            return j;
        }
        do {
            iCharCount2 += Character.charCount(iCodePointAt);
            if (iCharCount2 == charSequence.length()) {
                break;
            }
            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
        } while (isWhitespaceExceptNewline(iCodePointAt));
        return TextRangeKt.TextRange(iCharCount, iCharCount2);
    }

    /* renamed from: access$getRangeForRemoveSpaceGesture-5iVPX68, reason: not valid java name */
    public static final long m838access$getRangeForRemoveSpaceGesture5iVPX68(TextLayoutResult textLayoutResult, long j, long j2, LayoutCoordinates layoutCoordinates, ViewConfiguration viewConfiguration) {
        if (textLayoutResult == null || layoutCoordinates == null) {
            return TextRange.Companion.m4221getZerod9O1mEE();
        }
        long jMo3834screenToLocalMKHz9U = layoutCoordinates.mo3834screenToLocalMKHz9U(j);
        long jMo3834screenToLocalMKHz9U2 = layoutCoordinates.mo3834screenToLocalMKHz9U(j2);
        int iM841getLineForHandwritingGestured4ec7I = m841getLineForHandwritingGestured4ec7I(textLayoutResult.getMultiParagraph(), jMo3834screenToLocalMKHz9U, viewConfiguration);
        int iM841getLineForHandwritingGestured4ec7I2 = m841getLineForHandwritingGestured4ec7I(textLayoutResult.getMultiParagraph(), jMo3834screenToLocalMKHz9U2, viewConfiguration);
        if (iM841getLineForHandwritingGestured4ec7I != -1) {
            if (iM841getLineForHandwritingGestured4ec7I2 != -1) {
                iM841getLineForHandwritingGestured4ec7I = Math.min(iM841getLineForHandwritingGestured4ec7I, iM841getLineForHandwritingGestured4ec7I2);
            }
            iM841getLineForHandwritingGestured4ec7I2 = iM841getLineForHandwritingGestured4ec7I;
        } else if (iM841getLineForHandwritingGestured4ec7I2 == -1) {
            return TextRange.Companion.m4221getZerod9O1mEE();
        }
        float lineBottom = (textLayoutResult.getLineBottom(iM841getLineForHandwritingGestured4ec7I2) + textLayoutResult.getLineTop(iM841getLineForHandwritingGestured4ec7I2)) / 2.0f;
        int i = (int) (jMo3834screenToLocalMKHz9U >> 32);
        int i2 = (int) (jMo3834screenToLocalMKHz9U2 >> 32);
        return textLayoutResult.getMultiParagraph().m4139getRangeForRect86BmAI(new Rect(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), lineBottom - 0.1f, Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), lineBottom + 0.1f), TextGranularity.Companion.m4198getCharacterDRrd7Zo(), TextInclusionStrategy.Companion.getAnyOverlap());
    }

    /* renamed from: access$getRangeForScreenRects-O048IG0, reason: not valid java name */
    public static final long m840access$getRangeForScreenRectsO048IG0(TextLayoutState textLayoutState, Rect rect, Rect rect2, int i, TextInclusionStrategy textInclusionStrategy) {
        long jM844getRangeForScreenRectOH9lIzo = m844getRangeForScreenRectOH9lIzo(textLayoutState, rect, i, textInclusionStrategy);
        if (TextRange.m4215getCollapsedimpl(jM844getRangeForScreenRectOH9lIzo)) {
            return TextRange.Companion.m4221getZerod9O1mEE();
        }
        long jM844getRangeForScreenRectOH9lIzo2 = m844getRangeForScreenRectOH9lIzo(textLayoutState, rect2, i, textInclusionStrategy);
        if (TextRange.m4215getCollapsedimpl(jM844getRangeForScreenRectOH9lIzo2)) {
            return TextRange.Companion.m4221getZerod9O1mEE();
        }
        int i2 = (int) (jM844getRangeForScreenRectOH9lIzo >> 32);
        int i3 = (int) (jM844getRangeForScreenRectOH9lIzo2 & 4294967295L);
        return TextRangeKt.TextRange(Math.min(i2, i2), Math.max(i3, i3));
    }

    public static final boolean access$isBiDiBoundary(TextLayoutResult textLayoutResult, int i) {
        int lineForOffset = textLayoutResult.getLineForOffset(i);
        if (i == textLayoutResult.getLineStart(lineForOffset) || i == textLayoutResult.multiParagraph.getLineEnd(lineForOffset, false)) {
            if (textLayoutResult.getParagraphDirection(i) == textLayoutResult.getBidiRunDirection(i)) {
                return false;
            }
        } else if (textLayoutResult.getBidiRunDirection(i) == textLayoutResult.getBidiRunDirection(i - 1)) {
            return false;
        }
        return true;
    }

    public static final long access$rangeOfWhitespaces(int i, CharSequence charSequence) {
        int iCharCount = i;
        while (iCharCount > 0) {
            int iCodePointBefore = CodepointHelpers_jvmAndAndroidKt.codePointBefore(charSequence, iCharCount);
            if (!isWhitespace(iCodePointBefore)) {
                break;
            }
            iCharCount -= Character.charCount(iCodePointBefore);
        }
        while (i < charSequence.length()) {
            int iCodePointAt = CodepointHelpers_jvmAndAndroidKt.codePointAt(charSequence, i);
            if (!isWhitespace(iCodePointAt)) {
                break;
            }
            i += Character.charCount(iCodePointAt);
        }
        return TextRangeKt.TextRange(iCharCount, i);
    }

    public static final long access$toOffset(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
    }

    /* renamed from: getLineForHandwritingGesture-d-4ec7I, reason: not valid java name */
    public static final int m841getLineForHandwritingGestured4ec7I(MultiParagraph multiParagraph, long j, ViewConfiguration viewConfiguration) {
        float handwritingGestureLineMargin = viewConfiguration != null ? viewConfiguration.getHandwritingGestureLineMargin() : 0.0f;
        int i = (int) (4294967295L & j);
        int lineForVerticalPosition = multiParagraph.getLineForVerticalPosition(Float.intBitsToFloat(i));
        if (Float.intBitsToFloat(i) >= multiParagraph.getLineTop(lineForVerticalPosition) - handwritingGestureLineMargin && Float.intBitsToFloat(i) <= multiParagraph.getLineBottom(lineForVerticalPosition) + handwritingGestureLineMargin) {
            int i2 = (int) (j >> 32);
            if (Float.intBitsToFloat(i2) >= (-handwritingGestureLineMargin) && Float.intBitsToFloat(i2) <= multiParagraph.getWidth() + handwritingGestureLineMargin) {
                return lineForVerticalPosition;
            }
        }
        return -1;
    }

    /* renamed from: getOffsetForHandwritingGesture-ubNVwUQ, reason: not valid java name */
    public static final int m842getOffsetForHandwritingGestureubNVwUQ(MultiParagraph multiParagraph, long j, LayoutCoordinates layoutCoordinates, ViewConfiguration viewConfiguration) {
        long jMo3834screenToLocalMKHz9U;
        int iM841getLineForHandwritingGestured4ec7I;
        if (layoutCoordinates == null || (iM841getLineForHandwritingGestured4ec7I = m841getLineForHandwritingGestured4ec7I(multiParagraph, (jMo3834screenToLocalMKHz9U = layoutCoordinates.mo3834screenToLocalMKHz9U(j)), viewConfiguration)) == -1) {
            return -1;
        }
        return multiParagraph.m4138getOffsetForPositionk4lQ0M(Offset.m2829copydBAh8RU$default(1, 0.0f, (multiParagraph.getLineBottom(iM841getLineForHandwritingGestured4ec7I) + multiParagraph.getLineTop(iM841getLineForHandwritingGestured4ec7I)) / 2.0f, jMo3834screenToLocalMKHz9U));
    }

    /* renamed from: getRangeForScreenRect-OH9lIzo, reason: not valid java name */
    public static final long m843getRangeForScreenRectOH9lIzo(LegacyTextFieldState legacyTextFieldState, Rect rect, int i, TextInclusionStrategy textInclusionStrategy) {
        TextLayoutResult value;
        TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
        MultiParagraph multiParagraph = (layoutResult == null || (value = layoutResult.getValue()) == null) ? null : value.getMultiParagraph();
        LayoutCoordinates layoutCoordinates = legacyTextFieldState.getLayoutCoordinates();
        return (multiParagraph == null || layoutCoordinates == null) ? TextRange.Companion.m4221getZerod9O1mEE() : multiParagraph.m4139getRangeForRect86BmAI(rect.m2858translatek4lQ0M(layoutCoordinates.mo3834screenToLocalMKHz9U(Offset.Companion.m2843getZeroF1C5BW0())), i, textInclusionStrategy);
    }

    public static final boolean isPunctuation(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean isWhitespace(int i) {
        return Character.isWhitespace(i) || i == 160;
    }

    public static final boolean isWhitespaceExceptNewline(int i) {
        int type;
        return (!isWhitespace(i) || (type = Character.getType(i)) == 14 || type == 13 || i == 10) ? false : true;
    }

    /* renamed from: getRangeForScreenRect-OH9lIzo, reason: not valid java name */
    public static final long m844getRangeForScreenRectOH9lIzo(TextLayoutState textLayoutState, Rect rect, int i, TextInclusionStrategy textInclusionStrategy) {
        TextLayoutResult layoutResult = textLayoutState.getLayoutResult();
        MultiParagraph multiParagraph = layoutResult != null ? layoutResult.getMultiParagraph() : null;
        LayoutCoordinates textLayoutNodeCoordinates = textLayoutState.getTextLayoutNodeCoordinates();
        if (multiParagraph != null && textLayoutNodeCoordinates != null) {
            return multiParagraph.m4139getRangeForRect86BmAI(rect.m2858translatek4lQ0M(textLayoutNodeCoordinates.mo3834screenToLocalMKHz9U(Offset.Companion.m2843getZeroF1C5BW0())), i, textInclusionStrategy);
        }
        return TextRange.Companion.m4221getZerod9O1mEE();
    }

    /* renamed from: access$getRangeForScreenRects-O048IG0, reason: not valid java name */
    public static final long m839access$getRangeForScreenRectsO048IG0(LegacyTextFieldState legacyTextFieldState, Rect rect, Rect rect2, int i, TextInclusionStrategy textInclusionStrategy) {
        long jM843getRangeForScreenRectOH9lIzo = m843getRangeForScreenRectOH9lIzo(legacyTextFieldState, rect, i, textInclusionStrategy);
        if (TextRange.m4215getCollapsedimpl(jM843getRangeForScreenRectOH9lIzo)) {
            return TextRange.Companion.m4221getZerod9O1mEE();
        }
        long jM843getRangeForScreenRectOH9lIzo2 = m843getRangeForScreenRectOH9lIzo(legacyTextFieldState, rect2, i, textInclusionStrategy);
        if (TextRange.m4215getCollapsedimpl(jM843getRangeForScreenRectOH9lIzo2)) {
            return TextRange.Companion.m4221getZerod9O1mEE();
        }
        int i2 = (int) (jM843getRangeForScreenRectOH9lIzo >> 32);
        int i3 = (int) (jM843getRangeForScreenRectOH9lIzo2 & 4294967295L);
        return TextRangeKt.TextRange(Math.min(i2, i2), Math.max(i3, i3));
    }
}
