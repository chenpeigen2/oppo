package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import androidx.compose.material3.DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryFrame;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryGlyph;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.PathSpec;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BatteryMeasurePolicy implements MeasurePolicy {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class LayoutId {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Attribution extends LayoutId {
            private final BatteryGlyph wrapped;

            public Attribution(BatteryGlyph batteryGlyph) {
                this.wrapped = batteryGlyph;
            }

            public final BatteryGlyph component1() {
                return this.wrapped;
            }

            public final Attribution copy(BatteryGlyph batteryGlyph) {
                return new Attribution(batteryGlyph);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Attribution) && Intrinsics.areEqual(this.wrapped, ((Attribution) obj).wrapped);
            }

            public final BatteryGlyph getWrapped() {
                return this.wrapped;
            }

            public final int hashCode() {
                return this.wrapped.hashCode();
            }

            public String toString() {
                return "Attribution(wrapped=" + this.wrapped + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Cap extends LayoutId {
            public static final Cap INSTANCE = new Cap();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Cap);
            }

            public final int hashCode() {
                return 2140287660;
            }

            public String toString() {
                return "Cap";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Frame extends LayoutId {
            public static final Frame INSTANCE = new Frame();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Frame);
            }

            public final int hashCode() {
                return -469627449;
            }

            public String toString() {
                return "Frame";
            }
        }
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo33measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
        Placeable placeableMo3825measureBRTryo0;
        Measurable measurable;
        Placeable placeableMo3825measureBRTryo02;
        Measurable measurable2;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Measurable measurable3 = list.get(i2);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable3), LayoutId.Frame.INSTANCE)) {
                float fM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j) / 13.0f;
                PathSpec bodyPathSpec = BatteryFrame.INSTANCE.getBodyPathSpec();
                float f = bodyPathSpec.viewportWidth * fM4497getMaxHeightimpl;
                float f2 = bodyPathSpec.viewportHeight * fM4497getMaxHeightimpl;
                long jFloatToRawIntBits = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
                int i3 = (int) (jFloatToRawIntBits >> 32);
                int i4 = (int) (jFloatToRawIntBits & 4294967295L);
                Placeable placeableMo3825measureBRTryo03 = measurable3.mo3825measureBRTryo0(Constraints.m4490copyZbe2FdA(MathKt.roundToInt(Float.intBitsToFloat(i3)), MathKt.roundToInt(Float.intBitsToFloat(i3)), MathKt.roundToInt(Float.intBitsToFloat(i4)), MathKt.roundToInt(Float.intBitsToFloat(i4))));
                List<? extends Measurable> list2 = list;
                int size2 = list2.size();
                int i5 = 0;
                while (true) {
                    placeableMo3825measureBRTryo0 = null;
                    if (i5 >= size2) {
                        measurable = null;
                        break;
                    }
                    measurable = list.get(i5);
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), LayoutId.Cap.INSTANCE)) {
                        break;
                    }
                    i5++;
                }
                Measurable measurable4 = measurable;
                if (measurable4 != null) {
                    PathSpec capPathSpec = BatteryFrame.INSTANCE.getCapPathSpec();
                    float f3 = capPathSpec.viewportWidth * fM4497getMaxHeightimpl;
                    float f4 = capPathSpec.viewportHeight * fM4497getMaxHeightimpl;
                    long jFloatToRawIntBits2 = (Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
                    int iRoundToInt = MathKt.roundToInt(Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)));
                    int iRoundToInt2 = MathKt.roundToInt(Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)));
                    placeableMo3825measureBRTryo02 = measurable4.mo3825measureBRTryo0(Constraints.m4490copyZbe2FdA(iRoundToInt, iRoundToInt, iRoundToInt2, iRoundToInt2));
                } else {
                    placeableMo3825measureBRTryo02 = null;
                }
                int size3 = list2.size();
                while (true) {
                    if (i >= size3) {
                        measurable2 = null;
                        break;
                    }
                    measurable2 = list.get(i);
                    if (LayoutIdKt.getLayoutId(measurable2) instanceof LayoutId.Attribution) {
                        break;
                    }
                    i++;
                }
                Measurable measurable5 = measurable2;
                if (measurable5 != null) {
                    BatteryGlyph wrapped = ((LayoutId.Attribution) LayoutIdKt.getLayoutId(measurable5)).getWrapped();
                    float width = wrapped.getWidth() * fM4497getMaxHeightimpl;
                    float height = wrapped.getHeight() * fM4497getMaxHeightimpl;
                    long jFloatToRawIntBits3 = (Float.floatToRawIntBits(width) << 32) | (Float.floatToRawIntBits(height) & 4294967295L);
                    int iRoundToInt3 = MathKt.roundToInt(Float.intBitsToFloat((int) (jFloatToRawIntBits3 >> 32)));
                    int iRoundToInt4 = MathKt.roundToInt(Float.intBitsToFloat((int) (jFloatToRawIntBits3 & 4294967295L)));
                    placeableMo3825measureBRTryo0 = measurable5.mo3825measureBRTryo0(Constraints.m4490copyZbe2FdA(iRoundToInt3, iRoundToInt3, iRoundToInt4, iRoundToInt4));
                }
                int width2 = placeableMo3825measureBRTryo03.getWidth();
                if (placeableMo3825measureBRTryo0 != null) {
                    width2 += MathKt.roundToInt(placeableMo3825measureBRTryo0.getWidth() * 0.8d);
                } else if (placeableMo3825measureBRTryo02 != null) {
                    width2 += MathKt.roundToInt(fM4497getMaxHeightimpl) + placeableMo3825measureBRTryo02.getWidth();
                }
                int i6 = width2;
                int iRoundToInt5 = MathKt.roundToInt(Float.intBitsToFloat(i4));
                BatteryMeasurePolicy$$ExternalSyntheticLambda0 batteryMeasurePolicy$$ExternalSyntheticLambda0 = new BatteryMeasurePolicy$$ExternalSyntheticLambda0();
                batteryMeasurePolicy$$ExternalSyntheticLambda0.f$0 = measureScope;
                batteryMeasurePolicy$$ExternalSyntheticLambda0.f$1 = placeableMo3825measureBRTryo0;
                batteryMeasurePolicy$$ExternalSyntheticLambda0.f$2 = placeableMo3825measureBRTryo02;
                batteryMeasurePolicy$$ExternalSyntheticLambda0.f$3 = fM4497getMaxHeightimpl;
                batteryMeasurePolicy$$ExternalSyntheticLambda0.f$4 = placeableMo3825measureBRTryo03;
                batteryMeasurePolicy$$ExternalSyntheticLambda0.f$5 = this;
                VarHandle.storeStoreFence();
                return MeasureScope.layout$default(measureScope, i6, iRoundToInt5, null, batteryMeasurePolicy$$ExternalSyntheticLambda0, 4, null);
            }
        }
        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
    }
}
