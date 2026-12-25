package androidx.compose.ui.platform;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DerivedSize {
    public static final Companion Companion = new Companion();
    private static final DerivedSize Zero = new DerivedSize(IntSize.Companion.m4577getZeroYbymL2g(), DpSize.Companion.m4546getZeroMYxV2XQ());
    public final long dpSize;
    public final long pxSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: fromDpSize-itqla9I, reason: not valid java name */
        public final DerivedSize m4033fromDpSizeitqla9I(long j, Density density) {
            return new DerivedSize(IntSizeKt.m4580toIntSizeuvyYCjk(density.mo240toSizeXkaWNTQ(j)), j);
        }

        /* renamed from: fromPxSize-viCIZxY, reason: not valid java name */
        public final DerivedSize m4034fromPxSizeviCIZxY(long j, Density density) {
            return new DerivedSize(j, density.mo237toDpSizekrfVVM(IntSizeKt.m4581toSizeozmzZPI(j)));
        }

        public final DerivedSize getZero() {
            return DerivedSize.Zero;
        }
    }

    public DerivedSize(long j, long j2) {
        this.pxSize = j;
        this.dpSize = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DerivedSize) {
            DerivedSize derivedSize = (DerivedSize) obj;
            return IntSize.m4575equalsimpl0(this.pxSize, derivedSize.pxSize) && this.dpSize == derivedSize.dpSize;
        }
        return false;
    }

    /* renamed from: getDpSize-MYxV2XQ, reason: not valid java name */
    public final long m4031getDpSizeMYxV2XQ() {
        return this.dpSize;
    }

    /* renamed from: getPxSize-YbymL2g, reason: not valid java name */
    public final long m4032getPxSizeYbymL2g() {
        return this.pxSize;
    }

    public final int hashCode() {
        return Long.hashCode(this.dpSize) + (Long.hashCode(this.pxSize) * 31);
    }
}
