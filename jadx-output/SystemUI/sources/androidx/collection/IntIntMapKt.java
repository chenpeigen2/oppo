package androidx.collection;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class IntIntMapKt {
    private static final MutableIntIntMap EmptyIntIntMap = new MutableIntIntMap(0);

    public static final IntIntMap buildIntIntMap(Function1 function1) {
        MutableIntIntMap mutableIntIntMap = new MutableIntIntMap();
        function1.invoke(mutableIntIntMap);
        return mutableIntIntMap;
    }

    public static final IntIntMap emptyIntIntMap() {
        return EmptyIntIntMap;
    }

    public static final IntIntMap intIntMapOf(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        MutableIntIntMap mutableIntIntMap = new MutableIntIntMap();
        mutableIntIntMap.set(i, i2);
        mutableIntIntMap.set(i3, i4);
        mutableIntIntMap.set(i5, i6);
        mutableIntIntMap.set(i7, i8);
        mutableIntIntMap.set(i9, i10);
        return mutableIntIntMap;
    }

    public static final MutableIntIntMap mutableIntIntMapOf(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        MutableIntIntMap mutableIntIntMap = new MutableIntIntMap();
        mutableIntIntMap.set(i, i2);
        mutableIntIntMap.set(i3, i4);
        mutableIntIntMap.set(i5, i6);
        mutableIntIntMap.set(i7, i8);
        mutableIntIntMap.set(i9, i10);
        return mutableIntIntMap;
    }

    public static final IntIntMap buildIntIntMap(int i, Function1 function1) {
        MutableIntIntMap mutableIntIntMap = new MutableIntIntMap(i);
        function1.invoke(mutableIntIntMap);
        return mutableIntIntMap;
    }

    public static final IntIntMap intIntMapOf(int i, int i2) {
        MutableIntIntMap mutableIntIntMap = new MutableIntIntMap();
        mutableIntIntMap.set(i, i2);
        return mutableIntIntMap;
    }

    public static final MutableIntIntMap mutableIntIntMapOf(int i, int i2) {
        MutableIntIntMap mutableIntIntMap = new MutableIntIntMap();
        mutableIntIntMap.set(i, i2);
        return mutableIntIntMap;
    }

    public static final IntIntMap intIntMapOf(int i, int i2, int i3, int i4) {
        MutableIntIntMap mutableIntIntMap = new MutableIntIntMap();
        mutableIntIntMap.set(i, i2);
        mutableIntIntMap.set(i3, i4);
        return mutableIntIntMap;
    }

    public static final MutableIntIntMap mutableIntIntMapOf(int i, int i2, int i3, int i4) {
        MutableIntIntMap mutableIntIntMap = new MutableIntIntMap();
        mutableIntIntMap.set(i, i2);
        mutableIntIntMap.set(i3, i4);
        return mutableIntIntMap;
    }

    public static final IntIntMap intIntMapOf(int i, int i2, int i3, int i4, int i5, int i6) {
        MutableIntIntMap mutableIntIntMap = new MutableIntIntMap();
        mutableIntIntMap.set(i, i2);
        mutableIntIntMap.set(i3, i4);
        mutableIntIntMap.set(i5, i6);
        return mutableIntIntMap;
    }

    public static final MutableIntIntMap mutableIntIntMapOf(int i, int i2, int i3, int i4, int i5, int i6) {
        MutableIntIntMap mutableIntIntMap = new MutableIntIntMap();
        mutableIntIntMap.set(i, i2);
        mutableIntIntMap.set(i3, i4);
        mutableIntIntMap.set(i5, i6);
        return mutableIntIntMap;
    }

    public static final IntIntMap intIntMapOf(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        MutableIntIntMap mutableIntIntMap = new MutableIntIntMap();
        mutableIntIntMap.set(i, i2);
        mutableIntIntMap.set(i3, i4);
        mutableIntIntMap.set(i5, i6);
        mutableIntIntMap.set(i7, i8);
        return mutableIntIntMap;
    }

    public static final MutableIntIntMap mutableIntIntMapOf(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        MutableIntIntMap mutableIntIntMap = new MutableIntIntMap();
        mutableIntIntMap.set(i, i2);
        mutableIntIntMap.set(i3, i4);
        mutableIntIntMap.set(i5, i6);
        mutableIntIntMap.set(i7, i8);
        return mutableIntIntMap;
    }

    public static final IntIntMap intIntMapOf() {
        return EmptyIntIntMap;
    }

    public static final MutableIntIntMap mutableIntIntMapOf() {
        return new MutableIntIntMap();
    }
}
