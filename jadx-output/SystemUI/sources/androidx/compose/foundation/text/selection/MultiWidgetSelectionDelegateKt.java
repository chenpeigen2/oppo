package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextLayoutResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MultiWidgetSelectionDelegateKt {
    /* renamed from: appendSelectableInfo-Parwq6A, reason: not valid java name */
    public static final void m964appendSelectableInfoParwq6A(SelectionLayoutBuilder selectionLayoutBuilder, TextLayoutResult textLayoutResult, long j, long j2, long j3) {
        Direction direction;
        Direction direction2;
        Selection.AnchorInfo start;
        SelectionLayoutBuilder selectionLayoutBuilder2;
        Direction directionAppendSelectableInfo_Parwq6A$otherDirection;
        Direction direction3;
        Direction direction4;
        Direction direction5;
        Direction direction6;
        int i;
        int iM965getOffsetForPosition3MmeM6k;
        Selection.AnchorInfo start2;
        Selection.AnchorInfo end;
        Rect rect = new Rect(0.0f, 0.0f, (int) (textLayoutResult.m4205getSizeYbymL2g() >> 32), (int) (textLayoutResult.m4205getSizeYbymL2g() & 4294967295L));
        int i2 = (int) (j >> 32);
        Direction direction7 = Float.intBitsToFloat(i2) < rect.getLeft() ? Direction.BEFORE : Float.intBitsToFloat(i2) > rect.getRight() ? Direction.AFTER : Direction.ON;
        int i3 = (int) (j & 4294967295L);
        Direction direction8 = Float.intBitsToFloat(i3) < rect.getTop() ? Direction.BEFORE : Float.intBitsToFloat(i3) > rect.getBottom() ? Direction.AFTER : Direction.ON;
        if (selectionLayoutBuilder.isStartHandle) {
            Selection previousSelection = selectionLayoutBuilder.getPreviousSelection();
            start = previousSelection != null ? previousSelection.getEnd() : null;
            Direction direction9 = direction7;
            direction = direction8;
            direction2 = direction9;
            Direction directionAppendSelectableInfo_Parwq6A$otherDirection2 = appendSelectableInfo_Parwq6A$otherDirection(direction2, direction, selectionLayoutBuilder, j3, start);
            selectionLayoutBuilder2 = selectionLayoutBuilder;
            direction5 = direction2;
            direction4 = directionAppendSelectableInfo_Parwq6A$otherDirection2;
            direction3 = direction4;
            direction6 = direction3;
            directionAppendSelectableInfo_Parwq6A$otherDirection = direction;
        } else {
            Direction direction10 = direction7;
            direction = direction8;
            direction2 = direction10;
            Selection previousSelection2 = selectionLayoutBuilder.getPreviousSelection();
            start = previousSelection2 != null ? previousSelection2.getStart() : null;
            selectionLayoutBuilder2 = selectionLayoutBuilder;
            directionAppendSelectableInfo_Parwq6A$otherDirection = appendSelectableInfo_Parwq6A$otherDirection(direction2, direction, selectionLayoutBuilder2, j3, start);
            direction3 = direction2;
            direction4 = direction;
            direction5 = directionAppendSelectableInfo_Parwq6A$otherDirection;
            direction6 = direction5;
        }
        Direction directionResolve2dDirection = SelectionLayoutKt.resolve2dDirection(direction2, direction);
        if (directionResolve2dDirection == Direction.ON || directionResolve2dDirection != direction6) {
            int length = textLayoutResult.getLayoutInput().getText().getLength();
            if (selectionLayoutBuilder2.isStartHandle) {
                iM965getOffsetForPosition3MmeM6k = m965getOffsetForPosition3MmeM6k(j, textLayoutResult);
                Selection previousSelection3 = selectionLayoutBuilder2.getPreviousSelection();
                if (previousSelection3 == null || (end = previousSelection3.getEnd()) == null) {
                    length = iM965getOffsetForPosition3MmeM6k;
                } else {
                    int iCompare = selectionLayoutBuilder2.getSelectableIdOrderingComparator().compare(Long.valueOf(end.getSelectableId()), Long.valueOf(j3));
                    if (iCompare < 0) {
                        length = 0;
                    } else if (iCompare <= 0) {
                        length = end.getOffset();
                    }
                }
                i = length;
            } else {
                int iM965getOffsetForPosition3MmeM6k2 = m965getOffsetForPosition3MmeM6k(j, textLayoutResult);
                Selection previousSelection4 = selectionLayoutBuilder2.getPreviousSelection();
                if (previousSelection4 == null || (start2 = previousSelection4.getStart()) == null) {
                    length = iM965getOffsetForPosition3MmeM6k2;
                } else {
                    int iCompare2 = selectionLayoutBuilder2.getSelectableIdOrderingComparator().compare(Long.valueOf(start2.getSelectableId()), Long.valueOf(j3));
                    if (iCompare2 < 0) {
                        length = 0;
                    } else if (iCompare2 <= 0) {
                        length = start2.getOffset();
                    }
                }
                i = iM965getOffsetForPosition3MmeM6k2;
                iM965getOffsetForPosition3MmeM6k = length;
            }
            selectionLayoutBuilder2.appendInfo(j3, iM965getOffsetForPosition3MmeM6k, direction5, directionAppendSelectableInfo_Parwq6A$otherDirection, i, direction3, direction4, (9223372034707292159L & j2) == 9205357640488583168L ? -1 : m965getOffsetForPosition3MmeM6k(j2, textLayoutResult), textLayoutResult);
        }
    }

    public static final Direction appendSelectableInfo_Parwq6A$otherDirection(Direction direction, Direction direction2, SelectionLayoutBuilder selectionLayoutBuilder, long j, Selection.AnchorInfo anchorInfo) {
        if (anchorInfo == null) {
            return SelectionLayoutKt.resolve2dDirection(direction, direction2);
        }
        int iCompare = selectionLayoutBuilder.getSelectableIdOrderingComparator().compare(Long.valueOf(anchorInfo.getSelectableId()), Long.valueOf(j));
        return iCompare < 0 ? Direction.BEFORE : iCompare > 0 ? Direction.AFTER : Direction.ON;
    }

    /* renamed from: getOffsetForPosition-3MmeM6k, reason: not valid java name */
    public static final int m965getOffsetForPosition3MmeM6k(long j, TextLayoutResult textLayoutResult) {
        int i = (int) (4294967295L & j);
        if (Float.intBitsToFloat(i) <= 0.0f) {
            return 0;
        }
        return Float.intBitsToFloat(i) >= textLayoutResult.getMultiParagraph().getHeight() ? textLayoutResult.getLayoutInput().getText().getLength() : textLayoutResult.m4204getOffsetForPositionk4lQ0M(j);
    }
}
