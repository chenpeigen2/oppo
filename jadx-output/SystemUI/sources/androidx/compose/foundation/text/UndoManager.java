package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.TextFieldValue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class UndoManager {
    public boolean forceNextSnapshot;
    private Long lastSnapshot;
    private Entry redoStack;
    public int storedCharacters;
    private Entry undoStack;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Entry {
        private Entry next;
        private TextFieldValue value;

        public Entry(Entry entry, TextFieldValue textFieldValue) {
            this.next = entry;
            this.value = textFieldValue;
        }

        public final Entry getNext() {
            return this.next;
        }

        public final TextFieldValue getValue() {
            return this.value;
        }

        public final void setNext(Entry entry) {
            this.next = entry;
        }

        public final void setValue(TextFieldValue textFieldValue) {
            this.value = textFieldValue;
        }
    }

    public final int getMaxStoredCharacters() {
        return 100000;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void makeSnapshot(androidx.compose.ui.text.input.TextFieldValue r4) {
        /*
            r3 = this;
            r0 = 0
            r3.forceNextSnapshot = r0
            androidx.compose.foundation.text.UndoManager$Entry r0 = r3.undoStack
            r1 = 0
            if (r0 == 0) goto Ld
            androidx.compose.ui.text.input.TextFieldValue r0 = r0.getValue()
            goto Le
        Ld:
            r0 = r1
        Le:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L16
            goto L7a
        L16:
            java.lang.String r0 = r4.getText()
            androidx.compose.foundation.text.UndoManager$Entry r2 = r3.undoStack
            if (r2 == 0) goto L29
            androidx.compose.ui.text.input.TextFieldValue r2 = r2.getValue()
            if (r2 == 0) goto L29
            java.lang.String r2 = r2.getText()
            goto L2a
        L29:
            r2 = r1
        L2a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            androidx.compose.foundation.text.UndoManager$Entry r2 = r3.undoStack
            if (r0 == 0) goto L38
            if (r2 == 0) goto L7a
            r2.setValue(r4)
            return
        L38:
            androidx.compose.foundation.text.UndoManager$Entry r0 = new androidx.compose.foundation.text.UndoManager$Entry
            r0.<init>(r2, r4)
            r3.undoStack = r0
            r3.redoStack = r1
            int r0 = r3.storedCharacters
            java.lang.String r4 = r4.getText()
            int r4 = r4.length()
            int r4 = r4 + r0
            r3.storedCharacters = r4
            r0 = 100000(0x186a0, float:1.4013E-40)
            if (r4 <= r0) goto L7a
            androidx.compose.foundation.text.UndoManager$Entry r3 = r3.undoStack
            if (r3 == 0) goto L5c
            androidx.compose.foundation.text.UndoManager$Entry r4 = r3.getNext()
            goto L5d
        L5c:
            r4 = r1
        L5d:
            if (r4 != 0) goto L60
            goto L7a
        L60:
            if (r3 == 0) goto L6d
            androidx.compose.foundation.text.UndoManager$Entry r4 = r3.getNext()
            if (r4 == 0) goto L6d
            androidx.compose.foundation.text.UndoManager$Entry r4 = r4.getNext()
            goto L6e
        L6d:
            r4 = r1
        L6e:
            if (r4 == 0) goto L75
            androidx.compose.foundation.text.UndoManager$Entry r3 = r3.getNext()
            goto L60
        L75:
            if (r3 == 0) goto L7a
            r3.setNext(r1)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.UndoManager.makeSnapshot(androidx.compose.ui.text.input.TextFieldValue):void");
    }

    public final TextFieldValue redo() {
        Entry entry = this.redoStack;
        if (entry == null) {
            return null;
        }
        this.redoStack = entry.getNext();
        this.undoStack = new Entry(this.undoStack, entry.getValue());
        this.storedCharacters = entry.getValue().getText().length() + this.storedCharacters;
        return entry.getValue();
    }

    public final void snapshotIfNeeded(TextFieldValue textFieldValue, long j) {
        if (!this.forceNextSnapshot) {
            Long l = this.lastSnapshot;
            if (j <= (l != null ? l.longValue() : 0L) + UndoManagerKt.getSNAPSHOTS_INTERVAL_MILLIS()) {
                return;
            }
        }
        this.lastSnapshot = Long.valueOf(j);
        makeSnapshot(textFieldValue);
    }

    public final TextFieldValue undo() {
        Entry next;
        Entry entry = this.undoStack;
        if (entry == null || (next = entry.getNext()) == null) {
            return null;
        }
        this.undoStack = next;
        this.storedCharacters -= entry.getValue().getText().length();
        this.redoStack = new Entry(this.redoStack, entry.getValue());
        return next.getValue();
    }
}
