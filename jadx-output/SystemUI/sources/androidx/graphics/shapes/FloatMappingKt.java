package androidx.graphics.shapes;

import androidx.collection.FloatList;
import androidx.collection.internal.RuntimeHelpersKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FloatMappingKt {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float linearMap(androidx.collection.FloatList r7, androidx.collection.FloatList r8, float r9) {
        /*
            r0 = 0
            int r1 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r1 > 0) goto L85
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r1 > 0) goto L85
            r1 = 0
            int r2 = r7._size
            kotlin.ranges.IntRange r1 = kotlin.ranges.RangesKt___RangesKt.until(r1, r2)
            kotlin.collections.IntIterator r1 = r1.iterator()
        L16:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L7f
            int r2 = r1.nextInt()
            float r3 = r7.get(r2)
            int r4 = r2 + 1
            int r5 = r7._size
            int r5 = r4 % r5
            float r5 = r7.get(r5)
            int r6 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r6 < 0) goto L3b
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 > 0) goto L16
            int r3 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r3 > 0) goto L16
            goto L43
        L3b:
            int r3 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r3 >= 0) goto L43
            int r3 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r3 > 0) goto L16
        L43:
            int r0 = r7._size
            int r4 = r4 % r0
            float r0 = r7.get(r4)
            float r1 = r7.get(r2)
            float r0 = r0 - r1
            float r0 = androidx.graphics.shapes.Utils.positiveModulo(r0)
            float r1 = r8.get(r4)
            float r3 = r8.get(r2)
            float r1 = r1 - r3
            float r1 = androidx.graphics.shapes.Utils.positiveModulo(r1)
            r3 = 981668463(0x3a83126f, float:0.001)
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 >= 0) goto L6a
            r7 = 1056964608(0x3f000000, float:0.5)
            goto L74
        L6a:
            float r7 = r7.get(r2)
            float r9 = r9 - r7
            float r7 = androidx.graphics.shapes.Utils.positiveModulo(r9)
            float r7 = r7 / r0
        L74:
            float r8 = r8.get(r2)
            float r1 = r1 * r7
            float r1 = r1 + r8
            float r7 = androidx.graphics.shapes.Utils.positiveModulo(r1)
            return r7
        L7f:
            java.lang.String r7 = "Collection contains no element matching the predicate."
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m(r7)
            return r0
        L85:
            java.lang.String r7 = "Invalid progress: "
            java.lang.String r7 = androidx.core.view.insets.Protection$$ExternalSyntheticOutline0.m(r9, r7)
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.graphics.shapes.FloatMappingKt.linearMap(androidx.collection.FloatList, androidx.collection.FloatList, float):float");
    }

    public static final float progressDistance(float f, float f2) {
        float fAbs = Math.abs(f - f2);
        return Math.min(fAbs, 1.0f - fAbs);
    }

    public static final void validateProgress(FloatList floatList) {
        if (floatList._size == 0) {
            RuntimeHelpersKt.throwNoSuchElementException("FloatList is empty.");
        }
        float[] fArr = floatList.content;
        int i = floatList._size;
        float f = fArr[i - 1];
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            float f2 = floatList.get(i2);
            if (f2 < 0.0f || f2 >= 1.0f) {
                Path$$ExternalSyntheticBUOutline0.m((Object) FloatList.joinToString$default(floatList, null, null, null, 0, 31), "FloatMapping - Progress outside of range: ");
                return;
            }
            if (progressDistance(f2, f) <= 1.0E-4f) {
                Path$$ExternalSyntheticBUOutline0.m((Object) FloatList.joinToString$default(floatList, null, null, null, 0, 31), "FloatMapping - Progress repeats a value: ");
                return;
            } else if (f2 < f && (i3 = i3 + 1) > 1) {
                Path$$ExternalSyntheticBUOutline0.m((Object) FloatList.joinToString$default(floatList, null, null, null, 0, 31), "FloatMapping - Progress wraps more than once: ");
                return;
            } else {
                i2++;
                f = f2;
                floatList = floatList;
            }
        }
    }
}
