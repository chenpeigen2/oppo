package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.ControlledComposition;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.IntStack;
import androidx.compose.runtime.MovableContentState;
import androidx.compose.runtime.MovableContentStateReference;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RememberObserverHolder;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.composer.gapbuffer.GapAnchor;
import androidx.compose.runtime.composer.gapbuffer.SlotReader;
import androidx.compose.runtime.composer.gapbuffer.SlotTable;
import androidx.compose.runtime.internal.IntRef;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ComposerChangeListWriter {
    public static final Companion Companion = new Companion();
    private ChangeList changeList;
    private final GapComposer composer;
    public int moveCount;
    public int pendingUps;
    public boolean startedGroup;
    public int writersReaderDelta;
    private final IntStack startedGroups = new IntStack();
    public boolean implicitRootStart = true;
    private final ArrayList<Object> pendingDownNodes = Stack.m2595constructorimpl(new ArrayList());
    public int removeFrom = -1;
    public int moveFrom = -1;
    public int moveTo = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public ComposerChangeListWriter(GapComposer gapComposer, ChangeList changeList) {
        this.composer = gapComposer;
        this.changeList = changeList;
    }

    private final SlotReader getReader() {
        return this.composer.getReader$runtime();
    }

    public final void appendValue(GapAnchor gapAnchor, Object obj) {
        this.changeList.pushAppendValue(gapAnchor, obj);
    }

    public final void copyNodesToNewAnchorLocation(List<? extends Object> list, IntRef intRef) {
        this.changeList.pushCopyNodesToNewAnchorLocation(list, intRef);
    }

    public final void copySlotTableToAnchorLocation(MovableContentState movableContentState, CompositionContext compositionContext, MovableContentStateReference movableContentStateReference, MovableContentStateReference movableContentStateReference2) {
        this.changeList.pushCopySlotTableToAnchorLocation(movableContentState, compositionContext, movableContentStateReference, movableContentStateReference2);
    }

    public final void deactivateCurrentGroup() {
        realizeOperationLocation(false);
        this.changeList.pushDeactivateCurrentGroup();
    }

    public final void determineMovableContentNodeIndex(IntRef intRef, GapAnchor gapAnchor) {
        pushPendingUpsAndDowns();
        this.changeList.pushDetermineMovableContentNodeIndex(intRef, gapAnchor);
    }

    public final void endCompositionScope(Function1 function1, Composition composition) {
        this.changeList.pushEndCompositionScope(function1, composition);
    }

    public final void endCurrentGroup() {
        int parent = getReader().getParent();
        if (this.startedGroups.peekOr(-1) > parent) {
            ComposerKt.composeImmediateRuntimeError("Missed recording an endGroup");
        }
        if (this.startedGroups.peekOr(-1) == parent) {
            realizeOperationLocation(false);
            this.startedGroups.pop();
            this.changeList.pushEndCurrentGroup();
        }
    }

    public final void endMovableContentPlacement() {
        pushPendingUpsAndDowns();
        this.changeList.pushEndMovableContentPlacement();
        this.writersReaderDelta = 0;
    }

    public final void endNodeMovementAndDeleteNode(int i, int i2) {
        realizeNodeMovementOperations();
        pushPendingUpsAndDowns();
        int iNodeCount = getReader().isNode(i2) ? 1 : getReader().nodeCount(i2);
        if (iNodeCount > 0) {
            removeNode(i, iNodeCount);
        }
    }

    public final void endResumingScope(RecomposeScopeImpl recomposeScopeImpl) {
        this.changeList.pushEndResumingScope(recomposeScopeImpl);
    }

    public final void endRoot() {
        if (this.startedGroup) {
            realizeOperationLocation(false);
            realizeOperationLocation(false);
            this.changeList.pushEndCurrentGroup();
            this.startedGroup = false;
        }
    }

    public final void finalizeComposition() {
        pushPendingUpsAndDowns();
        if (this.startedGroups.tos == 0) {
            return;
        }
        ComposerKt.composeImmediateRuntimeError("Missed recording an endGroup()");
    }

    public final ChangeList getChangeList() {
        return this.changeList;
    }

    public final boolean getImplicitRootStart() {
        return this.implicitRootStart;
    }

    public final boolean getPastParent() {
        return getReader().getParent() - this.writersReaderDelta < 0;
    }

    public final void includeOperationsIn(ChangeList changeList, IntRef intRef) {
        this.changeList.pushExecuteOperationsIn(changeList, intRef);
    }

    public final void insertSlots(GapAnchor gapAnchor, SlotTable slotTable) {
        pushPendingUpsAndDowns();
        realizeOperationLocation(false);
        recordSlotEditing();
        realizeNodeMovementOperations();
        this.changeList.pushInsertSlots(gapAnchor, slotTable);
    }

    public final void moveCurrentGroup(int i) {
        realizeOperationLocation(false);
        recordSlotEditing();
        this.changeList.pushMoveCurrentGroup(i);
    }

    public final void moveDown(Object obj) {
        realizeNodeMovementOperations();
        this.pendingDownNodes.add(obj);
    }

    public final void moveReaderRelativeTo(int i) {
        this.writersReaderDelta = (i - getReader().getCurrentGroup()) + this.writersReaderDelta;
    }

    public final void moveUp() {
        realizeNodeMovementOperations();
        if (this.pendingDownNodes.isEmpty()) {
            this.pendingUps++;
        } else {
            this.pendingDownNodes.remove(r1.size() - 1);
        }
    }

    public final void pushPendingUpsAndDowns() {
        int i = this.pendingUps;
        if (i > 0) {
            this.changeList.pushUps(i);
            this.pendingUps = 0;
        }
        if (this.pendingDownNodes.isEmpty()) {
            return;
        }
        this.changeList.pushDowns(Stack.m2597toArrayimpl(this.pendingDownNodes));
        this.pendingDownNodes.clear();
    }

    public final void realizeNodeMovementOperations() {
        int i = this.moveCount;
        if (i > 0) {
            int i2 = this.removeFrom;
            if (i2 >= 0) {
                pushPendingUpsAndDowns();
                this.changeList.pushRemoveNode(i2, i);
                this.removeFrom = -1;
            } else {
                int i3 = this.moveTo;
                int i4 = this.moveFrom;
                pushPendingUpsAndDowns();
                this.changeList.pushMoveNode(i3, i4, i);
                this.moveFrom = -1;
                this.moveTo = -1;
            }
            this.moveCount = 0;
        }
    }

    public final void realizeOperationLocation(boolean z) {
        int parent = z ? getReader().getParent() : getReader().getCurrentGroup();
        int i = parent - this.writersReaderDelta;
        if (i < 0) {
            ComposerKt.composeImmediateRuntimeError("Tried to seek backward");
        }
        if (i > 0) {
            this.changeList.pushAdvanceSlotsBy(i);
            this.writersReaderDelta = parent;
        }
    }

    public final void recordSlotEditing() {
        SlotReader reader;
        int parent;
        if (getReader().getSize() <= 0 || this.startedGroups.peekOr(-2) == (parent = (reader = getReader()).getParent())) {
            return;
        }
        if (!this.startedGroup && this.implicitRootStart) {
            realizeOperationLocation(false);
            this.changeList.pushEnsureRootStarted();
            this.startedGroup = true;
        }
        if (parent > 0) {
            GapAnchor gapAnchorAnchor = reader.anchor(parent);
            this.startedGroups.push(parent);
            realizeOperationLocation(false);
            this.changeList.pushEnsureGroupStarted(gapAnchorAnchor);
            this.startedGroup = true;
        }
    }

    public final void releaseMovableGroupAtCurrent(ControlledComposition controlledComposition, CompositionContext compositionContext, MovableContentStateReference movableContentStateReference) {
        this.changeList.pushReleaseMovableGroupAtCurrent(controlledComposition, compositionContext, movableContentStateReference);
    }

    public final void remember(RememberObserverHolder rememberObserverHolder) {
        this.changeList.pushRemember(rememberObserverHolder);
    }

    public final void rememberPausingScope(RecomposeScopeImpl recomposeScopeImpl) {
        this.changeList.pushRememberPausingScope(recomposeScopeImpl);
    }

    public final void removeCurrentGroup() {
        realizeOperationLocation(false);
        recordSlotEditing();
        this.changeList.pushRemoveCurrentGroup();
        this.writersReaderDelta = getReader().getGroupSize() + this.writersReaderDelta;
    }

    public final void removeNode(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                ComposerKt.composeImmediateRuntimeError("Invalid remove index " + i);
            }
            if (this.removeFrom == i) {
                this.moveCount += i2;
                return;
            }
            realizeNodeMovementOperations();
            this.removeFrom = i;
            this.moveCount = i2;
        }
    }

    public final void resetSlots() {
        this.changeList.pushResetSlots();
    }

    public final void resetTransientState() {
        this.startedGroup = false;
        this.startedGroups.tos = 0;
        this.writersReaderDelta = 0;
        this.implicitRootStart = true;
        this.pendingUps = 0;
        this.pendingDownNodes.clear();
        this.removeFrom = -1;
        this.moveFrom = -1;
        this.moveTo = -1;
        this.moveCount = 0;
    }

    public final void setChangeList(ChangeList changeList) {
        this.changeList = changeList;
    }

    public final void setImplicitRootStart(boolean z) {
        this.implicitRootStart = z;
    }

    public final void sideEffect(Function0 function0) {
        this.changeList.pushSideEffect(function0);
    }

    public final void skipToEndOfCurrentGroup() {
        this.changeList.pushSkipToEndOfCurrentGroup();
    }

    public final void startResumingScope(RecomposeScopeImpl recomposeScopeImpl) {
        this.changeList.pushStartResumingScope(recomposeScopeImpl);
    }

    public final void trimValues(int i) {
        if (i > 0) {
            realizeOperationLocation(false);
            recordSlotEditing();
            this.changeList.pushTrimValues(i);
        }
    }

    public final void updateAnchoredValue(Object obj, GapAnchor gapAnchor, int i) {
        this.changeList.pushUpdateAnchoredValue(obj, gapAnchor, i);
    }

    public final void updateAuxData(Object obj) {
        realizeOperationLocation(false);
        this.changeList.pushUpdateAuxData(obj);
    }

    public final <T, V> void updateNode(V v, Function2 function2) {
        pushPendingUpsAndDowns();
        this.changeList.pushUpdateNode(v, function2);
    }

    public final void updateValue(Object obj, int i) {
        realizeOperationLocation(true);
        this.changeList.pushUpdateValue(obj, i);
    }

    public final void useNode(Object obj) {
        pushPendingUpsAndDowns();
        this.changeList.pushUseNode(obj);
    }

    public final void withChangeList(ChangeList changeList, Function0 function0) {
        ChangeList changeList2 = getChangeList();
        try {
            setChangeList(changeList);
            function0.invoke();
        } finally {
            setChangeList(changeList2);
        }
    }

    public final void withoutImplicitRootStart(Function0 function0) {
        boolean implicitRootStart = getImplicitRootStart();
        try {
            setImplicitRootStart(false);
            function0.invoke();
        } finally {
            setImplicitRootStart(implicitRootStart);
        }
    }

    public final void insertSlots(GapAnchor gapAnchor, SlotTable slotTable, FixupList fixupList) {
        pushPendingUpsAndDowns();
        realizeOperationLocation(false);
        recordSlotEditing();
        realizeNodeMovementOperations();
        this.changeList.pushInsertSlots(gapAnchor, slotTable, fixupList);
    }
}
