package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ConsumedInsetsModifierNode extends InsetsConsumingModifierNode {
    private Function1 block;

    public ConsumedInsetsModifierNode(Function1 function1) {
        this.block = function1;
    }

    @Override // androidx.compose.foundation.layout.InsetsConsumingModifierNode
    public WindowInsets calculateInsets(WindowInsets windowInsets) {
        this.block.invoke(windowInsets);
        return windowInsets;
    }

    public final void update(Function1 function1) {
        if (function1 != this.block) {
            this.block = function1;
        }
    }
}
