package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNode;
import kotlin.Deprecated;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface OverscrollEffect {
    @Deprecated
    static /* synthetic */ void getEffectModifier$annotations() {
    }

    /* renamed from: applyToFling-BMRW4eQ */
    Object mo122applyToFlingBMRW4eQ(long j, Function2 function2, Continuation continuation);

    /* renamed from: applyToScroll-Rhakbz0 */
    long mo123applyToScrollRhakbz0(long j, int i, Function1 function1);

    default Modifier getEffectModifier() {
        return Modifier.Companion;
    }

    default DelegatableNode getNode() {
        return new OverscrollEffect$node$1();
    }

    boolean isInProgress();
}
