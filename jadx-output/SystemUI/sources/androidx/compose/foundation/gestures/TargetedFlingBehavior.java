package androidx.compose.foundation.gestures;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface TargetedFlingBehavior extends FlingBehavior {
    @Override // androidx.compose.foundation.gestures.FlingBehavior
    default Object performFling(ScrollScope scrollScope, float f, Continuation continuation) {
        return performFling(scrollScope, f, TargetedFlingBehaviorKt.NoOnReport, continuation);
    }

    Object performFling(ScrollScope scrollScope, float f, Function1 function1, Continuation continuation);
}
