package androidx.compose.material3;

import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors;
import androidx.compose.foundation.gestures.DraggableAnchors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SheetDefaultsKt$$ExternalSyntheticLambda18 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SheetDefaultsKt$$ExternalSyntheticLambda18(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SheetValue sheetValue;
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                SheetState sheetState = (SheetState) obj3;
                float fM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(((Constraints) obj2).value);
                SheetDefaultsKt$$ExternalSyntheticLambda23 sheetDefaultsKt$$ExternalSyntheticLambda23 = new SheetDefaultsKt$$ExternalSyntheticLambda23();
                sheetDefaultsKt$$ExternalSyntheticLambda23.f$0 = fM4497getMaxHeightimpl;
                sheetDefaultsKt$$ExternalSyntheticLambda23.f$1 = (IntSize) obj;
                sheetDefaultsKt$$ExternalSyntheticLambda23.f$2 = sheetState;
                VarHandle.storeStoreFence();
                DraggableAnchors DraggableAnchors = AnchoredDraggableKt.DraggableAnchors(sheetDefaultsKt$$ExternalSyntheticLambda23);
                int iOrdinal = sheetState.getTargetValue().ordinal();
                if (iOrdinal == 0) {
                    sheetValue = SheetValue.Hidden;
                } else if (iOrdinal == 1) {
                    sheetValue = SheetValue.Expanded;
                    if (!((DefaultDraggableAnchors) DraggableAnchors).hasPositionFor(sheetValue)) {
                        sheetValue = SheetValue.Hidden;
                    }
                } else {
                    if (iOrdinal != 2) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    sheetValue = SheetValue.PartiallyExpanded;
                    DefaultDraggableAnchors defaultDraggableAnchors = (DefaultDraggableAnchors) DraggableAnchors;
                    if (!defaultDraggableAnchors.hasPositionFor(sheetValue)) {
                        sheetValue = SheetValue.Expanded;
                        if (!defaultDraggableAnchors.hasPositionFor(sheetValue)) {
                            sheetValue = SheetValue.Hidden;
                        }
                    }
                }
                return TuplesKt.to(DraggableAnchors, sheetValue);
            default:
                String str = (String) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(435848468, iIntValue, -1, "androidx.compose.material3.DragHandleWithTooltip.<anonymous>.<anonymous>.<anonymous> (SheetDefaults.kt:857)");
                    }
                    TextKt.m1734TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
        }
    }
}
