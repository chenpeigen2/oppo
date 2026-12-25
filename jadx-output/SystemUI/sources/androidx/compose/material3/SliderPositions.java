package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliderPositions {
    private final MutableState activeRange$delegate;
    private final MutableState tickFractions$delegate;

    public SliderPositions(ClosedFloatingPointRange closedFloatingPointRange, float[] fArr) {
        this.activeRange$delegate = SnapshotStateKt.mutableStateOf(closedFloatingPointRange, SnapshotStateKt.structuralEqualityPolicy());
        this.tickFractions$delegate = SnapshotStateKt.mutableStateOf(fArr, SnapshotStateKt.structuralEqualityPolicy());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SliderPositions)) {
            return false;
        }
        SliderPositions sliderPositions = (SliderPositions) obj;
        return Intrinsics.areEqual(getActiveRange(), sliderPositions.getActiveRange()) && Arrays.equals(getTickFractions(), sliderPositions.getTickFractions());
    }

    public final ClosedFloatingPointRange getActiveRange() {
        return (ClosedFloatingPointRange) this.activeRange$delegate.getValue();
    }

    public final float[] getTickFractions() {
        return (float[]) this.tickFractions$delegate.getValue();
    }

    public final int hashCode() {
        return Arrays.hashCode(getTickFractions()) + (getActiveRange().hashCode() * 31);
    }

    public final void setActiveRange$material3(ClosedFloatingPointRange closedFloatingPointRange) {
        this.activeRange$delegate.setValue(closedFloatingPointRange);
    }

    public final void setTickFractions$material3(float[] fArr) {
        this.tickFractions$delegate.setValue(fArr);
    }
}
