package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import java.lang.invoke.VarHandle;
import kotlin.ranges.ClosedFloatingPointRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ProgressSemanticsKt {
    public static final Modifier progressSemantics(Modifier modifier, float f, ClosedFloatingPointRange closedFloatingPointRange, int i) {
        ProgressSemanticsKt$$ExternalSyntheticLambda0 progressSemanticsKt$$ExternalSyntheticLambda0 = new ProgressSemanticsKt$$ExternalSyntheticLambda0();
        progressSemanticsKt$$ExternalSyntheticLambda0.f$0 = f;
        progressSemanticsKt$$ExternalSyntheticLambda0.f$1 = closedFloatingPointRange;
        progressSemanticsKt$$ExternalSyntheticLambda0.f$2 = i;
        VarHandle.storeStoreFence();
        return SemanticsModifierKt.semantics(modifier, true, progressSemanticsKt$$ExternalSyntheticLambda0);
    }

    public static final Modifier progressSemantics(Modifier modifier) {
        return SemanticsModifierKt.semantics(modifier, true, new ProgressSemanticsKt$$ExternalSyntheticLambda1());
    }
}
