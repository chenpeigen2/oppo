package com.coui.animatekit.progressive.internal;

import android.view.View;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ParticipantChanges {
    private final List<View> added;
    private final List<View> removed;

    /* JADX WARN: Multi-variable type inference failed */
    public ParticipantChanges(List<? extends View> list, List<? extends View> list2) {
        this.added = list;
        this.removed = list2;
    }

    public final List<View> component1() {
        return this.added;
    }

    public final List<View> component2() {
        return this.removed;
    }

    public final ParticipantChanges copy(List<? extends View> list, List<? extends View> list2) {
        return new ParticipantChanges(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParticipantChanges)) {
            return false;
        }
        ParticipantChanges participantChanges = (ParticipantChanges) obj;
        return Intrinsics.areEqual(this.added, participantChanges.added) && Intrinsics.areEqual(this.removed, participantChanges.removed);
    }

    public final List<View> getAdded() {
        return this.added;
    }

    public final boolean getChanged() {
        return (this.added.isEmpty() && this.removed.isEmpty()) ? false : true;
    }

    public final List<View> getRemoved() {
        return this.removed;
    }

    public final int hashCode() {
        return this.removed.hashCode() + (this.added.hashCode() * 31);
    }

    public String toString() {
        return "ParticipantChanges(added=" + this.added + ", removed=" + this.removed + ")";
    }
}
