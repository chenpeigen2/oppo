package com.oplus.systemui.qs.tileimpl;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.QSIconView;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.base.res.StdQSResPool;
import com.oplus.systemui.qs.base.res.model.TileIconColorState;
import com.oplus.systemui.qs.base.res.widget.QSIconViewProxy;
import com.oplus.systemui.qs.helper.OplusQSTileSizeHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSIconViewImpl extends QSIconView {
    public int iconSizePx;
    private final QSIconViewProxy iconViewProxy;

    public OplusQSIconViewImpl(Context context) {
        super(context);
        this.iconViewProxy = new QSIconViewProxy(this);
        this.iconSizePx = OplusQSTileSizeHelper.getQsTileSize(context, 2);
        setDuplicateParentStateEnabled(true);
        addView(getIconView());
    }

    private final void setIconSizePx(int i) {
        if (i == this.iconSizePx) {
            return;
        }
        this.iconSizePx = i;
        requestLayout();
    }

    @Override // com.android.systemui.plugins.qs.QSIconView
    public final void disableAnimation() {
        this.iconViewProxy.setAnimationEnable(false);
    }

    @Override // com.android.systemui.plugins.qs.QSIconView
    public final void enableAnimation() {
        this.iconViewProxy.setAnimationEnable(true);
    }

    @Override // com.android.systemui.plugins.qs.QSIconView
    public View getIconView() {
        return this.iconViewProxy.getIconView();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        onIconTintUpdate();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        setIconSizePx(OplusQSTileSizeHelper.getQsTileSize(((ViewGroup) this).mContext, 2));
    }

    @Override // com.android.systemui.plugins.qs.QSIconView
    public final void onIconTintUpdate() {
        QSIconViewProxy qSIconViewProxy = this.iconViewProxy;
        TileIconColorState tileIconColorState = (TileIconColorState) StdQSResPool.tileIconColorState.getValue();
        qSIconViewProxy.setTintList(tileIconColorState != null ? tileIconColorState.getColorStateList(null) : null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View iconView = getIconView();
        int measuredWidth = iconView.getMeasuredWidth();
        int measuredHeight = iconView.getMeasuredHeight();
        int measuredWidth2 = (getMeasuredWidth() - measuredWidth) / 2;
        int measuredHeight2 = (getMeasuredHeight() - measuredHeight) / 2;
        iconView.layout(measuredWidth2, measuredHeight2, measuredWidth + measuredWidth2, measuredHeight + measuredHeight2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        getIconView().measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.iconSizePx, 1073741824));
        setMeasuredDimension(size, getIconView().getMeasuredHeight());
    }

    @Override // com.android.systemui.plugins.qs.QSIconView
    public void setIcon(QSTile.State state, boolean z) {
        this.iconViewProxy.setIcon(state, z);
    }

    public final void setIconTint(ColorStateList colorStateList) {
        this.iconViewProxy.setTintList(colorStateList);
    }

    @Override // android.view.View
    public String toString() {
        String strM = LayoutNode$$ExternalSyntheticOutline0.m(1, 0, super.toString());
        TileIconColorState tileIconColorState = StdQSResPool.getTileIconColorState();
        return strM.concat("[ tint color=" + (tileIconColorState != null ? tileIconColorState.getColorStateList(null) : null));
    }
}
