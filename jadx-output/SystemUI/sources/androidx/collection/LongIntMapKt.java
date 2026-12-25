package androidx.collection;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LongIntMapKt {
    private static final MutableLongIntMap EmptyLongIntMap = new MutableLongIntMap(0);

    public static final LongIntMap buildLongIntMap(Function1 function1) {
        MutableLongIntMap mutableLongIntMap = new MutableLongIntMap();
        function1.invoke(mutableLongIntMap);
        return mutableLongIntMap;
    }

    public static final LongIntMap emptyLongIntMap() {
        return EmptyLongIntMap;
    }

    public static final LongIntMap longIntMapOf(long j, int i, long j2, int i2, long j3, int i3, long j4, int i4, long j5, int i5) {
        MutableLongIntMap mutableLongIntMap = new MutableLongIntMap();
        mutableLongIntMap.set(i, j);
        mutableLongIntMap.set(i2, j2);
        mutableLongIntMap.set(i3, j3);
        mutableLongIntMap.set(i4, j4);
        mutableLongIntMap.set(i5, j5);
        return mutableLongIntMap;
    }

    public static final MutableLongIntMap mutableLongIntMapOf(long j, int i, long j2, int i2, long j3, int i3, long j4, int i4, long j5, int i5) {
        MutableLongIntMap mutableLongIntMap = new MutableLongIntMap();
        mutableLongIntMap.set(i, j);
        mutableLongIntMap.set(i2, j2);
        mutableLongIntMap.set(i3, j3);
        mutableLongIntMap.set(i4, j4);
        mutableLongIntMap.set(i5, j5);
        return mutableLongIntMap;
    }

    public static final LongIntMap buildLongIntMap(int i, Function1 function1) {
        MutableLongIntMap mutableLongIntMap = new MutableLongIntMap(i);
        function1.invoke(mutableLongIntMap);
        return mutableLongIntMap;
    }

    public static final LongIntMap longIntMapOf(long j, int i) {
        MutableLongIntMap mutableLongIntMap = new MutableLongIntMap();
        mutableLongIntMap.set(i, j);
        return mutableLongIntMap;
    }

    public static final MutableLongIntMap mutableLongIntMapOf(long j, int i) {
        MutableLongIntMap mutableLongIntMap = new MutableLongIntMap();
        mutableLongIntMap.set(i, j);
        return mutableLongIntMap;
    }

    public static final LongIntMap longIntMapOf(long j, int i, long j2, int i2) {
        MutableLongIntMap mutableLongIntMap = new MutableLongIntMap();
        mutableLongIntMap.set(i, j);
        mutableLongIntMap.set(i2, j2);
        return mutableLongIntMap;
    }

    public static final MutableLongIntMap mutableLongIntMapOf(long j, int i, long j2, int i2) {
        MutableLongIntMap mutableLongIntMap = new MutableLongIntMap();
        mutableLongIntMap.set(i, j);
        mutableLongIntMap.set(i2, j2);
        return mutableLongIntMap;
    }

    public static final LongIntMap longIntMapOf(long j, int i, long j2, int i2, long j3, int i3) {
        MutableLongIntMap mutableLongIntMap = new MutableLongIntMap();
        mutableLongIntMap.set(i, j);
        mutableLongIntMap.set(i2, j2);
        mutableLongIntMap.set(i3, j3);
        return mutableLongIntMap;
    }

    public static final MutableLongIntMap mutableLongIntMapOf(long j, int i, long j2, int i2, long j3, int i3) {
        MutableLongIntMap mutableLongIntMap = new MutableLongIntMap();
        mutableLongIntMap.set(i, j);
        mutableLongIntMap.set(i2, j2);
        mutableLongIntMap.set(i3, j3);
        return mutableLongIntMap;
    }

    public static final LongIntMap longIntMapOf(long j, int i, long j2, int i2, long j3, int i3, long j4, int i4) {
        MutableLongIntMap mutableLongIntMap = new MutableLongIntMap();
        mutableLongIntMap.set(i, j);
        mutableLongIntMap.set(i2, j2);
        mutableLongIntMap.set(i3, j3);
        mutableLongIntMap.set(i4, j4);
        return mutableLongIntMap;
    }

    public static final MutableLongIntMap mutableLongIntMapOf(long j, int i, long j2, int i2, long j3, int i3, long j4, int i4) {
        MutableLongIntMap mutableLongIntMap = new MutableLongIntMap();
        mutableLongIntMap.set(i, j);
        mutableLongIntMap.set(i2, j2);
        mutableLongIntMap.set(i3, j3);
        mutableLongIntMap.set(i4, j4);
        return mutableLongIntMap;
    }

    public static final LongIntMap longIntMapOf() {
        return EmptyLongIntMap;
    }

    public static final MutableLongIntMap mutableLongIntMapOf() {
        return new MutableLongIntMap();
    }
}
