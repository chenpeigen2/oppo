package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import java.lang.invoke.VarHandle;
import kotlin.ranges.IntRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NearestRangeKeyIndexMap implements LazyLayoutKeyIndexMap {
    private final Object[] keys;
    public final int keysStartIndex;
    private final ObjectIntMap map;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0046 A[LOOP:0: B:4:0x0023->B:10:0x0046, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049 A[EDGE_INSN: B:13:0x0049->B:11:0x0049 BREAK  A[LOOP:0: B:4:0x0023->B:10:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /* renamed from: $r8$lambda$Y-xBUaAl9t9bR8AssMQqolPTQaM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit m596$r8$lambda$YxBUaAl9t9bR8AssMQqolPTQaM(int r4, int r5, androidx.collection.MutableObjectIntMap r6, androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap r7, androidx.compose.foundation.lazy.layout.IntervalList.Interval r8) {
        /*
            java.lang.Object r0 = r8.getValue()
            androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent$Interval r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval) r0
            kotlin.jvm.functions.Function1 r0 = r0.getKey()
            int r1 = r8.getStartIndex()
            int r4 = java.lang.Math.max(r4, r1)
            int r1 = r8.getStartIndex()
            int r2 = r8.getSize()
            int r2 = r2 + r1
            int r2 = r2 + (-1)
            int r5 = java.lang.Math.min(r5, r2)
            if (r4 > r5) goto L49
        L23:
            if (r0 == 0) goto L35
            int r1 = r8.getStartIndex()
            int r1 = r4 - r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r1 = r0.invoke(r1)
            if (r1 != 0) goto L39
        L35:
            java.lang.Object r1 = androidx.compose.foundation.lazy.layout.Lazy_androidKt.getDefaultLazyLayoutKey(r4)
        L39:
            r6.set(r4, r1)
            java.lang.Object[] r2 = r7.keys
            int r3 = r7.keysStartIndex
            int r3 = r4 - r3
            r2[r3] = r1
            if (r4 == r5) goto L49
            int r4 = r4 + 1
            goto L23
        L49:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap.m596$r8$lambda$YxBUaAl9t9bR8AssMQqolPTQaM(int, int, androidx.collection.MutableObjectIntMap, androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap, androidx.compose.foundation.lazy.layout.IntervalList$Interval):kotlin.Unit");
    }

    public NearestRangeKeyIndexMap(IntRange intRange, LazyLayoutIntervalContent lazyLayoutIntervalContent) {
        IntervalList intervals = lazyLayoutIntervalContent.getIntervals();
        int first = intRange.getFirst();
        if (!(first >= 0)) {
            InlineClassHelperKt.throwIllegalStateException("negative nearestRange.first");
        }
        MutableIntervalList mutableIntervalList = (MutableIntervalList) intervals;
        int iMin = Math.min(intRange.getLast(), mutableIntervalList.getSize() - 1);
        if (iMin < first) {
            this.map = ObjectIntMapKt.emptyObjectIntMap();
            this.keys = new Object[0];
            this.keysStartIndex = 0;
            return;
        }
        int i = (iMin - first) + 1;
        this.keys = new Object[i];
        this.keysStartIndex = first;
        MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap(i);
        NearestRangeKeyIndexMap$$ExternalSyntheticLambda0 nearestRangeKeyIndexMap$$ExternalSyntheticLambda0 = new NearestRangeKeyIndexMap$$ExternalSyntheticLambda0();
        nearestRangeKeyIndexMap$$ExternalSyntheticLambda0.f$0 = first;
        nearestRangeKeyIndexMap$$ExternalSyntheticLambda0.f$1 = iMin;
        nearestRangeKeyIndexMap$$ExternalSyntheticLambda0.f$2 = mutableObjectIntMap;
        nearestRangeKeyIndexMap$$ExternalSyntheticLambda0.f$3 = this;
        VarHandle.storeStoreFence();
        mutableIntervalList.forEach(first, iMin, nearestRangeKeyIndexMap$$ExternalSyntheticLambda0);
        this.map = mutableObjectIntMap;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap
    public int getIndex(Object obj) {
        ObjectIntMap objectIntMap = this.map;
        int iFindKeyIndex = objectIntMap.findKeyIndex(obj);
        if (iFindKeyIndex >= 0) {
            return objectIntMap.values[iFindKeyIndex];
        }
        return -1;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap
    public Object getKey(int i) {
        Object[] objArr = this.keys;
        int i2 = i - this.keysStartIndex;
        if (i2 < 0 || i2 >= objArr.length) {
            return null;
        }
        return objArr[i2];
    }
}
