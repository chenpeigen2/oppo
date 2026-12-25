package com.oplus.systemui.plugins.qs.customize.view.viewholder.preview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.systemui.plugins.qs.CellCalculatorManager;
import com.oplus.systemui.plugins.qs.addtile.AddTileCalculator;
import com.oplus.systemui.plugins.qs.customize.view.tile.TextSizeConfig;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;
import com.oplusos.systemui.common.viewholder.GridData;
import com.oplusos.systemui.common.viewholder.GridViewHolder;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class BasePreviewViewHolder extends GridViewHolder {
    public static final Companion Companion = new Companion();
    private TextView labelTv;
    private Function1 tileClickListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int calculateCapsulePx(Context context, int i) {
            CellCalculatorManager.Companion companion = CellCalculatorManager.Companion;
            return (int) (AddTileCalculator.INSTANCE.getScale() * (((i - 1) * companion.lockDpi(context, R.dimen.qs_add_tile_item_preview_size)) + companion.lockDpi(context, R.dimen.qs_add_tile_item_preview_capsule_size)));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.viewholder.preview.BasePreviewViewHolder$onViewCreated$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ BasePreviewViewHolder this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_QS_ADD_TILE_CLICK)) {
                return;
            }
            BasePreviewViewHolder basePreviewViewHolder = this.this$0;
            Companion companion = BasePreviewViewHolder.Companion;
            GridData gridData = (GridData) basePreviewViewHolder.getData();
            if (gridData == null) {
                gridData = null;
            }
            if (gridData == null) {
                return;
            }
            if (!gridData.isEnabled) {
                this.this$0.itemView.announceForAccessibility(this.this$0.getContext().getString(R.string.oplus_qs_edit_tile_already_added, ((BasePreviewData) gridData.getData()).getLabel()));
            }
            Function1 tileClickListener = this.this$0.getTileClickListener();
            if (tileClickListener != null) {
                tileClickListener.invoke(gridData);
            }
        }
    }

    public BasePreviewViewHolder(Context context, int i, ViewGroup viewGroup, TileEditViewModel tileEditViewModel) {
        super(context, i, viewGroup, tileEditViewModel);
    }

    @Override // com.oplusos.systemui.common.viewholder.BaseViewHolder
    public void bindData(GridData gridData) {
        CharSequence text;
        StringBuilder sb;
        super.bindData((Object) gridData);
        Object data = gridData.getData();
        boolean z = gridData.isEnabled;
        CharSequence secondaryLabel = ((BasePreviewData) data).getSecondaryLabel();
        CharSequence label = ((BasePreviewData) gridData.getData()).getLabel();
        if (secondaryLabel != null && secondaryLabel.length() > 0) {
            TextView textView = this.labelTv;
            if (textView == null || textView.getLayoutDirection() != 1) {
                sb = new StringBuilder();
                sb.append((Object) label);
                sb.append("-");
                sb.append((Object) secondaryLabel);
            } else {
                sb = new StringBuilder();
                sb.append((Object) secondaryLabel);
                sb.append("-");
                sb.append((Object) label);
            }
            label = sb.toString();
        }
        TextView textView2 = this.labelTv;
        if (textView2 != null) {
            textView2.setText(label);
        }
        TextView textView3 = this.labelTv;
        if (textView3 != null) {
            textView3.setAlpha(z ? 1.0f : 0.4f);
        }
        TextView textView4 = this.labelTv;
        if (textView4 != null) {
            textView4.setEnabled(z);
        }
        boolean zIsAddDialogLowGaussianColor = QsColorUtil.isAddDialogLowGaussianColor(getContext());
        TextView textView5 = this.labelTv;
        if (zIsAddDialogLowGaussianColor) {
            if (textView5 != null) {
                textView5.setTextColor(getContext().getColorStateList(R.color.qs_add_tile_dialog_text_color));
            }
        } else if (textView5 != null) {
            textView5.setTextColor(getContext().getColorStateList(R.color.qs_add_tile_dialog_text_color_night));
        }
        View view = this.itemView;
        Context context = getContext();
        TextView textView6 = this.labelTv;
        if (textView6 == null || (text = textView6.getText()) == null) {
            text = "";
        }
        view.setContentDescription(context.getString(R.string.oplus_qs_content_description_add_tile, text, ""));
    }

    public final TextView getLabelTv() {
        return this.labelTv;
    }

    public final Function1 getTileClickListener() {
        return this.tileClickListener;
    }

    @Override // com.oplusos.systemui.common.viewholder.BaseViewHolder
    public void onViewCreated() {
        TextView textView = (TextView) this.itemView.findViewById(R.id.qs_preview_label);
        this.labelTv = textView;
        if (textView != null) {
            CellCalculatorManager.Companion companion = CellCalculatorManager.Companion;
            int iLockDpi = companion.lockDpi(getContext(), R.dimen.qs_add_tile_item_preview_label_margin_vertical);
            int iLockDpi2 = companion.lockDpi(getContext(), R.dimen.qs_add_tile_item_preview_label_margin_horizontal);
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMargins(iLockDpi2, iLockDpi, iLockDpi2, iLockDpi);
                textView.setLayoutParams(marginLayoutParams);
            }
            TextSizeConfig.Companion companion2 = TextSizeConfig.Companion;
            textView.setLineHeight(companion2.getInstance(getContext()).getPreviewConfig().getTextLineHeight());
            textView.setLineSpacing(0.0f, 1.0f);
            textView.setTextSize(0, companion2.getInstance(getContext()).getPreviewConfig().getTextSize());
        }
        View view = this.itemView;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        view.setOnClickListener(anonymousClass2);
    }

    public final void setLabelTv(TextView textView) {
        this.labelTv = textView;
    }

    public final void setTileClickListener(Function1 function1) {
        this.tileClickListener = function1;
    }
}
