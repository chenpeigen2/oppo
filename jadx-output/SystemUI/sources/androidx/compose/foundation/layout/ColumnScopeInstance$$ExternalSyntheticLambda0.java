package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.Measured;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ColumnScopeInstance$$ExternalSyntheticLambda0 implements AlignmentLineProviderBlock {
    public /* synthetic */ Function1 f$0;

    @Override // androidx.compose.foundation.layout.AlignmentLineProviderBlock
    public final int calculateAlignmentLinePosition(Measured measured) {
        return ((Number) this.f$0.invoke(measured)).intValue();
    }
}
