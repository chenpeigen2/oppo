package androidx.compose.material3;

import androidx.compose.material3.internal.LayoutUtilKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ListItemKt$$ExternalSyntheticLambda33 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ Placeable f$4;
    public /* synthetic */ Placeable f$5;
    public /* synthetic */ Placeable f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ Placeable f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        int i2;
        int i3;
        int i4;
        Placeable placeable;
        Placeable.PlacementScope placementScope;
        int i5;
        Placeable placeable2;
        Placeable placeable3 = this.f$0;
        int i6 = this.f$1;
        boolean z = this.f$2;
        int iAlign = this.f$3;
        Placeable placeable4 = this.f$4;
        Placeable placeable5 = this.f$5;
        Placeable placeable6 = this.f$6;
        int i7 = this.f$7;
        Placeable placeable7 = this.f$8;
        int i8 = this.f$9;
        int i9 = this.f$10;
        Placeable.PlacementScope placementScope2 = (Placeable.PlacementScope) obj;
        if (placeable3 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope2, placeable3, i6, z ? iAlign : Alignment.Companion.getCenterVertically().align(placeable3.getHeight(), i7), 0.0f, 4, null);
        }
        int widthOrZero = LayoutUtilKt.getWidthOrZero(placeable3) + i6;
        int iAlign2 = z ? iAlign : Alignment.Companion.getCenterVertically().align(LayoutUtilKt.getHeightOrZero(placeable6) + LayoutUtilKt.getHeightOrZero(placeable5) + LayoutUtilKt.getHeightOrZero(placeable4), i7);
        if (placeable5 != null) {
            i3 = i9;
            i5 = i7;
            placeable = placeable7;
            i = iAlign2;
            i2 = i8;
            Placeable.PlacementScope.placeRelative$default(placementScope2, placeable5, widthOrZero, i, 0.0f, 4, null);
            i4 = widthOrZero;
            placementScope = placementScope2;
        } else {
            i = iAlign2;
            i2 = i8;
            i3 = i9;
            i4 = widthOrZero;
            placeable = placeable7;
            placementScope = placementScope2;
            i5 = i7;
        }
        int heightOrZero = LayoutUtilKt.getHeightOrZero(placeable5) + i;
        if (placeable4 != null) {
            int i10 = i4;
            placeable2 = placeable6;
            Placeable.PlacementScope placementScope3 = placementScope;
            Placeable.PlacementScope.placeRelative$default(placementScope3, placeable4, i10, heightOrZero, 0.0f, 4, null);
            placementScope = placementScope3;
            i4 = i10;
        } else {
            placeable2 = placeable6;
        }
        int heightOrZero2 = LayoutUtilKt.getHeightOrZero(placeable4) + heightOrZero;
        if (placeable2 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i4, heightOrZero2, 0.0f, 4, null);
        }
        if (placeable != null) {
            int width = (i2 - i3) - placeable.getWidth();
            if (!z) {
                iAlign = Alignment.Companion.getCenterVertically().align(placeable.getHeight(), i5);
            }
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, width, iAlign, 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }
}
