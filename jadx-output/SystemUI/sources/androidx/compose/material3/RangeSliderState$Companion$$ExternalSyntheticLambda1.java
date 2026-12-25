package androidx.compose.material3;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatingPointRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class RangeSliderState$Companion$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ ClosedFloatingPointRange f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = (List) obj;
        return new RangeSliderState(((Float) list.get(0)).floatValue(), ((Float) list.get(1)).floatValue(), ((Integer) list.get(2)).intValue(), this.f$0, this.f$1);
    }
}
