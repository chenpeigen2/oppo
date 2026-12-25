package androidx.compose.foundation.text.input;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class UndoState {
    private final TextFieldState state;

    public UndoState(TextFieldState textFieldState) {
        this.state = textFieldState;
    }

    public static /* synthetic */ void getCanRedo$annotations() {
    }

    public static /* synthetic */ void getCanUndo$annotations() {
    }

    public final boolean getCanRedo() {
        return this.state.getTextUndoManager$foundation().getCanRedo();
    }

    public final boolean getCanUndo() {
        return this.state.getTextUndoManager$foundation().getCanUndo();
    }

    public final void redo() {
        this.state.getTextUndoManager$foundation().redo(this.state);
    }

    public final void undo() {
        this.state.getTextUndoManager$foundation().undo(this.state);
    }
}
