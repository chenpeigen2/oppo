package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathOperation;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TooltipCaretShape implements Shape {
    private final Shape caretShape;
    private final Shape tooltipShape;
    private final MutableState transformationMatrix;
    private final Path tooltipPath = AndroidPath_androidKt.Path();
    private final Path combinedPath = AndroidPath_androidKt.Path();
    private final Path caretPath = AndroidPath_androidKt.Path();

    public TooltipCaretShape(MutableState mutableState, Shape shape, Shape shape2) {
        this.transformationMatrix = mutableState;
        this.tooltipShape = shape;
        this.caretShape = shape2;
    }

    @Override // androidx.compose.ui.graphics.Shape
    /* renamed from: createOutline-Pq9zytI */
    public Outline mo170createOutlinePq9zytI(long j, LayoutDirection layoutDirection, Density density) {
        ((AndroidPath) this.tooltipPath).reset();
        ((AndroidPath) this.combinedPath).reset();
        ((AndroidPath) this.caretPath).reset();
        Outline outlineMo170createOutlinePq9zytI = this.tooltipShape.mo170createOutlinePq9zytI(j, layoutDirection, density);
        Outline outlineMo170createOutlinePq9zytI2 = this.caretShape.mo170createOutlinePq9zytI(j, layoutDirection, density);
        if (outlineMo170createOutlinePq9zytI instanceof Outline.Generic) {
            this.tooltipPath.mo2923addPathUv8p0NA(((Outline.Generic) outlineMo170createOutlinePq9zytI).getPath(), Offset.Companion.m2843getZeroF1C5BW0());
        } else if (outlineMo170createOutlinePq9zytI instanceof Outline.Rounded) {
            this.tooltipPath.addRoundRect(((Outline.Rounded) outlineMo170createOutlinePq9zytI).getRoundRect(), Path.Direction.CounterClockwise);
        } else {
            if (!(outlineMo170createOutlinePq9zytI instanceof Outline.Rectangle)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            this.tooltipPath.addRect(((Outline.Rectangle) outlineMo170createOutlinePq9zytI).getRect(), Path.Direction.CounterClockwise);
        }
        if (outlineMo170createOutlinePq9zytI2 instanceof Outline.Generic) {
            this.caretPath.mo2923addPathUv8p0NA(((Outline.Generic) outlineMo170createOutlinePq9zytI2).getPath(), Offset.Companion.m2843getZeroF1C5BW0());
        } else if (outlineMo170createOutlinePq9zytI2 instanceof Outline.Rounded) {
            this.caretPath.addRoundRect(((Outline.Rounded) outlineMo170createOutlinePq9zytI2).getRoundRect(), Path.Direction.CounterClockwise);
        } else {
            if (!(outlineMo170createOutlinePq9zytI2 instanceof Outline.Rectangle)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            this.caretPath.addRect(((Outline.Rectangle) outlineMo170createOutlinePq9zytI2).getRect(), Path.Direction.CounterClockwise);
        }
        this.caretPath.mo2927transform58bKbWc(((Matrix) this.transformationMatrix.getValue()).m3105unboximpl());
        this.combinedPath.mo2925opN5in7k0(this.tooltipPath, this.caretPath, PathOperation.Companion.m3124getUnionb3I0S0c());
        return new Outline.Generic(this.combinedPath);
    }

    public final Path getCaretPath() {
        return this.caretPath;
    }

    public final Path getCombinedPath() {
        return this.combinedPath;
    }

    public final Path getTooltipPath() {
        return this.tooltipPath;
    }
}
