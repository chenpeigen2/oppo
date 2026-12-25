package com.oplus.systemui.qs;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.Configuration;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Bundle;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.panelanimation.qs.QSPanelOverScrollAnimationEx;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.qs.IQSContainerImplController;
import com.android.systemui.qs.ISysUiCustom;
import com.android.systemui.qs.QSDisableFlagsLogger;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.animator.IQSAnimator;
import com.android.systemui.qs.brightness.MirrorController;
import com.android.systemui.qs.deprecated.QSImpl;
import com.android.systemui.qs.deprecated.QSPanel;
import com.android.systemui.qs.deprecated.QSPanelController;
import com.android.systemui.qs.deprecated.QuickQSPanel;
import com.android.systemui.qs.deprecated.QuickQSPanelController;
import com.android.systemui.qs.deprecated.dagger.QSComponent;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shade.transition.LargeScreenShadeInterpolator;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.RemoteInputQuickSettingsDisabler;
import com.oplus.systemui.qs.OplusQSImpl;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.customize.OplusQSCustomizer;
import com.oplus.systemui.qs.customize.OplusQSCustomizerController;
import com.oplus.systemui.qs.dagger.OplusQSFragmentComponent;
import com.oplus.systemui.qs.fake.OplusQSFakeStatusController;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.systemui.qs.mydevice.MyDevicePanel;
import com.oplus.systemui.qs.mydevice.MyDevicePanelControllerImpl;
import com.oplus.systemui.qs.res.domain.util.StdQSTileViewBinder;
import com.oplus.systemui.statusbar.SysUiStateControllerImpl;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSImpl extends QSImpl {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSImpl";
    private final CentralSurfacesImpl centralSurfacesImpl;
    private Boolean isDarkMode;
    private Boolean isLargeFoldWithOpened;
    public OplusQSBottomViewController mBottomController;
    public OplusQuickStatusBarHeaderController mHeaderController;
    private OplusQSTileMediaContainerController mMediaContainerController;
    private MyDevicePanelControllerImpl mMyDeviceController;
    public OplusQSPanelContainerController mQsPanelContainerController;
    private final OplusQsImplHelper observerHelper;
    public OplusQSFakeStatusController oplusQSFakeStatusController;
    private final QSPanelOverScrollAnimationEx overScrollAnimationEx;
    private final PanelAnimationEx panelAnimationEx;
    private final QSHost qsHost;
    private final SysUiStateControllerImpl sysUiStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQSImpl(RemoteInputQuickSettingsDisabler remoteInputQuickSettingsDisabler, SysuiStatusBarStateController sysuiStatusBarStateController, CommandQueue commandQueue, MediaHost mediaHost, MediaHost mediaHost2, KeyguardBypassController keyguardBypassController, QSDisableFlagsLogger qSDisableFlagsLogger, DumpManager dumpManager, QSLogger qSLogger, LargeScreenShadeInterpolator largeScreenShadeInterpolator, ISysUiCustom iSysUiCustom, AmbientState ambientState, QSHost qSHost, PanelAnimationEx panelAnimationEx, QSPanelOverScrollAnimationEx qSPanelOverScrollAnimationEx, SysUiStateControllerImpl sysUiStateControllerImpl, CentralSurfacesImpl centralSurfacesImpl, OplusQsImplHelper oplusQsImplHelper) {
        super(remoteInputQuickSettingsDisabler, sysuiStatusBarStateController, commandQueue, mediaHost, mediaHost2, keyguardBypassController, qSDisableFlagsLogger, dumpManager, qSLogger, largeScreenShadeInterpolator, panelAnimationEx, qSPanelOverScrollAnimationEx);
        this.qsHost = qSHost;
        this.panelAnimationEx = panelAnimationEx;
        this.overScrollAnimationEx = qSPanelOverScrollAnimationEx;
        this.sysUiStateController = sysUiStateControllerImpl;
        this.centralSurfacesImpl = centralSurfacesImpl;
        this.observerHelper = oplusQsImplHelper;
        this.mSySUiCustom = iSysUiCustom;
        this.mAmbientState = ambientState;
    }

    private final void setDarkMode(Boolean bool) {
        Boolean bool2 = this.isDarkMode;
        if (bool2 == null) {
            this.isDarkMode = bool;
            return;
        }
        if (Intrinsics.areEqual(bool, bool2) || bool == null) {
            return;
        }
        this.isDarkMode = bool;
        OplusQuickStatusBarHeaderController oplusQuickStatusBarHeaderController = this.mHeaderController;
        if (oplusQuickStatusBarHeaderController == null) {
            oplusQuickStatusBarHeaderController = null;
        }
        oplusQuickStatusBarHeaderController.updateColor();
        OplusQSFooterViewController oplusQSFooterViewController = this.mFooter;
        if (oplusQSFooterViewController == null) {
            oplusQSFooterViewController = null;
        }
        if (oplusQSFooterViewController != null) {
            OplusQSFooterImpl oplusQSFooterImpl = (OplusQSFooterImpl) oplusQSFooterViewController.mView;
            oplusQSFooterImpl.mMoreIcon.setImageResource(R.drawable.status_bar_qs_footer_more_icon_no_theme);
            oplusQSFooterImpl.mSettingsButtonIcon.setImageResource(R.drawable.status_bar_qs_footer_settings_icon_no_theme);
            oplusQSFooterImpl.updateTextColor(QsColorUtil.getQsColorState());
        }
        OplusQSTileMediaContainerController oplusQSTileMediaContainerController = this.mMediaContainerController;
        if (oplusQSTileMediaContainerController != null) {
            oplusQSTileMediaContainerController.updateColor();
        }
        OplusQSPanelContainerController oplusQSPanelContainerController = this.mQsPanelContainerController;
        if (oplusQSPanelContainerController == null) {
            oplusQSPanelContainerController = null;
        }
        ((OplusQSPanelContainer) oplusQSPanelContainerController.mView).updateColor();
        OplusQSBottomViewController oplusQSBottomViewController = this.mBottomController;
        OplusQSBottomViewController oplusQSBottomViewController2 = oplusQSBottomViewController != null ? oplusQSBottomViewController : null;
        oplusQSBottomViewController2.getClass();
        oplusQSBottomViewController2.onQsColorStateChanged(QsColorUtil.getQsColorState());
    }

    private final void setDeviceListening(boolean z) {
        MyDevicePanelControllerImpl myDevicePanelControllerImpl = this.mMyDeviceController;
        if (myDevicePanelControllerImpl != null) {
            myDevicePanelControllerImpl.setDeviceListening(z);
        }
    }

    private final void setLargeFoldWithOpened(Boolean bool) {
        Boolean bool2 = this.isLargeFoldWithOpened;
        if (bool2 == null) {
            this.isLargeFoldWithOpened = bool;
        } else {
            if (Intrinsics.areEqual(bool, bool2) || bool == null) {
                return;
            }
            this.isLargeFoldWithOpened = bool;
            QSFragmentHelper.getInstance().onQsClosingBegin();
            QSFragmentHelper.getInstance().onQsClosingEnd();
        }
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl, com.android.systemui.plugins.qs.QS
    public final void animateHeaderSlidingOut() {
        final QSFragmentHelper qSFragmentHelper = QSFragmentHelper.getInstance();
        OplusQSContainerImpl oplusQSContainerImpl = qSFragmentHelper.mContainer;
        float f = (oplusQSContainerImpl == null || oplusQSContainerImpl.getController() == null) ? 0 : -((int) qSFragmentHelper.mContainer.getController().calcExpansionHeight(qSFragmentHelper.mLastQSExpansion));
        if (qSFragmentHelper.mQs.getView().getY() == f) {
            return;
        }
        qSFragmentHelper.mQs.setHeaderListening(false);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, "QSFragmentHelper", "animateHeaderSlidingOut setHeaderListening false");
        }
        OplusQSImpl oplusQSImpl = qSFragmentHelper.mQs;
        oplusQSImpl.mHeaderAnimating = true;
        oplusQSImpl.getView().animate().y(f).setStartDelay(0L).setDuration(360L).setInterpolator(Interpolators.FAST_OUT_SLOW_IN).setListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.qs.helper.QSFragmentHelper.1
            public AnonymousClass1() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (QSFragmentHelper.this.mQs.getView() != null) {
                    QSFragmentHelper.this.mQs.getView().animate().setListener(null);
                }
                OplusQSImpl oplusQSImpl2 = QSFragmentHelper.this.mQs;
                oplusQSImpl2.mHeaderAnimating = false;
                oplusQSImpl2.updateQsState();
            }
        }).start();
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl
    public Boolean forbidQsExpansion() {
        return Boolean.valueOf(this.mPanelAnimationEx.getUseLayeredAnimation() ? this.mOverScrollAnimationEx.forbidQsExpansion() : QSFragmentHelper.getInstance().forbidQsExpansion());
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl, com.android.systemui.plugins.qs.QS
    public int getQsMinExpansionHeight() {
        ISysUiCustom iSysUiCustom = this.mSySUiCustom;
        if (iSysUiCustom == null || !iSysUiCustom.usingSysUiCustom()) {
            return super.getQsMinExpansionHeight();
        }
        boolean z = this.mInSplitShade;
        IQSContainerImplController iQSContainerImplController = this.mQSContainerImplController;
        return (int) (z ? ((OplusQSContainerImplController) iQSContainerImplController).calcExpansionHeight(1.0f) : ((OplusQSContainerImplController) iQSContainerImplController).calcExpansionHeight(0.0f));
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl, com.android.systemui.plugins.qs.QS
    public final void hideImmediately() {
        float translationYValue;
        ISysUiCustom iSysUiCustom = this.mSySUiCustom;
        if (iSysUiCustom == null || !iSysUiCustom.usingSysUiCustom()) {
            return;
        }
        getView().animate().cancel();
        View view = getView();
        if (this.panelAnimationEx.getUseLayeredAnimation()) {
            translationYValue = this.panelAnimationEx.getTranslationYValue().getTranslationYValue();
        } else {
            translationYValue = -((OplusQSContainerImplController) this.mQSContainerImplController).calcExpansionHeight(this.mLastQSExpansion);
        }
        view.setY(translationYValue);
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl
    public final void notifyCustomizeChanged() {
        ISysUiCustom iSysUiCustom = this.mSySUiCustom;
        if (iSysUiCustom == null || !iSysUiCustom.usingSysUiCustom()) {
            super.notifyCustomizeChanged();
            return;
        }
        this.mQSContainerImplController.setCustomizing(isCustomizing());
        QS.HeightListener heightListener = this.mPanelView;
        if (heightListener != null) {
            heightListener.onQsHeightChanged();
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("isCustom:", ((OplusQSCustomizerController) this.mQSCustomizerController).isCustomizing()), null, 8);
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl
    public void onComponentCreated(QSComponent qSComponent, Bundle bundle) {
        View viewInflate;
        QSFragmentHelper qSFragmentHelper = QSFragmentHelper.getInstance();
        View rootView = qSComponent.getRootView();
        qSFragmentHelper.mQs = this;
        qSFragmentHelper.mContainer = (OplusQSContainerImpl) rootView.findViewById(R.id.quick_settings_container);
        qSFragmentHelper.mQSBottom = (OplusQSBottomImpl) rootView.findViewById(R.id.qs_bottom);
        qSFragmentHelper.mFooter = (OplusQSFooterImpl) rootView.findViewById(R.id.qs_footer);
        qSFragmentHelper.mTileMediaContainer = (OplusQSTileMediaContainer) rootView.findViewById(R.id.oplus_qs_tile_media_container);
        qSFragmentHelper.mQSPanel = (QSPanel) rootView.findViewById(R.id.quick_settings_panel);
        qSFragmentHelper.mQSCustomizer = (OplusQSCustomizer) rootView.findViewById(R.id.qs_customize);
        qSFragmentHelper.mQSPanelScrollView = (OplusQSPanelContainer) rootView.findViewById(R.id.expanded_qs_scroll_view);
        qSFragmentHelper.mHeader = (OplusQuickStatusBarHeader) rootView.findViewById(R.id.header);
        qSFragmentHelper.mHeaderPanel = (QuickQSPanel) rootView.findViewById(R.id.quick_qs_panel);
        qSFragmentHelper.mBackground = rootView.findViewById(R.id.quick_settings_background);
        qSFragmentHelper.mBrightness = rootView.findViewById(R.id.qs_brightness);
        qSFragmentHelper.mTouchSlop = ViewConfiguration.get(rootView.getContext()).getScaledTouchSlop();
        qSFragmentHelper.mOverscrollDistance = rootView.getContext().getResources().getDisplayMetrics().heightPixels;
        qSFragmentHelper.mMaximumVelocity = ViewConfiguration.get(rootView.getContext()).getScaledMaximumFlingVelocity();
        qSFragmentHelper.mHlTileOneHolder = rootView.findViewById(R.id.hl_tile_one_holder);
        qSFragmentHelper.mHlTileTwoHolder = rootView.findViewById(R.id.hl_tile_two_holder);
        qSFragmentHelper.mQsMediaContainer = rootView.findViewById(R.id.media_container);
        QSFeatureOption.INSTANCE.getClass();
        if (QSFeatureOption.isSupportVolumeSeekBar()) {
            qSFragmentHelper.mSeekbarContainer = rootView.findViewById(R.id.seekbar_container);
        }
        qSFragmentHelper.mMoreButton = rootView.findViewById(R.id.more_button);
        qSFragmentHelper.mQsFooterClock = rootView.findViewById(R.id.qs_footer_clock);
        qSFragmentHelper.mQsFooterCarrier = rootView.findViewById(R.id.qs_footer_carrier_text);
        qSFragmentHelper.mSettingButton = rootView.findViewById(R.id.settings_button);
        qSFragmentHelper.mOplusDate = rootView.findViewById(R.id.oplus_date);
        qSFragmentHelper.resetSpringBack();
        qSFragmentHelper.abortAnimation();
        qSFragmentHelper.mDeltaY = 0.0f;
        qSFragmentHelper.applyAccentColor(rootView.getContext());
        qSFragmentHelper.applyDynamicFontVariationConfig(rootView.getResources().getConfiguration());
        super.onComponentCreated(qSComponent, bundle);
        this.observerHelper.registerObserver(getContext());
        boolean z = qSComponent instanceof OplusQSFragmentComponent;
        SysuiStatusBarStateController sysuiStatusBarStateController = this.mStatusBarStateController;
        if (z) {
            setDarkMode(Boolean.valueOf(OplusDarkModeUtil.isNightMode(getContext())));
            FeatureOption.INSTANCE.getClass();
            setLargeFoldWithOpened(Boolean.valueOf(FeatureOption.isFoldDevice() && !FeatureOption.isFoldRemapDisabled() && DeviceUtil.shouldUseLargeFoldConfig(getContext().getResources())));
            OplusQSFragmentComponent oplusQSFragmentComponent = (OplusQSFragmentComponent) qSComponent;
            OplusQuickStatusBarHeaderController qSHeaderController = oplusQSFragmentComponent.getQSHeaderController();
            this.mHeaderController = qSHeaderController;
            if (qSHeaderController == null) {
                qSHeaderController = null;
            }
            qSHeaderController.init();
            IQSContainerImplController iQSContainerImplController = this.mQSContainerImplController;
            OplusQuickStatusBarHeaderController oplusQuickStatusBarHeaderController = this.mHeaderController;
            if (oplusQuickStatusBarHeaderController == null) {
                oplusQuickStatusBarHeaderController = null;
            }
            iQSContainerImplController.attchQsNode(oplusQuickStatusBarHeaderController);
            OplusQSFooterViewController oplusQSFooterViewController = this.mFooter;
            if (oplusQSFooterViewController != null) {
                this.mQSContainerImplController.attchQsNode(oplusQSFooterViewController);
            }
            this.oplusQSFakeStatusController = oplusQSFragmentComponent.getQSFakeStatusController();
            OplusQSTileMediaContainerController qSTileMediaContainerController = oplusQSFragmentComponent.getQSTileMediaContainerController();
            this.mMediaContainerController = qSTileMediaContainerController;
            if (qSTileMediaContainerController != null) {
                qSTileMediaContainerController.init();
            }
            OplusQSTileMediaContainerController oplusQSTileMediaContainerController = this.mMediaContainerController;
            if (oplusQSTileMediaContainerController != null) {
                this.mQSContainerImplController.attchQsNode(oplusQSTileMediaContainerController);
            }
            OplusQSPanelContainerController qsPanelContainerController = oplusQSFragmentComponent.getQsPanelContainerController();
            this.mQsPanelContainerController = qsPanelContainerController;
            if (qsPanelContainerController == null) {
                qsPanelContainerController = null;
            }
            qsPanelContainerController.init();
            IQSContainerImplController iQSContainerImplController2 = this.mQSContainerImplController;
            OplusQSPanelContainerController oplusQSPanelContainerController = this.mQsPanelContainerController;
            if (oplusQSPanelContainerController == null) {
                oplusQSPanelContainerController = null;
            }
            iQSContainerImplController2.attchQsNode(oplusQSPanelContainerController);
            OplusQSBottomViewController qsBottomController = oplusQSFragmentComponent.getQsBottomController();
            this.mBottomController = qsBottomController;
            if (qsBottomController == null) {
                qsBottomController = null;
            }
            qsBottomController.init();
            OplusQSBottomViewController oplusQSBottomViewController = this.mBottomController;
            if (oplusQSBottomViewController == null) {
                oplusQSBottomViewController = null;
            }
            oplusQSBottomViewController.attachPagedLayout(getQSPanelController().getTileLayout());
            IQSContainerImplController iQSContainerImplController3 = this.mQSContainerImplController;
            OplusQSBottomViewController oplusQSBottomViewController2 = this.mBottomController;
            if (oplusQSBottomViewController2 == null) {
                oplusQSBottomViewController2 = null;
            }
            iQSContainerImplController3.attchQsNode(oplusQSBottomViewController2);
            Object obj = this.mContainer;
            if (obj instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) obj;
                if (FeatureOption.isSupportMyDevice()) {
                    OplusNotificationLogger.logDevicePanel(TAG, "initMyDevicePanel");
                    ViewStub viewStub = (ViewStub) viewGroup.findViewById(R.id.mydevice_panel_stub);
                    if (viewStub != null && (viewInflate = viewStub.inflate()) != null) {
                        MyDevicePanel myDevicePanel = (MyDevicePanel) viewInflate;
                        MyDevicePanelControllerImpl myDevicePanelControllerImpl = new MyDevicePanelControllerImpl(myDevicePanel);
                        myDevicePanelControllerImpl.init();
                        QSFragmentHelper.getInstance().setmMyDevicePanel(myDevicePanel);
                        this.mQSContainerImplController.attchQsNode(myDevicePanelControllerImpl);
                        this.mMyDeviceController = myDevicePanelControllerImpl;
                    }
                }
            }
            QSFragmentHelper.getInstance().setHost(this.qsHost);
            IQSAnimator iQSAnimator = qSComponent.getIQSAnimator();
            if (iQSAnimator instanceof OplusQSAnimator) {
                ((OplusQSAnimator) iQSAnimator).updateAnimators();
            }
            if (bundle != null) {
                setQsVisible(bundle.getBoolean("visible"));
                setExpanded(bundle.getBoolean("expanded"));
                setListening(bundle.getBoolean("listening"));
                setEditLocation(getView());
                this.mQSCustomizerController.restoreInstanceState(bundle);
                if (this.mQsExpanded) {
                    this.mQSPanelController.getTileLayout().restoreInstanceState(bundle);
                }
            }
            if (sysuiStatusBarStateController.getState() == 0) {
                ShadeViewController shadeViewController = this.centralSurfacesImpl.getShadeViewController();
                NotificationPanelViewController notificationPanelViewController = shadeViewController instanceof NotificationPanelViewController ? (NotificationPanelViewController) shadeViewController : null;
                if (notificationPanelViewController != null) {
                    notificationPanelViewController.collapseNotifPanelWithoutAnimate();
                }
            }
            QSPanelController qSPanelController = this.mQSPanelController;
            QuickQSPanelController quickQSPanelController = this.mQuickQSPanelController;
            QSImpl.ListeningAndVisibilityLifecycleOwner listeningAndVisibilityLifecycleOwner = this.mListeningAndVisibilityLifecycleOwner;
            StdQSTileViewBinder.collectTileViewRes(qSPanelController, quickQSPanelController, listeningAndVisibilityLifecycleOwner);
            StdQSTileViewBinder.collectMediaPanelRes(this.mMediaContainerController, listeningAndVisibilityLifecycleOwner);
            StdQSTileViewBinder.collectFooterButton(this.mFooter, listeningAndVisibilityLifecycleOwner);
            OplusQSBottomViewController oplusQSBottomViewController3 = this.mBottomController;
            StdQSTileViewBinder.collectSecurityFooter(oplusQSBottomViewController3 != null ? oplusQSBottomViewController3 : null, listeningAndVisibilityLifecycleOwner);
        }
        onStateChanged(sysuiStatusBarStateController.getState());
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDarkMode(Boolean.valueOf(OplusDarkModeUtil.isNightMode(getContext())));
        FeatureOption.INSTANCE.getClass();
        setLargeFoldWithOpened(Boolean.valueOf(FeatureOption.isFoldDevice() && !FeatureOption.isFoldRemapDisabled() && DeviceUtil.shouldUseLargeFoldConfig(getContext().getResources())));
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl
    public final void onDestroy() {
        super.onDestroy();
        if (getView() != null) {
            getView().removeOnLayoutChangeListener(this.mOnLayoutChangeListener);
        }
        QSFragmentHelper qSFragmentHelper = QSFragmentHelper.getInstance();
        OplusQSPanelContainer oplusQSPanelContainer = qSFragmentHelper.mQSPanelScrollView;
        if (oplusQSPanelContainer != null) {
            oplusQSPanelContainer.setOnScrollChangeListener(null);
        }
        qSFragmentHelper.hideCouiPopup();
        qSFragmentHelper.mContainer = null;
        this.observerHelper.unRegisterObserver(getContext());
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl
    public final void resetSpringBack() {
        QSFragmentHelper.getInstance().resetSpringBack();
        QSFragmentHelper.getInstance().abortAnimation();
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl, com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl
    public void setBrightnessMirrorController(MirrorController mirrorController) {
        ISysUiCustom iSysUiCustom = this.mSySUiCustom;
        if (iSysUiCustom == null || !iSysUiCustom.usingSysUiCustom()) {
            super.setBrightnessMirrorController(mirrorController);
            return;
        }
        QSFeatureOption.INSTANCE.getClass();
        if (QSFeatureOption.isSupportVolumeSeekBar()) {
            OplusQSTileMediaContainerController oplusQSTileMediaContainerController = this.mMediaContainerController;
            if (oplusQSTileMediaContainerController != null) {
                oplusQSTileMediaContainerController.setBrightnessMirror(mirrorController);
                return;
            }
            return;
        }
        OplusQSBottomViewController oplusQSBottomViewController = this.mBottomController;
        if (oplusQSBottomViewController == null) {
            oplusQSBottomViewController = null;
        }
        oplusQSBottomViewController.setBrightnessMirror(mirrorController);
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl
    public void setEditLocation(View view) {
        View viewFindViewById = view.findViewById(R.id.more_button);
        if (viewFindViewById == null) {
            return;
        }
        int[] locationOnScreen = viewFindViewById.getLocationOnScreen();
        int i = locationOnScreen[0];
        viewFindViewById.getWidth();
        int i2 = locationOnScreen[1];
        viewFindViewById.getHeight();
        ((OplusQSCustomizer) ((OplusQSCustomizerController) this.mQSCustomizerController).mView).getClass();
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl
    public void setHeaderListening(boolean z) {
        ISysUiCustom iSysUiCustom = this.mSySUiCustom;
        if (iSysUiCustom == null || !iSysUiCustom.usingSysUiCustom()) {
            super.setHeaderListening(z);
        }
        if ((this.mListening && this.mQsVisible) != (z && this.mQsVisible) && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusQSImpl-->", "SystemUi--QuickSettings", TextFieldImplKt$$ExternalSyntheticOutline0.m("setHeaderListening ", " listening=", " mQsVisible=", z && this.mQsVisible, z), this.mQsVisible);
        }
        OplusQuickStatusBarHeaderController oplusQuickStatusBarHeaderController = this.mHeaderController;
        if (oplusQuickStatusBarHeaderController == null) {
            oplusQuickStatusBarHeaderController = null;
        }
        oplusQuickStatusBarHeaderController.setListening(z && this.mQsVisible);
        OplusQSFooterViewController oplusQSFooterViewController = this.mFooter;
        if (oplusQSFooterViewController != null) {
            oplusQSFooterViewController.setListening(z && this.mQsVisible);
        }
        OplusQSTileMediaContainerController oplusQSTileMediaContainerController = this.mMediaContainerController;
        if (oplusQSTileMediaContainerController != null) {
            oplusQSTileMediaContainerController.setListening(z && this.mQsVisible);
        }
        this.mQuickQSPanelController.setListening(z && this.mQsVisible);
        OplusQSBottomViewController oplusQSBottomViewController = this.mBottomController;
        (oplusQSBottomViewController != null ? oplusQSBottomViewController : null).setListening(z && this.mQsVisible);
        setDeviceListening(z && this.mQsVisible);
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl, com.android.systemui.plugins.qs.QS
    public void setHeightOverride(int i) {
        ISysUiCustom iSysUiCustom = this.mSySUiCustom;
        if (iSysUiCustom == null || !iSysUiCustom.usingSysUiCustom()) {
            super.setHeightOverride(i);
        }
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl
    public void setKeyguardShowingInner(boolean z) {
        QSFragmentHelper.getInstance().setKeyguardShowing(z);
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl
    public /* bridge */ /* synthetic */ void setLastQSExpansion(Float f) {
        setLastQSExpansion(f.floatValue());
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl, com.android.systemui.plugins.qs.QS
    public void setListening(boolean z) {
        ISysUiCustom iSysUiCustom = this.mSySUiCustom;
        if (iSysUiCustom == null || !iSysUiCustom.usingSysUiCustom()) {
            super.setListening(z);
        }
        boolean z2 = this.mQsVisible;
        if (z2 && this.mListening != z2 && z && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("setListening: listening=true mQsVisible=", "OplusQSImpl-->", "SystemUi--QuickSettings", this.mQsVisible);
        }
        super.setListening(z);
        QSFragmentHelper.getInstance().setListening(z);
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl
    public void setQsDeviceExpansion(float f) {
        MyDevicePanelControllerImpl myDevicePanelControllerImpl = this.mMyDeviceController;
        if (myDevicePanelControllerImpl != null) {
            myDevicePanelControllerImpl.setQsDeviceExpansion(f);
        }
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl, com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
        super.setQsTiles(strArr);
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl, com.android.systemui.plugins.qs.QS
    public void setQsVisible(boolean z) {
        if (this.mQsVisible != z && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusQSImpl-->", "SystemUi--QuickSettings", TextFieldImplKt$$ExternalSyntheticOutline0.m("setQsVisible ", " mListening=", " mQsVisible=", z, this.mListening), this.mQsVisible);
        }
        boolean z2 = this.mQsVisible;
        super.setQsVisible(z);
        ShadeViewController shadeViewController = this.centralSurfacesImpl.getShadeViewController();
        NotificationPanelViewController notificationPanelViewController = shadeViewController instanceof NotificationPanelViewController ? (NotificationPanelViewController) shadeViewController : null;
        boolean z3 = false;
        boolean z4 = (notificationPanelViewController != null ? notificationPanelViewController.getExpandedFraction() : 0.0f) > 0.0f;
        if (z2 != this.mQsVisible) {
            setHeaderListening(z);
        }
        SysUiStateControllerImpl sysUiStateControllerImpl = this.sysUiStateController;
        if (z && z4) {
            z3 = true;
        }
        OplusQSFakeStatusController oplusQSFakeStatusController = this.oplusQSFakeStatusController;
        sysUiStateControllerImpl.onExpandedChanged(z3, (oplusQSFakeStatusController != null ? oplusQSFakeStatusController : null).getView());
        if (z) {
            return;
        }
        if (isKeyguardState() || !z4) {
            QSFragmentHelper.getInstance().onQsClosingEnd();
        }
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl, com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl, com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
        super.setTopAppHidesStatusBar(z);
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl, com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
    }

    @Override // com.android.systemui.qs.deprecated.QSImpl
    public final void updateQsState() {
        boolean z = true;
        boolean z2 = this.mQsExpanded || this.mInSplitShade;
        boolean z3 = z2 || this.mStackScrollerOverscrolling || this.mHeaderAnimating;
        this.mQSPanelController.setExpanded(z2);
        boolean z4 = isKeyguardState() || this.mStatusBarStateController.getCurrentOrUpcomingState() == 2;
        this.mQuickQSPanelController.setExpanded(!(!z4 || this.mHeaderAnimating || this.mShowCollapsedOnKeyguard) || (z2 && !this.mStackScrollerOverscrolling));
        this.mFooter.setExpanded(!(!z4 || this.mHeaderAnimating || this.mShowCollapsedOnKeyguard) || (z2 && !this.mStackScrollerOverscrolling));
        OplusQSTileMediaContainerController oplusQSTileMediaContainerController = this.mMediaContainerController;
        if (oplusQSTileMediaContainerController != null) {
            oplusQSTileMediaContainerController.setExpanded(!(!z4 || this.mHeaderAnimating || this.mShowCollapsedOnKeyguard) || (z2 && !this.mStackScrollerOverscrolling));
        }
        this.mQSPanelController.setVisibility(z3 ? 0 : 4);
        QSFragmentHelper qSFragmentHelper = QSFragmentHelper.getInstance();
        boolean z5 = this.mQsExpanded;
        boolean z6 = this.mHeaderAnimating;
        boolean z7 = this.mQsDisabled;
        qSFragmentHelper.mIsExpanded = z5;
        if (z7 || (!z5 && z4 && !z6)) {
            z = false;
        }
        OplusQSContainerImpl oplusQSContainerImpl = qSFragmentHelper.mContainer;
        if (oplusQSContainerImpl != null) {
            oplusQSContainerImpl.setVisibility(z ? 0 : 4);
        }
        qSFragmentHelper.hideCouiPopup();
    }

    public void setLastQSExpansion(float f) {
        QSFragmentHelper.getInstance().setLastQSExpansion(f);
    }
}
