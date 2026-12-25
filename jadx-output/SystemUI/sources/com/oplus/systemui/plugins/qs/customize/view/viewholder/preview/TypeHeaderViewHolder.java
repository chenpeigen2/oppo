package com.oplus.systemui.plugins.qs.customize.view.viewholder.preview;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplusos.systemui.common.viewholder.BaseViewHolder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TypeHeaderViewHolder extends BaseViewHolder {
    public TextView headerTv;

    public TypeHeaderViewHolder(Context context, ViewGroup viewGroup) {
        super(context, R.layout.oplus_qs_add_tile_panel_header, viewGroup, null);
    }

    @Override // com.oplusos.systemui.common.viewholder.BaseViewHolder
    public void bindData(String str) {
        super.bindData((Object) str);
        TextView textView = this.headerTv;
        if (textView == null) {
            textView = null;
        }
        textView.setText(str);
        boolean zIsAddDialogLowGaussianColor = QsColorUtil.isAddDialogLowGaussianColor(getContext());
        TextView textView2 = this.headerTv;
        if (zIsAddDialogLowGaussianColor) {
            (textView2 != null ? textView2 : null).setTextColor(getContext().getColorStateList(R.color.qs_add_tile_dialog_text_color));
        } else {
            (textView2 != null ? textView2 : null).setTextColor(getContext().getColorStateList(R.color.qs_add_tile_dialog_text_color_night));
        }
    }

    @Override // com.oplusos.systemui.common.viewholder.BaseViewHolder
    public final void onViewCreated() {
        this.headerTv = (TextView) this.itemView.requireViewById(R.id.add_tile_header);
    }
}
