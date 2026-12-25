package com.android.systemui.temporarydisplay.chipbar;

import android.view.View;
import com.android.systemui.temporarydisplay.chipbar.ChipbarEndItem;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ChipbarCoordinator$updateView$onClickListener$1 implements View.OnClickListener {
    public /* synthetic */ ChipbarInfo $newInfo;
    public /* synthetic */ ChipbarCoordinator this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.this$0.falsingManager.isFalseTap(1)) {
            return;
        }
        ((ChipbarEndItem.Button) this.$newInfo.getEndItem()).getOnClickListener().onClick(view);
    }
}
