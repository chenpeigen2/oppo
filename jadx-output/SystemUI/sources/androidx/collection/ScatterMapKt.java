package androidx.collection;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ScatterMapKt {
    public static final long[] EmptyGroup = {-9187201950435737345L, -1};
    private static final MutableScatterMap EmptyScatterMap = new MutableScatterMap(0);

    public static final void convertMetadataForCleanup(long[] jArr, int i) {
        int i2 = (i + 7) >> 3;
        for (int i3 = 0; i3 < i2; i3++) {
            long j = jArr[i3] & (-9187201950435737472L);
            jArr[i3] = (-72340172838076674L) & ((~j) + (j >>> 7));
        }
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(jArr);
        int i4 = lastIndex - 1;
        jArr[i4] = (jArr[i4] & 72057594037927935L) | (-72057594037927936L);
        jArr[lastIndex] = jArr[0];
    }

    public static final <K, V> ScatterMap emptyScatterMap() {
        return EmptyScatterMap;
    }

    public static /* synthetic */ void getBitmaskLsb$annotations() {
    }

    public static /* synthetic */ void getBitmaskMsb$annotations() {
    }

    public static /* synthetic */ void getSentinel$annotations() {
    }

    public static final long group(long[] jArr, int i) {
        int i2 = i >> 3;
        int i3 = (i & 7) << 3;
        return (((-i3) >> 63) & (jArr[i2 + 1] << (64 - i3))) | (jArr[i2] >>> i3);
    }

    public static final int hash(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        return iHashCode ^ (iHashCode << 16);
    }

    public static final boolean isDeleted(long[] jArr, int i) {
        return ((jArr[i >> 3] >> ((i & 7) << 3)) & 255) == 254;
    }

    public static final boolean isEmpty(long[] jArr, int i) {
        return ((jArr[i >> 3] >> ((i & 7) << 3)) & 255) == 128;
    }

    public static final boolean isFull(long[] jArr, int i) {
        return ((jArr[i >> 3] >> ((i & 7) << 3)) & 255) < 128;
    }

    public static final int loadedCapacity(int i) {
        if (i == 7) {
            return 6;
        }
        return i - (i / 8);
    }

    public static final <K, V> MutableScatterMap mutableScatterMapOf(Pair<? extends K, ? extends V>... pairArr) {
        MutableScatterMap mutableScatterMap = new MutableScatterMap(pairArr.length);
        mutableScatterMap.putAll(pairArr);
        return mutableScatterMap;
    }

    public static final int nextCapacity(int i) {
        if (i == 0) {
            return 6;
        }
        return (i * 2) + 1;
    }

    public static final int normalizeCapacity(int i) {
        if (i > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i);
        }
        return 0;
    }

    public static final long readRawMetadata(long[] jArr, int i) {
        return (jArr[i >> 3] >> ((i & 7) << 3)) & 255;
    }

    public static final <K, V> MutableScatterMap toMutableScatterMap(Map<K, ? extends V> map) {
        MutableScatterMap mutableScatterMap = new MutableScatterMap(map.size());
        mutableScatterMap.putAll(map);
        return mutableScatterMap;
    }

    public static final <K, V> ScatterMap toScatterMap(Map<K, ? extends V> map) {
        return map.isEmpty() ? emptyScatterMap() : toMutableScatterMap(map);
    }

    public static final int unloadedCapacity(int i) {
        if (i == 7) {
            return 8;
        }
        return ListPopupWindow$$ExternalSyntheticOutline0.m(i, 1, 7, i);
    }

    public static final void writeMetadata(long[] jArr, int i, int i2, long j) {
        int i3 = i2 >> 3;
        int i4 = (i2 & 7) << 3;
        long j2 = (j << i4) | (jArr[i3] & (~(255 << i4)));
        jArr[i3] = j2;
        jArr[(((i2 - 7) & i) + (i & 7)) >> 3] = j2;
    }

    public static final void writeRawMetadata(long[] jArr, int i, long j) {
        int i2 = i >> 3;
        int i3 = (i & 7) << 3;
        jArr[i2] = (j << i3) | (jArr[i2] & (~(255 << i3)));
    }

    public static final <K, V> MutableScatterMap mutableScatterMapOf() {
        return new MutableScatterMap();
    }

    public static final <K, V> MutableScatterMap toMutableScatterMap(ScatterMap scatterMap) {
        MutableScatterMap mutableScatterMap = new MutableScatterMap(scatterMap.getSize());
        mutableScatterMap.putAll(scatterMap);
        return mutableScatterMap;
    }

    public static final <K, V> ScatterMap toScatterMap(ScatterMap scatterMap) {
        return scatterMap.isEmpty() ? emptyScatterMap() : toMutableScatterMap(scatterMap);
    }
}
