package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SelectionLayoutKt {
    /* renamed from: getTextFieldSelectionLayout-RcvT-LA, reason: not valid java name */
    public static final SelectionLayout m979getTextFieldSelectionLayoutRcvTLA(TextLayoutResult textLayoutResult, int i, int i2, int i3, long j, boolean z, boolean z2) {
        Selection selection;
        if (z) {
            selection = null;
        } else {
            TextRange.Companion companion = TextRange.Companion;
            int i4 = (int) (j >> 32);
            int i5 = (int) (4294967295L & j);
            selection = new Selection(new Selection.AnchorInfo(SelectionHelpersKt.getTextDirectionForOffset(textLayoutResult, i4), i4, 1L), new Selection.AnchorInfo(SelectionHelpersKt.getTextDirectionForOffset(textLayoutResult, i5), i5, 1L), TextRange.m4219getReversedimpl(j));
        }
        return new SingleSelectionLayout(z2, 1, 1, selection, new SelectableInfo(1L, 1, i, i2, i3, textLayoutResult));
    }

    public static final boolean isCollapsed(Selection selection, SelectionLayout selectionLayout) {
        if (selection == null || selectionLayout == null) {
            return true;
        }
        if (selection.getStart().getSelectableId() == selection.getEnd().getSelectableId()) {
            return selection.getStart().getOffset() == selection.getEnd().getOffset();
        }
        if ((selection.getHandlesCrossed() ? selection.getStart() : selection.getEnd()).getOffset() != 0) {
            return false;
        }
        if (selectionLayout.getFirstInfo().getTextLength() != (selection.getHandlesCrossed() ? selection.getEnd() : selection.getStart()).getOffset()) {
            return false;
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        SelectionLayoutKt$$ExternalSyntheticLambda0 selectionLayoutKt$$ExternalSyntheticLambda0 = new SelectionLayoutKt$$ExternalSyntheticLambda0();
        selectionLayoutKt$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        selectionLayout.forEachMiddleInfo(selectionLayoutKt$$ExternalSyntheticLambda0);
        return ref$BooleanRef.element;
    }

    public static final Direction resolve2dDirection(Direction direction, Direction direction2) {
        int iOrdinal = direction2.ordinal();
        if (iOrdinal == 0) {
            return Direction.BEFORE;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return Direction.AFTER;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        int iOrdinal2 = direction.ordinal();
        if (iOrdinal2 == 0) {
            return Direction.BEFORE;
        }
        if (iOrdinal2 == 1) {
            return Direction.ON;
        }
        if (iOrdinal2 == 2) {
            return Direction.AFTER;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
