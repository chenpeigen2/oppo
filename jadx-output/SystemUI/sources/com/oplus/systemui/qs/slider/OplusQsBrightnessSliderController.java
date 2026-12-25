package com.oplus.systemui.qs.slider;

import android.os.Looper;
import android.os.SystemProperties;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.databinding.ObservableField;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.settingslib.RestrictedLockUtils;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.NonNullObservableField;
import com.android.systemui.plugins.qs.NullableObservableField;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.android.systemui.qs.brightness.BrightnessMirrorController;
import com.android.systemui.qs.brightness.IBrightnessSliderController;
import com.android.systemui.qs.brightness.MirrorController;
import com.android.systemui.qs.brightness.ToggleSlider;
import com.android.systemui.qs.deprecated.brightness.BrightnessController;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.settings.brightness.ui.BrightnessWarningToast;
import com.android.systemui.util.ViewController;
import com.coui.appcompat.seekbar.COUIVerticalSeekBar;
import com.coui.appcompat.seekbar.DeformedValueBean;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.qs.base.seek.ClipBrightnessView;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.base.seek.OplusQsVerticalSeekBar;
import com.oplus.systemui.qs.base.util.Gefingerpoken;
import com.oplus.systemui.qs.base.widget.QsViewBackgroundKt;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.qs.observer.VisualComfortSwitchObserver;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.receiver.ThemeReceiver;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.view.ViewExtKt;
import com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusQsBrightnessSliderController extends ViewController implements IBrightnessSliderController {
    private static final String BRIGHTNESS_NEW_ANIMATION = "ro.display.brightness.new.animation";
    public static final Companion Companion = new Companion();
    private final ActivityStarter activityStarter;
    private final String adapterTag;
    public float bottomDeformed;
    public final int brightnessChangeReportPage;
    private final ClipBrightnessView brightnessIcon;
    private final OplusQsBrightnessSliderController$deformedListener$1 deformedListener;
    private DeformedValueBean deformedValueBean;
    public int distanceFromBottom;
    private final FalsingManager falsingManager;
    public boolean firstInit;
    private CharSequence iconContentDescription;
    private final Gefingerpoken interceptListener;
    private final NonNullObservableField<Boolean> isAutoModeDisabled;
    public boolean isListening;
    private final NonNullObservableField<Boolean> isRestricted;
    private final NonNullObservableField<Boolean> isSlidersDisabled;
    public float lastDuration;
    public long lastStartTime;
    public int lastStartValue;
    public int latestUpdateBrightness;
    private final View.OnLayoutChangeListener layoutChangedListener;
    public boolean mCheckChangeFromInner;
    private final NullableObservableField<RestrictedLockUtils.EnforcedAdmin> mEnforcedAdmin;
    public boolean mIsMirror;
    public final boolean mIsScreenBrightnessAnimationSupported;
    public int mLastProgress;
    private ToggleSlider.Listener mListener;
    private ToggleSlider mMirror;
    private MirrorController mMirrorController;
    private String mStartBrightnessValue;
    private final OplusQsBrightnessSliderController$mSuperPowerObserver$1 mSuperPowerObserver;
    public boolean mTracking;
    public boolean needResetLastAnimation;
    private final QSLogger qsLogger;
    private CopyOnWriteArrayList<COUIVerticalSeekBar.OnSeekBarChangeListener> seekBarListener;
    private final COUIVerticalSeekBar.OnSeekBarChangeListener seekListener;
    private final OplusSeparateNotificationAndQSState separateStateManager;
    private CharSequence sliderContentDescription;
    private final View.OnTouchListener sliderTouchListener;
    public final String tag;
    private final IReceiverListener themeChangeListener;
    private final View.OnClickListener toggleClickListener;
    public float topDeformed;
    private final SysUIViewDialogInteractor viewDialogInteractor;
    private final NonNullObservableField<Unit> viewEnableUpdate;
    private final BrightnessWarningToast warningToast;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.slider.OplusQsBrightnessSliderController$setMirror$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusQsBrightnessSliderController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ToggleSlider toggleSlider = this.this$0.mMirror;
                    if (toggleSlider != null) {
                        toggleSlider.setMax(((OplusQsBaseToggleSliderLayout) this.this$0.mView).getMax());
                    }
                    ToggleSlider toggleSlider2 = this.this$0.mMirror;
                    if (toggleSlider2 != null) {
                        toggleSlider2.setValue(((OplusQsBaseToggleSliderLayout) this.this$0.mView).getProgress(), 0.0f, 0, 0L);
                        break;
                    }
                    break;
                case 1:
                    OplusQsBrightnessSliderController oplusQsBrightnessSliderController = this.this$0;
                    ((OplusQsBaseToggleSliderLayout) oplusQsBrightnessSliderController.mView).updateColor(QsViewBackgroundKt.isMixColorSupport(oplusQsBrightnessSliderController.getContext(), GaussBlurUtils.isQSGaussBlurDisabled()), false, null);
                    break;
                default:
                    this.this$0.updateViewEnable();
                    break;
            }
        }
    }

    /* renamed from: $r8$lambda$Hr3tX3l-JhJWEDZdRvBdKNeuknA, reason: not valid java name */
    public static boolean m10441$r8$lambda$Hr3tX3lJhJWEDZdRvBdKNeuknA(OplusQsBrightnessSliderController oplusQsBrightnessSliderController) {
        return oplusQsBrightnessSliderController.mEnforcedAdmin.get() != null;
    }

    /* renamed from: $r8$lambda$LXP1-dZuFUGn8vQQu98mWNiYUcE, reason: not valid java name */
    public static Unit m10442$r8$lambda$LXP1dZuFUGn8vQQu98mWNiYUcE(OplusQsBrightnessSliderController oplusQsBrightnessSliderController, float f, float f2, float f3) {
        if (oplusQsBrightnessSliderController.isNeedtouchFeekback()) {
            OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = (OplusQsBaseToggleSliderLayout) oplusQsBrightnessSliderController.mView;
            oplusQsBaseToggleSliderLayout.setTranslationY(f);
            oplusQsBaseToggleSliderLayout.setScaleX(f2);
            oplusQsBaseToggleSliderLayout.setScaleY(f3);
            MirrorController mirrorController = oplusQsBrightnessSliderController.mMirrorController;
            if (mirrorController != null) {
                ((BrightnessMirrorController) mirrorController).mToggleSliderController.syncTouchAnimationFromOriginSlider(f, f2, f3);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OplusQsBrightnessSliderController(OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout, FalsingManager falsingManager, ActivityStarter activityStarter, BrightnessWarningToast brightnessWarningToast, QSLogger qSLogger, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, SysUIViewDialogInteractor sysUIViewDialogInteractor) {
        super(oplusQsBaseToggleSliderLayout);
        this.falsingManager = falsingManager;
        this.activityStarter = activityStarter;
        this.warningToast = brightnessWarningToast;
        this.qsLogger = qSLogger;
        this.separateStateManager = oplusSeparateNotificationAndQSState;
        this.viewDialogInteractor = sysUIViewDialogInteractor;
        int i = 0;
        int i2 = 1;
        this.mIsScreenBrightnessAnimationSupported = SystemProperties.getInt(BRIGHTNESS_NEW_ANIMATION, 0) == 1;
        this.firstInit = true;
        this.latestUpdateBrightness = -1;
        this.adapterTag = hashCode() + "_brightness";
        this.seekBarListener = new CopyOnWriteArrayList<>();
        View toggleView = oplusQsBaseToggleSliderLayout.getToggleView();
        this.brightnessIcon = toggleView instanceof ClipBrightnessView ? (ClipBrightnessView) toggleView : null;
        this.brightnessChangeReportPage = 1;
        this.mStartBrightnessValue = "";
        boolean z = false;
        NullableObservableField<RestrictedLockUtils.EnforcedAdmin> nullableObservableField = new NullableObservableField<>(null, null, z, null, 15, null);
        this.mEnforcedAdmin = nullableObservableField;
        OplusQsBrightnessSliderController$$ExternalSyntheticLambda0 oplusQsBrightnessSliderController$$ExternalSyntheticLambda0 = new OplusQsBrightnessSliderController$$ExternalSyntheticLambda0(i);
        oplusQsBrightnessSliderController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        NonNullObservableField<Boolean> nonNullObservableField = new NonNullObservableField<>(new ObservableField[]{nullableObservableField}, z, oplusQsBrightnessSliderController$$ExternalSyntheticLambda0, 2, 0 == true ? 1 : 0);
        this.isRestricted = nonNullObservableField;
        Boolean bool = Boolean.FALSE;
        NonNullObservableField<Boolean> nonNullObservableField2 = new NonNullObservableField<>(bool, null, false, 0 == true ? 1 : 0, 14, null);
        this.isSlidersDisabled = nonNullObservableField2;
        NonNullObservableField<Boolean> nonNullObservableField3 = new NonNullObservableField<>(bool, null, false, null, 14, null);
        this.isAutoModeDisabled = nonNullObservableField3;
        OplusQsBrightnessSliderController$$ExternalSyntheticLambda0 oplusQsBrightnessSliderController$$ExternalSyntheticLambda02 = new OplusQsBrightnessSliderController$$ExternalSyntheticLambda0(i2);
        oplusQsBrightnessSliderController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.viewEnableUpdate = new NonNullObservableField<>((ObservableField<?>[]) new ObservableField[]{nonNullObservableField, nonNullObservableField2, nonNullObservableField3}, false, (Function1) oplusQsBrightnessSliderController$$ExternalSyntheticLambda02);
        this.tag = getClass().getSimpleName();
        OplusQsBrightnessSliderController$interceptListener$1 oplusQsBrightnessSliderController$interceptListener$1 = new OplusQsBrightnessSliderController$interceptListener$1();
        oplusQsBrightnessSliderController$interceptListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.interceptListener = oplusQsBrightnessSliderController$interceptListener$1;
        OplusQsBrightnessSliderController$seekListener$1 oplusQsBrightnessSliderController$seekListener$1 = new OplusQsBrightnessSliderController$seekListener$1();
        oplusQsBrightnessSliderController$seekListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.seekListener = oplusQsBrightnessSliderController$seekListener$1;
        OplusQsBrightnessSliderController$themeChangeListener$1 oplusQsBrightnessSliderController$themeChangeListener$1 = new OplusQsBrightnessSliderController$themeChangeListener$1();
        oplusQsBrightnessSliderController$themeChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.themeChangeListener = oplusQsBrightnessSliderController$themeChangeListener$1;
        OplusQsBrightnessSliderController$toggleClickListener$1 oplusQsBrightnessSliderController$toggleClickListener$1 = new OplusQsBrightnessSliderController$toggleClickListener$1();
        oplusQsBrightnessSliderController$toggleClickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.toggleClickListener = oplusQsBrightnessSliderController$toggleClickListener$1;
        OplusQsBrightnessSliderController$deformedListener$1 oplusQsBrightnessSliderController$deformedListener$1 = new OplusQsBrightnessSliderController$deformedListener$1();
        oplusQsBrightnessSliderController$deformedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.deformedListener = oplusQsBrightnessSliderController$deformedListener$1;
        OplusQsBrightnessSliderController$layoutChangedListener$1 oplusQsBrightnessSliderController$layoutChangedListener$1 = new OplusQsBrightnessSliderController$layoutChangedListener$1();
        oplusQsBrightnessSliderController$layoutChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.layoutChangedListener = oplusQsBrightnessSliderController$layoutChangedListener$1;
        OplusQsBrightnessSliderController$sliderTouchListener$1 oplusQsBrightnessSliderController$sliderTouchListener$1 = new OplusQsBrightnessSliderController$sliderTouchListener$1();
        oplusQsBrightnessSliderController$sliderTouchListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sliderTouchListener = oplusQsBrightnessSliderController$sliderTouchListener$1;
        OplusQsBrightnessSliderController$mSuperPowerObserver$1 oplusQsBrightnessSliderController$mSuperPowerObserver$1 = new OplusQsBrightnessSliderController$mSuperPowerObserver$1();
        oplusQsBrightnessSliderController$mSuperPowerObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSuperPowerObserver = oplusQsBrightnessSliderController$mSuperPowerObserver$1;
    }

    public static final boolean access$enforceAdminBlocked(OplusQsBrightnessSliderController oplusQsBrightnessSliderController) {
        RestrictedLockUtils.EnforcedAdmin enforcedAdmin = oplusQsBrightnessSliderController.mEnforcedAdmin.get();
        if (enforcedAdmin == null) {
            return false;
        }
        oplusQsBrightnessSliderController.getContext();
        oplusQsBrightnessSliderController.activityStarter.postStartActivityDismissingKeyguard(RestrictedLockUtils.getShowAdminSupportDetailsIntent$1(enforcedAdmin), 0);
        return true;
    }

    private final void setAutoBrightnessInner(boolean z) {
        ClipBrightnessView clipBrightnessView = this.brightnessIcon;
        if (clipBrightnessView != null) {
            clipBrightnessView.setAutoMode(z);
        }
        ClipBrightnessView clipBrightnessView2 = this.brightnessIcon;
        if (clipBrightnessView2 != null) {
            clipBrightnessView2.updateIconConfig();
        }
    }

    private final void setCustomProgressAnimDuration(float f) {
        ((OplusQsBaseToggleSliderLayout) this.mView).setCustomProgressAnimDuration(f);
    }

    private final void setDefaultAnimation(int i) {
        ((OplusQsBaseToggleSliderLayout) this.mView).setProgress(i, 0, false);
        int distanceFromBottom = ((OplusQsBaseToggleSliderLayout) this.mView).getDistanceFromBottom(i, -1);
        this.distanceFromBottom = distanceFromBottom;
        setBrightnessIconAnimator(i, distanceFromBottom);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLatestBrightnessRequest(int i) {
        if (this.mIsMirror) {
            return;
        }
        this.latestUpdateBrightness = i;
    }

    private final void setMirror(ToggleSlider toggleSlider) {
        this.mMirror = toggleSlider;
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = (OplusQsBaseToggleSliderLayout) this.mView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        oplusQsBaseToggleSliderLayout.post(anonymousClass1);
    }

    public void addOnSeekBarChangeListener(COUIVerticalSeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        if (this.seekBarListener.contains(onSeekBarChangeListener)) {
            return;
        }
        this.seekBarListener.add(onSeekBarChangeListener);
    }

    public int getBrightnessChangeReportPage() {
        return this.brightnessChangeReportPage;
    }

    public final ClipBrightnessView getBrightnessIcon() {
        return this.brightnessIcon;
    }

    public final View getExpandableView() {
        return this.mView;
    }

    public final boolean getMIsMirror() {
        return this.mIsMirror;
    }

    public final int getMLastProgress() {
        return this.mLastProgress;
    }

    public final boolean getMTracking() {
        return this.mTracking;
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public int getMax() {
        return ((OplusQsBaseToggleSliderLayout) this.mView).getMax();
    }

    public final boolean getNeedResetLastAnimation() {
        return this.needResetLastAnimation;
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public View getRootView() {
        return (View) ((OplusQsBaseToggleSliderLayout) this.mView).getParent();
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public int getValue() {
        return ((OplusQsBaseToggleSliderLayout) this.mView).getProgress();
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public View getView() {
        return this.mView;
    }

    public boolean isNeedtouchFeekback() {
        return this.isListening;
    }

    @Override // com.android.systemui.qs.brightness.ToggleSlider
    public boolean mirrorTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewAttached() {
        LogUtil.i$default(LogUtil.TAG_QS, this.tag, "onViewAttached mIsMirror=" + this.mIsMirror + " mView=" + this.mView, null, 8);
        ((OplusQsBaseToggleSliderLayout) this.mView).addOnSeekBarChangeListener(this.seekListener);
        ((OplusQsBaseToggleSliderLayout) this.mView).setOnInterceptListener(this.interceptListener);
        ((OplusQsBaseToggleSliderLayout) this.mView).addOnLayoutChangeListener(this.layoutChangedListener);
        if (!this.mIsMirror) {
            ((OplusQsBaseToggleSliderLayout) this.mView).setOnToggleClickListener(this.toggleClickListener);
            ((OplusQsBaseToggleSliderLayout) this.mView).setDeformedListener(this.deformedListener);
        }
        ((OplusQsBaseToggleSliderLayout) this.mView).setSliderTouchListener(this.sliderTouchListener);
        ThemeReceiver.Companion.getInstance().addListener(this.themeChangeListener);
        ((OplusQsBaseToggleSliderLayout) this.mView).setSliderContentDescription(getContext().getResources().getString(R.string.accessibility_brightness));
        ((OplusQsBaseToggleSliderLayout) this.mView).updateColor(QsViewBackgroundKt.isMixColorSupport(getContext(), GaussBlurUtils.isQSGaussBlurDisabled()), false, null);
        SuperPowerSaveSettingsObserver.Companion.getInstance().addListener(this.mSuperPowerObserver);
        QSFeatureOption.INSTANCE.getClass();
        if (QSFeatureOption.isSupportVisualComfort()) {
            VisualComfortSwitchObserver.Companion.getInstance().registerForUserSwitch(getContext(), -1, false);
        }
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = (OplusQsBaseToggleSliderLayout) this.mView;
        OplusQsBrightnessSliderController$$ExternalSyntheticLambda2 oplusQsBrightnessSliderController$$ExternalSyntheticLambda2 = new OplusQsBrightnessSliderController$$ExternalSyntheticLambda2();
        oplusQsBrightnessSliderController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        oplusQsBaseToggleSliderLayout.setOnTouchAnimationListener(oplusQsBrightnessSliderController$$ExternalSyntheticLambda2);
        this.viewEnableUpdate.attach();
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewDetached() {
        ((OplusQsBaseToggleSliderLayout) this.mView).removeOnSeekBarChangeListener(this.seekListener);
        ((OplusQsBaseToggleSliderLayout) this.mView).setOnInterceptListener(null);
        ((OplusQsBaseToggleSliderLayout) this.mView).removeOnLayoutChangeListener(this.layoutChangedListener);
        if (!this.mIsMirror) {
            ((OplusQsBaseToggleSliderLayout) this.mView).setOnToggleClickListener(null);
            ((OplusQsBaseToggleSliderLayout) this.mView).setDeformedListener(null);
        }
        ((OplusQsBaseToggleSliderLayout) this.mView).setSliderTouchListener(null);
        ThemeReceiver.Companion.getInstance().removeListener(this.themeChangeListener);
        SuperPowerSaveSettingsObserver.Companion.getInstance().removeListener(this.mSuperPowerObserver);
        QSFeatureOption.INSTANCE.getClass();
        if (QSFeatureOption.isSupportVisualComfort()) {
            VisualComfortSwitchObserver.Companion.getInstance().unregister(getContext());
        }
        ((OplusQsBaseToggleSliderLayout) this.mView).setOnTouchAnimationListener(null);
        this.viewEnableUpdate.detach();
    }

    public final void refreshEnableState() {
        boolean z;
        NonNullObservableField<Boolean> nonNullObservableField = this.isSlidersDisabled;
        QSFeatureOption.INSTANCE.getClass();
        boolean z2 = false;
        try {
            try {
                z = CustomizeFeatureOption.sIsAutoBrightnessDisabled;
            } catch (Exception e) {
                LogUtil.e("Keyguard", "FeatureOption", "isBrightnessSlidersDisabled error", e);
            }
        } catch (Exception e2) {
            LogUtil.e("Keyguard", "FeatureOption", "isAutoBrightnessModeDisabled error", e2);
            z = false;
        }
        boolean z3 = z ? CustomizeFeatureOption.sIsBrightnessSlidersDisabled : false;
        nonNullObservableField.set(Boolean.valueOf(z3));
        NonNullObservableField<Boolean> nonNullObservableField2 = this.isAutoModeDisabled;
        QSFeatureOption.INSTANCE.getClass();
        try {
            z2 = CustomizeFeatureOption.sIsAutoBrightnessDisabled;
        } catch (Exception e3) {
            LogUtil.e("Keyguard", "FeatureOption", "isAutoBrightnessModeDisabled error", e3);
        }
        nonNullObservableField2.set(Boolean.valueOf(z2));
    }

    public void removeOnSeekBarChangeListener(COUIVerticalSeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.seekBarListener.remove(onSeekBarChangeListener);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public void setAutoBrightness(boolean z) {
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = (OplusQsBaseToggleSliderLayout) this.mView;
        int value = getValue();
        OplusQsBaseToggleSliderLayout.Companion companion = OplusQsBaseToggleSliderLayout.Companion;
        int distanceFromBottom = oplusQsBaseToggleSliderLayout.getDistanceFromBottom(value, -1);
        this.distanceFromBottom = distanceFromBottom;
        ClipBrightnessView clipBrightnessView = this.brightnessIcon;
        if (clipBrightnessView != null) {
            clipBrightnessView.updateIconColorWidthMarginBottom(distanceFromBottom);
        }
        this.mCheckChangeFromInner = true;
        setAutoBrightnessInner(z);
        this.mCheckChangeFromInner = false;
        ToggleSlider toggleSlider = this.mMirror;
        IBrightnessSliderController iBrightnessSliderController = toggleSlider instanceof IBrightnessSliderController ? (IBrightnessSliderController) toggleSlider : null;
        if (iBrightnessSliderController != null) {
            iBrightnessSliderController.setAutoBrightness(z);
        }
    }

    public final void setBrightnessIconAnimator(int i, int i2) {
        float max;
        int max2;
        if (((OplusQsBaseToggleSliderLayout) this.mView).getLayoutDirection() == 1) {
            max = getMax() - i;
            max2 = getMax();
        } else {
            max = i;
            max2 = getMax();
        }
        updateIconRotation((max / max2) * 360.0f, i2);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setDeformedParams(DeformedValueBean deformedValueBean) {
        OplusQsVerticalSeekBar slider;
        if (deformedValueBean == null || (slider = ((OplusQsBaseToggleSliderLayout) this.mView).getSlider()) == null) {
            return;
        }
        slider.setDeformedParams(deformedValueBean);
    }

    @Override // com.android.systemui.qs.brightness.ToggleSlider
    public final void setDeformedTranslation(float f, float f2) {
        float f3 = Math.abs(f) > Math.abs(f2) ? f - f2 : f2 - f;
        QSLogger qSLogger = this.qsLogger;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("setDeformedTranslation topDeformed: ", this.topDeformed, " bottomDeformed: ", this.bottomDeformed, " value: ");
        sbM.append(f3);
        qSLogger.d(this.tag, sbM.toString());
        ((OplusQsBaseToggleSliderLayout) this.mView).setDeformedTranslation(f3);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setEnforcedAdmin(RestrictedLockUtils.EnforcedAdmin enforcedAdmin) {
        this.mEnforcedAdmin.set(enforcedAdmin);
        refreshEnableState();
    }

    public void setIsEditable(boolean z) {
        CharSequence contentDescription;
        CharSequence contentDescription2;
        ((OplusQsBaseToggleSliderLayout) this.mView).setIsEditable(z);
        ClipBrightnessView clipBrightnessView = this.brightnessIcon;
        if (clipBrightnessView != null && (contentDescription2 = clipBrightnessView.getContentDescription()) != null) {
            this.iconContentDescription = contentDescription2;
        }
        ClipBrightnessView clipBrightnessView2 = this.brightnessIcon;
        if (clipBrightnessView2 != null) {
            ViewExtKt.setTalkBackEnabled(clipBrightnessView2, !z, this.iconContentDescription);
        }
        OplusQsVerticalSeekBar slider = ((OplusQsBaseToggleSliderLayout) this.mView).getSlider();
        if (slider != null && (contentDescription = slider.getContentDescription()) != null) {
            this.sliderContentDescription = contentDescription;
        }
        OplusQsVerticalSeekBar slider2 = ((OplusQsBaseToggleSliderLayout) this.mView).getSlider();
        if (slider2 != null) {
            ViewExtKt.setTalkBackEnabled(slider2, !z, this.sliderContentDescription);
        }
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public void setIsMirror(boolean z) {
        this.mIsMirror = z;
    }

    public void setListening(boolean z) {
        MirrorController mirrorController;
        LogUtil.i$default(LogUtil.TAG_QS, this.tag, "setListening listening:" + z + " mView: " + this.mView + " value:" + getValue(), null, 8);
        this.isListening = z;
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = (OplusQsBaseToggleSliderLayout) this.mView;
        if (oplusQsBaseToggleSliderLayout != null) {
            oplusQsBaseToggleSliderLayout.setDisallowInterceptTouchEvent(z);
        }
        this.latestUpdateBrightness = -1;
        if (this.isListening) {
            return;
        }
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout2 = (OplusQsBaseToggleSliderLayout) this.mView;
        if (oplusQsBaseToggleSliderLayout2 != null) {
            oplusQsBaseToggleSliderLayout2.setTranslationY(0.0f);
            oplusQsBaseToggleSliderLayout2.setScaleX(1.0f);
            oplusQsBaseToggleSliderLayout2.setScaleY(1.0f);
        }
        if (!this.mTracking || (mirrorController = this.mMirrorController) == null) {
            return;
        }
        mirrorController.hideMirror();
    }

    public final void setLongClickListener(View.OnLongClickListener onLongClickListener) {
        ((OplusQsBaseToggleSliderLayout) this.mView).setLongClickListener(onLongClickListener);
    }

    public final void setMIsMirror(boolean z) {
        this.mIsMirror = z;
    }

    public final void setMLastProgress(int i) {
        this.mLastProgress = i;
    }

    public final void setMTracking(boolean z) {
        this.mTracking = z;
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setMax(int i) {
        LogUtil.i$default(LogUtil.TAG_QS, this.tag, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setMax: max= "), null, 8);
        ((OplusQsBaseToggleSliderLayout) this.mView).setMax(i);
        ToggleSlider toggleSlider = this.mMirror;
        if (toggleSlider != null) {
            toggleSlider.setMax(i);
        }
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setMirrorControllerAndMirror(MirrorController mirrorController) {
        ToggleSlider toggleSlider;
        this.mMirrorController = mirrorController;
        if (mirrorController == null || (toggleSlider = mirrorController.getToggleSlider()) == null) {
            return;
        }
        setMirror(toggleSlider);
    }

    public final void setNeedResetLastAnimation(boolean z) {
        this.needResetLastAnimation = z;
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setOnChangedListener(ToggleSlider.Listener listener) {
        ToggleSlider.Listener listener2;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(this.tag, LogUtil.SEPARATOR);
            sbM16m.append("setOnChangedListener mListener:" + this.mListener + " l:" + listener + " mTracking:" + this.mTracking);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        if (listener == null && (listener2 = this.mListener) != null && this.mTracking && listener2 != null) {
            ((BrightnessController) listener2).onChanged(getValue(), false, true);
        }
        this.mListener = listener;
    }

    public final void setOnLayoutClickListener(View.OnClickListener onClickListener) {
        ((OplusQsBaseToggleSliderLayout) this.mView).setOnLayoutClickListener(onClickListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    @Override // com.android.systemui.qs.brightness.ToggleSlider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setValue(int r19, float r20, int r21, long r22) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.slider.OplusQsBrightnessSliderController.setValue(int, float, int, long):void");
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public final void showToast() {
        if (this.warningToast.isToastActive()) {
            return;
        }
        this.warningToast.show(((OplusQsBaseToggleSliderLayout) this.mView).getContext(), android.R.string.config_customAdbPublicKeyConfirmationSecondaryUserComponent);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public final void stopPhysicsMove() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(this.tag, "-->stopPhysicsMove: ", "SystemUi--QuickSettings");
        }
        ((OplusQsBaseToggleSliderLayout) this.mView).stopPhysicsMove();
        this.needResetLastAnimation = true;
        this.latestUpdateBrightness = -1;
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public final void syncTouchAnimationFromOriginSlider(float f, float f2, float f3) {
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = (OplusQsBaseToggleSliderLayout) this.mView;
        oplusQsBaseToggleSliderLayout.setTranslationY(f);
        oplusQsBaseToggleSliderLayout.setScaleX(f2);
        oplusQsBaseToggleSliderLayout.setScaleY(f3);
    }

    public final void updateColor(QSSpecialModeUpdateMonitor.ColorType colorType) {
        View toggleView = ((OplusQsBaseToggleSliderLayout) this.mView).getToggleView();
        ClipBrightnessView clipBrightnessView = toggleView instanceof ClipBrightnessView ? (ClipBrightnessView) toggleView : null;
        boolean z = clipBrightnessView != null && clipBrightnessView.getAutoMode();
        IBrightnessSliderController.updateSliderColor$default(this, false, colorType, 1);
        if (colorType == QSSpecialModeUpdateMonitor.ColorType.UI_MODE && clipBrightnessView != null) {
            clipBrightnessView.init();
            clipBrightnessView.requestLayout();
        }
        if (clipBrightnessView != null) {
            clipBrightnessView.updateIconConfig();
        }
        setAutoBrightness(z);
        LogUtil.i$default(LogUtil.TAG_QS, this.tag, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("updateColor mIsMirror: ", " automatic: ", this.mIsMirror, z), null, 8);
    }

    public void updateIconRotation(float f, int i) {
        if (((OplusQsBaseToggleSliderLayout) this.mView).getToggleView() instanceof ClipBrightnessView) {
            View toggleView = ((OplusQsBaseToggleSliderLayout) this.mView).getToggleView();
            ClipBrightnessView clipBrightnessView = toggleView instanceof ClipBrightnessView ? (ClipBrightnessView) toggleView : null;
            if (clipBrightnessView != null) {
                clipBrightnessView.updateRotation(f, i);
            }
        }
    }

    public void updateIconRotationWithAnimation(float f, float f2, int i) {
        if (((OplusQsBaseToggleSliderLayout) this.mView).getToggleView() instanceof ClipBrightnessView) {
            View toggleView = ((OplusQsBaseToggleSliderLayout) this.mView).getToggleView();
            ClipBrightnessView clipBrightnessView = toggleView instanceof ClipBrightnessView ? (ClipBrightnessView) toggleView : null;
            if (clipBrightnessView != null) {
                clipBrightnessView.updateRotationAnimation(f, f2, i);
            }
        }
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public void updateSliderColor(boolean z, QSSpecialModeUpdateMonitor.ColorType colorType) {
        ((OplusQsBaseToggleSliderLayout) this.mView).updateColor(QsViewBackgroundKt.isMixColorSupport(getContext(), GaussBlurUtils.isQSGaussBlurDisabled()), z, colorType);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController
    public final void updateSliderCornerRadius() {
        ((OplusQsBaseToggleSliderLayout) this.mView).updateCornerRadius();
    }

    public final void updateViewEnable() {
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = (OplusQsBaseToggleSliderLayout) this.mView;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            oplusQsBaseToggleSliderLayout.post(anonymousClass1);
            return;
        }
        if (this.isRestricted.get().booleanValue()) {
            ((OplusQsBaseToggleSliderLayout) this.mView).setSliderEnabled(false);
            ((OplusQsBaseToggleSliderLayout) this.mView).setToggleViewEnabled(1.0f, false);
            return;
        }
        if (this.isSlidersDisabled.get().booleanValue()) {
            ((OplusQsBaseToggleSliderLayout) this.mView).setSliderEnabled(false);
            ((OplusQsBaseToggleSliderLayout) this.mView).setToggleViewEnabled(1.0f, false);
            return;
        }
        boolean zBooleanValue = this.isAutoModeDisabled.get().booleanValue();
        View view = this.mView;
        if (zBooleanValue) {
            ((OplusQsBaseToggleSliderLayout) view).setSliderEnabled(true);
            ((OplusQsBaseToggleSliderLayout) this.mView).setToggleViewEnabled(1.0f, false);
        } else {
            ((OplusQsBaseToggleSliderLayout) view).setSliderEnabled(true);
            ((OplusQsBaseToggleSliderLayout) this.mView).setToggleViewEnabled(1.0f, true);
        }
    }

    public final void setBrightnessIconAnimator(float f, int i, int i2) {
        float max;
        int max2;
        if (((OplusQsBaseToggleSliderLayout) this.mView).getLayoutDirection() == 1) {
            max = getMax() - i;
            max2 = getMax();
        } else {
            max = i;
            max2 = getMax();
        }
        updateIconRotationWithAnimation((max / max2) * 360.0f, f, i2);
    }

    @Override // com.android.systemui.qs.brightness.IBrightnessSliderController, com.android.systemui.qs.brightness.ToggleSlider
    public void setValue(int i) {
        setValue(i, 0.0f, 0, 0L);
    }
}
