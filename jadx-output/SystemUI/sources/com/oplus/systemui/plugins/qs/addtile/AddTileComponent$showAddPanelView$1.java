package com.oplus.systemui.plugins.qs.addtile;

import android.view.View;
import com.oplus.systemui.plugins.qs.IComponentHostAbility;
import com.oplus.systemui.plugins.qs.OplusQSRootViewComponent;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AddTileComponent$showAddPanelView$1 implements View.OnClickListener {
    public /* synthetic */ AddTileComponent this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LogUtil.i$default(LogUtil.TAG_QS, "AddTileComponent", "addPanelContainer click", null, 8);
        IComponentHostAbility iComponentHostAbility = this.this$0.hostAbility;
        if (iComponentHostAbility != null) {
            ((OplusQSRootViewComponent) iComponentHostAbility).exitAddingMode(true);
        }
    }
}
