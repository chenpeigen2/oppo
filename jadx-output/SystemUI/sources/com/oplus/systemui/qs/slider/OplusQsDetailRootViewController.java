package com.oplus.systemui.qs.slider;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.qs.slider.detail.data.OplusQsSliderDetailTileRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusQsDetailRootViewController extends ViewController implements IOplusQsDetailRootViewController, ViewController.OnConfigurationChangedListener {
    private final OplusQsSliderDetailTileRepository sliderDetailTileRepository;

    public OplusQsDetailRootViewController(OplusQsDetailRootView oplusQsDetailRootView, OplusQsSliderDetailTileRepository oplusQsSliderDetailTileRepository) {
        super(oplusQsDetailRootView);
        this.sliderDetailTileRepository = oplusQsSliderDetailTileRepository;
    }

    @Override // com.android.systemui.util.ViewController
    public final void destroy() {
        super.destroy();
        this.sliderDetailTileRepository.release();
    }

    public abstract /* synthetic */ View generateHookToggleView();

    public final OplusQsSliderDetailTileRepository getSliderDetailTileRepository() {
        return this.sliderDetailTileRepository;
    }

    public abstract /* synthetic */ int getTileType();

    @Override // com.oplus.systemui.qs.slider.IOplusQsDetailRootViewController
    public OplusQsDetailTilesContainer getTilesContainer() {
        return ((OplusQsDetailRootView) this.mView).getTilesContainer();
    }

    @Override // com.oplus.systemui.qs.slider.IOplusQsDetailRootViewController
    public OplusQsDetailToggleSliderLayout getToggleSliderLayout() {
        return ((OplusQsDetailRootView) this.mView).getSlider();
    }

    public abstract /* synthetic */ int getToggleViewLayoutId();

    @Override // com.android.systemui.util.ViewController.OnConfigurationChangedListener
    public void onConfigurationChange(Configuration configuration) throws Resources.NotFoundException {
        if (((OplusQsDetailRootView) this.mView).handleConfigurationChanged(configuration)) {
            ((OplusQsDetailRootView) this.mView).loadViewByOrientation(getToggleViewLayoutId(), generateHookToggleView());
            showDetailData(true);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() throws Resources.NotFoundException {
        OplusQsDetailRootView oplusQsDetailRootView = (OplusQsDetailRootView) this.mView;
        oplusQsDetailRootView.isLandscape = oplusQsDetailRootView.getContext().getResources().getConfiguration().orientation == 2;
        ((OplusQsDetailRootView) this.mView).loadViewByOrientation(getToggleViewLayoutId(), generateHookToggleView());
        onInitFinishInflate();
        this.sliderDetailTileRepository.createTiles(getTileType());
        showDetailData(false);
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewAttached() {
        ((OplusQsDetailRootView) this.mView).setOnConfigurationChangeListener(this);
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewDetached() {
        ((OplusQsDetailRootView) this.mView).setOnConfigurationChangeListener(null);
    }
}
