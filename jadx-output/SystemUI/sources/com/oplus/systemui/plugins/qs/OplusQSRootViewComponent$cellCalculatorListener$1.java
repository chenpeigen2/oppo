package com.oplus.systemui.plugins.qs;

import android.content.res.Resources;
import com.oplus.systemui.plugins.qs.CellCalculatorManager;
import com.oplus.systemui.plugins.qs.OplusQSRootViewComponent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQSRootViewComponent$cellCalculatorListener$1 implements CellCalculatorManager.CellCalculatorListener {
    public /* synthetic */ OplusQSRootViewComponent this$0;

    @Override // com.oplus.systemui.plugins.qs.CellCalculatorManager.CellCalculatorListener
    public final void onCellSizeChange() throws Resources.NotFoundException {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.this$0;
        OplusQSRootViewComponent.Companion companion = OplusQSRootViewComponent.Companion;
        oplusQSRootViewComponent.updateResource("onCellSizeChange", false);
    }

    @Override // com.oplus.systemui.plugins.qs.CellCalculatorManager.CellCalculatorListener
    public final void onGridInfoChange(boolean z, boolean z2, boolean z3) throws Resources.NotFoundException {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.this$0;
        OplusQSRootViewComponent.Companion companion = OplusQSRootViewComponent.Companion;
        oplusQSRootViewComponent.updateResource("onGridInfoChange", false);
    }
}
