package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda16 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        Object obj4 = this.f$0;
        switch (i) {
            case 0:
                FooterActionsViewModel footerActionsViewModel = (FooterActionsViewModel) obj4;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(889579894, iIntValue, -1, "com.android.systemui.qs.footer.ui.compose.FooterActionsWithAnimatedVisibility.<anonymous>.<anonymous>.<anonymous> (FooterActions.kt:137)");
                    }
                    FooterActionsKt.FooterActions(footerActionsViewModel, null, composer, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                MeasureScope measureScope = (MeasureScope) obj;
                Constraints constraints = (Constraints) obj3;
                int iRoundToInt = MathKt.roundToInt(((Number) ((Function0) obj4).invoke()).floatValue() * Constraints.m4497getMaxHeightimpl(constraints.value));
                Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(constraints.value, 0, 0, iRoundToInt, iRoundToInt, 3, null));
                long j = constraints.value;
                int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
                int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
                FooterActionsKt$$ExternalSyntheticLambda33 footerActionsKt$$ExternalSyntheticLambda33 = new FooterActionsKt$$ExternalSyntheticLambda33(0);
                footerActionsKt$$ExternalSyntheticLambda33.f$0 = placeableMo3825measureBRTryo0;
                VarHandle.storeStoreFence();
                return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl, iM4497getMaxHeightimpl, null, footerActionsKt$$ExternalSyntheticLambda33, 4, null);
        }
    }
}
