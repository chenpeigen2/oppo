package com.android.systemui.qs.deprecated;

import android.view.MotionEvent;
import android.view.View;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTileView;
import com.android.systemui.qs.PageIndicator;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.brightness.BrightnessSliderController;
import com.android.systemui.qs.brightness.MirrorController;
import com.android.systemui.qs.deprecated.PagedTileLayout;
import com.android.systemui.qs.deprecated.QSPanel;
import com.android.systemui.qs.deprecated.QSPanelControllerBase;
import com.android.systemui.qs.deprecated.brightness.BrightnessController;
import com.android.systemui.qs.deprecated.customize.IQSCustomizerController;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.tileex.QSTileExImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class QSPanelController extends QSPanelControllerBase {
    public final FalsingManager mFalsingManager;
    public final IQSCustomizerController mQsCustomizerController;
    public final AnonymousClass1 mTileLayoutTouchListener;
    public final TunerService mTunerService;
    public boolean mUseSplitNotificationShade;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.deprecated.QSPanelController$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnTouchListener {
        public /* synthetic */ QSPanelController this$0;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() != 1) {
                return false;
            }
            this.this$0.mFalsingManager.isFalseTouch(15);
            return false;
        }
    }

    public QSPanelController(QSPanel qSPanel, TunerService tunerService, QSHost qSHost, IQSCustomizerController iQSCustomizerController, DumpManager dumpManager, MetricsLogger metricsLogger, UiEventLogger uiEventLogger, QSLogger qSLogger, BrightnessController.Factory factory, BrightnessSliderController.Factory factory2, FalsingManager falsingManager, StatusBarKeyguardViewManager statusBarKeyguardViewManager, SplitShadeStateController splitShadeStateController, MediaCarouselInteractor mediaCarouselInteractor, QSTileExImpl qSTileExImpl, ConfigurationController configurationController) {
        super(qSPanel, qSHost, iQSCustomizerController, metricsLogger, uiEventLogger, qSLogger, dumpManager, splitShadeStateController, qSTileExImpl);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTileLayoutTouchListener = anonymousClass1;
        this.mTunerService = tunerService;
        this.mQsCustomizerController = iQSCustomizerController;
        this.mFalsingManager = falsingManager;
        int i = qSPanel.getResources().getConfiguration().densityDpi;
    }

    public int getPaddingBottom() {
        return ((QSPanel) this.mView).getPaddingBottom();
    }

    public int getViewBottom() {
        return ((QSPanel) this.mView).getBottom();
    }

    @Override // com.android.systemui.qs.deprecated.QSPanelControllerBase
    public final void onConfigurationChanged() {
        PageIndicator pageIndicator;
        QSPanel qSPanel = (QSPanel) this.mView;
        qSPanel.updatePadding();
        if ((qSPanel.mTileLayout instanceof PagedTileLayout) && (pageIndicator = qSPanel.mFooterPageIndicator) != null) {
            pageIndicator.setVisibility(8);
        }
        QSPanel.QSTileLayout qSTileLayout = qSPanel.mTileLayout;
        if (qSTileLayout != null) {
            qSTileLayout.updateResources();
        }
        if (((QSPanel) this.mView).mListening) {
            refreshAllTiles();
        }
    }

    @Override // com.android.systemui.qs.deprecated.QSPanelControllerBase, com.android.systemui.util.ViewController
    public final void onInit() {
        super.onInit();
        ((ViewController) this.mQsCustomizerController).init();
    }

    @Override // com.android.systemui.qs.deprecated.QSPanelControllerBase
    public final void onSplitShadeChanged(boolean z) {
        if (z == this.mUseSplitNotificationShade) {
            return;
        }
        this.mUseSplitNotificationShade = z;
        ((PagedTileLayout) ((QSPanel) this.mView).getOrCreateTileLayout()).forceTilesRedistribution("Split shade state changed");
        ((QSPanel) this.mView).setCanCollapse(!z);
    }

    @Override // com.android.systemui.qs.deprecated.QSPanelControllerBase, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        PageIndicator pageIndicator;
        super.onViewAttached();
        this.mTunerService.addTunable((TunerService.Tunable) this.mView, "qs_show_brightness");
        QSPanel qSPanel = (QSPanel) this.mView;
        qSPanel.updatePadding();
        if ((qSPanel.mTileLayout instanceof PagedTileLayout) && (pageIndicator = qSPanel.mFooterPageIndicator) != null) {
            pageIndicator.setVisibility(8);
        }
        QSPanel.QSTileLayout qSTileLayout = qSPanel.mTileLayout;
        if (qSTileLayout != null) {
            qSTileLayout.updateResources();
        }
        ((QSPanel) this.mView).setSceneContainerEnabled(false);
        if (((QSPanel) this.mView).mListening) {
            refreshAllTiles();
        }
        ((PagedTileLayout) ((QSPanel) this.mView).getOrCreateTileLayout()).setOnTouchListener(this.mTileLayoutTouchListener);
    }

    @Override // com.android.systemui.qs.deprecated.QSPanelControllerBase, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mTunerService.removeTunable((TunerService.Tunable) this.mView);
        super.onViewDetached();
    }

    public final void refreshAllTiles() {
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            QSPanelControllerBase.TileRecord tileRecord = (QSPanelControllerBase.TileRecord) obj;
            if (!tileRecord.tile.isListening()) {
                tileRecord.tile.refreshState();
            }
        }
    }

    public void setBrightnessMirror(MirrorController mirrorController) {
    }

    public void setFooterPageIndicator(PageIndicator pageIndicator) {
        ((QSPanel) this.mView).setFooterPageIndicator(pageIndicator);
    }

    public void setPageListener(PagedTileLayout.PageListener pageListener) {
        ((QSPanel) this.mView).setPageListener(pageListener);
    }

    public void setVisibility(int i) {
        if (((QSPanel) this.mView).getVisibility() != i) {
            int i2 = 0;
            boolean z = i == 0;
            if (!BaseQSResPool.supportMixColor()) {
                int i3 = z ? 2 : 0;
                ArrayList arrayList = this.mRecords;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    QSTileView qSTileView = ((QSPanelControllerBase.TileRecord) obj).tileView;
                    if (qSTileView != null) {
                        qSTileView.setLayerType(i3, null);
                    }
                }
            }
        }
        ((QSPanel) this.mView).setVisibility(i);
    }
}
