package com.oplus.systemui.qs;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.android.systemui.plugins.qs.QSVolume;
import com.android.systemui.qs.ExpandableNode;
import com.android.systemui.qs.QSNode;
import com.android.systemui.qs.brightness.BrightnessMirrorHandler;
import com.android.systemui.qs.brightness.BrightnessSliderController;
import com.android.systemui.qs.brightness.IBrightnessSliderController;
import com.android.systemui.qs.brightness.MirrorController;
import com.android.systemui.qs.deprecated.brightness.BrightnessController;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.qs.OplusQSTileMediaContainer;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController;
import com.oplus.systemui.qs.base.widget.QsViewBackgroundKt;
import com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView;
import com.oplus.systemui.qs.media.OplusQsMediaPanelViewController;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.qs.slider.OplusQSVolumeDialogController;
import com.oplus.systemui.qs.slider.OplusQsBrightnessSliderController;
import com.oplus.systemui.qs.slider.OplusQsVolumeController;
import com.oplus.systemui.qs.utils.OplusQSDisplayModeUtils;
import com.oplus.systemui.qs.utils.SpringOverScroller;
import com.oplus.systemui.qs.widget.OplusQsToggleSliderLayout;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSTileMediaContainerController extends ViewController implements QSNode {
    public static final Companion Companion = new Companion();
    private static final String QS_SHOW_BRIGHTNESS = "qs_show_brightness";
    private final Lazy brightnessDialogController;
    private final BrightnessController.Factory brightnessFactory;
    private final View.OnClickListener brightnessLayoutClickListener;
    private final View.OnLongClickListener brightnessLayoutLongClickListener;
    private final BrightnessSliderController.Factory brightnessSliderFactory;
    public int mBottomGap;
    private ViewGroup mBrightnessContainer;
    private BrightnessController mBrightnessController;
    private BrightnessMirrorHandler mBrightnessMirrorHandler;
    private IBrightnessSliderController mBrightnessSliderController;
    public boolean mCustomizing;
    public boolean mIsMediaMode;
    private final OplusQSTileMediaContainerController$mSuperPowerObserver$1 mSuperPowerObserver;
    public int mTopGap;
    private final TunerService mTunerService;
    private QSVolume mVolumeController;
    private OplusQsVolumeSliderController mVolumeSliderController;
    private final OplusQsMediaPanelViewController mediaPanelViewController;
    private final TunerService.Tunable tunable;
    private final Lazy volumeDialogController;
    private final View.OnClickListener volumeLayoutClickListener;
    private final View.OnLongClickListener volumeLayoutLongClickListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OplusQsVolumeSliderControllerFactory {
        private final Looper bgLooper;
        private final Handler mainHandler;
        private final UserContextProvider userContextProvider;

        public OplusQsVolumeSliderControllerFactory(Looper looper, Handler handler, UserContextProvider userContextProvider) {
            this.bgLooper = looper;
            this.mainHandler = handler;
            this.userContextProvider = userContextProvider;
        }

        public final OplusQsVolumeSliderController create(OplusQsToggleSliderLayout oplusQsToggleSliderLayout, QSVolume qSVolume) {
            Handler handler = this.mainHandler;
            Handler handler2 = new Handler(this.bgLooper);
            OplusQSTileMediaContainerController$OplusQsVolumeSliderControllerFactory$create$1 oplusQSTileMediaContainerController$OplusQsVolumeSliderControllerFactory$create$1 = new OplusQSTileMediaContainerController$OplusQsVolumeSliderControllerFactory$create$1();
            oplusQSTileMediaContainerController$OplusQsVolumeSliderControllerFactory$create$1.this$0 = this;
            VarHandle.storeStoreFence();
            return new OplusQsVolumeSliderController(oplusQsToggleSliderLayout, qSVolume, handler, handler2, oplusQSTileMediaContainerController$OplusQsVolumeSliderControllerFactory$create$1);
        }

        public final UserContextProvider getUserContextProvider() {
            return this.userContextProvider;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSTileMediaContainerController$onInit$1, reason: invalid class name */
    public final class AnonymousClass1 implements ViewController.OnConfigurationChangedListener {
        public /* synthetic */ OplusQSTileMediaContainerController this$0;

        @Override // com.android.systemui.util.ViewController.OnConfigurationChangedListener
        public final void onConfigurationChange(Configuration configuration) {
            OplusQSTileMediaContainerController oplusQSTileMediaContainerController = this.this$0;
            oplusQSTileMediaContainerController.updateResources(oplusQSTileMediaContainerController.getResources());
        }
    }

    public OplusQSTileMediaContainerController(OplusQSTileMediaContainer oplusQSTileMediaContainer, OplusQsVolumeController.Factory factory, OplusQsVolumeSliderControllerFactory oplusQsVolumeSliderControllerFactory, BrightnessController.Factory factory2, BrightnessSliderController.Factory factory3, TunerService tunerService, OplusQsMediaPanelViewController oplusQsMediaPanelViewController, Lazy lazy, Lazy lazy2) {
        super(oplusQSTileMediaContainer);
        this.brightnessFactory = factory2;
        this.brightnessSliderFactory = factory3;
        this.mTunerService = tunerService;
        this.mediaPanelViewController = oplusQsMediaPanelViewController;
        this.brightnessDialogController = lazy;
        this.volumeDialogController = lazy2;
        int i = 1;
        OplusQSTileMediaContainerController$volumeLayoutClickListener$1 oplusQSTileMediaContainerController$volumeLayoutClickListener$1 = new OplusQSTileMediaContainerController$volumeLayoutClickListener$1(i);
        oplusQSTileMediaContainerController$volumeLayoutClickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.brightnessLayoutClickListener = oplusQSTileMediaContainerController$volumeLayoutClickListener$1;
        OplusQSTileMediaContainerController$volumeLayoutLongClickListener$1 oplusQSTileMediaContainerController$volumeLayoutLongClickListener$1 = new OplusQSTileMediaContainerController$volumeLayoutLongClickListener$1(i);
        oplusQSTileMediaContainerController$volumeLayoutLongClickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.brightnessLayoutLongClickListener = oplusQSTileMediaContainerController$volumeLayoutLongClickListener$1;
        int i2 = 0;
        OplusQSTileMediaContainerController$volumeLayoutClickListener$1 oplusQSTileMediaContainerController$volumeLayoutClickListener$12 = new OplusQSTileMediaContainerController$volumeLayoutClickListener$1(i2);
        oplusQSTileMediaContainerController$volumeLayoutClickListener$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.volumeLayoutClickListener = oplusQSTileMediaContainerController$volumeLayoutClickListener$12;
        OplusQSTileMediaContainerController$volumeLayoutLongClickListener$1 oplusQSTileMediaContainerController$volumeLayoutLongClickListener$12 = new OplusQSTileMediaContainerController$volumeLayoutLongClickListener$1(i2);
        oplusQSTileMediaContainerController$volumeLayoutLongClickListener$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.volumeLayoutLongClickListener = oplusQSTileMediaContainerController$volumeLayoutLongClickListener$12;
        OplusQSTileMediaContainerController$tunable$1 oplusQSTileMediaContainerController$tunable$1 = new OplusQSTileMediaContainerController$tunable$1();
        oplusQSTileMediaContainerController$tunable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.tunable = oplusQSTileMediaContainerController$tunable$1;
        OplusQSTileMediaContainerController$mSuperPowerObserver$1 oplusQSTileMediaContainerController$mSuperPowerObserver$1 = new OplusQSTileMediaContainerController$mSuperPowerObserver$1();
        oplusQSTileMediaContainerController$mSuperPowerObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSuperPowerObserver = oplusQSTileMediaContainerController$mSuperPowerObserver$1;
        QSFeatureOption.INSTANCE.getClass();
        if (QSFeatureOption.isSupportVolumeSeekBar()) {
            this.mBrightnessContainer = oplusQSTileMediaContainer != null ? (ViewGroup) oplusQSTileMediaContainer.findViewById(R.id.brightness_seekbar_container) : null;
            IBrightnessSliderController iBrightnessSliderControllerCreate = factory3.create(getContext(), this.mBrightnessContainer);
            this.mBrightnessSliderController = iBrightnessSliderControllerCreate;
            BrightnessController brightnessControllerCreate = factory2.create(iBrightnessSliderControllerCreate);
            this.mBrightnessController = brightnessControllerCreate;
            this.mBrightnessMirrorHandler = new BrightnessMirrorHandler(brightnessControllerCreate);
            IBrightnessSliderController iBrightnessSliderController = this.mBrightnessSliderController;
            OplusQsBrightnessSliderController oplusQsBrightnessSliderController = iBrightnessSliderController instanceof OplusQsBrightnessSliderController ? (OplusQsBrightnessSliderController) iBrightnessSliderController : null;
            if (oplusQsBrightnessSliderController != null) {
                oplusQsBrightnessSliderController.setOnLayoutClickListener(oplusQSTileMediaContainerController$volumeLayoutClickListener$1);
                oplusQsBrightnessSliderController.setLongClickListener(oplusQSTileMediaContainerController$volumeLayoutLongClickListener$1);
            }
            QSVolume qSVolumeCreate = factory.create();
            OplusQsVolumeSliderController oplusQsVolumeSliderControllerCreate = oplusQsVolumeSliderControllerFactory.create(oplusQSTileMediaContainer != null ? (OplusQsToggleSliderLayout) oplusQSTileMediaContainer.findViewById(R.id.volume_seekbar_container) : null, qSVolumeCreate);
            this.mVolumeController = qSVolumeCreate;
            this.mVolumeSliderController = oplusQsVolumeSliderControllerCreate;
            if (oplusQsVolumeSliderControllerCreate != null) {
                oplusQsVolumeSliderControllerCreate.setOnLayoutClickListener(oplusQSTileMediaContainerController$volumeLayoutClickListener$12);
            }
            OplusQsVolumeSliderController oplusQsVolumeSliderController = this.mVolumeSliderController;
            if (oplusQsVolumeSliderController != null) {
                oplusQsVolumeSliderController.setLongClickListener(oplusQSTileMediaContainerController$volumeLayoutLongClickListener$12);
            }
        }
    }

    public static final void access$showVolumeDetailDialog(OplusQSTileMediaContainerController oplusQSTileMediaContainerController) {
        QSVolume qSVolume = oplusQSTileMediaContainerController.mVolumeController;
        if (qSVolume != null) {
            ((OplusQSVolumeDialogController) oplusQSTileMediaContainerController.volumeDialogController.get()).setQsVolume(qSVolume);
        }
        ((OplusQSVolumeDialogController) oplusQSTileMediaContainerController.volumeDialogController.get()).setFromSliderController(oplusQSTileMediaContainerController.mVolumeSliderController);
        OplusQSVolumeDialogController oplusQSVolumeDialogController = (OplusQSVolumeDialogController) oplusQSTileMediaContainerController.volumeDialogController.get();
        OplusQsVolumeSliderController oplusQsVolumeSliderController = oplusQSTileMediaContainerController.mVolumeSliderController;
        oplusQSVolumeDialogController.showDialog(oplusQsVolumeSliderController != null ? oplusQsVolumeSliderController.getExpandableView() : null);
    }

    public static final void access$updateViewVisibilityForTuningValue(OplusQSTileMediaContainerController oplusQSTileMediaContainerController, String str, String str2) {
        ViewGroup viewGroup;
        if (!QS_SHOW_BRIGHTNESS.equals(str) || (viewGroup = oplusQSTileMediaContainerController.mBrightnessContainer) == null) {
            return;
        }
        viewGroup.setVisibility(TunerService.parseIntegerSwitch(str2, true) ? 0 : 8);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        MirrorController mirrorController;
        printWriter.println("QSTileMediaContainerController: ");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "    mIsMediaMode: ", this.mIsMediaMode);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "    mCustomizing: ", this.mCustomizing);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("    mTopGap: ", this.mTopGap, printWriter);
        printWriter.println("    mBottomGap: " + this.mBottomGap);
        printWriter.println("    mCollapseHeight: " + getCollapseHeight());
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("    mExpandHeight: ", getExpandHeight(), printWriter);
        OplusQSTileMediaContainer oplusQSTileMediaContainer = (OplusQSTileMediaContainer) this.mView;
        if (oplusQSTileMediaContainer != null) {
            printWriter.println("    translationY: " + oplusQSTileMediaContainer.getTranslationY());
            SpringOverScroller springOverScroller = oplusQSTileMediaContainer.getSpringOverScroller();
            printWriter.println("    couiCurrY: " + (springOverScroller != null ? Integer.valueOf(springOverScroller.getCOUICurrY()) : null));
        }
        BrightnessMirrorHandler brightnessMirrorHandler = this.mBrightnessMirrorHandler;
        Object toggleSlider = (brightnessMirrorHandler == null || (mirrorController = brightnessMirrorHandler.getMirrorController()) == null) ? null : mirrorController.getToggleSlider();
        IBrightnessSliderController iBrightnessSliderController = toggleSlider instanceof IBrightnessSliderController ? (IBrightnessSliderController) toggleSlider : null;
        if (iBrightnessSliderController != null) {
            printWriter.println("StdQSMirrorBrightnessSlider:");
            printWriter.println("    sliderMax: " + iBrightnessSliderController.getMax());
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m("    sliderProgress: ", iBrightnessSliderController.getValue(), printWriter);
        }
    }

    @Override // com.android.systemui.qs.QSNode
    public View getAnimatorView() {
        OplusQSTileMediaContainer oplusQSTileMediaContainer = (OplusQSTileMediaContainer) this.mView;
        if (oplusQSTileMediaContainer != null) {
            return oplusQSTileMediaContainer.getAnimatorView();
        }
        return null;
    }

    @Override // com.android.systemui.qs.ExpandableNode
    public final float getBottomGap() {
        return this.mBottomGap;
    }

    @Override // com.android.systemui.qs.QSNode, com.android.systemui.qs.ExpandableNode
    public int getCollapseHeight() {
        OplusQSTileMediaContainer oplusQSTileMediaContainer = (OplusQSTileMediaContainer) this.mView;
        if (oplusQSTileMediaContainer != null) {
            return oplusQSTileMediaContainer.getHeight();
        }
        return 0;
    }

    @Override // com.android.systemui.qs.QSNode, com.android.systemui.qs.ExpandableNode
    public /* bridge */ /* synthetic */ int getExpandHeight() {
        return super.getExpandHeight();
    }

    @Override // com.android.systemui.qs.QSNode
    public int getFloorCount() {
        if (!this.mIsMediaMode) {
            return 1;
        }
        QSFeatureOption.INSTANCE.getClass();
        if (!QSFeatureOption.isSupportVolumeSeekBar()) {
            return 1;
        }
        FeatureOption.INSTANCE.getClass();
        return ((FeatureOption.isFoldDevice() && !FeatureOption.isFoldRemapDisabled() && DeviceStateController.getInstance().isOpenOrHalfOpen()) || FeatureOption.isTablet()) ? 1 : 2;
    }

    @Override // com.android.systemui.qs.ExpandableNode
    public final float getTopGap(float f) {
        return this.mTopGap;
    }

    @Override // com.android.systemui.qs.QSNode
    public View getView() {
        OplusQSTileMediaContainer oplusQSTileMediaContainer = (OplusQSTileMediaContainer) this.mView;
        if (oplusQSTileMediaContainer != null) {
            return oplusQSTileMediaContainer;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("View is null");
        return null;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        updateResources(getResources());
        OplusQSTileMediaContainer oplusQSTileMediaContainer = (OplusQSTileMediaContainer) this.mView;
        if (oplusQSTileMediaContainer != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            oplusQSTileMediaContainer.setConfigurationChangeListener(anonymousClass1);
        }
        OplusQsVolumeSliderController oplusQsVolumeSliderController = this.mVolumeSliderController;
        if (oplusQsVolumeSliderController != null) {
            oplusQsVolumeSliderController.init();
        }
        OplusQsVolumeSliderController oplusQsVolumeSliderController2 = this.mVolumeSliderController;
        if (oplusQsVolumeSliderController2 != null) {
            OplusQsVolumeSliderController.updateSeekBarColor$default(oplusQsVolumeSliderController2, QsViewBackgroundKt.isMixColorSupport(getContext(), GaussBlurUtils.isQSGaussBlurDisabled()), false, null, 6);
        }
        IBrightnessSliderController iBrightnessSliderController = this.mBrightnessSliderController;
        if (iBrightnessSliderController != null) {
            iBrightnessSliderController.doInit();
        }
        this.mediaPanelViewController.init();
    }

    public final void onThemeApplied(boolean z) {
        ((OplusQsBaseMediaPanelView) this.mediaPanelViewController.mView).onThemeApplied(z);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        BrightnessMirrorHandler brightnessMirrorHandler = this.mBrightnessMirrorHandler;
        if (brightnessMirrorHandler != null) {
            brightnessMirrorHandler.onQsPanelAttached();
        }
        BrightnessController brightnessController = this.mBrightnessController;
        if (brightnessController != null) {
            brightnessController.registerBrightnessObserver();
        }
        this.mTunerService.addTunable(this.tunable, QS_SHOW_BRIGHTNESS);
        QSVolume qSVolume = this.mVolumeController;
        if (qSVolume != null) {
            qSVolume.registerCallbacks();
        }
        SuperPowerSaveSettingsObserver.Companion.getInstance().addListener(this.mSuperPowerObserver);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        BrightnessMirrorHandler brightnessMirrorHandler = this.mBrightnessMirrorHandler;
        if (brightnessMirrorHandler != null) {
            brightnessMirrorHandler.onQsPanelDettached();
        }
        BrightnessController brightnessController = this.mBrightnessController;
        if (brightnessController != null) {
            brightnessController.unregisterBrightnessObserver();
        }
        this.mTunerService.removeTunable(this.tunable);
        setListening(false);
        QSVolume qSVolume = this.mVolumeController;
        if (qSVolume != null) {
            qSVolume.unregisterCallbacks();
        }
        QSVolume qSVolume2 = this.mVolumeController;
        if (qSVolume2 != null) {
            qSVolume2.disableShowVolumeDialog(false);
        }
        SuperPowerSaveSettingsObserver.Companion.getInstance().removeListener(this.mSuperPowerObserver);
    }

    public final void setBrightnessMirror(MirrorController mirrorController) {
        BrightnessMirrorHandler brightnessMirrorHandler = this.mBrightnessMirrorHandler;
        if (brightnessMirrorHandler != null) {
            brightnessMirrorHandler.setController(mirrorController);
        }
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ void setContainer(ExpandableNode.OnStateListener onStateListener) {
        super.setContainer(onStateListener);
    }

    @Override // com.android.systemui.qs.QSNode
    public void setCustomizing(boolean z) {
        this.mCustomizing = z;
        OplusQSTileMediaContainer oplusQSTileMediaContainer = (OplusQSTileMediaContainer) this.mView;
        if (oplusQSTileMediaContainer != null) {
            oplusQSTileMediaContainer.setVisibility(z ? 4 : 0);
        }
    }

    @Override // com.android.systemui.qs.QSNode
    public void setExpanded(boolean z) {
        OplusQSTileMediaContainer oplusQSTileMediaContainer = (OplusQSTileMediaContainer) this.mView;
        if (oplusQSTileMediaContainer != null) {
            oplusQSTileMediaContainer.setExpanded(z);
        }
    }

    @Override // com.android.systemui.qs.QSNode
    public void setExpansion(float f) {
        OplusQSTileMediaContainer oplusQSTileMediaContainer = (OplusQSTileMediaContainer) this.mView;
        if (oplusQSTileMediaContainer != null) {
            oplusQSTileMediaContainer.setExpansion(f);
        }
    }

    @Override // com.android.systemui.qs.QSNode
    public void setListening(boolean z) {
        OplusQSTileMediaContainer oplusQSTileMediaContainer = (OplusQSTileMediaContainer) this.mView;
        if (oplusQSTileMediaContainer != null) {
            oplusQSTileMediaContainer.setListening(z);
        }
        OplusQsVolumeSliderController oplusQsVolumeSliderController = this.mVolumeSliderController;
        if (oplusQsVolumeSliderController != null) {
            oplusQsVolumeSliderController.setListening(z);
        }
        IBrightnessSliderController iBrightnessSliderController = this.mBrightnessSliderController;
        if (iBrightnessSliderController != null) {
            iBrightnessSliderController.setListening(z);
        }
        BrightnessController brightnessController = this.mBrightnessController;
        if (!z) {
            if (brightnessController != null) {
                brightnessController.unregisterCallbacks();
            }
        } else {
            if (brightnessController != null) {
                brightnessController.checkRestrictionAndSetEnabled();
            }
            BrightnessController brightnessController2 = this.mBrightnessController;
            if (brightnessController2 != null) {
                brightnessController2.registerCallbacks();
            }
        }
    }

    public final void setQsMediaPanelShown(boolean z) {
        this.mIsMediaMode = z;
        OplusQSTileMediaContainer oplusQSTileMediaContainer = (OplusQSTileMediaContainer) this.mView;
        if (oplusQSTileMediaContainer != null) {
            oplusQSTileMediaContainer.setMediaMode(z);
        }
        updateResources(getResources());
    }

    @Override // com.android.systemui.qs.QSNode
    public float setTranslationY(float f, int i, Function1 function1) {
        super.setTranslationY(f, i, function1);
        int floorCount = getFloorCount();
        View view = this.mView;
        if (floorCount <= 1) {
            OplusQSTileMediaContainer oplusQSTileMediaContainer = (OplusQSTileMediaContainer) view;
            if (oplusQSTileMediaContainer != null) {
                return oplusQSTileMediaContainer.updateSubTranslationY(f, i, function1, true);
            }
            return 0.0f;
        }
        OplusQSTileMediaContainer oplusQSTileMediaContainer2 = (OplusQSTileMediaContainer) view;
        if (oplusQSTileMediaContainer2 == null) {
            return 0.0f;
        }
        OplusQSTileMediaContainer.Companion companion = OplusQSTileMediaContainer.Companion;
        return oplusQSTileMediaContainer2.updateSubTranslationY(f, i, function1, false);
    }

    public final void updateColor() {
        ((OplusQsBaseMediaPanelView) this.mediaPanelViewController.mView).updateColor();
        OplusQsVolumeSliderController oplusQsVolumeSliderController = this.mVolumeSliderController;
        if (oplusQsVolumeSliderController != null) {
            oplusQsVolumeSliderController.updateColor(QsViewBackgroundKt.isMixColorSupport(getContext(), GaussBlurUtils.isQSGaussBlurDisabled()), null);
        }
        IBrightnessSliderController iBrightnessSliderController = this.mBrightnessSliderController;
        OplusQsBrightnessSliderController oplusQsBrightnessSliderController = iBrightnessSliderController instanceof OplusQsBrightnessSliderController ? (OplusQsBrightnessSliderController) iBrightnessSliderController : null;
        if (oplusQsBrightnessSliderController != null) {
            oplusQsBrightnessSliderController.updateColor(QSSpecialModeUpdateMonitor.ColorType.UI_MODE);
        }
        OplusQSTileMediaContainer oplusQSTileMediaContainer = (OplusQSTileMediaContainer) this.mView;
        if (oplusQSTileMediaContainer != null) {
            oplusQSTileMediaContainer.updateTileColor();
        }
    }

    public final void updateMediaPanelDrawable() {
        ((OplusQsBaseMediaPanelView) this.mediaPanelViewController.mView).onDrawableUpdate(true);
    }

    public final void updateMediaPanelOutline() {
        ((OplusQsBaseMediaPanelView) this.mediaPanelViewController.mView).onOutlineUpdate();
    }

    public final void updateResources(Resources resources) {
        boolean z;
        QSFeatureOption.INSTANCE.getClass();
        if (QSFeatureOption.isSupportVolumeSeekBar()) {
            z = OplusQSSmallSpaceController.Companion.isSmallSpace(getContext(), false) && OplusQSDisplayModeUtils.isBigDisplayMode(getContext());
            if (this.mIsMediaMode) {
                this.mTopGap = resources.getDimensionPixelSize(z ? R.dimen.qs_tile_media_container_gap_top_with_media_smallspace_with_volume : R.dimen.qs_tile_media_container_gap_top_with_media_with_volume);
                this.mBottomGap = resources.getDimensionPixelSize(z ? R.dimen.qs_tile_media_container_gap_bottom_with_media_smallspace_with_volume : R.dimen.qs_tile_media_container_gap_bottom_with_media_with_volume);
                return;
            } else {
                this.mTopGap = resources.getDimensionPixelSize(z ? R.dimen.qs_tile_media_container_gap_top_smallspace_with_volume : R.dimen.qs_tile_media_container_gap_top_with_volume);
                this.mBottomGap = resources.getDimensionPixelSize(z ? R.dimen.qs_tile_media_container_gap_bottom_smallspace_with_volume : R.dimen.qs_tile_media_container_gap_bottom_with_volume);
                return;
            }
        }
        z = OplusQSSmallSpaceController.Companion.isSmallSpace(getContext(), false) && OplusQSDisplayModeUtils.isBigDisplayMode(getContext());
        if (this.mIsMediaMode) {
            this.mTopGap = resources.getDimensionPixelSize(z ? R.dimen.qs_tile_media_container_gap_top_with_media_smallspace : R.dimen.qs_tile_media_container_gap_top_with_media);
            this.mBottomGap = resources.getDimensionPixelSize(R.dimen.qs_tile_media_container_gap_bottom_with_media);
        } else {
            this.mTopGap = resources.getDimensionPixelSize(z ? R.dimen.qs_tile_media_container_gap_top_smallspace : R.dimen.qs_tile_media_container_gap_top);
            this.mBottomGap = resources.getDimensionPixelSize(z ? R.dimen.qs_tile_media_container_gap_bottom_smallspace : R.dimen.qs_tile_media_container_gap_bottom);
        }
    }

    public final void updateSliderCornerRadius() {
        OplusQsVolumeSliderController oplusQsVolumeSliderController = this.mVolumeSliderController;
        if (oplusQsVolumeSliderController != null) {
            ((OplusQsBaseToggleSliderLayout) oplusQsVolumeSliderController.mView).updateCornerRadius();
        }
        IBrightnessSliderController iBrightnessSliderController = this.mBrightnessSliderController;
        if (iBrightnessSliderController != null) {
            iBrightnessSliderController.updateSliderCornerRadius();
        }
    }

    @Override // com.android.systemui.qs.QSNode
    public final void updateViewState(float f, float f2) {
        OplusQSTileMediaContainer oplusQSTileMediaContainer = (OplusQSTileMediaContainer) this.mView;
        if (oplusQSTileMediaContainer != null) {
            oplusQSTileMediaContainer.updateViewState(f, f2);
        }
    }
}
