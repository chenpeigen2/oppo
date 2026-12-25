package androidx.compose.material3;

import androidx.compose.foundation.gestures.DraggableAnchorsConfig;
import androidx.compose.ui.unit.IntSize;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SheetDefaultsKt$$ExternalSyntheticLambda23 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ IntSize f$1;
    public /* synthetic */ SheetState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        IntSize intSize = this.f$1;
        SheetState sheetState = this.f$2;
        DraggableAnchorsConfig draggableAnchorsConfig = (DraggableAnchorsConfig) obj;
        draggableAnchorsConfig.at(SheetValue.Hidden, f);
        float f2 = f / 2.0f;
        if (((int) (intSize.packedValue & 4294967295L)) > f2 && !sheetState.getSkipPartiallyExpanded$material3()) {
            draggableAnchorsConfig.at(SheetValue.PartiallyExpanded, f2);
        }
        int i = (int) (intSize.packedValue & 4294967295L);
        if (i != 0) {
            draggableAnchorsConfig.at(SheetValue.Expanded, Math.max(0.0f, f - i));
        }
        return Unit.INSTANCE;
    }
}
