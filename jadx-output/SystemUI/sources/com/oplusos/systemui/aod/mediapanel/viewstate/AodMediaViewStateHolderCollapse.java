package com.oplusos.systemui.aod.mediapanel.viewstate;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.aod.aodclock.constant.AodConstants;
import com.oplusos.systemui.aod.mediapanel.AodMediaControlPanel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaViewStateHolderCollapse extends AodMediaViewStateHolderBase {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AodMediaViewStateHolderCollapse";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AodMediaViewStateHolderCollapse(Context context, ConfigurationController configurationController) {
        super(context, configurationController);
        initDimen(getContext());
        initProp(getContext());
    }

    @Override // com.oplusos.systemui.aod.mediapanel.viewstate.AodMediaViewStateHolderBase
    public void applyViewState(AodMediaControlPanel aodMediaControlPanel) {
        super.applyViewState(aodMediaControlPanel);
        forceLayoutViewGroup(aodMediaControlPanel);
    }

    @Override // com.oplusos.systemui.aod.mediapanel.viewstate.AodMediaViewStateHolderBase
    public void initDimen(Context context) {
        setPanelWidth(context.getResources().getDimensionPixelSize(R.dimen.aod_media_panel_collapse_width));
        setAlbumArtWidth(context.getResources().getDimensionPixelSize(R.dimen.aod_media_album_art_size_collapse));
        setAlbumArHeight(context.getResources().getDimensionPixelSize(R.dimen.aod_media_album_art_size_collapse));
        setAlumArtMarginTop(context.getResources().getDimensionPixelSize(R.dimen.aod_media_album_art_margin_top_collapse));
        setTitleMarginTop(context.getResources().getDimensionPixelSize(R.dimen.aod_media_title_margin_top_collapse));
        setAlumArtMarginBottom(context.getResources().getDimensionPixelSize(R.dimen.aod_media_album_art_margin_bottom_collapse));
        setAodBrightNess(AodConstants.getAodClockAlpha());
        setPanelMarginVertical(0);
    }

    @Override // com.oplusos.systemui.aod.mediapanel.viewstate.AodMediaViewStateHolderBase
    public void initProp(Context context) {
        super.initProp(context);
        for (ViewState viewState : getButtonContainer()) {
            viewState.setProp(ViewState.PROP_VISIBLE, 8.0f);
            viewState.setProp(ViewState.PROP_WIDTH, 0.0f);
            viewState.setProp(ViewState.PROP_HEIGHT, 0.0f);
            viewState.setProp(ViewState.PROP_ALPHA, 0.0f);
            getListAllState().add(viewState);
        }
        for (ViewState viewState2 : getRecommendationIvContainer()) {
            viewState2.setProp(ViewState.PROP_VISIBLE, 8.0f);
            viewState2.setProp(ViewState.PROP_WIDTH, 0.0f);
            viewState2.setProp(ViewState.PROP_HEIGHT, 0.0f);
            viewState2.setProp(ViewState.PROP_ALPHA, 0.0f);
            getListAllState().add(viewState2);
        }
        for (ViewState viewState3 : getRecommendationContainer()) {
            viewState3.setProp(ViewState.PROP_VISIBLE, 8.0f);
            viewState3.setProp(ViewState.PROP_WIDTH, 0.0f);
            viewState3.setProp(ViewState.PROP_HEIGHT, 0.0f);
            viewState3.setProp(ViewState.PROP_ALPHA, 0.0f);
            if (viewState3.getResId() == R.id.action0) {
                viewState3.setProp(ViewState.PROP_MARGIN_TOP, 0.0f);
            }
            getListAllState().add(viewState3);
        }
    }
}
