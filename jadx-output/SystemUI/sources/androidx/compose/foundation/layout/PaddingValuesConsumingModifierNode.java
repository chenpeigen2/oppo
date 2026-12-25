package androidx.compose.foundation.layout;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PaddingValuesConsumingModifierNode extends InsetsConsumingModifierNode {
    private PaddingValues paddingValues;

    public PaddingValuesConsumingModifierNode(PaddingValues paddingValues) {
        this.paddingValues = paddingValues;
    }

    @Override // androidx.compose.foundation.layout.InsetsConsumingModifierNode
    public WindowInsets calculateInsets(WindowInsets windowInsets) {
        return WindowInsetsKt.add(windowInsets, WindowInsetsKt.asInsets(this.paddingValues));
    }

    public final void update(PaddingValues paddingValues) {
        if (Intrinsics.areEqual(paddingValues, this.paddingValues)) {
            return;
        }
        this.paddingValues = paddingValues;
        insetsInvalidated();
    }
}
