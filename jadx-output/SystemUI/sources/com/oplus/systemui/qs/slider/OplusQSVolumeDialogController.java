package com.oplus.systemui.qs.slider;

import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSVolume;
import com.android.systemui.settings.UserTracker;
import com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.slider.detail.data.OplusQsSliderDetailTileRepository;
import com.oplus.systemui.qs.slider.detail.data.OplusQsVolumeDetailTileController;
import com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSVolumeDialogController extends OplusQSBrightnessVolumeDialogController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSVolumeDialogController";
    private final Handler bgHandler;
    private OplusQsVolumeSliderController fromSliderController;
    public QSVolume qsVolume;
    private OplusQsDetailVolumeRootViewController secondaryViewController;
    private final OplusQsSliderDetailTileRepository sliderDetailTileRepository;
    private final OplusQSVolumeDialogController$userContextProvider$1 userContextProvider;
    private final UserTracker userTracker;
    private final OplusQsVolumeDetailTileController volumeDetailTileController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQSVolumeDialogController(SysUIViewDialogInteractor sysUIViewDialogInteractor, Handler handler, UserTracker userTracker, OplusQsSliderDetailTileRepository oplusQsSliderDetailTileRepository, OplusQsVolumeDetailTileController oplusQsVolumeDetailTileController) {
        super(sysUIViewDialogInteractor);
        this.bgHandler = handler;
        this.userTracker = userTracker;
        this.sliderDetailTileRepository = oplusQsSliderDetailTileRepository;
        this.volumeDetailTileController = oplusQsVolumeDetailTileController;
        OplusQSVolumeDialogController$userContextProvider$1 oplusQSVolumeDialogController$userContextProvider$1 = new OplusQSVolumeDialogController$userContextProvider$1();
        oplusQSVolumeDialogController$userContextProvider$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userContextProvider = oplusQSVolumeDialogController$userContextProvider$1;
    }

    @Override // com.oplus.systemui.qs.slider.OplusQSBrightnessVolumeDialogController, com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public View createDialogView(Context context) {
        OplusQsDetailRootView secondaryView = getSecondaryView();
        if (secondaryView != null) {
            return secondaryView;
        }
        OplusQsDetailRootView oplusQsDetailRootView = (OplusQsDetailRootView) LayoutInflater.from(QsColorUtil.createDarkColorContext(context, QsColorUtil.isNeedDarkThemeColor(context, false))).inflate(getSecondaryViewLayout(), (ViewGroup) null, false);
        oplusQsDetailRootView.setVisibility(4);
        View expandableView = getExpandableView();
        OplusQsDetailVolumeRootViewController oplusQsDetailVolumeRootViewController = new OplusQsDetailVolumeRootViewController(oplusQsDetailRootView, this.sliderDetailTileRepository, expandableView != null ? expandableView.getHeight() : 0, getQsVolume(), this.bgHandler, this.userContextProvider, this.volumeDetailTileController);
        oplusQsDetailVolumeRootViewController.init();
        setSecondaryView(oplusQsDetailRootView);
        this.secondaryViewController = oplusQsDetailVolumeRootViewController;
        return oplusQsDetailRootView;
    }

    public final OplusQsVolumeSliderController getFromSliderController() {
        return this.fromSliderController;
    }

    @Override // com.oplus.systemui.qs.slider.OplusQSBrightnessVolumeDialogController, com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public /* bridge */ /* synthetic */ int getHideContentViewId() {
        return super.getHideContentViewId();
    }

    public final QSVolume getQsVolume() {
        QSVolume qSVolume = this.qsVolume;
        if (qSVolume != null) {
            return qSVolume;
        }
        return null;
    }

    @Override // com.oplus.systemui.qs.slider.OplusQSBrightnessVolumeDialogController, com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public String getViewTag() {
        return TAG;
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager.AnimationCallBack
    public final void onAnimationEnd(boolean z, boolean z2) {
        OplusQsDetailRootView secondaryView;
        TextView titleTextView;
        OplusQsDetailVolumeSliderController detailVolumeSliderController;
        OplusQsDetailVolumeRootViewController oplusQsDetailVolumeRootViewController = this.secondaryViewController;
        if (oplusQsDetailVolumeRootViewController != null && (detailVolumeSliderController = oplusQsDetailVolumeRootViewController.getDetailVolumeSliderController()) != null) {
            detailVolumeSliderController.setTouchFeedbackEnable(true);
        }
        if (!z || (secondaryView = getSecondaryView()) == null || (titleTextView = secondaryView.getTitleTextView()) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = titleTextView.getLayoutParams();
        layoutParams.width = -2;
        titleTextView.setLayoutParams(layoutParams);
        titleTextView.setMinWidth(titleTextView.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_title_min_width));
    }

    @Override // com.oplus.systemui.qs.slider.OplusQSBrightnessVolumeDialogController, com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager.AnimationCallBack
    public final void onAnimationStart(boolean z) {
        OplusQsDetailVolumeSliderController detailVolumeSliderController;
        super.onAnimationStart(z);
        OplusQsDetailVolumeRootViewController oplusQsDetailVolumeRootViewController = this.secondaryViewController;
        if (oplusQsDetailVolumeRootViewController == null || (detailVolumeSliderController = oplusQsDetailVolumeRootViewController.getDetailVolumeSliderController()) == null) {
            return;
        }
        detailVolumeSliderController.setTouchFeedbackEnable(false);
    }

    @Override // com.oplus.systemui.qs.slider.OplusQSBrightnessVolumeDialogController, com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter
    public final void onDismiss() {
        super.onDismiss();
        OplusQsVolumeSliderController oplusQsVolumeSliderController = this.fromSliderController;
        if (oplusQsVolumeSliderController != null) {
            oplusQsVolumeSliderController.setAllowProgressUpdate(1000L);
        }
        this.fromSliderController = null;
        OplusQsDetailVolumeRootViewController oplusQsDetailVolumeRootViewController = this.secondaryViewController;
        if (oplusQsDetailVolumeRootViewController != null) {
            oplusQsDetailVolumeRootViewController.destroy();
        }
        this.secondaryViewController = null;
    }

    public final void setFromSliderController(OplusQsVolumeSliderController oplusQsVolumeSliderController) {
        this.fromSliderController = oplusQsVolumeSliderController;
    }

    public final void setQsVolume(QSVolume qSVolume) {
        this.qsVolume = qSVolume;
    }
}
