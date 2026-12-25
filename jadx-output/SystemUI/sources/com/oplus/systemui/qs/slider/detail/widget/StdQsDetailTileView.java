package com.oplus.systemui.qs.slider.detail.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.oplus.systemui.qs.base.res.StdQSResPool;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.res.model.TileIconColorState;
import com.oplus.systemui.qs.base.res.widget.QSIconViewProxy;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StdQsDetailTileView extends QsDetailTileBaseView {
    public StdQsDetailTileView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 4, 0);
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView
    public final void onDrawableUpdate() {
        getBgDrawable().setDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) StdQSResPool.detailTileViewDrawable.getValue(), getIvBg(), true, 4));
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView
    public final void onOutlineUpdate() {
        getBgDrawable().setPathProvider((CornerOutlineProvider) StdQSResPool.tileOutline.getValue());
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView
    public final void updateIconTint() {
        QSIconViewProxy iconViewProxy = getIconViewProxy();
        TileIconColorState tileIconColorState = (TileIconColorState) StdQSResPool.detailTileIconColorState.getValue();
        iconViewProxy.setTintList(tileIconColorState != null ? tileIconColorState.getColorStateList(null) : null);
    }
}
