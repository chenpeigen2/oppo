package com.android.systemui.util.kotlin;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SetChanges {
    private final Set<Object> added;
    private final Set<Object> removed;

    public SetChanges(Set<Object> set, Set<Object> set2) {
        this.removed = set;
        this.added = set2;
    }

    public final Set<Object> component1() {
        return this.removed;
    }

    public final Set<Object> component2() {
        return this.added;
    }

    public final SetChanges copy(Set<Object> set, Set<Object> set2) {
        return new SetChanges(set, set2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SetChanges)) {
            return false;
        }
        SetChanges setChanges = (SetChanges) obj;
        return Intrinsics.areEqual(this.removed, setChanges.removed) && Intrinsics.areEqual(this.added, setChanges.added);
    }

    public final Set<Object> getAdded() {
        return this.added;
    }

    public final Set<Object> getRemoved() {
        return this.removed;
    }

    public final int hashCode() {
        return this.added.hashCode() + (this.removed.hashCode() * 31);
    }

    public String toString() {
        return "SetChanges(removed=" + this.removed + ", added=" + this.added + ")";
    }
}
