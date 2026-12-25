package org.ahocorasick.interval;

import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class Interval implements Intervalable {
    public int end;
    public int start;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        if (!(obj instanceof Intervalable)) {
            return -1;
        }
        Interval interval = (Interval) ((Intervalable) obj);
        int start = this.start - interval.getStart();
        return start != 0 ? start : this.end - interval.getEnd();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Intervalable)) {
            return false;
        }
        Interval interval = (Interval) ((Intervalable) obj);
        return this.start == interval.getStart() && this.end == interval.getEnd();
    }

    @Override // org.ahocorasick.interval.Intervalable
    public int getEnd() {
        return this.end;
    }

    @Override // org.ahocorasick.interval.Intervalable
    public int getStart() {
        return this.start;
    }

    public final int hashCode() {
        return (this.end % 100) + (this.start % 100);
    }

    public final int size() {
        return (this.end - this.start) + 1;
    }

    public String toString() {
        return this.start + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + this.end;
    }
}
