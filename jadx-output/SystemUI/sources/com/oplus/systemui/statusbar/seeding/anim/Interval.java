package com.oplus.systemui.statusbar.seeding.anim;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class Interval {
    public final float end;
    public final float start;

    public Interval(float f, float f2) {
        this.start = f;
        this.end = f2;
    }

    public final Interval copy(float f, float f2) {
        return new Interval(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Interval)) {
            return false;
        }
        Interval interval = (Interval) obj;
        return Float.compare(this.start, interval.start) == 0 && Float.compare(this.end, interval.end) == 0;
    }

    public final float getEnd() {
        return this.end;
    }

    public final float getStart() {
        return this.start;
    }

    public final int hashCode() {
        return Float.hashCode(this.end) + (Float.hashCode(this.start) * 31);
    }

    public final boolean intersects(Interval interval) {
        return this.end >= interval.start && interval.end >= this.start;
    }

    public String toString() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m("Interval(start=", this.start, ", end=", this.end, ")");
    }
}
