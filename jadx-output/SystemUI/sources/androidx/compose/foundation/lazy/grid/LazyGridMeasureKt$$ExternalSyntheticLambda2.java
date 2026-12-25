package androidx.compose.foundation.lazy.grid;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.Placeable;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyGridMeasureKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ boolean f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        List list = this.f$1;
        List list2 = this.f$2;
        boolean z = this.f$3;
        LazyGridMeasureKt$$ExternalSyntheticLambda3 lazyGridMeasureKt$$ExternalSyntheticLambda3 = new LazyGridMeasureKt$$ExternalSyntheticLambda3();
        lazyGridMeasureKt$$ExternalSyntheticLambda3.f$0 = list;
        lazyGridMeasureKt$$ExternalSyntheticLambda3.f$1 = list2;
        lazyGridMeasureKt$$ExternalSyntheticLambda3.f$2 = z;
        VarHandle.storeStoreFence();
        ((Placeable.PlacementScope) obj).withMotionFrameOfReferencePlacement(lazyGridMeasureKt$$ExternalSyntheticLambda3);
        mutableState.getValue();
        return Unit.INSTANCE;
    }
}
