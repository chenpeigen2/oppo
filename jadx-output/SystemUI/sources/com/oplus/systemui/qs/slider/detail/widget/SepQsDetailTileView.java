package com.oplus.systemui.qs.slider.detail.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.base.res.SepQSResPool;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.res.model.TileIconColorState;
import com.oplus.systemui.qs.base.res.widget.QSIconViewProxy;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SepQsDetailTileView extends QsDetailTileBaseView {
    public SepQsDetailTileView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 4, 0);
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView
    public final void onDrawableUpdate() {
        getBgDrawable().setDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) SepQSResPool.INSTANCE.getDetailTileViewDrawable().getValue(), getIvBg(), true, 4));
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView
    public final void onOutlineUpdate() {
        getBgDrawable().setPathProvider((CornerOutlineProvider) SepQSResPool.INSTANCE.getTileOutline().getValue());
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView
    public final void updateIconTint() {
        TileIconColorState tileIconColorState = (TileIconColorState) SepQSResPool.INSTANCE.getDetailTileIconColorState().getValue();
        QSIconViewProxy iconViewProxy = getIconViewProxy();
        ColorStateList colorStateList = null;
        if (tileIconColorState != null) {
            QSTile.State state = getState();
            colorStateList = tileIconColorState.getColorStateList(state != null ? Integer.valueOf(state.colorfulConfig) : null);
        }
        iconViewProxy.setTintList(colorStateList);
    }
}
