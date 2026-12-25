package androidx.compose.ui.node;

import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TouchBoundsExpansion {
    public static final Companion Companion = new Companion();
    public static final long None = Companion.pack$ui(0, 0, 0, 0, true);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final int access$unpack(Companion companion, long j, int i) {
            companion.getClass();
            return ((int) (j >> (i * 15))) & 32767;
        }

        public static long pack$ui(int i, int i2, int i3, int i4, boolean z) {
            return ((i2 & 32767) << 15) | (i & 32767) | ((i3 & 32767) << 30) | ((i4 & 32767) << 45) | (z ? Long.MIN_VALUE : 0L);
        }

        /* renamed from: getNone-RZrCHBk, reason: not valid java name */
        public final long m4004getNoneRZrCHBk() {
            return TouchBoundsExpansion.None;
        }
    }

    /* renamed from: computeLeft-impl$ui, reason: not valid java name */
    public static final int m4002computeLeftimpl$ui(long j, LayoutDirection layoutDirection) {
        return ((Long.MIN_VALUE & j) == 0 || layoutDirection == LayoutDirection.Ltr) ? Companion.access$unpack(Companion, j, 0) : Companion.access$unpack(Companion, j, 2);
    }

    /* renamed from: computeRight-impl$ui, reason: not valid java name */
    public static final int m4003computeRightimpl$ui(long j, LayoutDirection layoutDirection) {
        return ((Long.MIN_VALUE & j) == 0 || layoutDirection == LayoutDirection.Ltr) ? Companion.access$unpack(Companion, j, 2) : Companion.access$unpack(Companion, j, 0);
    }
}
