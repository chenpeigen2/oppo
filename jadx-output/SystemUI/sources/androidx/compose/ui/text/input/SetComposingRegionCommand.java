package androidx.compose.ui.text.input;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SetComposingRegionCommand implements EditCommand {
    public final int end;
    public final int start;

    public SetComposingRegionCommand(int i, int i2) {
        this.start = i;
        this.end = i2;
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public void applyTo(EditingBuffer editingBuffer) {
        if (editingBuffer.compositionStart != -1) {
            editingBuffer.compositionStart = -1;
            editingBuffer.compositionEnd = -1;
        }
        int iCoerceIn = RangesKt___RangesKt.coerceIn(this.start, 0, editingBuffer.getLength$ui_text());
        int iCoerceIn2 = RangesKt___RangesKt.coerceIn(this.end, 0, editingBuffer.getLength$ui_text());
        if (iCoerceIn != iCoerceIn2) {
            if (iCoerceIn < iCoerceIn2) {
                editingBuffer.setComposition$ui_text(iCoerceIn, iCoerceIn2);
            } else {
                editingBuffer.setComposition$ui_text(iCoerceIn2, iCoerceIn);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SetComposingRegionCommand)) {
            return false;
        }
        SetComposingRegionCommand setComposingRegionCommand = (SetComposingRegionCommand) obj;
        return this.start == setComposingRegionCommand.start && this.end == setComposingRegionCommand.end;
    }

    public final int getEnd() {
        return this.end;
    }

    public final int getStart() {
        return this.start;
    }

    public final int hashCode() {
        return (this.start * 31) + this.end;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.start);
        sb.append(", end=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.end, ')');
    }
}
