package androidx.collection;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ObjectIntMapKt {
    private static final MutableObjectIntMap EmptyObjectIntMap = new MutableObjectIntMap(0);

    public static final <K> ObjectIntMap buildObjectIntMap(Function1 function1) {
        MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap();
        function1.invoke(mutableObjectIntMap);
        return mutableObjectIntMap;
    }

    public static final <K> ObjectIntMap emptyObjectIntMap() {
        return EmptyObjectIntMap;
    }

    public static final <K> MutableObjectIntMap mutableObjectIntMapOf(K k, int i, K k2, int i2, K k3, int i3, K k4, int i4, K k5, int i5) {
        MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap();
        mutableObjectIntMap.set(i, k);
        mutableObjectIntMap.set(i2, k2);
        mutableObjectIntMap.set(i3, k3);
        mutableObjectIntMap.set(i4, k4);
        mutableObjectIntMap.set(i5, k5);
        return mutableObjectIntMap;
    }

    public static final <K> ObjectIntMap objectIntMap() {
        return EmptyObjectIntMap;
    }

    public static final <K> ObjectIntMap objectIntMapOf(K k, int i, K k2, int i2, K k3, int i3, K k4, int i4, K k5, int i5) {
        MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap();
        mutableObjectIntMap.set(i, k);
        mutableObjectIntMap.set(i2, k2);
        mutableObjectIntMap.set(i3, k3);
        mutableObjectIntMap.set(i4, k4);
        mutableObjectIntMap.set(i5, k5);
        return mutableObjectIntMap;
    }

    public static final <K> ObjectIntMap buildObjectIntMap(int i, Function1 function1) {
        MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap(i);
        function1.invoke(mutableObjectIntMap);
        return mutableObjectIntMap;
    }

    public static final <K> MutableObjectIntMap mutableObjectIntMapOf(K k, int i) {
        MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap();
        mutableObjectIntMap.set(i, k);
        return mutableObjectIntMap;
    }

    public static final <K> ObjectIntMap objectIntMapOf(K k, int i, K k2, int i2) {
        MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap();
        mutableObjectIntMap.set(i, k);
        mutableObjectIntMap.set(i2, k2);
        return mutableObjectIntMap;
    }

    public static final <K> MutableObjectIntMap mutableObjectIntMapOf(K k, int i, K k2, int i2) {
        MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap();
        mutableObjectIntMap.set(i, k);
        mutableObjectIntMap.set(i2, k2);
        return mutableObjectIntMap;
    }

    public static final <K> ObjectIntMap objectIntMapOf(K k, int i, K k2, int i2, K k3, int i3) {
        MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap();
        mutableObjectIntMap.set(i, k);
        mutableObjectIntMap.set(i2, k2);
        mutableObjectIntMap.set(i3, k3);
        return mutableObjectIntMap;
    }

    public static final <K> MutableObjectIntMap mutableObjectIntMapOf(K k, int i, K k2, int i2, K k3, int i3) {
        MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap();
        mutableObjectIntMap.set(i, k);
        mutableObjectIntMap.set(i2, k2);
        mutableObjectIntMap.set(i3, k3);
        return mutableObjectIntMap;
    }

    public static final <K> ObjectIntMap objectIntMapOf(K k, int i, K k2, int i2, K k3, int i3, K k4, int i4) {
        MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap();
        mutableObjectIntMap.set(i, k);
        mutableObjectIntMap.set(i2, k2);
        mutableObjectIntMap.set(i3, k3);
        mutableObjectIntMap.set(i4, k4);
        return mutableObjectIntMap;
    }

    public static final <K> MutableObjectIntMap mutableObjectIntMapOf(K k, int i, K k2, int i2, K k3, int i3, K k4, int i4) {
        MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap();
        mutableObjectIntMap.set(i, k);
        mutableObjectIntMap.set(i2, k2);
        mutableObjectIntMap.set(i3, k3);
        mutableObjectIntMap.set(i4, k4);
        return mutableObjectIntMap;
    }

    public static final <K> ObjectIntMap objectIntMapOf(K k, int i) {
        MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap();
        mutableObjectIntMap.set(i, k);
        return mutableObjectIntMap;
    }

    public static final <K> MutableObjectIntMap mutableObjectIntMapOf() {
        return new MutableObjectIntMap();
    }
}
