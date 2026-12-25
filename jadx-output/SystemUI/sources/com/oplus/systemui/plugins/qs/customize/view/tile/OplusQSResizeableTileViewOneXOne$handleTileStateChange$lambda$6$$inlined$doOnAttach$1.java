package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.text.TextUtils;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.base.util.QsColorUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQSResizeableTileViewOneXOne$handleTileStateChange$lambda$6$$inlined$doOnAttach$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ QSTile.State $newState$inlined;
    public /* synthetic */ QsLabelView $this_apply$inlined;
    public /* synthetic */ QsLabelView $this_doOnAttach;
    public /* synthetic */ OplusQSResizeableTileViewOneXOne this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.$this_doOnAttach.removeOnAttachStateChangeListener(this);
        boolean z = true;
        this.$this_apply$inlined.setEnabled(!this.$newState$inlined.disabledByPolicy);
        this.$this_apply$inlined.setSelected(false);
        this.$this_apply$inlined.getTextView().setSelected(!TextUtils.isEmpty(this.$newState$inlined.label));
        QsLabelView qsLabelView = this.$this_apply$inlined;
        QSTile.State state = this.$newState$inlined;
        qsLabelView.setContentDescription(state.toggleable ? state.dualLabelContentDescription : null);
        QsLabelView qsLabelView2 = this.$this_apply$inlined;
        qsLabelView2.setStateDescription(qsLabelView2.getResources().getString(this.$newState$inlined.state == 2 ? R.string.switch_bar_on : R.string.switch_bar_off));
        this.$this_apply$inlined.setEnableExpandIndicator(this.$newState$inlined.dualTarget && !this.this$0.isEditMode);
        CharSequence charSequence = this.$newState$inlined.importantLabel;
        this.$this_apply$inlined.updateText((charSequence == null || charSequence.length() == 0) ? this.$newState$inlined.label : this.$newState$inlined.importantLabel);
        QsLabelView qsLabelView3 = this.$this_apply$inlined;
        int qsColorState = QsColorUtil.getQsColorState();
        int i = this.$newState$inlined.state;
        if (i != 0 && i != 101) {
            z = false;
        }
        qsLabelView3.updateColor(qsColorState, z, this.this$0.isEditMode);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
