package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OngoingActivityChipKt$OngoingActivityChip$2$1 implements Function3 {
    public /* synthetic */ float $minWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.ui.compose.OngoingActivityChipKt$OngoingActivityChip$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function1 {
        public /* synthetic */ long $constraints;
        public /* synthetic */ float $minWidth;
        public /* synthetic */ Placeable $placeable;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
            if (Constraints.m4498getMaxWidthimpl(this.$constraints) >= placementScope.mo233roundToPx0680j_4(this.$minWidth)) {
                placementScope.place(this.$placeable, 0, 0, 0.0f);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MeasureScope measureScope = (MeasureScope) obj;
        long j = ((Constraints) obj3).value;
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(j);
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        float f = this.$minWidth;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$constraints = j;
        anonymousClass1.$minWidth = f;
        anonymousClass1.$placeable = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, anonymousClass1, 4, null);
    }
}
