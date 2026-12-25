package androidx.compose.foundation.shape;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Interpolatable;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class CornerBasedShape implements Shape, Interpolatable {
    private final CornerSize bottomEnd;
    private final CornerSize bottomStart;
    private final CornerSize topEnd;
    private final CornerSize topStart;

    public CornerBasedShape(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4) {
        this.topStart = cornerSize;
        this.topEnd = cornerSize2;
        this.bottomEnd = cornerSize3;
        this.bottomStart = cornerSize4;
    }

    public static /* synthetic */ CornerBasedShape copy$default(CornerBasedShape cornerBasedShape, CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4, int i) {
        if ((i & 1) != 0) {
            cornerSize = cornerBasedShape.topStart;
        }
        if ((i & 2) != 0) {
            cornerSize2 = cornerBasedShape.topEnd;
        }
        if ((i & 4) != 0) {
            cornerSize3 = cornerBasedShape.bottomEnd;
        }
        if ((i & 8) != 0) {
            cornerSize4 = cornerBasedShape.bottomStart;
        }
        return cornerBasedShape.copy(cornerSize, cornerSize2, cornerSize3, cornerSize4);
    }

    public final CornerBasedShape copy(CornerSize cornerSize) {
        return copy(cornerSize, cornerSize, cornerSize, cornerSize);
    }

    public abstract CornerBasedShape copy(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4);

    /* renamed from: createOutline-LjSzlW0, reason: not valid java name */
    public abstract Outline mo632createOutlineLjSzlW0(long j, float f, float f2, float f3, float f4, LayoutDirection layoutDirection);

    @Override // androidx.compose.ui.graphics.Shape
    /* renamed from: createOutline-Pq9zytI */
    public final Outline mo170createOutlinePq9zytI(long j, LayoutDirection layoutDirection, Density density) {
        float fMo633toPxTmRCtEA = this.topStart.mo633toPxTmRCtEA(j, density);
        float fMo633toPxTmRCtEA2 = this.topEnd.mo633toPxTmRCtEA(j, density);
        float fMo633toPxTmRCtEA3 = this.bottomEnd.mo633toPxTmRCtEA(j, density);
        float fMo633toPxTmRCtEA4 = this.bottomStart.mo633toPxTmRCtEA(j, density);
        float fM2873getMinDimensionimpl = Size.m2873getMinDimensionimpl(j);
        float f = fMo633toPxTmRCtEA + fMo633toPxTmRCtEA4;
        if (f > fM2873getMinDimensionimpl) {
            float f2 = fM2873getMinDimensionimpl / f;
            fMo633toPxTmRCtEA *= f2;
            fMo633toPxTmRCtEA4 *= f2;
        }
        float f3 = fMo633toPxTmRCtEA2 + fMo633toPxTmRCtEA3;
        if (f3 > fM2873getMinDimensionimpl) {
            float f4 = fM2873getMinDimensionimpl / f3;
            fMo633toPxTmRCtEA2 *= f4;
            fMo633toPxTmRCtEA3 *= f4;
        }
        if (!(fMo633toPxTmRCtEA >= 0.0f && fMo633toPxTmRCtEA2 >= 0.0f && fMo633toPxTmRCtEA3 >= 0.0f && fMo633toPxTmRCtEA4 >= 0.0f)) {
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("Corner size in Px can't be negative(topStart = ", fMo633toPxTmRCtEA, ", topEnd = ", fMo633toPxTmRCtEA2, ", bottomEnd = ");
            sbM.append(fMo633toPxTmRCtEA3);
            sbM.append(", bottomStart = ");
            sbM.append(fMo633toPxTmRCtEA4);
            sbM.append(")!");
            InlineClassHelperKt.throwIllegalArgumentException(sbM.toString());
        }
        return mo632createOutlineLjSzlW0(j, fMo633toPxTmRCtEA, fMo633toPxTmRCtEA2, fMo633toPxTmRCtEA3, fMo633toPxTmRCtEA4, layoutDirection);
    }

    public final CornerSize getBottomEnd() {
        return this.bottomEnd;
    }

    public final CornerSize getBottomStart() {
        return this.bottomStart;
    }

    public final CornerSize getTopEnd() {
        return this.topEnd;
    }

    public final CornerSize getTopStart() {
        return this.topStart;
    }

    @Override // androidx.compose.ui.graphics.Interpolatable
    public Object lerp(Object obj, float f) {
        return null;
    }
}
