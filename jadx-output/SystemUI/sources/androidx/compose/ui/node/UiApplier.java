package androidx.compose.ui.node;

import androidx.compose.runtime.AbstractApplier;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class UiApplier extends AbstractApplier {
    public UiApplier(LayoutNode layoutNode) {
        super(layoutNode);
    }

    @Override // androidx.compose.runtime.AbstractApplier, androidx.compose.runtime.Applier
    public /* bridge */ /* synthetic */ void apply(Function2 function2, Object obj) {
        super.apply(function2, obj);
    }

    @Override // androidx.compose.runtime.Applier
    public void insertBottomUp(int i, LayoutNode layoutNode) {
        ((LayoutNode) getCurrent()).insertAt$ui(i, layoutNode);
    }

    @Override // androidx.compose.runtime.Applier
    public final void move(int i, int i2, int i3) {
        ((LayoutNode) getCurrent()).move$ui(i, i2, i3);
    }

    @Override // androidx.compose.runtime.AbstractApplier
    public final void onClear() {
        ((LayoutNode) getRoot()).removeAll$ui();
    }

    @Override // androidx.compose.runtime.Applier
    public final void onEndChanges() {
        Owner owner$ui = ((LayoutNode) getRoot()).getOwner$ui();
        if (owner$ui != null) {
            ((AndroidComposeView) owner$ui).onEndApplyChanges();
        }
    }

    @Override // androidx.compose.runtime.Applier
    public final void remove(int i, int i2) {
        ((LayoutNode) getCurrent()).removeAt$ui(i, i2);
    }

    @Override // androidx.compose.runtime.Applier
    public final void reuse() {
        ((LayoutNode) getCurrent()).onReuse();
    }

    @Override // androidx.compose.runtime.Applier
    public void insertTopDown(int i, LayoutNode layoutNode) {
    }
}
