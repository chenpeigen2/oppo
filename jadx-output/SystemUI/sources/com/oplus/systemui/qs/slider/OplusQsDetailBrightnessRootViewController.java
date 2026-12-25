package com.oplus.systemui.qs.slider;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSBrightness;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.android.systemui.qs.brightness.BrightnessSliderController;
import com.android.systemui.qs.brightness.IBrightnessSliderController;
import com.android.systemui.qs.deprecated.brightness.BrightnessController;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.slider.detail.data.OplusQsSliderDetailTileRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailBrightnessRootViewController extends OplusQsDetailRootViewController {
    private final BrightnessController.Factory brightnessFactory;
    private final BrightnessSliderController.Factory brightnessSliderFactory;
    private final IBrightnessSliderController fromSliderController;
    private QSBrightness qsBrightness;
    private OplusQsDetailBrightnessTilesContainerController tilesContainerController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class QSDetailBrightnessImp implements QSBrightness {
        private final BrightnessController brightnessController;
        private final IBrightnessSliderController qsBrightnessSliderController;
        private final OplusQsBaseToggleSliderLayout sliderLayout;
        private final ViewGroup viewGroup;

        public QSDetailBrightnessImp(OplusQsDetailBrightnessRootViewController oplusQsDetailBrightnessRootViewController, ViewGroup viewGroup) {
            this.viewGroup = viewGroup;
            OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = viewGroup instanceof OplusQsBaseToggleSliderLayout ? (OplusQsBaseToggleSliderLayout) viewGroup : null;
            this.sliderLayout = oplusQsBaseToggleSliderLayout;
            IBrightnessSliderController iBrightnessSliderControllerCreate = oplusQsDetailBrightnessRootViewController.brightnessSliderFactory.create(oplusQsDetailBrightnessRootViewController.getContext(), oplusQsBaseToggleSliderLayout);
            this.qsBrightnessSliderController = iBrightnessSliderControllerCreate;
            this.brightnessController = oplusQsDetailBrightnessRootViewController.brightnessFactory.create(iBrightnessSliderControllerCreate);
        }

        @Override // com.android.systemui.plugins.qs.QSBrightness
        public final void checkRestrictionAndSetEnabled() {
            this.brightnessController.checkRestrictionAndSetEnabled();
        }

        @Override // com.android.systemui.plugins.qs.QSBrightness
        public final void doDestroy() {
            ((OplusQsBrightnessSliderController) this.qsBrightnessSliderController).destroy();
        }

        @Override // com.android.systemui.plugins.qs.QSBrightness
        public final void doInit() {
            this.qsBrightnessSliderController.doInit();
        }

        public final IBrightnessSliderController getQsBrightnessSliderController() {
            return this.qsBrightnessSliderController;
        }

        public final ViewGroup getViewGroup() {
            return this.viewGroup;
        }

        @Override // com.android.systemui.plugins.qs.QSBrightness
        public final void onQsPanelAttached() {
        }

        @Override // com.android.systemui.plugins.qs.QSBrightness
        public final void onQsPanelDetached() {
        }

        @Override // com.android.systemui.plugins.qs.QSBrightness
        public final void refreshEnableState() {
        }

        @Override // com.android.systemui.plugins.qs.QSBrightness
        public final void registerBrightnessObserver() {
            this.brightnessController.registerBrightnessObserver();
        }

        @Override // com.android.systemui.plugins.qs.QSBrightness
        public final void registerCallbacks() {
            this.brightnessController.setAllowRefreshSliderWhenListening(false);
            this.brightnessController.registerCallbacks();
        }

        @Override // com.android.systemui.plugins.qs.QSBrightness
        public void setIsEditable(boolean z) {
        }

        @Override // com.android.systemui.plugins.qs.QSBrightness
        public void setListening(boolean z) {
            this.qsBrightnessSliderController.setListening(z);
        }

        @Override // com.android.systemui.plugins.qs.QSBrightness
        public void setShowMirrorListener(QSBrightness.ShowMirrorListener showMirrorListener) {
        }

        @Override // com.android.systemui.plugins.qs.QSBrightness
        public final void unregisterBrightnessObserver() {
            this.brightnessController.unregisterBrightnessObserver();
        }

        @Override // com.android.systemui.plugins.qs.QSBrightness
        public final void unregisterCallbacks() {
            this.brightnessController.unregisterCallbacks();
        }

        @Override // com.android.systemui.plugins.qs.QSBrightness
        public void updateColor(QSSpecialModeUpdateMonitor.ColorType colorType) {
        }

        @Override // com.android.systemui.plugins.qs.QSBrightness
        public final void updateSliderColor(boolean z) {
            IBrightnessSliderController.updateSliderColor$default(this.qsBrightnessSliderController, z, null, 2);
        }
    }

    public OplusQsDetailBrightnessRootViewController(OplusQsDetailRootView oplusQsDetailRootView, OplusQsSliderDetailTileRepository oplusQsSliderDetailTileRepository, BrightnessSliderController.Factory factory, BrightnessController.Factory factory2, IBrightnessSliderController iBrightnessSliderController) {
        super(oplusQsDetailRootView, oplusQsSliderDetailTileRepository);
        this.brightnessSliderFactory = factory;
        this.brightnessFactory = factory2;
        this.fromSliderController = iBrightnessSliderController;
    }

    public final void destroySliderController() {
        QSBrightness qSBrightness = this.qsBrightness;
        if (qSBrightness != null) {
            qSBrightness.setListening(false);
        }
        QSBrightness qSBrightness2 = this.qsBrightness;
        if (qSBrightness2 != null) {
            qSBrightness2.unregisterCallbacks();
        }
        QSBrightness qSBrightness3 = this.qsBrightness;
        if (qSBrightness3 != null) {
            qSBrightness3.unregisterBrightnessObserver();
        }
        QSBrightness qSBrightness4 = this.qsBrightness;
        if (qSBrightness4 != null) {
            qSBrightness4.doDestroy();
        }
        this.qsBrightness = null;
    }

    public final void destroyTilesContainerController() {
        OplusQsDetailBrightnessTilesContainerController oplusQsDetailBrightnessTilesContainerController = this.tilesContainerController;
        if (oplusQsDetailBrightnessTilesContainerController != null) {
            oplusQsDetailBrightnessTilesContainerController.destroy();
        }
        this.tilesContainerController = null;
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsDetailRootViewController, com.oplus.systemui.qs.slider.IOplusQsDetailRootViewController
    public View generateHookToggleView() throws Resources.NotFoundException {
        OplusQsDetailHookClipBrightnessView oplusQsDetailHookClipBrightnessView = new OplusQsDetailHookClipBrightnessView(getContext());
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.qs_detail_view_icon_size);
        oplusQsDetailHookClipBrightnessView.setLayoutParams(new ViewGroup.LayoutParams(dimensionPixelSize, dimensionPixelSize));
        return oplusQsDetailHookClipBrightnessView;
    }

    public final QSBrightness getQsBrightness() {
        return this.qsBrightness;
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsDetailRootViewController, com.oplus.systemui.qs.slider.IOplusQsDetailRootViewController
    public int getTileType() {
        return 1;
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsDetailRootViewController, com.oplus.systemui.qs.slider.IOplusQsDetailRootViewController
    public int getToggleViewLayoutId() {
        return QsColorUtil.INSTANCE.getEnableSeparateNotificationAndQS() ? R.layout.oplus_qs_brightness_toggle_view : R.layout.brightness_toggle_view;
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsDetailRootViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        super.onViewDetached();
        destroySliderController();
        destroyTilesContainerController();
    }

    public final void setQsBrightness(QSBrightness qSBrightness) {
        this.qsBrightness = qSBrightness;
    }

    @Override // com.oplus.systemui.qs.slider.IOplusQsDetailRootViewController
    public final void showDetailData(boolean z) {
        ((OplusQsDetailRootView) this.mView).showTitle(getContext().getResources().getString(R.string.oplus_brightness_seekbar_label));
        destroySliderController();
        destroyTilesContainerController();
        OplusQsDetailToggleSliderLayout toggleSliderLayout = getToggleSliderLayout();
        toggleSliderLayout.setOnToggleClickListener(null);
        QSDetailBrightnessImp qSDetailBrightnessImp = new QSDetailBrightnessImp(this, toggleSliderLayout);
        qSDetailBrightnessImp.doInit();
        qSDetailBrightnessImp.registerBrightnessObserver();
        qSDetailBrightnessImp.checkRestrictionAndSetEnabled();
        qSDetailBrightnessImp.registerCallbacks();
        qSDetailBrightnessImp.setListening(true);
        this.qsBrightness = qSDetailBrightnessImp;
        OplusQsDetailTilesContainer tilesContainer = getTilesContainer();
        RelativeLayout temporarilyTipsContainer = ((OplusQsDetailRootView) this.mView).getTemporarilyTipsContainer();
        int temporarilyTipsMaxLine = ((OplusQsDetailRootView) this.mView).getTemporarilyTipsMaxLine();
        OplusQsSliderDetailTileRepository sliderDetailTileRepository = getSliderDetailTileRepository();
        QSBrightness qSBrightness = this.qsBrightness;
        QSDetailBrightnessImp qSDetailBrightnessImp2 = qSBrightness instanceof QSDetailBrightnessImp ? (QSDetailBrightnessImp) qSBrightness : null;
        OplusQsDetailBrightnessTilesContainerController oplusQsDetailBrightnessTilesContainerController = new OplusQsDetailBrightnessTilesContainerController(tilesContainer, temporarilyTipsContainer, temporarilyTipsMaxLine, sliderDetailTileRepository, qSDetailBrightnessImp2 != null ? qSDetailBrightnessImp2.getQsBrightnessSliderController() : null, this.fromSliderController);
        oplusQsDetailBrightnessTilesContainerController.init();
        this.tilesContainerController = oplusQsDetailBrightnessTilesContainerController;
    }
}
