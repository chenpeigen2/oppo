package com.oplus.systemui.qs.customize;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSIconView;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.base.customizer.IQSCustomizer$EditType;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.res.StdQSResPool;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.tileimpl.OplusQSTileViewImpl;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCustomizeTileViewImpl extends OplusQSTileViewImpl {
    private QSDrawableBuilder bgDrawableConfig;
    private ColorStateList colorLabelHighLight;
    public boolean darkMode;
    private IQSCustomizer$EditType editType;
    private ViewStub secondLineStub;
    public boolean showAppLabel;

    public OplusCustomizeTileViewImpl(Context context, QSIconView qSIconView) {
        ColorStateList colorStateList;
        super(context, qSIconView, false);
        this.colorLabelHighLight = context.getColorStateList(R.color.coui_color_primary_neutral);
        this.editType = IQSCustomizer$EditType.TOP;
        this.mIsCustomizer = true;
        View iconView = getIcon().getIconView();
        ImageView imageView = iconView instanceof ImageView ? (ImageView) iconView : null;
        if (imageView != null) {
            imageView.setImageTintList(this.colorLabelHighLight);
        }
        this.darkMode = OplusDarkModeUtil.isNightMode(context);
        if (BaseQSResPool.isFluidGlassEnable(context)) {
            colorStateList = context.getColorStateList(android.R.color.white);
            colorStateList.getClass();
        } else {
            colorStateList = context.getColorStateList(R.color.coui_color_primary_neutral);
            colorStateList.getClass();
        }
        this.colorLabelHighLight = colorStateList;
    }

    @Override // com.oplus.systemui.qs.tileimpl.OplusQSTileViewImpl
    public void addPadLockView(Context context) {
    }

    @Override // com.oplus.systemui.qs.base.tile.OplusQSTileBaseView
    public final boolean animationsEnabled() {
        return false;
    }

    @Override // com.oplus.systemui.qs.tileimpl.OplusQSTileViewImpl
    public final void createLabel() {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(R.layout.status_bar_qs_customizer_tile_label, (ViewGroup) this, false);
        this.mLabelContainer = viewGroup;
        viewGroup.setClipChildren(false);
        this.mLabelContainer.setClipToPadding(false);
        this.mLabel = (TextView) this.mLabelContainer.findViewById(R.id.tile_label);
        this.secondLineStub = (ViewStub) this.mLabelContainer.findViewById(R.id.app_label_stub);
    }

    public final TextView getAppLabel() {
        return this.mSecondLine;
    }

    @Override // com.oplus.systemui.qs.tileimpl.OplusQSTileViewImpl, com.oplus.systemui.qs.base.tile.OplusQSTileBaseView
    public void handleStateChanged(QSTile.State state) {
        String str;
        ColorStateList colorStateList;
        super.handleStateChanged(state);
        if (this.mIsHighLightForCustomizer && ScrimUtil.isLowGaussianLevel(getContext(), false)) {
            if (BaseQSResPool.isFluidGlassEnable(getContext())) {
                colorStateList = getContext().getColorStateList(android.R.color.white);
                colorStateList.getClass();
            } else {
                colorStateList = getContext().getColorStateList(R.color.coui_color_primary_neutral);
                colorStateList.getClass();
            }
            this.colorLabelHighLight = colorStateList;
            this.mLabel.setTextColor(colorStateList);
        } else {
            boolean zIsTextNeedUseLightColorWhenLight = QsColorUtil.isTextNeedUseLightColorWhenLight(((LinearLayout) this).mContext, QsColorUtil.getQsColorState());
            TextView textView = this.mLabel;
            if (zIsTextNeedUseLightColorWhenLight) {
                if (textView != null) {
                    QsColorUtil.compareAndUpdateTextColor(textView, getContext().getColorStateList(android.R.color.white));
                }
                TextView textView2 = this.mSecondLine;
                if (textView2 != null) {
                    QsColorUtil.compareAndUpdateTextColor(textView2, getContext().getColorStateList(android.R.color.white));
                }
            } else {
                if (textView != null) {
                    QsColorUtil.compareAndUpdateTextColor(textView, getContext().getColorStateList(R.color.coui_color_primary_neutral));
                }
                TextView textView3 = this.mSecondLine;
                if (textView3 != null) {
                    QsColorUtil.compareAndUpdateTextColor(textView3, getContext().getColorStateList(R.color.coui_color_primary_neutral));
                }
            }
        }
        TextView textView4 = this.mSecondLine;
        if (textView4 != null) {
            textView4.setSelected(this.showAppLabel);
            if (TextUtils.isEmpty(state.secondaryLabel)) {
                return;
            }
            if (isLayoutRtl()) {
                str = ((Object) state.secondaryLabel) + " - " + ((Object) state.label);
            } else {
                str = ((Object) state.label) + " - " + ((Object) state.secondaryLabel);
            }
            this.mLabel.setText(str);
            this.mSecondLine.setVisibility(8);
        }
    }

    @Override // android.view.View
    public final boolean isLongClickable() {
        return false;
    }

    @Override // com.oplus.systemui.qs.base.tile.OplusQSTileBaseView, com.android.systemui.plugins.qs.QSTileView
    public void onDrawableUpdate(List<SpanSize> list, boolean z) {
        this.mBgDrawable.setPathProvider((CornerOutlineProvider) (this.mIsHighLightForCustomizer ? StdQSResPool.highLightTileOutline : StdQSResPool.tileOutline).getValue());
    }

    @Override // com.oplus.systemui.qs.base.tile.OplusQSTileBaseView, com.android.systemui.plugins.qs.QSTileView
    public void onOutlineUpdate(List<SpanSize> list) {
        QSDrawableBuilder qSDrawableBuilder = this.mIsHighLightForCustomizer ? (QSDrawableBuilder) StdQSResPool.highlightTileViewDrawable.getValue() : this.editType == IQSCustomizer$EditType.BOTTOM ? (QSDrawableBuilder) StdQSResPool.bottomEditTileViewDrawable.getValue() : (QSDrawableBuilder) StdQSResPool.tileViewDrawable.getValue();
        if (Intrinsics.areEqual(this.bgDrawableConfig, qSDrawableBuilder)) {
            return;
        }
        this.bgDrawableConfig = qSDrawableBuilder;
        this.mBgDrawable.setDrawable(QSDrawableBuilder.build$default(qSDrawableBuilder, getBackgroundView(), false, 6));
    }

    @Override // com.oplus.systemui.qs.base.tile.OplusQSTileBaseView, com.android.systemui.plugins.qs.QSTileView
    public void onQsColorStateChanged(QSTile.State state) {
        super.onQsColorStateChanged(state);
        this.colorLabelHighLight = getContext().getColorStateList(R.color.coui_color_primary_neutral);
    }

    public final void refreshColorWhenUiModeChanged(QSTile.State state) {
        boolean zIsNightMode = OplusDarkModeUtil.isNightMode(getContext());
        if (this.darkMode != zIsNightMode) {
            this.darkMode = zIsNightMode;
            onQsColorStateChanged(state);
        }
    }

    @Override // com.oplus.systemui.qs.tileimpl.OplusQSTileBaseViewImpl, com.oplus.systemui.qs.base.tile.OplusQSTileBaseView
    public final void setBgSize() {
        super.setBgSize();
        this.mHighLightIconPaddingStart = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_highlight_icon_padding_start);
        this.mHighLightBgHeight = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_highlight_tile_height);
    }

    @Override // com.oplus.systemui.qs.base.tile.OplusQSTileBaseView
    public void setEditType(IQSCustomizer$EditType iQSCustomizer$EditType) {
        super.setEditType(iQSCustomizer$EditType);
        this.editType = iQSCustomizer$EditType;
        if (iQSCustomizer$EditType != IQSCustomizer$EditType.HIGHLIGHT) {
            addView(this.mLabelContainer);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(R.layout.status_bar_qs_customizer_tile_label_highlight, (ViewGroup) this, false);
        this.mLabelContainer = viewGroup;
        viewGroup.setClipChildren(false);
        this.mLabelContainer.setClipToPadding(false);
        TextView textView = (TextView) this.mLabelContainer.findViewById(R.id.tile_label);
        this.mLabel = textView;
        textView.setSelected(true);
        this.mLabel.setSingleLine(true);
        getIcon().setLayoutParams(new FrameLayout.LayoutParams(getBgSize(), getBgSize(), 8388627));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388627);
        layoutParams.setMarginStart(getContext().getResources().getDimensionPixelSize(R.dimen.qs_customizer_highlight_tile_text_padding));
        layoutParams.setMarginEnd(getContext().getResources().getDimensionPixelSize(R.dimen.qs_customizer_highlight_tile_text_margin_bottom));
        getIconWithBackground().addView(this.mLabelContainer, layoutParams);
    }

    public final void setShowAppLabel(boolean z) {
        ViewStub viewStub;
        this.showAppLabel = z;
        if (this.mSecondLine == null && z && (viewStub = this.secondLineStub) != null) {
            View viewInflate = viewStub != null ? viewStub.inflate() : null;
            this.mSecondLine = viewInflate instanceof TextView ? (TextView) viewInflate : null;
        }
    }

    @Override // com.oplus.systemui.qs.tileimpl.OplusQSTileViewImpl
    public final void updateResource$1() {
    }
}
