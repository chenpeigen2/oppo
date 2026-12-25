package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.ui.text.TextRange;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SelectionAdjustmentKt {
    public static final Selection access$adjustToBoundaries(SelectionLayout selectionLayout, BoundaryFunction boundaryFunction) {
        boolean z = selectionLayout.getCrossStatus() == CrossStatus.CROSSED;
        return new Selection(anchorOnBoundary(selectionLayout.getStartInfo(), z, true, selectionLayout.getStartSlot(), boundaryFunction), anchorOnBoundary(selectionLayout.getEndInfo(), z, false, selectionLayout.getEndSlot(), boundaryFunction), z);
    }

    public static final Selection.AnchorInfo access$updateSelectionBoundary(SelectionLayout selectionLayout, SelectableInfo selectableInfo, Selection.AnchorInfo anchorInfo) {
        int rawStartHandleOffset = selectionLayout.isStartHandle() ? selectableInfo.getRawStartHandleOffset() : selectableInfo.getRawEndHandleOffset();
        if ((selectionLayout.isStartHandle() ? selectionLayout.getStartSlot() : selectionLayout.getEndSlot()) != selectableInfo.getSlot()) {
            return selectableInfo.anchorForOffset(rawStartHandleOffset);
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        SelectionAdjustmentKt$$ExternalSyntheticLambda0 selectionAdjustmentKt$$ExternalSyntheticLambda0 = new SelectionAdjustmentKt$$ExternalSyntheticLambda0();
        selectionAdjustmentKt$$ExternalSyntheticLambda0.f$0 = selectableInfo;
        selectionAdjustmentKt$$ExternalSyntheticLambda0.f$1 = rawStartHandleOffset;
        VarHandle.storeStoreFence();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) selectionAdjustmentKt$$ExternalSyntheticLambda0);
        int rawEndHandleOffset = selectionLayout.isStartHandle() ? selectableInfo.getRawEndHandleOffset() : selectableInfo.getRawStartHandleOffset();
        SelectionAdjustmentKt$$ExternalSyntheticLambda1 selectionAdjustmentKt$$ExternalSyntheticLambda1 = new SelectionAdjustmentKt$$ExternalSyntheticLambda1();
        selectionAdjustmentKt$$ExternalSyntheticLambda1.f$0 = selectableInfo;
        selectionAdjustmentKt$$ExternalSyntheticLambda1.f$1 = rawStartHandleOffset;
        selectionAdjustmentKt$$ExternalSyntheticLambda1.f$2 = rawEndHandleOffset;
        selectionAdjustmentKt$$ExternalSyntheticLambda1.f$3 = selectionLayout;
        selectionAdjustmentKt$$ExternalSyntheticLambda1.f$4 = lazy;
        VarHandle.storeStoreFence();
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) selectionAdjustmentKt$$ExternalSyntheticLambda1);
        if (selectableInfo.getSelectableId() != anchorInfo.getSelectableId()) {
            return (Selection.AnchorInfo) lazy2.getValue();
        }
        int rawPreviousHandleOffset = selectableInfo.getRawPreviousHandleOffset();
        if (rawStartHandleOffset == rawPreviousHandleOffset) {
            return anchorInfo;
        }
        if (((Number) lazy.getValue()).intValue() != selectableInfo.getTextLayoutResult().getLineForOffset(rawPreviousHandleOffset)) {
            return (Selection.AnchorInfo) lazy2.getValue();
        }
        int offset = anchorInfo.getOffset();
        long jM4206getWordBoundaryjx7JFs = selectableInfo.getTextLayoutResult().m4206getWordBoundaryjx7JFs(offset);
        boolean zIsStartHandle = selectionLayout.isStartHandle();
        if (selectableInfo.getRawPreviousHandleOffset() != -1) {
            if (rawStartHandleOffset != selectableInfo.getRawPreviousHandleOffset()) {
                if (!(zIsStartHandle ^ (selectableInfo.getRawCrossStatus() == CrossStatus.CROSSED))) {
                }
            }
            return selectableInfo.anchorForOffset(rawStartHandleOffset);
        }
        TextRange.Companion companion = TextRange.Companion;
        return (offset == ((int) (jM4206getWordBoundaryjx7JFs >> 32)) || offset == ((int) (jM4206getWordBoundaryjx7JFs & 4294967295L))) ? (Selection.AnchorInfo) lazy2.getValue() : selectableInfo.anchorForOffset(rawStartHandleOffset);
    }

    public static final Selection.AnchorInfo anchorOnBoundary(SelectableInfo selectableInfo, boolean z, boolean z2, int i, BoundaryFunction boundaryFunction) {
        long j;
        int rawStartHandleOffset = z2 ? selectableInfo.getRawStartHandleOffset() : selectableInfo.getRawEndHandleOffset();
        if (i != selectableInfo.getSlot()) {
            return selectableInfo.anchorForOffset(rawStartHandleOffset);
        }
        long jMo961getBoundaryfzxv0v0 = boundaryFunction.mo961getBoundaryfzxv0v0(selectableInfo, rawStartHandleOffset);
        if (z ^ z2) {
            TextRange.Companion companion = TextRange.Companion;
            j = jMo961getBoundaryfzxv0v0 >> 32;
        } else {
            TextRange.Companion companion2 = TextRange.Companion;
            j = 4294967295L & jMo961getBoundaryfzxv0v0;
        }
        return selectableInfo.anchorForOffset((int) j);
    }

    public static final Selection.AnchorInfo changeOffset(Selection.AnchorInfo anchorInfo, SelectableInfo selectableInfo, int i) {
        return anchorInfo.copy(selectableInfo.getTextLayoutResult().getBidiRunDirection(i), i, anchorInfo.selectableId);
    }

    public static final Selection ensureAtLeastOneChar(Selection selection, SelectionLayout selectionLayout) {
        if (!SelectionLayoutKt.isCollapsed(selection, selectionLayout)) {
            return selection;
        }
        String inputText = selectionLayout.getCurrentInfo().getInputText();
        if (selectionLayout.getSize() > 1 || selectionLayout.getPreviousSelection() == null || inputText.length() == 0) {
            return selection;
        }
        SelectableInfo currentInfo = selectionLayout.getCurrentInfo();
        String inputText2 = currentInfo.getInputText();
        int rawStartHandleOffset = currentInfo.getRawStartHandleOffset();
        int length = inputText2.length();
        boolean z = false;
        if (rawStartHandleOffset == 0) {
            int iFindFollowingBreak = StringHelpers_androidKt.findFollowingBreak(inputText2, 0);
            return selectionLayout.isStartHandle() ? Selection.copy$default(selection, changeOffset(selection.getStart(), currentInfo, iFindFollowingBreak), null, true, 2) : Selection.copy$default(selection, null, changeOffset(selection.getEnd(), currentInfo, iFindFollowingBreak), false, 1);
        }
        if (rawStartHandleOffset == length) {
            int iFindPrecedingBreak = StringHelpers_androidKt.findPrecedingBreak(inputText2, length);
            return selectionLayout.isStartHandle() ? Selection.copy$default(selection, changeOffset(selection.getStart(), currentInfo, iFindPrecedingBreak), null, false, 2) : Selection.copy$default(selection, null, changeOffset(selection.getEnd(), currentInfo, iFindPrecedingBreak), true, 1);
        }
        Selection previousSelection = selectionLayout.getPreviousSelection();
        if (previousSelection != null && previousSelection.getHandlesCrossed()) {
            z = true;
        }
        int iFindPrecedingBreak2 = selectionLayout.isStartHandle() ^ z ? StringHelpers_androidKt.findPrecedingBreak(inputText2, rawStartHandleOffset) : StringHelpers_androidKt.findFollowingBreak(inputText2, rawStartHandleOffset);
        return selectionLayout.isStartHandle() ? Selection.copy$default(selection, changeOffset(selection.getStart(), currentInfo, iFindPrecedingBreak2), null, z, 2) : Selection.copy$default(selection, null, changeOffset(selection.getEnd(), currentInfo, iFindPrecedingBreak2), z, 1);
    }
}
