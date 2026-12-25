package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BoxWithConstraintsKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Function3 f$1;

    public /* synthetic */ BoxWithConstraintsKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                MeasurePolicy measurePolicy = (MeasurePolicy) this.f$0;
                Function3 function3 = this.f$1;
                SubcomposeMeasureScope subcomposeMeasureScope = (SubcomposeMeasureScope) obj;
                Constraints constraints = (Constraints) obj2;
                BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = new BoxWithConstraintsScopeImpl(constraints.value, subcomposeMeasureScope);
                Unit unit = Unit.INSTANCE;
                BoxWithConstraintsKt$$ExternalSyntheticLambda0 boxWithConstraintsKt$$ExternalSyntheticLambda0 = new BoxWithConstraintsKt$$ExternalSyntheticLambda0(1 == true ? 1 : 0);
                boxWithConstraintsKt$$ExternalSyntheticLambda0.f$1 = function3;
                boxWithConstraintsKt$$ExternalSyntheticLambda0.f$0 = boxWithConstraintsScopeImpl;
                VarHandle.storeStoreFence();
                return measurePolicy.mo33measure3p2s80s(subcomposeMeasureScope, subcomposeMeasureScope.subcompose(unit, ComposableLambdaKt.composableLambdaInstance(-431986394, true, boxWithConstraintsKt$$ExternalSyntheticLambda0)), constraints.value);
            default:
                Function3 function32 = this.f$1;
                Object obj3 = (BoxWithConstraintsScopeImpl) this.f$0;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-431986394, iIntValue, -1, "androidx.compose.foundation.layout.BoxWithConstraints.<anonymous>.<anonymous>.<anonymous> (BoxWithConstraints.kt:66)");
                    }
                    function32.invoke(obj3, composer, 0);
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
