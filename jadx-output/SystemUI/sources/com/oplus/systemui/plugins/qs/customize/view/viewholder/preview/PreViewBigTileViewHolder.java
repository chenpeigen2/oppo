package com.oplus.systemui.plugins.qs.customize.view.viewholder.preview;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.plugins.qs.addtile.AddTileCalculator;
import com.oplus.systemui.plugins.qs.customize.view.viewholder.preview.BasePreviewViewHolder;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel;
import com.oplus.systemui.plugins.qs.widget.OplusPreviewTileViewInfoProvider;
import com.oplus.systemui.qs.base.tile.PressFeedbackHelper;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.widget.QsViewBackgroundProxy;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.viewholder.GridData;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PreViewBigTileViewHolder extends BasePreviewViewHolder {
    public static final /* synthetic */ int $r8$clinit = 0;
    public ViewGroup backgroundLayout;
    private final Lazy bgViewBackgroundProxy$delegate;
    private final Lazy bgViewInfoProvider$delegate;
    public ImageView icon;
    public TextView labelInner;

    public PreViewBigTileViewHolder(Context context, ViewGroup viewGroup, TileEditViewModel tileEditViewModel) {
        super(context, R.layout.oplus_qs_tile_2x1_preview, viewGroup, tileEditViewModel);
        PreViewBigTileViewHolder$$ExternalSyntheticLambda0 preViewBigTileViewHolder$$ExternalSyntheticLambda0 = new PreViewBigTileViewHolder$$ExternalSyntheticLambda0(0);
        preViewBigTileViewHolder$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.bgViewInfoProvider$delegate = LazyKt__LazyJVMKt.lazy(preViewBigTileViewHolder$$ExternalSyntheticLambda0);
        PreViewBigTileViewHolder$$ExternalSyntheticLambda0 preViewBigTileViewHolder$$ExternalSyntheticLambda02 = new PreViewBigTileViewHolder$$ExternalSyntheticLambda0(1);
        preViewBigTileViewHolder$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.bgViewBackgroundProxy$delegate = LazyKt__LazyJVMKt.lazy(preViewBigTileViewHolder$$ExternalSyntheticLambda02);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QsViewBackgroundProxy getBgViewBackgroundProxy() {
        return (QsViewBackgroundProxy) this.bgViewBackgroundProxy$delegate.getValue();
    }

    private final OplusPreviewTileViewInfoProvider getBgViewInfoProvider() {
        return (OplusPreviewTileViewInfoProvider) this.bgViewInfoProvider$delegate.getValue();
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
        QSTile.Icon icon = ((TilePreviewData) data).getIcon();
        imageView.setImageDrawable(icon != null ? icon.getDrawable(getContext()) : null);
        TextView textView = this.labelInner;
        if (textView == null) {
            textView = null;
        }
        textView.setText(((TilePreviewData) gridData.getData()).getLabel());
        ViewGroup viewGroup = this.backgroundLayout;
        if (viewGroup == null) {
            viewGroup = null;
        }
        viewGroup.setEnabled(z);
        ViewGroup viewGroup2 = this.backgroundLayout;
        (viewGroup2 != null ? viewGroup2 : null).setAlpha(z ? 1.0f : 0.4f);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.preview.BasePreviewViewHolder, com.oplusos.systemui.common.viewholder.BaseViewHolder
    public final void onViewCreated() {
        SpanSize size;
        SpanSize size2;
        super.onViewCreated();
        ViewGroup viewGroup = (ViewGroup) this.itemView.requireViewById(R.id.qs_tile_bg);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        BasePreviewViewHolder.Companion companion = BasePreviewViewHolder.Companion;
        Context context = viewGroup.getContext();
        GridData gridData = (GridData) getData();
        layoutParams.width = companion.calculateCapsulePx(context, (gridData == null || (size2 = gridData.getSize()) == null) ? 2 : size2.getColSpan());
        Context context2 = viewGroup.getContext();
        GridData gridData2 = (GridData) getData();
        int i = 1;
        layoutParams.height = companion.calculateCapsulePx(context2, (gridData2 == null || (size = gridData2.getSize()) == null) ? 1 : size.getRowSpan());
        viewGroup.setLayoutParams(layoutParams);
        this.backgroundLayout = viewGroup;
        if (viewGroup == null) {
            viewGroup = null;
        }
        PressFeedbackHelper.attachPressFeedback(this.itemView, viewGroup);
        if (viewGroup.isAttachedToWindow()) {
            getBgViewBackgroundProxy().onBackgroundAttach();
        } else {
            PreViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnAttach$1 preViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnAttach$1 = new PreViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnAttach$1(0);
            preViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnAttach$1.$this_doOnAttach = viewGroup;
            preViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnAttach$1.this$0 = this;
            VarHandle.storeStoreFence();
            viewGroup.addOnAttachStateChangeListener(preViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnAttach$1);
        }
        if (viewGroup.isAttachedToWindow()) {
            PreViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnAttach$1 preViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnAttach$12 = new PreViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnAttach$1(i);
            preViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnAttach$12.$this_doOnAttach = viewGroup;
            preViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnAttach$12.this$0 = this;
            VarHandle.storeStoreFence();
            viewGroup.addOnAttachStateChangeListener(preViewBigTileViewHolder$onViewCreated$lambda$5$$inlined$doOnAttach$12);
        } else {
            getBgViewBackgroundProxy().onBackgroundDetach();
        }
        ImageView imageView = (ImageView) this.itemView.requireViewById(R.id.qs_tile_icon);
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        float dimensionPixelSize = imageView.getContext().getResources().getDimensionPixelSize(R.dimen.qs_add_tile_item_icon_size);
        AddTileCalculator addTileCalculator = AddTileCalculator.INSTANCE;
        layoutParams2.width = (int) (addTileCalculator.getScale() * dimensionPixelSize);
        layoutParams2.height = (int) (addTileCalculator.getScale() * imageView.getContext().getResources().getDimensionPixelSize(R.dimen.qs_add_tile_item_icon_size));
        imageView.setLayoutParams(layoutParams2);
        this.icon = imageView;
        if (imageView == null) {
            imageView = null;
        }
        imageView.setColorFilter(QsColorUtil.QS_ICON_INACTIVE_DARK_COLOR);
        this.labelInner = (TextView) this.itemView.requireViewById(R.id.qs_preview_label_inner);
        boolean zIsNightMode = OplusDarkModeUtil.isNightMode(getContext());
        if (!QsColorUtil.isAddDialogLowGaussianColor(getContext()) || zIsNightMode) {
            return;
        }
        ImageView imageView2 = this.icon;
        if (imageView2 == null) {
            imageView2 = null;
        }
        int i2 = QsColorUtil.QS_ICON_SEP_ADD_DIALOG_LIGHT_LOW_COLOR;
        imageView2.setColorFilter(i2);
        TextView textView = this.labelInner;
        (textView != null ? textView : null).setTextColor(i2);
    }
}
