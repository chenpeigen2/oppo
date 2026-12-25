package androidx.compose.foundation.pager;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.Placeable;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PagerMeasureKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ List f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        List list = this.f$1;
        PagerMeasureKt$$ExternalSyntheticLambda2 pagerMeasureKt$$ExternalSyntheticLambda2 = new PagerMeasureKt$$ExternalSyntheticLambda2();
        pagerMeasureKt$$ExternalSyntheticLambda2.f$0 = list;
        VarHandle.storeStoreFence();
        ((Placeable.PlacementScope) obj).withMotionFrameOfReferencePlacement(pagerMeasureKt$$ExternalSyntheticLambda2);
        mutableState.getValue();
        return Unit.INSTANCE;
    }
}
