package com.oplusos.systemui.aod.mediapanel.viewstate;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplusos.systemui.aod.mediapanel.AodMediaControlPanel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodMediaViewStateHolderExpanded extends AodMediaViewStateHolderBase {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AodMediaViewStateHolderExpanded";
    public int actionButtonSize;
    public int actionOplusDrawableSize;
    public int actionOplusHeight;
    public int actionOplusMarginTop;
    public int actionOplusWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getContainerHeight(Context context) throws Resources.NotFoundException {
            return context.getResources().getDimensionPixelSize(R.dimen.aod_media_panel_group_padding_vertical) + context.getResources().getDimensionPixelSize(R.dimen.aod_media_panel_margin_vertical_expanded) + context.getResources().getDimensionPixelSize(R.dimen.aod_custom_action_height) + context.getResources().getDimensionPixelSize(R.dimen.aod_custom_action_drawable_margin_top) + context.getResources().getDimensionPixelSize(R.dimen.aod_media_album_art_size_expanded) + context.getResources().getDimensionPixelSize(R.dimen.aod_media_panel_margin_vertical_expanded) + context.getResources().getDimensionPixelSize(R.dimen.aod_media_panel_group_padding_vertical);
        }
    }

    public AodMediaViewStateHolderExpanded(Context context, ConfigurationController configurationController) {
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
        super.initDimen(context);
        setPanelWidth(context.getResources().getDimensionPixelSize(R.dimen.aod_media_panel_expanded_width));
        setAlbumArtWidth(context.getResources().getDimensionPixelSize(R.dimen.aod_media_album_art_size_expanded));
        setAlbumArHeight(context.getResources().getDimensionPixelSize(R.dimen.aod_media_album_art_size_expanded));
        setPanelMarginVertical(context.getResources().getDimensionPixelSize(R.dimen.aod_media_panel_margin_vertical_expanded));
        setAppIconMarginBottom(context.getResources().getDimensionPixelSize(R.dimen.aod_media_icon_margin_bottom_expanded));
        this.actionButtonSize = context.getResources().getDimensionPixelSize(R.dimen.aod_action_button_size);
        this.actionOplusDrawableSize = context.getResources().getDimensionPixelSize(R.dimen.aod_custom_action_drawable_size);
        this.actionOplusWidth = context.getResources().getDimensionPixelSize(R.dimen.aod_custom_action_width);
        this.actionOplusHeight = context.getResources().getDimensionPixelSize(R.dimen.aod_custom_action_height);
        this.actionOplusMarginTop = context.getResources().getDimensionPixelSize(R.dimen.aod_custom_action_drawable_margin_top);
        setAodBrightNess(1.0f);
    }

    @Override // com.oplusos.systemui.aod.mediapanel.viewstate.AodMediaViewStateHolderBase
    public void initProp(Context context) {
        super.initProp(context);
        for (ViewState viewState : getButtonContainer()) {
            viewState.setProp(ViewState.PROP_VISIBLE, 0.0f);
            viewState.setProp(ViewState.PROP_WIDTH, this.actionButtonSize);
            viewState.setProp(ViewState.PROP_HEIGHT, this.actionButtonSize);
            viewState.setProp(ViewState.PROP_ALPHA, 1.0f);
            getListAllState().add(viewState);
        }
        for (ViewState viewState2 : getRecommendationIvContainer()) {
            viewState2.setProp(ViewState.PROP_VISIBLE, 0.0f);
            viewState2.setProp(ViewState.PROP_WIDTH, this.actionOplusDrawableSize);
            viewState2.setProp(ViewState.PROP_HEIGHT, this.actionOplusDrawableSize);
            viewState2.setProp(ViewState.PROP_ALPHA, 1.0f);
            getListAllState().add(viewState2);
        }
        for (ViewState viewState3 : getRecommendationContainer()) {
            viewState3.setProp(ViewState.PROP_VISIBLE, 0.0f);
            viewState3.setProp(ViewState.PROP_WIDTH, this.actionOplusWidth);
            viewState3.setProp(ViewState.PROP_HEIGHT, this.actionOplusHeight);
            if (viewState3.getResId() == R.id.action0) {
                viewState3.setProp(ViewState.PROP_MARGIN_TOP, this.actionOplusMarginTop);
            }
            viewState3.setProp(ViewState.PROP_ALPHA, 1.0f);
            getListAllState().add(viewState3);
        }
    }
}
