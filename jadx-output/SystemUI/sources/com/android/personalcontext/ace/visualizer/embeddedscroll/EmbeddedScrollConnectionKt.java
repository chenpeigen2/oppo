package com.android.personalcontext.ace.visualizer.embeddedscroll;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Velocity;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class EmbeddedScrollConnectionKt {
    /* renamed from: clampToAxis-3MmeM6k, reason: not valid java name */
    public static final long m5299clampToAxis3MmeM6k(long j, LockedAxis lockedAxis) {
        int iOrdinal = lockedAxis.ordinal();
        if (iOrdinal == 0) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        if (iOrdinal == 1) {
            return Offset.m2829copydBAh8RU$default(2, 0.0f, 0.0f, j);
        }
        if (iOrdinal == 2) {
            return Offset.m2829copydBAh8RU$default(1, 0.0f, 0.0f, j);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0L;
    }

    /* renamed from: clampToAxis-sF-c-tU, reason: not valid java name */
    public static final long m5300clampToAxissFctU(long j, LockedAxis lockedAxis) {
        int iOrdinal = lockedAxis.ordinal();
        if (iOrdinal == 0) {
            return Velocity.Companion.m4609getZero9UxMQ8M();
        }
        if (iOrdinal == 1) {
            return Velocity.m4601copyOhffZ5M$default(2, 0.0f, 0.0f, j);
        }
        if (iOrdinal == 2) {
            return Velocity.m4601copyOhffZ5M$default(1, 0.0f, 0.0f, j);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.Modifier embeddedScroll(androidx.compose.ui.Modifier r8, int r9, kotlin.jvm.functions.Function1 r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.embeddedscroll.EmbeddedScrollConnectionKt.embeddedScroll(androidx.compose.ui.Modifier, int, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):androidx.compose.ui.Modifier");
    }

    /* renamed from: getPrimaryAxis-3MmeM6k, reason: not valid java name */
    public static final LockedAxis m5301getPrimaryAxis3MmeM6k(int i, long j) {
        boolean z = (i & 1) != 0;
        boolean z2 = (i & 2) != 0;
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        return (Math.abs(Float.intBitsToFloat(i2)) <= Math.abs(Float.intBitsToFloat(i3)) || !z) ? (Math.abs(Float.intBitsToFloat(i3)) <= Math.abs(Float.intBitsToFloat(i2)) || !z2) ? (Float.intBitsToFloat(i3) != 0.0f && z2) ? LockedAxis.Vertical : (Float.intBitsToFloat(i2) != 0.0f && z) ? LockedAxis.Horizontal : LockedAxis.Undecided : LockedAxis.Vertical : LockedAxis.Horizontal;
    }

    /* renamed from: isEmpty-k-4lQ0M, reason: not valid java name */
    public static final boolean m5302isEmptyk4lQ0M(long j) {
        return Float.intBitsToFloat((int) (j >> 32)) == 0.0f && Float.intBitsToFloat((int) (j & 4294967295L)) == 0.0f;
    }
}
