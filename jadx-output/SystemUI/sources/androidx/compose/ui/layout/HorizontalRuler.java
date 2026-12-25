package androidx.compose.ui.layout;

import androidx.compose.ui.layout.Placeable;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HorizontalRuler extends Ruler {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final HorizontalRuler derived(Function2 function2) {
            return new HorizontalRuler(function2);
        }

        public final HorizontalRuler maxOf(final HorizontalRuler... horizontalRulerArr) {
            return new HorizontalRuler(new Function2() { // from class: androidx.compose.ui.layout.HorizontalRuler$Companion$maxOf$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Float.valueOf(RulerKt.access$mergeRulerValues((Placeable.PlacementScope) obj, true, horizontalRulerArr, ((Number) obj2).floatValue()));
                }
            });
        }

        public final HorizontalRuler minOf(final HorizontalRuler... horizontalRulerArr) {
            return new HorizontalRuler(new Function2() { // from class: androidx.compose.ui.layout.HorizontalRuler$Companion$minOf$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Float.valueOf(RulerKt.access$mergeRulerValues((Placeable.PlacementScope) obj, false, horizontalRulerArr, ((Number) obj2).floatValue()));
                }
            });
        }
    }

    @Override // androidx.compose.ui.layout.Ruler
    public float calculateCoordinate$ui(float f, LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2) {
        return Float.intBitsToFloat((int) (layoutCoordinates2.mo3829localPositionOfR5De75A(layoutCoordinates, (Float.floatToRawIntBits(((int) (layoutCoordinates.mo3828getSizeYbymL2g() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L)) & 4294967295L));
    }
}
