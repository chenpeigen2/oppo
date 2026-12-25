package androidx.compose.ui.layout;

import androidx.compose.ui.layout.Placeable;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VerticalRuler extends Ruler {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final VerticalRuler derived(Function2 function2) {
            return new VerticalRuler(function2);
        }

        public final VerticalRuler maxOf(final VerticalRuler... verticalRulerArr) {
            return derived(new Function2() { // from class: androidx.compose.ui.layout.VerticalRuler$Companion$maxOf$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Float.valueOf(RulerKt.access$mergeRulerValues((Placeable.PlacementScope) obj, true, verticalRulerArr, ((Number) obj2).floatValue()));
                }
            });
        }

        public final VerticalRuler minOf(final VerticalRuler... verticalRulerArr) {
            return derived(new Function2() { // from class: androidx.compose.ui.layout.VerticalRuler$Companion$minOf$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Float.valueOf(RulerKt.access$mergeRulerValues((Placeable.PlacementScope) obj, false, verticalRulerArr, ((Number) obj2).floatValue()));
                }
            });
        }
    }

    @Override // androidx.compose.ui.layout.Ruler
    public float calculateCoordinate$ui(float f, LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2) {
        float fMo3828getSizeYbymL2g = ((int) (layoutCoordinates.mo3828getSizeYbymL2g() & 4294967295L)) / 2.0f;
        return Float.intBitsToFloat((int) (layoutCoordinates2.mo3829localPositionOfR5De75A(layoutCoordinates, (Float.floatToRawIntBits(fMo3828getSizeYbymL2g) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)) >> 32));
    }
}
