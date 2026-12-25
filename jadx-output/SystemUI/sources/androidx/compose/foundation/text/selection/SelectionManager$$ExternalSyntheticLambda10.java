package androidx.compose.foundation.text.selection;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.jvm.functions.Function6;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SelectionManager$$ExternalSyntheticLambda10 implements Function6 {
    public /* synthetic */ SelectionManager f$0;

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        SelectionManager selectionManager = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj2;
        long jM991convertToContainerCoordinatesR5De75A = selectionManager.m991convertToContainerCoordinatesR5De75A(layoutCoordinates, ((Offset) obj3).packedValue);
        long jM991convertToContainerCoordinatesR5De75A2 = selectionManager.m991convertToContainerCoordinatesR5De75A(layoutCoordinates, ((Offset) obj4).packedValue);
        selectionManager.setInTouchMode(zBooleanValue);
        return Boolean.valueOf(selectionManager.m998updateSelectionqNKwrvQ$foundation(Offset.m2828boximpl(jM991convertToContainerCoordinatesR5De75A), jM991convertToContainerCoordinatesR5De75A2, ((Boolean) obj5).booleanValue(), (SelectionAdjustment) obj6));
    }
}
