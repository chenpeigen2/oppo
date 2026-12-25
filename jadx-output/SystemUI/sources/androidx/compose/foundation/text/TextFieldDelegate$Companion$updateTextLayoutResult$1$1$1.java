package androidx.compose.foundation.text;

import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldDelegate$Companion$updateTextLayoutResult$1$1$1 implements Function1 {
    public /* synthetic */ LayoutCoordinates $innerTextFieldCoordinates;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float[] fArrM3105unboximpl = ((Matrix) obj).m3105unboximpl();
        LayoutCoordinates layoutCoordinates = this.$innerTextFieldCoordinates;
        if (layoutCoordinates.isAttached$1()) {
            LayoutCoordinatesKt.findRootCoordinates(layoutCoordinates).mo3835transformFromEL8BTi8(layoutCoordinates, fArrM3105unboximpl);
        }
        return Unit.INSTANCE;
    }
}
