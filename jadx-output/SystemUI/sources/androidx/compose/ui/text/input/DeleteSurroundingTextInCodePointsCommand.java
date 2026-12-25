package androidx.compose.ui.text.input;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.internal.InlineClassHelperKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeleteSurroundingTextInCodePointsCommand implements EditCommand {
    public final int lengthAfterCursor;
    public final int lengthBeforeCursor;

    public DeleteSurroundingTextInCodePointsCommand(int i, int i2) {
        this.lengthBeforeCursor = i;
        this.lengthAfterCursor = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public void applyTo(EditingBuffer editingBuffer) {
        int i = 0;
        int i2 = 0;
        int selectionStart$ui_text = 0;
        while (true) {
            if (i2 < this.lengthBeforeCursor) {
                int i3 = selectionStart$ui_text + 1;
                if (editingBuffer.getSelectionStart$ui_text() <= i3) {
                    selectionStart$ui_text = editingBuffer.getSelectionStart$ui_text();
                    break;
                } else {
                    selectionStart$ui_text = (Character.isHighSurrogate(editingBuffer.get$ui_text((editingBuffer.getSelectionStart$ui_text() - i3) + (-1))) && Character.isLowSurrogate(editingBuffer.get$ui_text(editingBuffer.getSelectionStart$ui_text() - i3))) ? selectionStart$ui_text + 2 : i3;
                    i2++;
                }
            } else {
                break;
            }
        }
        int length$ui_text = 0;
        while (true) {
            if (i >= this.lengthAfterCursor) {
                break;
            }
            int i4 = length$ui_text + 1;
            if (editingBuffer.getSelectionEnd$ui_text() + i4 >= editingBuffer.getLength$ui_text()) {
                length$ui_text = editingBuffer.getLength$ui_text() - editingBuffer.getSelectionEnd$ui_text();
                break;
            } else {
                length$ui_text = (Character.isHighSurrogate(editingBuffer.get$ui_text((editingBuffer.getSelectionEnd$ui_text() + i4) + (-1))) && Character.isLowSurrogate(editingBuffer.get$ui_text(editingBuffer.getSelectionEnd$ui_text() + i4))) ? length$ui_text + 2 : i4;
                i++;
            }
        }
        editingBuffer.delete$ui_text(editingBuffer.getSelectionEnd$ui_text(), editingBuffer.getSelectionEnd$ui_text() + length$ui_text);
        editingBuffer.delete$ui_text(editingBuffer.getSelectionStart$ui_text() - selectionStart$ui_text, editingBuffer.getSelectionStart$ui_text());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeleteSurroundingTextInCodePointsCommand)) {
            return false;
        }
        DeleteSurroundingTextInCodePointsCommand deleteSurroundingTextInCodePointsCommand = (DeleteSurroundingTextInCodePointsCommand) obj;
        return this.lengthBeforeCursor == deleteSurroundingTextInCodePointsCommand.lengthBeforeCursor && this.lengthAfterCursor == deleteSurroundingTextInCodePointsCommand.lengthAfterCursor;
    }

    public final int getLengthAfterCursor() {
        return this.lengthAfterCursor;
    }

    public final int getLengthBeforeCursor() {
        return this.lengthBeforeCursor;
    }

    public final int hashCode() {
        return (this.lengthBeforeCursor * 31) + this.lengthAfterCursor;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.lengthBeforeCursor);
        sb.append(", lengthAfterCursor=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.lengthAfterCursor, ')');
    }
}
