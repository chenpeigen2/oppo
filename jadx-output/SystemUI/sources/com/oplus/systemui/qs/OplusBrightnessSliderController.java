package com.oplus.systemui.qs;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.RestrictedLockUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.android.systemui.qs.brightness.BrightnessSliderController;
import com.android.systemui.qs.brightness.IBrightnessSliderController;
import com.android.systemui.qs.brightness.MirrorController;
import com.android.systemui.qs.brightness.ToggleSlider;
import com.android.systemui.qs.deprecated.brightness.BrightnessController;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.brightness.ui.BrightnessWarningToast;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.time.SystemClock;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.coui.appcompat.seekbar.DeformedValueBean;
import com.google.android.msdl.domain.MSDLPlayer;
import com.oplus.systemui.brightness.OplusBrightnessDialog;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.slider.FlavorOneQsBrightnessSliderController;
import com.oplus.systemui.qs.slider.OplusQsBrightnessSliderController;
import com.oplus.systemui.qs.slider.OplusQsDetailBrightnessSliderController;
import com.oplus.systemui.qs.slider.OplusQsDetailToggleSliderLayout;
import com.oplus.systemui.qs.widget.OplusQsToggleSliderLayout;
import com.oplus.systemui.qs.widget.OplusToggleSliderView;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.receiver.ThemeReceiver;
import com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBrightnessSliderController extends ViewController implements IBrightnessSliderController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusBrightnessSliderController";
    private final FalsingManager falsingManager;
    public boolean mCheckChangeFromInner;
    private final CompoundButton.OnCheckedChangeListener mCheckListener;
    public boolean mIsMirror;
    private ToggleSlider.Listener mListener;
    private ToggleSlider mMirror;
    private MirrorController mMirrorController;
    private final Gefingerpoken mOnInterceptListener;
    private final COUISeekBar.OnSeekBarChangeListener mSeekListener;
    private String mStartBrightnessValue;
    private final IReceiverListener mThemeChangeListener;
    public boolean mTracking;
    private final OplusSeparateNotificationAndQSState separateStateManager;
    private final UserTracker userTracker;
    private final BrightnessWarningToast warningToast;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Factory extends BrightnessSliderController.BrightnessSliderControllerFactory {
        private final ActivityStarter activityStarter;
        public final boolean isSupportVolumeSeekBar;
        private final SystemClock mClock;
        private final FalsingManager mFalsingManager;
        private final UiEventLogger mUiEventLogger;
        private final UserTracker mUserTracker;
        private final VibratorHelper mVibratorHelper;
        private final MSDLPlayer msdlPlayer;
        private final QSLogger qsLogger;
        private final OplusSeparateNotificationAndQSState separateStateManager;
        private final SysUIViewDialogInteractor viewDialogInteractor;
        private final BrightnessWarningToast warningToast;

        public Factory(FalsingManager falsingManager, UiEventLogger uiEventLogger, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, SystemClock systemClock, ActivityStarter activityStarter, BrightnessWarningToast brightnessWarningToast, UserTracker userTracker, QSLogger qSLogger, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, SysUIViewDialogInteractor sysUIViewDialogInteractor) {
            super(falsingManager, uiEventLogger, vibratorHelper, mSDLPlayer, systemClock, activityStarter, brightnessWarningToast);
            this.mFalsingManager = falsingManager;
            this.mUiEventLogger = uiEventLogger;
            this.mVibratorHelper = vibratorHelper;
            this.msdlPlayer = mSDLPlayer;
            this.mClock = systemClock;
            this.activityStarter = activityStarter;
            this.warningToast = brightnessWarningToast;
            this.mUserTracker = userTracker;
            this.qsLogger = qSLogger;
            this.separateStateManager = oplusSeparateNotificationAndQSState;
            this.viewDialogInteractor = sysUIViewDialogInteractor;
            QSFeatureOption.INSTANCE.getClass();
            this.isSupportVolumeSeekBar = QSFeatureOption.isSupportVolumeSeekBar();
        }

        @Override // com.android.systemui.qs.brightness.BrightnessSliderController.BrightnessSliderControllerFactory, com.android.systemui.qs.brightness.BrightnessSliderController.Factory
        public IBrightnessSliderController create(Context context, ViewGroup viewGroup) {
            if (viewGroup instanceof OplusQsDetailToggleSliderLayout) {
                return new OplusQsDetailBrightnessSliderController((OplusQsDetailToggleSliderLayout) viewGroup, this.mFalsingManager, this.activityStarter, this.warningToast, this.qsLogger, this.separateStateManager, this.viewDialogInteractor);
            }
            FlavorOneFeatureOption.INSTANCE.getClass();
            if (FlavorOneFeatureOption.isFlavorOneDevice()) {
                return createForFlavorOne(context, viewGroup);
            }
            boolean zEquals = OplusBrightnessDialog.TAG_BRIGHTNESS_DIALOG_FRAME.equals(viewGroup != null ? viewGroup.getTag() : null);
            int layout = getLayout(zEquals);
            if (viewGroup instanceof OplusToggleSliderView) {
                return new OplusBrightnessSliderController((OplusToggleSliderView) viewGroup, this.mFalsingManager, this.mUserTracker, this.warningToast, this.separateStateManager);
            }
            if (viewGroup instanceof OplusQsToggleSliderLayout) {
                return new OplusQsBrightnessSliderController((OplusQsBaseToggleSliderLayout) viewGroup, this.mFalsingManager, this.activityStarter, this.warningToast, this.qsLogger, this.separateStateManager, this.viewDialogInteractor);
            }
            View viewInflate = LayoutInflater.from(context).inflate(layout, viewGroup, false);
            return (((Boolean) this.separateStateManager.getEnableSeparateNotificationAndQS().getValue()).booleanValue() && (viewInflate instanceof OplusQsBaseToggleSliderLayout)) ? new OplusQsBrightnessSliderController((OplusQsBaseToggleSliderLayout) viewInflate, this.mFalsingManager, this.activityStarter, this.warningToast, this.qsLogger, this.separateStateManager, this.viewDialogInteractor) : (!this.isSupportVolumeSeekBar || zEquals) ? new OplusBrightnessSliderController((OplusToggleSliderView) viewInflate.findViewById(R.id.brightness_slider), this.mFalsingManager, this.mUserTracker, this.warningToast, this.separateStateManager) : new OplusQsBrightnessSliderController((OplusQsBaseToggleSliderLayout) viewInflate.findViewById(R.id.brightness_slider), this.mFalsingManager, this.activityStarter, this.warningToast, this.qsLogger, this.separateStateManager, this.viewDialogInteractor);
        }

        public final IBrightnessSliderController createForFlavorOne(Context context, ViewGroup viewGroup) {
            boolean zEquals = OplusBrightnessDialog.TAG_BRIGHTNESS_DIALOG_FRAME.equals(viewGroup != null ? viewGroup.getTag() : null);
            int layout = getLayout(zEquals);
            if (viewGroup instanceof OplusToggleSliderView) {
                return new OplusBrightnessSliderController((OplusToggleSliderView) viewGroup, this.mFalsingManager, this.mUserTracker, this.warningToast, this.separateStateManager);
            }
            if (viewGroup instanceof OplusQsToggleSliderLayout) {
                return new FlavorOneQsBrightnessSliderController((OplusQsBaseToggleSliderLayout) viewGroup, this.mFalsingManager, this.activityStarter, this.warningToast, this.qsLogger, this.separateStateManager, this.viewDialogInteractor);
            }
            View viewInflate = LayoutInflater.from(context).inflate(layout, viewGroup, false);
            return (((Boolean) this.separateStateManager.getEnableSeparateNotificationAndQS().getValue()).booleanValue() && (viewInflate instanceof OplusQsBaseToggleSliderLayout)) ? new FlavorOneQsBrightnessSliderController((OplusQsBaseToggleSliderLayout) viewInflate, this.mFalsingManager, this.activityStarter, this.warningToast, this.qsLogger, this.separateStateManager, this.viewDialogInteractor) : (!this.isSupportVolumeSeekBar || zEquals) ? new OplusBrightnessSliderController((OplusToggleSliderView) viewInflate.findViewById(R.id.brightness_slider), this.mFalsingManager, this.mUserTracker, this.warningToast, this.separateStateManager) : new FlavorOneQsBrightnessSliderController((OplusQsBaseToggleSliderLayout) viewInflate.findViewById(R.id.brightness_slider), this.mFalsingManager, this.activityStarter, this.warningToast, this.qsLogger, this.separateStateManager, this.viewDialogInteractor);
        }

        public final int getLayout(boolean z) {
            if (!((Boolean) this.separateStateManager.getEnableSeparateNotificationAndQS().getValue()).booleanValue() || z) {
                return (!this.isSupportVolumeSeekBar || z) ? R.layout.oplus_quick_settings_brightness_dialog : R.layout.oplus_qs_brightness_slider_layout;
            }
            Integer brightnessMirrorLayout = ((OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class)).getBrightnessMirrorLayout();
            return brightnessMirrorLayout != null ? brightnessMirrorLayout.intValue() : R.layout.oplus_qs_brightness_slider_layout;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusBrightnessSliderController$setMirror$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusBrightnessSliderController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ToggleSlider toggleSlider = this.this$0.mMirror;
            if (toggleSlider != null) {
                toggleSlider.setMax(((OplusToggleSliderView) this.this$0.mView).getMax());
            }
            ToggleSlider toggleSlider2 = this.this$0.mMirror;
            if (toggleSlider2 != null) {
                toggleSlider2.setValue(((OplusToggleSliderView) this.this$0.mView).getValue());
            }
        }
    }

    public OplusBrightnessSliderController(OplusToggleSliderView oplusToggleSliderView, FalsingManager falsingManager, UserTracker userTracker, BrightnessWarningToast brightnessWarningToast, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState) {
        super(oplusToggleSliderView);
        this.falsingManager = falsingManager;
        this.userTracker = userTracker;
        this.warningToast = brightnessWarningToast;
        this.separateStateManager = oplusSeparateNotificationAndQSState;
        this.mStartBrightnessValue = "";
        OplusBrightnessSliderController$mOnInterceptListener$1 oplusBrightnessSliderController$mOnInterceptListener$1 = new OplusBrightnessSliderController$mOnInterceptListener$1();
        oplusBrightnessSliderController$mOnInterceptListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnInterceptListener = oplusBrightnessSliderController$mOnInterceptListener$1;
        OplusBrightnessSliderController$mSeekListener$1 oplusBrightnessSliderController$mSeekListener$1 = new OplusBrightnessSliderController$mSeekListener$1();
        oplusBrightnessSliderController$mSeekListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSeekListener = oplusBrightnessSliderController$mSeekListener$1;
        OplusBrightnessSliderController$mCheckListener$1 oplusBrightnessSliderController$mCheckListener$1 = new OplusBrightnessSliderController$mCheckListener$1();
        oplusBrightnessSliderController$mCheckListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCheckListener = oplusBrightnessSliderController$mCheckListener$1;
        OplusBrightnessSliderController$mThemeChangeListener$1 oplusBrightnessSliderController$mThemeChangeListener$1 = new OplusBrightnessSliderController$mThemeChangeListener$1();
        oplusBrightnessSliderController$mThemeChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mThemeChangeListener = oplusBrightnessSliderController$mThemeChangeListener$1;
    }

    private final void setMirror(ToggleSlider toggleSlider) {
        this.mMirror = toggleSlider;
        if (toggleSlider != null) {
            OplusToggleSliderView oplusToggleSliderView = (OplusToggleSliderView) this.mView;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            oplusToggleSliderView.post(anonymousClass1);
            ((OplusToggleSliderView) this.mView).setMirrorControllerAndMirror(this.mMirrorController);
        }
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public int getMax() {
        return ((OplusToggleSliderView) this.mView).getMax();
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public View getRootView() {
        return (View) ((OplusToggleSliderView) this.mView).getParent();
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public int getValue() {
        return ((OplusToggleSliderView) this.mView).getValue();
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public View getView() {
        return this.mView;
    }

    @Override // com.android.systemui.qs.brightness.ToggleSlider
    public boolean mirrorTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        ((OplusToggleSliderView) this.mView).setOnSeekBarChangeListener(this.mSeekListener);
        ((OplusToggleSliderView) this.mView).setOnInterceptListener(this.mOnInterceptListener);
        if (!QSFeatureOption.INSTANCE.getShouldRemoveAutoBrightness() && !this.mIsMirror) {
            ((OplusToggleSliderView) this.mView).setOnToggleCheckListener(this.mCheckListener);
        }
        ThemeReceiver.Companion.getInstance().addListener(this.mThemeChangeListener);
        ((OplusToggleSliderView) this.mView).updateViewState(this.mIsMirror);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        ((OplusToggleSliderView) this.mView).setOnSeekBarChangeListener(null);
        ((OplusToggleSliderView) this.mView).setOnInterceptListener(null);
        ((OplusToggleSliderView) this.mView).setOnToggleCheckListener(null);
        ThemeReceiver.Companion.getInstance().removeListener(this.mThemeChangeListener);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public void setAutoBrightness(boolean z) throws Resources.NotFoundException {
        this.mCheckChangeFromInner = true;
        ((OplusToggleSliderView) this.mView).setAutoBrightness(z);
        this.mCheckChangeFromInner = false;
        ToggleSlider toggleSlider = this.mMirror;
        IBrightnessSliderController iBrightnessSliderController = toggleSlider instanceof IBrightnessSliderController ? (IBrightnessSliderController) toggleSlider : null;
        if (iBrightnessSliderController != null) {
            iBrightnessSliderController.setAutoBrightness(z);
        }
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public /* bridge */ /* synthetic */ void setDeformedParams(DeformedValueBean deformedValueBean) {
        super.setDeformedParams(deformedValueBean);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setEnforcedAdmin(RestrictedLockUtils.EnforcedAdmin enforcedAdmin) {
        ((OplusToggleSliderView) this.mView).setEnforcedAdmin(enforcedAdmin);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public void setIsMirror(boolean z) {
        this.mIsMirror = z;
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public /* bridge */ /* synthetic */ void setListening(boolean z) {
        super.setListening(z);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setMax(int i) {
        ((OplusToggleSliderView) this.mView).setMax(i);
        ToggleSlider toggleSlider = this.mMirror;
        if (toggleSlider != null) {
            toggleSlider.setMax(i);
        }
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setMirrorControllerAndMirror(MirrorController mirrorController) {
        this.mMirrorController = mirrorController;
        setMirror(mirrorController.getToggleSlider());
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setOnChangedListener(ToggleSlider.Listener listener) {
        ToggleSlider.Listener listener2;
        if (listener == null && (listener2 = this.mListener) != null && this.mTracking) {
            ((BrightnessController) listener2).onChanged(getValue(), false, true);
        }
        this.mListener = listener;
    }

    @Override // com.android.systemui.qs.brightness.ToggleSlider
    public final void setValue(int i, float f, int i2, long j) {
        ((OplusToggleSliderView) this.mView).setValue$1(i);
        ToggleSlider toggleSlider = this.mMirror;
        if (toggleSlider != null) {
            toggleSlider.setValue(i);
        }
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public final void showToast() {
        if (this.warningToast.isToastActive()) {
            return;
        }
        this.warningToast.show(((OplusToggleSliderView) this.mView).getContext(), android.R.string.config_customAdbPublicKeyConfirmationSecondaryUserComponent);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public /* bridge */ /* synthetic */ void updateSliderColor(boolean z, QSSpecialModeUpdateMonitor.ColorType colorType) {
        super.updateSliderColor(z, colorType);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setValue(int i) {
        ((OplusToggleSliderView) this.mView).setValue(i);
        ToggleSlider toggleSlider = this.mMirror;
        if (toggleSlider != null) {
            toggleSlider.setValue(i);
        }
    }
}
