package androidx.compose.foundation.text.input.internal;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.text.TextRangeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ChangeTracker implements TextFieldBuffer.ChangeList {
    private MutableVector _changes = new MutableVector(new Change[16], 0);
    private MutableVector _changesTemp = new MutableVector(new Change[16], 0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Change {
        public int originalEnd;
        public int originalStart;
        public int preEnd;
        public int preStart;

        public Change(int i, int i2, int i3, int i4) {
            this.preStart = i;
            this.preEnd = i2;
            this.originalStart = i3;
            this.originalEnd = i4;
        }

        public final Change copy(int i, int i2, int i3, int i4) {
            return new Change(i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Change)) {
                return false;
            }
            Change change = (Change) obj;
            return this.preStart == change.preStart && this.preEnd == change.preEnd && this.originalStart == change.originalStart && this.originalEnd == change.originalEnd;
        }

        public final int getOriginalEnd() {
            return this.originalEnd;
        }

        public final int getOriginalStart() {
            return this.originalStart;
        }

        public final int getPreEnd() {
            return this.preEnd;
        }

        public final int getPreStart() {
            return this.preStart;
        }

        public final int hashCode() {
            return Integer.hashCode(this.originalEnd) + MonoSpline$$ExternalSyntheticOutline0.m(this.originalStart, MonoSpline$$ExternalSyntheticOutline0.m(this.preEnd, Integer.hashCode(this.preStart) * 31, 31), 31);
        }

        public final void setOriginalEnd(int i) {
            this.originalEnd = i;
        }

        public final void setOriginalStart(int i) {
            this.originalStart = i;
        }

        public final void setPreEnd(int i) {
            this.preEnd = i;
        }

        public final void setPreStart(int i) {
            this.preStart = i;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Change(preStart=");
            sb.append(this.preStart);
            sb.append(", preEnd=");
            sb.append(this.preEnd);
            sb.append(", originalStart=");
            sb.append(this.originalStart);
            sb.append(", originalEnd=");
            return FloatList$$ExternalSyntheticOutline0.m(sb, this.originalEnd, ')');
        }
    }

    public ChangeTracker(ChangeTracker changeTracker) {
        MutableVector mutableVector;
        if (changeTracker == null || (mutableVector = changeTracker._changes) == null) {
            return;
        }
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i = 0; i < size; i++) {
            Change change = (Change) objArr[i];
            this._changes.add(new Change(change.getPreStart(), change.getPreEnd(), change.getOriginalStart(), change.getOriginalEnd()));
        }
    }

    public final void appendNewChange(Change change, int i, int i2, int i3) {
        int preEnd;
        if (this._changesTemp.getSize() == 0) {
            preEnd = 0;
        } else {
            Change change2 = (Change) this._changesTemp.last();
            preEnd = change2.getPreEnd() - change2.getOriginalEnd();
        }
        if (change == null) {
            int i4 = i - preEnd;
            change = new Change(i, i2 + i3, i4, (i2 - i) + i4);
        } else {
            if (change.getPreStart() > i) {
                change.setPreStart(i);
                change.setOriginalStart(i);
            }
            if (i2 > change.getPreEnd()) {
                int preEnd2 = change.getPreEnd() - change.getOriginalEnd();
                change.setPreEnd(i2);
                change.setOriginalEnd(i2 - preEnd2);
            }
            change.setPreEnd(change.getPreEnd() + i3);
        }
        this._changesTemp.add(change);
    }

    public final void clearChanges() {
        this._changes.clear();
    }

    @Override // androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList
    public int getChangeCount() {
        return this._changes.getSize();
    }

    /* renamed from: getOriginalRange--jx7JFs, reason: not valid java name */
    public final long m826getOriginalRangejx7JFs(int i) {
        Change change = (Change) this._changes.content[i];
        return TextRangeKt.TextRange(change.getOriginalStart(), change.getOriginalEnd());
    }

    /* renamed from: getRange--jx7JFs, reason: not valid java name */
    public final long m827getRangejx7JFs(int i) {
        Change change = (Change) this._changes.content[i];
        return TextRangeKt.TextRange(change.getPreStart(), change.getPreEnd());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChangeList(changes=[");
        MutableVector mutableVector = this._changes;
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i = 0; i < size; i++) {
            Change change = (Change) objArr[i];
            sb.append("(" + change.getOriginalStart() + ',' + change.getOriginalEnd() + ")->(" + change.getPreStart() + ',' + change.getPreEnd() + ')');
            if (i < getChangeCount() - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void trackChange(int r7, int r8, int r9) {
        /*
            r6 = this;
            if (r7 != r8) goto L5
            if (r9 != 0) goto L5
            return
        L5:
            int r0 = java.lang.Math.min(r7, r8)
            int r7 = java.lang.Math.max(r7, r8)
            int r8 = r7 - r0
            int r9 = r9 - r8
            r8 = 0
            r1 = 0
            r2 = r1
            r1 = r8
        L14:
            androidx.compose.runtime.collection.MutableVector r3 = r6._changes
            int r3 = r3.getSize()
            if (r8 >= r3) goto L88
            androidx.compose.runtime.collection.MutableVector r3 = r6._changes
            java.lang.Object[] r3 = r3.content
            r3 = r3[r8]
            androidx.compose.foundation.text.input.internal.ChangeTracker$Change r3 = (androidx.compose.foundation.text.input.internal.ChangeTracker.Change) r3
            int r4 = r3.getPreStart()
            if (r0 > r4) goto L2d
            if (r4 > r7) goto L2d
            goto L4f
        L2d:
            int r4 = r3.getPreEnd()
            if (r0 > r4) goto L36
            if (r4 > r7) goto L36
            goto L4f
        L36:
            int r4 = r3.getPreStart()
            int r5 = r3.getPreEnd()
            if (r0 > r5) goto L43
            if (r4 > r0) goto L43
            goto L4f
        L43:
            int r4 = r3.getPreStart()
            int r5 = r3.getPreEnd()
            if (r7 > r5) goto L64
            if (r4 > r7) goto L64
        L4f:
            if (r2 != 0) goto L53
            r2 = r3
            goto L61
        L53:
            int r4 = r3.getPreEnd()
            r2.setPreEnd(r4)
            int r3 = r3.getOriginalEnd()
            r2.setOriginalEnd(r3)
        L61:
            int r8 = r8 + 1
            goto L14
        L64:
            int r4 = r3.getPreStart()
            if (r4 <= r7) goto L70
            if (r1 != 0) goto L70
            r6.appendNewChange(r2, r0, r7, r9)
            r1 = 1
        L70:
            if (r1 == 0) goto L82
            int r4 = r3.getPreStart()
            int r4 = r4 + r9
            r3.setPreStart(r4)
            int r4 = r3.getPreEnd()
            int r4 = r4 + r9
            r3.setPreEnd(r4)
        L82:
            androidx.compose.runtime.collection.MutableVector r4 = r6._changesTemp
            r4.add(r3)
            goto L61
        L88:
            if (r1 != 0) goto L8d
            r6.appendNewChange(r2, r0, r7, r9)
        L8d:
            androidx.compose.runtime.collection.MutableVector r7 = r6._changes
            androidx.compose.runtime.collection.MutableVector r8 = r6._changesTemp
            r6._changes = r8
            r6._changesTemp = r7
            r7.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.ChangeTracker.trackChange(int, int, int):void");
    }
}
