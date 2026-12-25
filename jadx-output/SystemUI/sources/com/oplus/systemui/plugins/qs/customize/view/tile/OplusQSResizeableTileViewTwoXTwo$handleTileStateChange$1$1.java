package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.text.TextUtils;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.base.util.QsColorUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSResizeableTileViewTwoXTwo$handleTileStateChange$1$1 implements Runnable {
    public /* synthetic */ QSTile.State $newState;
    public /* synthetic */ QsLabelView $this_apply;
    public /* synthetic */ OplusQSResizeableTileViewTwoXTwo this$0;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = true;
        this.$this_apply.setEnabled(!this.$newState.disabledByPolicy);
        this.$this_apply.setSelected(!TextUtils.isEmpty(this.$newState.label));
        QsLabelView qsLabelView = this.$this_apply;
        QSTile.State state = this.$newState;
        qsLabelView.setContentDescription(state.toggleable ? state.dualLabelContentDescription : null);
        QsLabelView qsLabelView2 = this.$this_apply;
        int qsColorState = QsColorUtil.getQsColorState();
        int i = this.$newState.state;
        if (i != 0 && i != 101) {
            z = false;
        }
        qsLabelView2.updateColor(qsColorState, z, this.this$0.isEditMode);
    }
}
