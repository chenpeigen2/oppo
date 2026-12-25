package com.android.systemui.statusbar.layout;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BoundsPair {
    private final Rect end;
    private final Rect start;

    public BoundsPair(Rect rect, Rect rect2) {
        this.start = rect;
        this.end = rect2;
    }

    public final Rect component1() {
        return this.start;
    }

    public final Rect component2() {
        return this.end;
    }

    public final BoundsPair copy(Rect rect, Rect rect2) {
        return new BoundsPair(rect, rect2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoundsPair)) {
            return false;
        }
        BoundsPair boundsPair = (BoundsPair) obj;
        return Intrinsics.areEqual(this.start, boundsPair.start) && Intrinsics.areEqual(this.end, boundsPair.end);
    }

    public final Rect getEnd() {
        return this.end;
    }

    public final Rect getStart() {
        return this.start;
    }

    public final int hashCode() {
        return this.end.hashCode() + (this.start.hashCode() * 31);
    }

    public String toString() {
        return "BoundsPair(start=" + this.start + ", end=" + this.end + ")";
    }
}
