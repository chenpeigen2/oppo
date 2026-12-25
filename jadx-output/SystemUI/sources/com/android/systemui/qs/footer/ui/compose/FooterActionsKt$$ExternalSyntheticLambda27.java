package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda27 implements Function3 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ MutableIntState f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CoroutineScope coroutineScope = this.f$0;
        MutableIntState mutableIntState = this.f$1;
        MutableState mutableState = this.f$2;
        MeasureScope measureScope = (MeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        SnapshotMutableIntStateImpl snapshotMutableIntStateImpl = (SnapshotMutableIntStateImpl) mutableIntState;
        snapshotMutableIntStateImpl.setIntValue(Constraints.m4498getMaxWidthimpl(constraints.value));
        Animatable animatable = (Animatable) mutableState.getValue();
        if (animatable == null) {
            Animatable animatable2 = new Animatable(Integer.valueOf(snapshotMutableIntStateImpl.getIntValue()), VectorConvertersKt.getVectorConverter(IntCompanionObject.INSTANCE), null, null, 12);
            mutableState.setValue(animatable2);
            animatable = animatable2;
        }
        if (((Number) animatable.getTargetValue()).intValue() != snapshotMutableIntStateImpl.getIntValue()) {
            BuildersKt.launch$default(coroutineScope, null, null, new FooterActionsKt$animatedWidth$1$1$1(animatable, mutableIntState, null), 3);
        }
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(constraints.value, ((Number) animatable.getValue()).intValue(), ((Number) animatable.getValue()).intValue(), 0, 0, 12, null));
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(constraints.value);
        int height = placeableMo3825measureBRTryo0.getHeight();
        FooterActionsKt$$ExternalSyntheticLambda33 footerActionsKt$$ExternalSyntheticLambda33 = new FooterActionsKt$$ExternalSyntheticLambda33(1);
        footerActionsKt$$ExternalSyntheticLambda33.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl, height, null, footerActionsKt$$ExternalSyntheticLambda33, 4, null);
    }
}
