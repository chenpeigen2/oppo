package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TooltipKt$$ExternalSyntheticLambda12 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MutableState mutableState = this.f$0;
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
        switch (i) {
            case 0:
                mutableState.setValue(layoutCoordinates);
                break;
            default:
                mutableState.setValue(Offset.m2828boximpl(LayoutCoordinatesKt.positionOnScreen(layoutCoordinates)));
                break;
        }
        return Unit.INSTANCE;
    }
}
