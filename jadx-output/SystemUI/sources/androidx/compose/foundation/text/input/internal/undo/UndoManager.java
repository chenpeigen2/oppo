package androidx.compose.foundation.text.input.internal.undo;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class UndoManager {
    public static final Companion Companion = new Companion();
    public final int capacity;
    private SnapshotStateList redoStack;
    private SnapshotStateList undoStack;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public UndoManager(List<Object> list, List<Object> list2, int i) {
        this.capacity = i;
        if (!(i >= 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("Capacity must be a positive integer");
        }
        if (!(list.size() + list2.size() <= i)) {
            InlineClassHelperKt.throwIllegalArgumentException("Initial list of undo and redo operations have a size greater than the given capacity.");
        }
        SnapshotStateList snapshotStateList = new SnapshotStateList();
        snapshotStateList.addAll(list);
        this.undoStack = snapshotStateList;
        SnapshotStateList snapshotStateList2 = new SnapshotStateList();
        snapshotStateList2.addAll(list2);
        this.redoStack = snapshotStateList2;
    }

    public final void clearHistory() {
        this.undoStack.clear();
        this.redoStack.clear();
    }

    public final boolean getCanRedo$foundation() {
        return !this.redoStack.isEmpty();
    }

    public final boolean getCanUndo$foundation() {
        return !this.undoStack.isEmpty();
    }

    public final int getSize() {
        return this.redoStack.getSize() + this.undoStack.getSize();
    }

    public final void record(TextUndoOperation textUndoOperation) {
        this.redoStack.clear();
        while (true) {
            int size = getSize();
            int i = this.capacity - 1;
            SnapshotStateList snapshotStateList = this.undoStack;
            if (size <= i) {
                snapshotStateList.add(textUndoOperation);
                return;
            }
            CollectionsKt__MutableCollectionsKt.removeFirst(snapshotStateList);
        }
    }

    public final Object redo() {
        if (!getCanRedo$foundation()) {
            InlineClassHelperKt.throwIllegalStateException("It's an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function.");
        }
        Object objRemoveLast = CollectionsKt__MutableCollectionsKt.removeLast(this.redoStack);
        this.undoStack.add(objRemoveLast);
        return objRemoveLast;
    }

    public final Object undo() {
        if (!getCanUndo$foundation()) {
            InlineClassHelperKt.throwIllegalStateException("It's an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function.");
        }
        Object objRemoveLast = CollectionsKt__MutableCollectionsKt.removeLast(this.undoStack);
        this.redoStack.add(objRemoveLast);
        return objRemoveLast;
    }
}
