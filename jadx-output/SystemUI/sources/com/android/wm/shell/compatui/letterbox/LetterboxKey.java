package com.android.wm.shell.compatui.letterbox;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LetterboxKey {
    private final int displayId;
    private final int taskId;

    public LetterboxKey(int i, int i2) {
        this.displayId = i;
        this.taskId = i2;
    }

    public static /* synthetic */ LetterboxKey copy$default(LetterboxKey letterboxKey, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = letterboxKey.displayId;
        }
        if ((i3 & 2) != 0) {
            i2 = letterboxKey.taskId;
        }
        return letterboxKey.copy(i, i2);
    }

    public final int component1() {
        return this.displayId;
    }

    public final int component2() {
        return this.taskId;
    }

    public final LetterboxKey copy(int i, int i2) {
        return new LetterboxKey(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LetterboxKey)) {
            return false;
        }
        LetterboxKey letterboxKey = (LetterboxKey) obj;
        return this.displayId == letterboxKey.displayId && this.taskId == letterboxKey.taskId;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public int hashCode() {
        return Integer.hashCode(this.taskId) + (Integer.hashCode(this.displayId) * 31);
    }

    public String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m("LetterboxKey(displayId=", this.displayId, this.taskId, ", taskId=", ")");
    }
}
