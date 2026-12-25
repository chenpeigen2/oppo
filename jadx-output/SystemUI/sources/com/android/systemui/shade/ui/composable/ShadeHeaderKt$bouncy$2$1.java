package com.android.systemui.shade.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRectKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeHeaderKt$bouncy$2$1 implements Function1 {
    public /* synthetic */ Object $onBoundsChange;
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
                long jPositionInWindow = LayoutCoordinatesKt.positionInWindow(layoutCoordinates);
                ((Function1) this.$onBoundsChange).invoke(IntRectKt.m4571IntRectVbeCjmY((MathKt.roundToInt(Float.intBitsToFloat((int) (jPositionInWindow & 4294967295L))) & 4294967295L) | (MathKt.roundToInt(Float.intBitsToFloat((int) (jPositionInWindow >> 32))) << 32), layoutCoordinates.mo3828getSizeYbymL2g()));
                return Unit.INSTANCE;
            default:
                return IntOffset.m4547boximpl(MathKt.roundToInt(((Number) ((Animatable) this.$onBoundsChange).getValue()).floatValue()) & 4294967295L);
        }
    }
}
