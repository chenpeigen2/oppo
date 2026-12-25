package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ScaffoldKt$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ Placeable f$1;
    public /* synthetic */ Placeable f$10;
    public /* synthetic */ Integer f$11;
    public /* synthetic */ Placeable f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ WindowInsets f$4;
    public /* synthetic */ SubcomposeMeasureScope f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ Placeable f$8;
    public /* synthetic */ FabPlacement f$9;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        Placeable placeable2 = this.f$1;
        Placeable placeable3 = this.f$2;
        int i = this.f$3;
        WindowInsets windowInsets = this.f$4;
        SubcomposeMeasureScope subcomposeMeasureScope = this.f$5;
        int i2 = this.f$6;
        int i3 = this.f$7;
        Placeable placeable4 = this.f$8;
        FabPlacement fabPlacement = this.f$9;
        Placeable placeable5 = this.f$10;
        Integer num = this.f$11;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        placementScope.place(placeable, 0, 0, 0.0f);
        placementScope.place(placeable2, 0, 0, 0.0f);
        placementScope.place(placeable3, ((windowInsets.getLeft(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection()) + (i - placeable3.getWidth())) - windowInsets.getRight(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection())) / 2, i2 - i3, 0.0f);
        placementScope.place(placeable4, 0, i2 - placeable4.getHeight(), 0.0f);
        if (fabPlacement != null) {
            int left = fabPlacement.getLeft();
            num.getClass();
            placementScope.place(placeable5, left, i2 - num.intValue(), 0.0f);
        }
        return Unit.INSTANCE;
    }
}
