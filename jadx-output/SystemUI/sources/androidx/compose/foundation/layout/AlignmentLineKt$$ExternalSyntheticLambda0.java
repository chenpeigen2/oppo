package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AlignmentLineKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ AlignmentLine f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ Placeable f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        AlignmentLine alignmentLine = this.f$0;
        float f = this.f$1;
        int height = this.f$2;
        int i2 = this.f$3;
        int i3 = this.f$4;
        Placeable placeable = this.f$5;
        int i4 = this.f$6;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        boolean z = alignmentLine instanceof HorizontalAlignmentLine;
        int width = z ? 0 : !Dp.m4515equalsimpl0(f, Dp.Companion.m4522getUnspecifiedD9Ej5fM()) ? height : (i2 - i3) - placeable.getWidth();
        if (z) {
            if (Dp.m4515equalsimpl0(f, Dp.Companion.m4522getUnspecifiedD9Ej5fM())) {
                height = (i4 - i3) - placeable.getHeight();
            }
            i = height;
        } else {
            i = 0;
        }
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, width, i, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
