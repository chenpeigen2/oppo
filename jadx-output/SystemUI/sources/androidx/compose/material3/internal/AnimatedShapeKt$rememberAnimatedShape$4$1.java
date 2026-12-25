package androidx.compose.material3.internal;

import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ShapeWithHorizontalCenterOptically;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt__RangesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnimatedShapeKt$rememberAnimatedShape$4$1 implements ShapeWithHorizontalCenterOptically {
    public /* synthetic */ AnimatedCornerBasedShapeState $state;
    public MutableState clampedRange$delegate;

    @Override // androidx.compose.material3.ShapeWithHorizontalCenterOptically, androidx.compose.ui.graphics.Shape
    /* renamed from: createOutline-Pq9zytI */
    public final Outline mo170createOutlinePq9zytI(long j, LayoutDirection layoutDirection, Density density) {
        AnimatedCornerBasedShapeState animatedCornerBasedShapeState = this.$state;
        animatedCornerBasedShapeState.m1916setSizeuvyYCjk(j);
        setClampedRange(RangesKt__RangesKt.rangeTo(0.0f, Float.intBitsToFloat((int) (4294967295L & j)) / 2.0f));
        return RoundedCornerShapeKt.RoundedCornerShape(((Number) RangesKt___RangesKt.coerceIn(Float.valueOf(animatedCornerBasedShapeState.m1918topStartTmRCtEA(animatedCornerBasedShapeState.size, animatedCornerBasedShapeState.density)), getClampedRange())).floatValue(), ((Number) RangesKt___RangesKt.coerceIn(Float.valueOf(animatedCornerBasedShapeState.m1917topEndTmRCtEA(animatedCornerBasedShapeState.size, animatedCornerBasedShapeState.density)), getClampedRange())).floatValue(), ((Number) RangesKt___RangesKt.coerceIn(Float.valueOf(animatedCornerBasedShapeState.m1913bottomEndTmRCtEA(animatedCornerBasedShapeState.size, animatedCornerBasedShapeState.density)), getClampedRange())).floatValue(), ((Number) RangesKt___RangesKt.coerceIn(Float.valueOf(animatedCornerBasedShapeState.m1914bottomStartTmRCtEA(animatedCornerBasedShapeState.size, animatedCornerBasedShapeState.density)), getClampedRange())).floatValue()).mo170createOutlinePq9zytI(j, layoutDirection, density);
    }

    public final ClosedFloatingPointRange getClampedRange() {
        return (ClosedFloatingPointRange) this.clampedRange$delegate.getValue();
    }

    public final void setClampedRange(ClosedFloatingPointRange closedFloatingPointRange) {
        this.clampedRange$delegate.setValue(closedFloatingPointRange);
    }
}
