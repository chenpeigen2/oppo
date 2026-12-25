package com.oplus.systemui.qs.tileimpl;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSIconView;
import com.oplus.systemui.qs.OplusQSSmallSpaceController;
import com.oplus.systemui.qs.base.tile.OplusQSHighlightTileView;
import com.oplus.systemui.qs.helper.OplusQSTileSizeHelper;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.systemui.qs.utils.OplusQSDisplayModeUtils;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSHighlightTileViewImpl extends OplusQSHighlightTileView {
    public OplusQSHighlightTileViewImpl(Context context, QSIconView qSIconView) {
        this(context, qSIconView, false);
    }

    @Override // com.oplus.systemui.qs.base.tile.OplusQSHighlightTileView, com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    @Override // com.oplus.systemui.qs.base.tile.OplusQSHighlightTileView
    public int getTileSize() {
        return OplusQSTileSizeHelper.getQsTileSize(((LinearLayout) this).mContext, 0);
    }

    @Override // com.oplus.systemui.qs.base.tile.OplusQSHighlightTileView
    public int getTitleMarginStart() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.qs_footer_hl_tile_label_left_margin);
    }

    @Override // com.oplus.systemui.qs.base.tile.OplusQSHighlightTileView
    public final void setBgSize() throws Resources.NotFoundException {
        int dimensionPixelSize;
        boolean z = false;
        boolean z2 = OplusQSSmallSpaceController.Companion.isSmallSpace(((LinearLayout) this).mContext, false) && OplusQSDisplayModeUtils.isBigDisplayMode(((LinearLayout) this).mContext);
        setMBgSize(OplusQSTileSizeHelper.getQsTileSize(((LinearLayout) this).mContext, 1));
        QSFeatureOption.INSTANCE.getClass();
        if (QSFeatureOption.isSupportVolumeSeekBar()) {
            boolean mediaMode = QSFragmentHelper.getInstance().getQsTileMediaContainer().getMediaMode();
            int i = R.dimen.qs_footer_hl_tile_height_with_media_with_volume;
            if (mediaMode) {
                FeatureOption.INSTANCE.getClass();
                if (FeatureOption.isFoldDevice() && !FeatureOption.isFoldRemapDisabled() && DeviceStateController.getInstance().isOpenOrHalfOpen()) {
                    z = true;
                }
                Resources resources = ((LinearLayout) this).mContext.getResources();
                if (z || FeatureOption.isTablet()) {
                    i = R.dimen.qs_footer_hl_tile_height_with_media_with_volume_large_screen;
                } else if (z2) {
                    i = R.dimen.qs_footer_hl_tile_height_with_media_smallspace_with_volume;
                }
                dimensionPixelSize = resources.getDimensionPixelSize(i);
            } else {
                Resources resources2 = ((LinearLayout) this).mContext.getResources();
                if (!z2) {
                    i = R.dimen.qs_footer_hl_tile_height_with_volume;
                }
                dimensionPixelSize = resources2.getDimensionPixelSize(i);
            }
        } else {
            dimensionPixelSize = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(z2 ? R.dimen.qs_footer_hl_tile_collapse_height_smallspace : R.dimen.qs_footer_hl_tile_collapse_height);
        }
        setMBgHeight(dimensionPixelSize);
        setMIconSize(getMBgSize());
    }

    public OplusQSHighlightTileViewImpl(Context context, QSIconView qSIconView, boolean z) {
        super(context, qSIconView, z);
    }
}
