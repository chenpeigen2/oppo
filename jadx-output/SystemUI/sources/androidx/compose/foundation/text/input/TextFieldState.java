package androidx.compose.foundation.text.input;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextUndoManager;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text.input.internal.undo.UndoManager;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldState {
    private final MutableState isEditing$delegate;
    private TextFieldBuffer mainBuffer;
    private final MutableVector notifyImeListeners;
    private final TextUndoManager textUndoManager;
    private final UndoState undoState;
    private final MutableState userCommit$delegate;
    private final MutableState value$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface NotifyImeListener {
        void onChange(TextFieldCharSequence textFieldCharSequence, TextFieldCharSequence textFieldCharSequence2, boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Saver implements androidx.compose.runtime.saveable.Saver {
        public static final Saver INSTANCE = new Saver();

        @Override // androidx.compose.runtime.saveable.Saver
        public TextFieldState restore(Object obj) {
            List list = (List) obj;
            Object obj2 = list.get(0);
            Object obj3 = list.get(1);
            Object obj4 = list.get(2);
            Object obj5 = list.get(3);
            long jTextRange = TextRangeKt.TextRange(((Integer) obj3).intValue(), ((Integer) obj4).intValue());
            TextUndoManager.Companion.Saver saver = TextUndoManager.Companion.Saver.INSTANCE;
            obj5.getClass();
            TextUndoManager textUndoManagerRestore = saver.restore(obj5);
            textUndoManagerRestore.getClass();
            return new TextFieldState((String) obj2, jTextRange, textUndoManagerRestore);
        }

        @Override // androidx.compose.runtime.saveable.Saver
        public Object save(SaverScope saverScope, TextFieldState textFieldState) {
            String string = textFieldState.getText().toString();
            long jM815getSelectiond9O1mEE = textFieldState.m815getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            return CollectionsKt__CollectionsKt.listOf(string, Integer.valueOf((int) (jM815getSelectiond9O1mEE >> 32)), Integer.valueOf((int) (textFieldState.m815getSelectiond9O1mEE() & 4294967295L)), TextUndoManager.Companion.Saver.INSTANCE.save(saverScope, textFieldState.getTextUndoManager$foundation()));
        }
    }

    public TextFieldState(String str, long j, TextUndoManager textUndoManager) {
        this.textUndoManager = textUndoManager;
        this.mainBuffer = new TextFieldBuffer(new TextFieldCharSequence(str, TextRangeKt.m4222coerceIn8ffj60Q(str.length(), j), null, null, null, null, 60), null, null, null, 14);
        Boolean bool = Boolean.FALSE;
        this.isEditing$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.value$delegate = SnapshotStateKt.mutableStateOf(new TextFieldCharSequence(str, j, null, null, null, null, 60), SnapshotStateKt.structuralEqualityPolicy());
        this.userCommit$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.undoState = new UndoState(this);
        this.notifyImeListeners = new MutableVector(new NotifyImeListener[16], 0);
    }

    public static final void access$commitEditAsUser(TextFieldState textFieldState, InputTransformation inputTransformation, boolean z, TextFieldEditUndoBehavior textFieldEditUndoBehavior) {
        TextFieldCharSequence value$foundation = textFieldState.getValue$foundation();
        if (textFieldState.mainBuffer.getChangeTracker$foundation().getChangeCount() == 0 && TextRange.m4214equalsimpl0(value$foundation.m813getSelectiond9O1mEE(), textFieldState.mainBuffer.m807getSelectiond9O1mEE())) {
            if (Intrinsics.areEqual(value$foundation.m812getCompositionMzsxiRA(), textFieldState.mainBuffer.m805getCompositionMzsxiRA$foundation()) && Intrinsics.areEqual(value$foundation.getHighlight(), textFieldState.mainBuffer.getHighlight$foundation()) && Intrinsics.areEqual(value$foundation.getComposingAnnotations(), textFieldState.mainBuffer.getComposingAnnotations$foundation())) {
                return;
            }
            textFieldState.updateValueAndNotifyListeners(textFieldState.getValue$foundation(), new TextFieldCharSequence(textFieldState.mainBuffer.toString(), textFieldState.mainBuffer.m807getSelectiond9O1mEE(), textFieldState.mainBuffer.m805getCompositionMzsxiRA$foundation(), textFieldState.mainBuffer.getHighlight$foundation(), TextFieldStateKt.m816access$finalizeComposingAnnotationsitr0ztk(textFieldState.mainBuffer.m805getCompositionMzsxiRA$foundation(), textFieldState.mainBuffer.getComposingAnnotations$foundation()), null, 32), z);
            return;
        }
        boolean z2 = false;
        boolean z3 = textFieldState.mainBuffer.getChangeTracker$foundation().getChangeCount() != 0;
        TextFieldCharSequence textFieldCharSequence = new TextFieldCharSequence(textFieldState.mainBuffer.toString(), textFieldState.mainBuffer.m807getSelectiond9O1mEE(), textFieldState.mainBuffer.m805getCompositionMzsxiRA$foundation(), textFieldState.mainBuffer.getHighlight$foundation(), TextFieldStateKt.m816access$finalizeComposingAnnotationsitr0ztk(textFieldState.mainBuffer.m805getCompositionMzsxiRA$foundation(), textFieldState.mainBuffer.getComposingAnnotations$foundation()), null, 32);
        if (inputTransformation == null) {
            if (z3 && z) {
                z2 = true;
            }
            textFieldState.updateValueAndNotifyListeners(value$foundation, textFieldCharSequence, z2);
            textFieldState.recordEditForUndo(value$foundation, textFieldCharSequence, textFieldState.mainBuffer.getChangeTracker$foundation(), textFieldEditUndoBehavior);
            return;
        }
        TextFieldBuffer textFieldBuffer = new TextFieldBuffer(textFieldCharSequence, textFieldState.mainBuffer.getChangeTracker$foundation(), value$foundation, null, 8);
        inputTransformation.transformInput(textFieldBuffer);
        boolean zContentEquals = StringsKt__StringsJVMKt.contentEquals(textFieldBuffer.asCharSequence(), textFieldCharSequence);
        boolean z4 = !zContentEquals;
        boolean zM4214equalsimpl0 = TextRange.m4214equalsimpl0(textFieldBuffer.m807getSelectiond9O1mEE(), textFieldCharSequence.m813getSelectiond9O1mEE());
        boolean z5 = !zM4214equalsimpl0;
        if (zContentEquals && zM4214equalsimpl0) {
            textFieldState.updateValueAndNotifyListeners(value$foundation, TextFieldBuffer.m804toTextFieldCharSequencewFTz33Y$foundation$default(textFieldBuffer, 0L, textFieldCharSequence.m812getCompositionMzsxiRA(), null, 13), z);
        } else {
            textFieldState.syncMainBufferToTemporaryBuffer$foundation(textFieldBuffer, z4, z5);
        }
        textFieldState.recordEditForUndo(value$foundation, textFieldState.getValue$foundation(), textFieldBuffer.getChanges(), textFieldEditUndoBehavior);
    }

    public static /* synthetic */ void getMainBuffer$foundation$annotations() {
    }

    public static /* synthetic */ void getUndoState$annotations() {
    }

    private final void setEditing(boolean z) {
        this.isEditing$delegate.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUserCommit(boolean z) {
        this.userCommit$delegate.setValue(Boolean.valueOf(z));
    }

    private final void setValue(TextFieldCharSequence textFieldCharSequence) {
        this.value$delegate.setValue(textFieldCharSequence);
    }

    public final void addNotifyImeListener$foundation(NotifyImeListener notifyImeListener) {
        this.notifyImeListeners.add(notifyImeListener);
    }

    public final void commitEdit(TextFieldBuffer textFieldBuffer) {
        TextFieldBuffer textFieldBuffer2;
        boolean z = textFieldBuffer.getChanges().getChangeCount() > 0;
        boolean zM4214equalsimpl0 = TextRange.m4214equalsimpl0(textFieldBuffer.m807getSelectiond9O1mEE(), this.mainBuffer.m807getSelectiond9O1mEE());
        boolean z2 = !zM4214equalsimpl0;
        if (!z && zM4214equalsimpl0) {
            textFieldBuffer.setCanCallAddStyle$foundation(true);
        }
        if (z) {
            textFieldBuffer2 = textFieldBuffer;
            recordEditForUndo(getValue$foundation(), TextFieldBuffer.m804toTextFieldCharSequencewFTz33Y$foundation$default(textFieldBuffer2, 0L, null, null, 15), textFieldBuffer2.getChanges(), TextFieldEditUndoBehavior.NeverMerge);
        } else {
            textFieldBuffer2 = textFieldBuffer;
        }
        syncMainBufferToTemporaryBuffer$foundation(textFieldBuffer2, z, z2);
    }

    public final void edit(Function1 function1) {
        TextFieldBuffer textFieldBufferStartEdit = startEdit();
        try {
            function1.invoke(textFieldBufferStartEdit);
            commitEdit(textFieldBufferStartEdit);
        } finally {
            finishEditing();
        }
    }

    public final void editAsUser$foundation(InputTransformation inputTransformation, boolean z, TextFieldEditUndoBehavior textFieldEditUndoBehavior, Function1 function1) {
        getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
        function1.invoke(getMainBuffer$foundation());
        access$commitEditAsUser(this, inputTransformation, z, textFieldEditUndoBehavior);
        setUserCommit(true);
    }

    public final void editWithNoSideEffects$foundation(Function1 function1) {
        getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
        function1.invoke(getMainBuffer$foundation());
        updateValueAndNotifyListeners(getValue$foundation(), TextFieldBuffer.m804toTextFieldCharSequencewFTz33Y$foundation$default(getMainBuffer$foundation(), 0L, null, null, 15), true);
    }

    public final void finishEditing() {
        setEditing(false);
        setUserCommit(false);
    }

    /* renamed from: getComposition-MzsxiRA, reason: not valid java name */
    public final TextRange m814getCompositionMzsxiRA() {
        return getValue$foundation().m812getCompositionMzsxiRA();
    }

    public final TextFieldBuffer getMainBuffer$foundation() {
        return this.mainBuffer;
    }

    /* renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m815getSelectiond9O1mEE() {
        return getValue$foundation().m813getSelectiond9O1mEE();
    }

    public final CharSequence getText() {
        return getValue$foundation().getText();
    }

    public final TextUndoManager getTextUndoManager$foundation() {
        return this.textUndoManager;
    }

    public final UndoState getUndoState() {
        return this.undoState;
    }

    public final boolean getUserCommit$foundation() {
        return ((Boolean) this.userCommit$delegate.getValue()).booleanValue();
    }

    public final TextFieldCharSequence getValue$foundation() {
        return (TextFieldCharSequence) this.value$delegate.getValue();
    }

    public final void recordEditForUndo(TextFieldCharSequence textFieldCharSequence, TextFieldCharSequence textFieldCharSequence2, TextFieldBuffer.ChangeList changeList, TextFieldEditUndoBehavior textFieldEditUndoBehavior) {
        int iOrdinal = textFieldEditUndoBehavior.ordinal();
        if (iOrdinal == 0) {
            TextUndoManagerKt.recordChanges(this.textUndoManager, textFieldCharSequence, textFieldCharSequence2, changeList, true);
            return;
        }
        if (iOrdinal == 1) {
            this.textUndoManager.clearHistory();
        } else if (iOrdinal == 2) {
            TextUndoManagerKt.recordChanges(this.textUndoManager, textFieldCharSequence, textFieldCharSequence2, changeList, false);
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    public final void removeNotifyImeListener$foundation(NotifyImeListener notifyImeListener) {
        this.notifyImeListeners.remove(notifyImeListener);
    }

    public final void setMainBuffer$foundation(TextFieldBuffer textFieldBuffer) {
        this.mainBuffer = textFieldBuffer;
    }

    public final TextFieldBuffer startEdit() {
        Snapshot.Companion companion = Snapshot.Companion;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            if (((Boolean) this.isEditing$delegate.getValue()).booleanValue()) {
                InlineClassHelperKt.throwIllegalStateException("TextFieldState does not support concurrent or nested editing.");
            }
            setEditing(true);
            return new TextFieldBuffer(getValue$foundation(), null, null, null, 14);
        } finally {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
        }
    }

    public final void syncMainBufferToTemporaryBuffer$foundation(TextFieldBuffer textFieldBuffer, boolean z, boolean z2) {
        TextFieldCharSequence textFieldCharSequenceM804toTextFieldCharSequencewFTz33Y$foundation$default = TextFieldBuffer.m804toTextFieldCharSequencewFTz33Y$foundation$default(this.mainBuffer, 0L, null, null, 15);
        if (z) {
            this.mainBuffer = new TextFieldBuffer(new TextFieldCharSequence(textFieldBuffer.toString(), textFieldBuffer.m807getSelectiond9O1mEE(), null, null, null, null, 60), null, null, null, 14);
        } else if (z2) {
            TextFieldBuffer textFieldBuffer2 = this.mainBuffer;
            long jM807getSelectiond9O1mEE = textFieldBuffer.m807getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            textFieldBuffer2.m809setSelection5zctL8(TextRangeKt.TextRange((int) (jM807getSelectiond9O1mEE >> 32), (int) (textFieldBuffer.m807getSelectiond9O1mEE() & 4294967295L)));
        }
        if (z || z2 || !Intrinsics.areEqual(textFieldCharSequenceM804toTextFieldCharSequencewFTz33Y$foundation$default.m812getCompositionMzsxiRA(), textFieldBuffer.m805getCompositionMzsxiRA$foundation())) {
            this.mainBuffer.commitComposition$foundation();
        }
        updateValueAndNotifyListeners(textFieldCharSequenceM804toTextFieldCharSequencewFTz33Y$foundation$default, TextFieldBuffer.m804toTextFieldCharSequencewFTz33Y$foundation$default(this.mainBuffer, 0L, null, null, 15), true);
    }

    public String toString() {
        Snapshot.Companion companion = Snapshot.Companion;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            return "TextFieldState(selection=" + ((Object) TextRange.m4220toStringimpl(m815getSelectiond9O1mEE())) + ", text=\"" + ((Object) getText()) + "\")";
        } finally {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
        }
    }

    public final void updateValueAndNotifyListeners(TextFieldCharSequence textFieldCharSequence, TextFieldCharSequence textFieldCharSequence2, boolean z) {
        setValue(textFieldCharSequence2);
        MutableVector mutableVector = this.notifyImeListeners;
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i = 0; i < size; i++) {
            ((NotifyImeListener) objArr[i]).onChange(textFieldCharSequence, textFieldCharSequence2, (!z || textFieldCharSequence.contentEquals(textFieldCharSequence2) || textFieldCharSequence.m812getCompositionMzsxiRA() == null) ? false : true);
        }
        setUserCommit(false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextFieldState() {
        int length = "".length();
        this("", TextRangeKt.TextRange(length, length));
    }

    public TextFieldState(String str, long j) {
        this(str, j, new TextUndoManager(null, new UndoManager(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), 100)));
    }
}
