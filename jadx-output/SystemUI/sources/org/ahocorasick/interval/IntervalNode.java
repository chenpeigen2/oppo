package org.ahocorasick.interval;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IntervalNode {
    public final List intervals = new ArrayList();
    public final IntervalNode left;
    public final int point;
    public final IntervalNode right;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Direction {
        public static final /* synthetic */ Direction[] $VALUES;
        public static final Direction LEFT;
        public static final Direction RIGHT;

        static {
            Direction direction = new Direction("LEFT", 0);
            LEFT = direction;
            Direction direction2 = new Direction("RIGHT", 1);
            RIGHT = direction2;
            $VALUES = new Direction[]{direction, direction2};
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }
    }

    public IntervalNode(List list) {
        this.left = null;
        this.right = null;
        Iterator it = list.iterator();
        int i = -1;
        int i2 = -1;
        while (it.hasNext()) {
            Interval interval = (Interval) ((Intervalable) it.next());
            int start = interval.getStart();
            int end = interval.getEnd();
            i = (i == -1 || start < i) ? start : i;
            if (i2 == -1 || end > i2) {
                i2 = end;
            }
        }
        this.point = (i + i2) / 2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Interval interval2 = (Interval) ((Intervalable) it2.next());
            if (interval2.getEnd() < this.point) {
                arrayList.add(interval2);
            } else if (interval2.getStart() > this.point) {
                arrayList2.add(interval2);
            } else {
                this.intervals.add(interval2);
            }
        }
        if (arrayList.size() > 0) {
            this.left = new IntervalNode(arrayList);
        }
        if (arrayList2.size() > 0) {
            this.right = new IntervalNode(arrayList2);
        }
    }

    public static void addToOverlaps(Intervalable intervalable, List list, List list2) {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Intervalable intervalable2 = (Intervalable) it.next();
            if (!intervalable2.equals(intervalable)) {
                list.add(intervalable2);
            }
        }
    }

    public final List checkForOverlaps(Intervalable intervalable, Direction direction) {
        ArrayList arrayList = new ArrayList();
        for (Intervalable intervalable2 : this.intervals) {
            int iOrdinal = direction.ordinal();
            if (iOrdinal == 0) {
                Interval interval = (Interval) intervalable2;
                if (interval.getStart() <= ((Interval) intervalable).getEnd()) {
                    arrayList.add(interval);
                }
            } else if (iOrdinal == 1) {
                Interval interval2 = (Interval) intervalable2;
                if (interval2.getEnd() >= ((Interval) intervalable).getStart()) {
                    arrayList.add(interval2);
                }
            }
        }
        return arrayList;
    }

    public final List findOverlaps(Intervalable intervalable) {
        ArrayList arrayList = new ArrayList();
        Interval interval = (Interval) intervalable;
        int start = interval.getStart();
        IntervalNode intervalNode = this.right;
        int i = this.point;
        if (i < start) {
            addToOverlaps(interval, arrayList, intervalNode != null ? intervalNode.findOverlaps(interval) : Collections.EMPTY_LIST);
            addToOverlaps(interval, arrayList, checkForOverlaps(interval, Direction.RIGHT));
            return arrayList;
        }
        int end = interval.getEnd();
        IntervalNode intervalNode2 = this.left;
        if (i > end) {
            addToOverlaps(interval, arrayList, intervalNode2 != null ? intervalNode2.findOverlaps(interval) : Collections.EMPTY_LIST);
            addToOverlaps(interval, arrayList, checkForOverlaps(interval, Direction.LEFT));
            return arrayList;
        }
        addToOverlaps(interval, arrayList, this.intervals);
        addToOverlaps(interval, arrayList, intervalNode2 != null ? intervalNode2.findOverlaps(interval) : Collections.EMPTY_LIST);
        addToOverlaps(interval, arrayList, intervalNode != null ? intervalNode.findOverlaps(interval) : Collections.EMPTY_LIST);
        return arrayList;
    }
}
