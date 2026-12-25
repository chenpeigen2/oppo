package com.oplus.systemui.plugins.qs.customize.view.viewholder.preview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.android.systemui.R;
import com.oplus.systemui.plugins.qs.addtile.AddTileCalculator;
import com.oplus.systemui.plugins.qs.customize.view.viewholder.preview.BasePreviewViewHolder;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel;
import com.oplus.systemui.qs.base.tile.PressFeedbackHelper;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.viewholder.GridData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PreViewSeekBarViewHolder extends BasePreviewViewHolder {
    public View backgroundLayout;
    public ImageView icon;
    public ImageView seekBar;

    public PreViewSeekBarViewHolder(Context context, ViewGroup viewGroup, TileEditViewModel tileEditViewModel) {
        super(context, R.layout.oplus_qs_seek_bar_preview, viewGroup, tileEditViewModel);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.preview.BasePreviewViewHolder, com.oplusos.systemui.common.viewholder.BaseViewHolder
    public void bindData(GridData gridData) {
        super.bindData(gridData);
        ImageView imageView = this.icon;
        if (imageView == null) {
            imageView = null;
        }
        Object data = gridData.getData();
        boolean z = gridData.isEnabled;
        imageView.setImageDrawable(((SeekBarPreviewData) data).getDrawable());
        View view = this.backgroundLayout;
        if (view == null) {
            view = null;
        }
        view.setEnabled(z);
        View view2 = this.backgroundLayout;
        (view2 != null ? view2 : null).setAlpha(z ? 1.0f : 0.4f);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.preview.BasePreviewViewHolder, com.oplusos.systemui.common.viewholder.BaseViewHolder
    public final void onViewCreated() {
        SpanSize size;
        SpanSize size2;
        super.onViewCreated();
        View viewRequireViewById = this.itemView.requireViewById(R.id.qs_seek_bar_bg);
        ViewGroup.LayoutParams layoutParams = viewRequireViewById.getLayoutParams();
        BasePreviewViewHolder.Companion companion = BasePreviewViewHolder.Companion;
        Context context = viewRequireViewById.getContext();
        GridData gridData = (GridData) getData();
        layoutParams.width = companion.calculateCapsulePx(context, (gridData == null || (size2 = gridData.getSize()) == null) ? 1 : size2.getColSpan());
        Context context2 = viewRequireViewById.getContext();
        GridData gridData2 = (GridData) getData();
        layoutParams.height = companion.calculateCapsulePx(context2, (gridData2 == null || (size = gridData2.getSize()) == null) ? 2 : size.getRowSpan());
        viewRequireViewById.setLayoutParams(layoutParams);
        this.backgroundLayout = viewRequireViewById;
        PressFeedbackHelper.attachPressFeedback(this.itemView, viewRequireViewById);
        this.seekBar = (ImageView) this.itemView.requireViewById(R.id.qs_seek_bar);
        ImageView imageView = (ImageView) this.itemView.requireViewById(R.id.qs_seek_bar_icon);
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        float dimensionPixelSize = imageView.getContext().getResources().getDimensionPixelSize(R.dimen.qs_add_tile_item_seek_icon_size);
        AddTileCalculator addTileCalculator = AddTileCalculator.INSTANCE;
        layoutParams2.width = (int) (addTileCalculator.getScale() * dimensionPixelSize);
        layoutParams2.height = (int) (addTileCalculator.getScale() * imageView.getContext().getResources().getDimensionPixelSize(R.dimen.qs_add_tile_item_seek_icon_size));
        imageView.setLayoutParams(layoutParams2);
        this.icon = imageView;
        if (QsColorUtil.isAddDialogLowGaussianColor(getContext())) {
            ImageView imageView2 = this.icon;
            if (imageView2 == null) {
                imageView2 = null;
            }
            imageView2.setColorFilter(QsColorUtil.QS_ICON_SEP_ADD_DIALOG_LIGHT_LOW_COLOR);
            ImageView imageView3 = this.seekBar;
            (imageView3 != null ? imageView3 : null).setImageResource(R.drawable.oplus_qs_low_seek_bar_preview);
        }
    }
}
