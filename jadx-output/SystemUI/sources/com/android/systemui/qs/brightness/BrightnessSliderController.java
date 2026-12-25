package com.android.systemui.qs.brightness;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.RestrictedLockUtils;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.haptics.slider.HapticSlider;
import com.android.systemui.haptics.slider.HapticSliderPlugin;
import com.android.systemui.haptics.slider.HapticSliderViewBinder;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.android.systemui.qs.brightness.ToggleSlider;
import com.android.systemui.qs.deprecated.brightness.BrightnessController;
import com.android.systemui.settings.brightness.BrightnessSliderEvent;
import com.android.systemui.settings.brightness.ui.BrightnessWarningToast;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.time.SystemClock;
import com.coui.appcompat.seekbar.DeformedValueBean;
import com.google.android.msdl.domain.MSDLPlayer;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BrightnessSliderController extends ViewController implements IBrightnessSliderController {
    public ActivityStarter mActivityStarter;
    public HapticSliderPlugin mBrightnessSliderHapticPlugin;
    public BrightnessWarningToast mBrightnessWarningToast;
    public FalsingManager mFalsingManager;
    public ToggleSlider.Listener mListener;
    public ToggleSlider mMirror;
    public MirrorController mMirrorController;
    public AnonymousClass1 mOnInterceptListener;
    public AnonymousClass2 mSeekListener;
    public boolean mTracking;
    public UiEventLogger mUiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.brightness.BrightnessSliderController$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Gefingerpoken {
        public /* synthetic */ BrightnessSliderController this$0;

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            BrightnessSliderController brightnessSliderController = this.this$0;
            brightnessSliderController.mBrightnessSliderHapticPlugin.onTouchEvent(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 1 && actionMasked != 3) {
                return false;
            }
            brightnessSliderController.mFalsingManager.isFalseTouch(10);
            return false;
        }

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.brightness.BrightnessSliderController$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements SeekBar.OnSeekBarChangeListener {
        public /* synthetic */ BrightnessSliderController this$0;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            BrightnessSliderController brightnessSliderController = this.this$0;
            ToggleSlider.Listener listener = brightnessSliderController.mListener;
            if (listener != null) {
                ((BrightnessController) listener).onChanged(i, brightnessSliderController.mTracking, false);
                if (z) {
                    brightnessSliderController.mBrightnessSliderHapticPlugin.onProgressChanged(i, true);
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            LogUtil.i(LogUtil.TAG_NOTIFICATION, "BrightnessSliderController", "onTrackingTouch Start and startValue= " + this.this$0.getValue());
            BrightnessSliderController brightnessSliderController = this.this$0;
            brightnessSliderController.mTracking = true;
            brightnessSliderController.mUiEventLogger.log(BrightnessSliderEvent.BRIGHTNESS_SLIDER_STARTED_TRACKING_TOUCH);
            BrightnessSliderController brightnessSliderController2 = this.this$0;
            ToggleSlider.Listener listener = brightnessSliderController2.mListener;
            if (listener != null) {
                ((BrightnessController) listener).onChanged(brightnessSliderController2.getValue(), brightnessSliderController2.mTracking, false);
                this.this$0.mBrightnessSliderHapticPlugin.onStartTrackingTouch();
            }
            MirrorController mirrorController = this.this$0.mMirrorController;
            if (mirrorController != null) {
                mirrorController.showMirror();
                BrightnessSliderController brightnessSliderController3 = this.this$0;
                brightnessSliderController3.mMirrorController.setLocationAndSize(brightnessSliderController3.mView);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            LogUtil.i(LogUtil.TAG_NOTIFICATION, "BrightnessSliderController", "onTrackingTouch Stop and stopValue= " + this.this$0.getValue());
            BrightnessSliderController brightnessSliderController = this.this$0;
            brightnessSliderController.mTracking = false;
            brightnessSliderController.mUiEventLogger.log(BrightnessSliderEvent.BRIGHTNESS_SLIDER_STOPPED_TRACKING_TOUCH);
            BrightnessSliderController brightnessSliderController2 = this.this$0;
            ToggleSlider.Listener listener = brightnessSliderController2.mListener;
            if (listener != null) {
                ((BrightnessController) listener).onChanged(brightnessSliderController2.getValue(), brightnessSliderController2.mTracking, true);
                this.this$0.mBrightnessSliderHapticPlugin.onStopTrackingTouch();
            }
            MirrorController mirrorController = this.this$0.mMirrorController;
            if (mirrorController != null) {
                mirrorController.hideMirror();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class BrightnessSliderControllerFactory implements Factory {
        public final ActivityStarter mActivityStarter;
        public final BrightnessWarningToast mBrightnessWarningToast;
        public final FalsingManager mFalsingManager;
        public final MSDLPlayer mMSDLPlayer;
        public final SystemClock mSystemClock;
        public final UiEventLogger mUiEventLogger;
        public final VibratorHelper mVibratorHelper;

        public BrightnessSliderControllerFactory(FalsingManager falsingManager, UiEventLogger uiEventLogger, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, SystemClock systemClock, ActivityStarter activityStarter, BrightnessWarningToast brightnessWarningToast) {
            this.mFalsingManager = falsingManager;
            this.mUiEventLogger = uiEventLogger;
            this.mVibratorHelper = vibratorHelper;
            this.mSystemClock = systemClock;
            this.mActivityStarter = activityStarter;
            this.mMSDLPlayer = mSDLPlayer;
            this.mBrightnessWarningToast = brightnessWarningToast;
        }

        @Override // com.android.systemui.qs.brightness.BrightnessSliderController.Factory
        public IBrightnessSliderController create(Context context, ViewGroup viewGroup) {
            BrightnessSliderView brightnessSliderView = (BrightnessSliderView) LayoutInflater.from(context).inflate(getLayout(), viewGroup, false);
            HapticSliderPlugin hapticSliderPlugin = new HapticSliderPlugin(this.mVibratorHelper, this.mMSDLPlayer, this.mSystemClock, new HapticSlider.SeekBar((SeekBar) brightnessSliderView.requireViewById(R.id.slider)));
            HapticSliderViewBinder.bind(viewGroup, hapticSliderPlugin);
            UiEventLogger uiEventLogger = this.mUiEventLogger;
            BrightnessSliderController brightnessSliderController = new BrightnessSliderController(brightnessSliderView);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = brightnessSliderController;
            VarHandle.storeStoreFence();
            brightnessSliderController.mOnInterceptListener = anonymousClass1;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = brightnessSliderController;
            VarHandle.storeStoreFence();
            brightnessSliderController.mSeekListener = anonymousClass2;
            brightnessSliderController.mFalsingManager = this.mFalsingManager;
            brightnessSliderController.mUiEventLogger = uiEventLogger;
            brightnessSliderController.mBrightnessSliderHapticPlugin = hapticSliderPlugin;
            brightnessSliderController.mActivityStarter = this.mActivityStarter;
            brightnessSliderController.mBrightnessWarningToast = this.mBrightnessWarningToast;
            VarHandle.storeStoreFence();
            return brightnessSliderController;
        }

        @Override // com.android.systemui.qs.brightness.BrightnessSliderController.Factory
        public int getLayout() {
            return R.layout.quick_settings_brightness_dialog;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        IBrightnessSliderController create(Context context, ViewGroup viewGroup);

        int getLayout();
    }

    private void setMirror(ToggleSlider toggleSlider) {
        this.mMirror = toggleSlider;
        View view = this.mView;
        if (toggleSlider == null) {
            ((BrightnessSliderView) view).setOnDispatchTouchEventListener(null);
            return;
        }
        toggleSlider.setMax(((BrightnessSliderView) view).getMax());
        this.mMirror.setValue(((BrightnessSliderView) this.mView).getValue());
        BrightnessSliderView brightnessSliderView = (BrightnessSliderView) this.mView;
        BrightnessSliderController$$ExternalSyntheticLambda0 brightnessSliderController$$ExternalSyntheticLambda0 = new BrightnessSliderController$$ExternalSyntheticLambda0();
        brightnessSliderController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        brightnessSliderView.setOnDispatchTouchEventListener(brightnessSliderController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public int getMax() {
        return ((BrightnessSliderView) this.mView).getMax();
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public View getRootView() {
        return this.mView;
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public int getValue() {
        return ((BrightnessSliderView) this.mView).getValue();
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public /* bridge */ /* synthetic */ View getView() {
        return super.getView();
    }

    @Override // com.android.systemui.qs.brightness.ToggleSlider
    public final boolean mirrorTouchEvent(MotionEvent motionEvent) {
        if (this.mMirror == null) {
            return ((BrightnessSliderView) this.mView).dispatchTouchEvent(motionEvent);
        }
        MotionEvent motionEventCopy = motionEvent.copy();
        ToggleSlider toggleSlider = this.mMirror;
        boolean zMirrorTouchEvent = toggleSlider != null ? toggleSlider.mirrorTouchEvent(motionEventCopy) : false;
        motionEventCopy.recycle();
        return zMirrorTouchEvent;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        ((BrightnessSliderView) this.mView).setOnSeekBarChangeListener(this.mSeekListener);
        ((BrightnessSliderView) this.mView).setOnInterceptListener(this.mOnInterceptListener);
        if (this.mMirror != null) {
            BrightnessSliderView brightnessSliderView = (BrightnessSliderView) this.mView;
            BrightnessSliderController$$ExternalSyntheticLambda0 brightnessSliderController$$ExternalSyntheticLambda0 = new BrightnessSliderController$$ExternalSyntheticLambda0();
            brightnessSliderController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            brightnessSliderView.setOnDispatchTouchEventListener(brightnessSliderController$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        ((BrightnessSliderView) this.mView).setOnSeekBarChangeListener(null);
        ((BrightnessSliderView) this.mView).setOnDispatchTouchEventListener(null);
        ((BrightnessSliderView) this.mView).setOnInterceptListener(null);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public /* bridge */ /* synthetic */ void setAutoBrightness(boolean z) {
        super.setAutoBrightness(z);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public /* bridge */ /* synthetic */ void setDeformedParams(DeformedValueBean deformedValueBean) {
        super.setDeformedParams(deformedValueBean);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setEnforcedAdmin(RestrictedLockUtils.EnforcedAdmin enforcedAdmin) {
        View view = this.mView;
        if (enforcedAdmin == null) {
            ((BrightnessSliderView) view).setAdminBlocker(null);
            return;
        }
        BrightnessSliderController$$ExternalSyntheticLambda1 brightnessSliderController$$ExternalSyntheticLambda1 = new BrightnessSliderController$$ExternalSyntheticLambda1();
        brightnessSliderController$$ExternalSyntheticLambda1.f$0 = this;
        brightnessSliderController$$ExternalSyntheticLambda1.f$1 = enforcedAdmin;
        VarHandle.storeStoreFence();
        ((BrightnessSliderView) view).setAdminBlocker(brightnessSliderController$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public /* bridge */ /* synthetic */ void setIsMirror(boolean z) {
        super.setIsMirror(z);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public /* bridge */ /* synthetic */ void setListening(boolean z) {
        super.setListening(z);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setMax(int i) {
        ((BrightnessSliderView) this.mView).setMax(i);
        ToggleSlider toggleSlider = this.mMirror;
        if (toggleSlider != null) {
            toggleSlider.setMax(i);
        }
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setMirrorControllerAndMirror(MirrorController mirrorController) {
        this.mMirrorController = mirrorController;
        if (mirrorController != null) {
            setMirror(mirrorController.getToggleSlider());
        } else {
            setMirror(null);
        }
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setOnChangedListener(ToggleSlider.Listener listener) {
        this.mListener = listener;
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setValue(int i) {
        ((BrightnessSliderView) this.mView).setValue(i);
        ToggleSlider toggleSlider = this.mMirror;
        if (toggleSlider != null) {
            toggleSlider.setValue(i);
        }
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public final void showToast() {
        BrightnessWarningToast brightnessWarningToast = this.mBrightnessWarningToast;
        if (brightnessWarningToast.isToastActive()) {
            return;
        }
        brightnessWarningToast.show(((BrightnessSliderView) this.mView).getContext(), android.R.string.config_customAdbPublicKeyConfirmationSecondaryUserComponent);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public /* bridge */ /* synthetic */ void updateSliderColor(boolean z, QSSpecialModeUpdateMonitor.ColorType colorType) {
        super.updateSliderColor(z, colorType);
    }
}
