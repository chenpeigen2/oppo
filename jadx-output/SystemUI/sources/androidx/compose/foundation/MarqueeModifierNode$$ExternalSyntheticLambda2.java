package androidx.compose.foundation;

import androidx.compose.ui.node.DelegatableNodeKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MarqueeModifierNode$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ MarqueeSpacing f$0;
    public /* synthetic */ MarqueeModifierNode f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MarqueeSpacing marqueeSpacing = this.f$0;
        MarqueeModifierNode marqueeModifierNode = this.f$1;
        return Integer.valueOf(marqueeSpacing.calculateSpacing(DelegatableNodeKt.requireDensity(marqueeModifierNode), marqueeModifierNode.getContentWidth(), marqueeModifierNode.getContainerWidth()));
    }
}
