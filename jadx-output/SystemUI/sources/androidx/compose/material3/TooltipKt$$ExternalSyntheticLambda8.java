package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TooltipKt$$ExternalSyntheticLambda8 implements Function0 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i;
        MutableState mutableState = this.f$0;
        MutableState mutableState2 = this.f$1;
        if (mutableState.getValue() == null || mutableState2.getValue() == null) {
            i = 0;
        } else {
            Object value = mutableState.getValue();
            value.getClass();
            long jPositionOnScreen = LayoutCoordinatesKt.positionOnScreen((LayoutCoordinates) value);
            Object value2 = mutableState2.getValue();
            value2.getClass();
            long j = ((Offset) value2).packedValue;
            i = Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (jPositionOnScreen >> 32)) ? Float.intBitsToFloat((int) (j & 4294967295L)) < Float.intBitsToFloat((int) (jPositionOnScreen & 4294967295L)) ? 1 : 3 : Float.intBitsToFloat((int) (j & 4294967295L)) < Float.intBitsToFloat((int) (jPositionOnScreen & 4294967295L)) ? 2 : 4;
        }
        return Integer.valueOf(i);
    }
}
