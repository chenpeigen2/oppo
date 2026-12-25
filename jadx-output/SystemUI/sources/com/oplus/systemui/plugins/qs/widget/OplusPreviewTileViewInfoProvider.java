package com.oplus.systemui.plugins.qs.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.widget.QsStaticViewInfoProvider;
import com.oplus.systemui.qs.base.widget.QsViewOutlineProvider;
import com.oplusos.systemui.common.util.ScrimUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusPreviewTileViewInfoProvider implements QsStaticViewInfoProvider {
    private final View mixView;
    private final QsViewOutlineProvider outlineProvider;

    public OplusPreviewTileViewInfoProvider(QsViewOutlineProvider qsViewOutlineProvider, View view) {
        this.outlineProvider = qsViewOutlineProvider;
        this.mixView = view;
    }

    @Override // com.oplus.systemui.qs.base.widget.QsStaticViewInfoProvider, com.oplus.systemui.qs.base.widget.QsViewInfoProvider
    public Drawable getBackgroundDrawable() {
        return super.getBackgroundDrawable();
    }

    @Override // com.oplus.systemui.qs.base.widget.QsStaticViewInfoProvider, com.oplus.systemui.qs.base.widget.QsViewInfoProvider
    public View getBackgroundView() {
        return this.mixView;
    }

    @Override // com.oplus.systemui.qs.base.widget.QsStaticViewInfoProvider, com.oplus.systemui.qs.base.widget.QsViewInfoProvider
    public QsViewOutlineProvider getBgOutlineProvider() {
        return this.outlineProvider;
    }

    @Override // com.oplus.systemui.qs.base.widget.QsStaticViewInfoProvider, com.oplus.systemui.qs.base.widget.QsViewInfoProvider
    public Context getContext() {
        return this.mixView.getContext();
    }

    @Override // com.oplus.systemui.qs.base.widget.QsStaticViewInfoProvider
    public Drawable getGlobalThemeBackgroundDrawable() {
        return null;
    }

    @Override // com.oplus.systemui.qs.base.widget.QsStaticViewInfoProvider, com.oplus.systemui.qs.base.widget.QsViewInfoProvider
    public String getLogTag() {
        return super.getLogTag();
    }

    @Override // com.oplus.systemui.qs.base.widget.QsStaticViewInfoProvider
    public int getNormalBackGroundColor() {
        return ScrimUtil.isWallpaperBlurDisable() ? getContext().getColor(R.color.status_bar_qs_tile_bg_color_inactive_default) : QsColorUtil.QS_TILE_PREVIEW_BG_COLOR;
    }

    @Override // com.oplus.systemui.qs.base.widget.QsStaticViewInfoProvider, com.oplus.systemui.qs.base.widget.QsViewInfoProvider
    public void updateBackground(Drawable drawable) {
        super.updateBackground(drawable);
    }

    @Override // com.oplus.systemui.qs.base.widget.QsStaticViewInfoProvider, com.oplus.systemui.qs.base.widget.QsViewInfoProvider
    public void updateBgOutlineProvider(QsViewOutlineProvider qsViewOutlineProvider) {
        super.updateBgOutlineProvider(qsViewOutlineProvider);
    }
}
