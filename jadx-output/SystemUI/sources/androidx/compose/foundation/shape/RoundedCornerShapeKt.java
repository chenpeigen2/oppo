package androidx.compose.foundation.shape;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class RoundedCornerShapeKt {
    private static final RoundedCornerShape CircleShape = RoundedCornerShape(50);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.shape.RoundedCornerShapeKt$lerp$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements CornerSize {
        public /* synthetic */ CornerSize $a;
        public /* synthetic */ CornerSize $b;
        public /* synthetic */ float $t;

        @Override // androidx.compose.foundation.shape.CornerSize
        /* renamed from: toPx-TmRCtEA */
        public final float mo633toPxTmRCtEA(long j, Density density) {
            return MathHelpersKt.lerp(this.$a.mo633toPxTmRCtEA(j, density), this.$b.mo633toPxTmRCtEA(j, density), this.$t);
        }
    }

    public static final RoundedCornerShape RoundedCornerShape(float f, float f2, float f3, float f4) {
        return new RoundedCornerShape(CornerSizeKt.CornerSize(f), CornerSizeKt.CornerSize(f2), CornerSizeKt.CornerSize(f3), CornerSizeKt.CornerSize(f4));
    }

    /* renamed from: RoundedCornerShape-0680j_4, reason: not valid java name */
    public static final RoundedCornerShape m637RoundedCornerShape0680j_4(float f) {
        return RoundedCornerShape(CornerSizeKt.m634CornerSize0680j_4(f));
    }

    /* renamed from: RoundedCornerShape-a9UjIt4, reason: not valid java name */
    public static final RoundedCornerShape m638RoundedCornerShapea9UjIt4(float f, float f2, float f3, float f4) {
        return new RoundedCornerShape(CornerSizeKt.m634CornerSize0680j_4(f), CornerSizeKt.m634CornerSize0680j_4(f2), CornerSizeKt.m634CornerSize0680j_4(f3), CornerSizeKt.m634CornerSize0680j_4(f4));
    }

    /* renamed from: RoundedCornerShape-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ RoundedCornerShape m639RoundedCornerShapea9UjIt4$default(float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = Dp.m4514constructorimpl(0.0f);
        }
        if ((i & 2) != 0) {
            f2 = Dp.m4514constructorimpl(0.0f);
        }
        if ((i & 4) != 0) {
            f3 = Dp.m4514constructorimpl(0.0f);
        }
        if ((i & 8) != 0) {
            f4 = Dp.m4514constructorimpl(0.0f);
        }
        return m638RoundedCornerShapea9UjIt4(f, f2, f3, f4);
    }

    public static final RoundedCornerShape getCircleShape() {
        return CircleShape;
    }

    public static final RoundedCornerShape lerp(RoundedCornerShape roundedCornerShape, RoundedCornerShape roundedCornerShape2, float f) {
        return new RoundedCornerShape(lerp(roundedCornerShape.getTopStart(), roundedCornerShape2.getTopStart(), f), lerp(roundedCornerShape.getTopEnd(), roundedCornerShape2.getTopEnd(), f), lerp(roundedCornerShape.getBottomEnd(), roundedCornerShape2.getBottomEnd(), f), lerp(roundedCornerShape.getBottomStart(), roundedCornerShape2.getBottomStart(), f));
    }

    public static final RoundedCornerShape RoundedCornerShape(float f) {
        return RoundedCornerShape(CornerSizeKt.CornerSize(f));
    }

    public static final RoundedCornerShape RoundedCornerShape(int i) {
        return RoundedCornerShape(CornerSizeKt.CornerSize(i));
    }

    public static final RoundedCornerShape RoundedCornerShape(CornerSize cornerSize) {
        return new RoundedCornerShape(cornerSize, cornerSize, cornerSize, cornerSize);
    }

    public static final RoundedCornerShape RoundedCornerShape(int i, int i2, int i3, int i4) {
        return new RoundedCornerShape(CornerSizeKt.CornerSize(i), CornerSizeKt.CornerSize(i2), CornerSizeKt.CornerSize(i3), CornerSizeKt.CornerSize(i4));
    }

    public static final CornerSize lerp(CornerSize cornerSize, CornerSize cornerSize2, float f) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$a = cornerSize;
        anonymousClass1.$b = cornerSize2;
        anonymousClass1.$t = f;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
