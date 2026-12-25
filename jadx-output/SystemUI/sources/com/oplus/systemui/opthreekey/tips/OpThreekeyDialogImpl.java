package com.oplus.systemui.opthreekey.tips;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.hardware.display.DisplayManagerGlobal;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Display;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.graphics.drawable.BackgroundBlurDrawable;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.applications.InterestingConfigChanges;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.onehanded.OneHandedConstant;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl;
import com.oplus.systemui.opthreekey.dagger.OpThreekeyComponent;
import com.oplus.systemui.opthreekey.observer.ThreeKeyStateObserver;
import com.oplus.systemui.opthreekey.seeding.OpThreeKeySeedling;
import com.oplus.systemui.opthreekey.utils.ConvertThreeKeyStateUtil;
import com.oplus.systemui.opthreekey.utils.OpVolumeUtils;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplus.systemui.volume.utils.material.VolumeBlurManager;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.VolumeFeatureOption;
import com.oplusos.systemui.common.util.GlobalActionsUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import com.oplusos.systemui.util.OpUtils;
import com.oplusos.systemui.volume.VolumeSettingsValueProxy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OpThreekeyDialogImpl implements Plugin, ConfigurationController.ConfigurationListener, ThreeKeyStateObserver, ScreenLifecycle.Observer {
    public static final String[] DISMISS_REASONS = {"stealth_mode", "seedling_tip", "timeout"};
    public boolean isRightTk;
    public final InterestingConfigChanges mConfigChanges;
    public final ConfigurationController mConfigurationController;
    public final Context mContext;
    public Dialog mDialog;
    public int mDialogPosition;
    public ViewGroup mDialogView;
    public final KeyguardStyleServiceCallbackImpl mKeyguardStyleServiceCallback;
    public OpThreekeyComponent mListener;
    public final OpThreeKeySeedling mOpThreeKeySeedling;
    public final AnonymousClass3 mOrientationListener;
    public final ScreenLifecycle mScreenLifecycle;
    public final SeedlingPluginManager mSeedlingPluginManager;
    public BackgroundBlurDrawable mThreeKeyBlurDrawable;
    public ImageView mThreeKeyIcon;
    public LayerDrawable mThreeKeyLayerDrawable;
    public TextView mThreeKeyText;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final AnonymousClass1 mWakefulnessObserver;
    public Window mWindow;
    public WindowManager.LayoutParams mWindowLayoutParams;
    public int mWindowType;
    public final AnonymousClass4 viewOutlineProvider;
    public final H mHandler = new H();
    public int mThreeKeystate = -1;
    public int mOrientationType = 0;
    public int mThemeIconColor = 0;
    public int mThemeTextColor = 0;
    public int mThemeBgColor = 0;
    public int mAccentColor = 0;
    public int mThemeMode = 0;
    public boolean mIsREDVersion = false;
    public boolean mIsDeviceOn = false;
    public boolean mIsThreekeyStateChangedWhenScreenOff = false;
    public SmoothTransitionController.SmoothTransitionUiState mAODType = SmoothTransitionController.SmoothTransitionUiState.UNLOCK;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.opthreekey.tips.OpThreekeyDialogImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ OpThreekeyDialogImpl this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "WakefulnessLifecycle, onFinishedGoingToSleep");
            }
            this.this$0.mIsDeviceOn = false;
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedWakingUp() {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "WakefulnessLifecycle, onFinishedWakingUp");
            }
            OpThreekeyDialogImpl opThreekeyDialogImpl = this.this$0;
            opThreekeyDialogImpl.mIsDeviceOn = true;
            if (opThreekeyDialogImpl.mIsThreekeyStateChangedWhenScreenOff) {
                opThreekeyDialogImpl.mIsThreekeyStateChangedWhenScreenOff = false;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.opthreekey.tips.OpThreekeyDialogImpl$4, reason: invalid class name */
    public final class AnonymousClass4 extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), GlobalActionsUtils.dp2px(view.getContext(), R.dimen.op_threekey_dialog_radius));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.opthreekey.tips.OpThreekeyDialogImpl$5, reason: invalid class name */
    public final class AnonymousClass5 implements View.OnAttachStateChangeListener {
        public /* synthetic */ OpThreekeyDialogImpl this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) throws Resources.NotFoundException {
            LogUtil.i(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "mDialogView onViewAttachedToWindow");
            int i = this.this$0.mIsREDVersion ? R.drawable.dialog_threekey_middle_red_bg : R.drawable.dialog_threekey_middle_bg;
            if (OpUtils.isPacManVersion()) {
                i = R.drawable.dialog_threekey_middle_pm_bg;
            }
            OpThreekeyDialogImpl opThreekeyDialogImpl = this.this$0;
            GradientDrawable gradientDrawable = (GradientDrawable) ((LayerDrawable) opThreekeyDialogImpl.mContext.getResources().getDrawable(i)).getDrawable(0);
            gradientDrawable.setColor(opThreekeyDialogImpl.mThemeBgColor);
            gradientDrawable.setCornerRadius(opThreekeyDialogImpl.mContext.getResources().getDimension(R.dimen.op_threekey_dialog_radius));
            if (VolumeBlurManager.INSTANCE.isGaussianBlurDisable(this.this$0.mContext)) {
                this.this$0.mDialogView.setBackgroundDrawable(gradientDrawable);
                this.this$0.mDialogView.requestLayout();
                LogUtil.i(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "three key dialog disable blur");
                return;
            }
            int dimensionPixelOffset = view.getContext().getResources().getDimensionPixelOffset(R.dimen.op_threekey_dialog_radius);
            int iDp2px = GlobalActionsUtils.dp2px(view.getContext(), 120.0f);
            this.this$0.mThreeKeyBlurDrawable = view.getViewRootImpl().createBackgroundBlurDrawable();
            this.this$0.mThreeKeyBlurDrawable.setCornerRadius(dimensionPixelOffset);
            this.this$0.mThreeKeyBlurDrawable.setBlurRadius(iDp2px);
            this.this$0.mThreeKeyLayerDrawable = new LayerDrawable(new Drawable[]{this.this$0.mThreeKeyBlurDrawable, gradientDrawable});
            OpThreekeyDialogImpl opThreekeyDialogImpl2 = this.this$0;
            ViewGroup viewGroup = opThreekeyDialogImpl2.mDialogView;
            if (viewGroup != null) {
                viewGroup.setBackground(opThreekeyDialogImpl2.mThreeKeyLayerDrawable);
                OpThreekeyDialogImpl opThreekeyDialogImpl3 = this.this$0;
                opThreekeyDialogImpl3.mDialogView.setOutlineProvider(opThreekeyDialogImpl3.viewOutlineProvider);
                this.this$0.mDialogView.requestLayout();
                LogUtil.i(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "three key dialog set blur");
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            LogUtil.i(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "mDialogView onViewDetachedFromWindow");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class H extends Handler {
        public H() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) throws Resources.NotFoundException {
            int i = message.what;
            OpThreekeyDialogImpl opThreekeyDialogImpl = OpThreekeyDialogImpl.this;
            if (i == 1) {
                OpThreekeyDialogImpl.m10352$$Nest$mshowH(opThreekeyDialogImpl, message.arg1);
                return;
            }
            if (i == 2) {
                opThreekeyDialogImpl.dismissH(message.arg1);
                return;
            }
            if (i == 3) {
                opThreekeyDialogImpl.rescheduleTimeoutH();
                return;
            }
            if (i != 4) {
                return;
            }
            int i2 = message.arg1;
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i2, "stateInnerChange ", LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl");
            }
            if (i2 != opThreekeyDialogImpl.mThreeKeystate) {
                opThreekeyDialogImpl.mThreeKeystate = i2;
                if (opThreekeyDialogImpl.shouldShow()) {
                    opThreekeyDialogImpl.updateThreekeyLayout();
                }
                OpThreekeyComponent opThreekeyComponent = opThreekeyDialogImpl.mListener;
                if (opThreekeyComponent != null) {
                    opThreekeyComponent.mKeyguardViewMediator.userActivity();
                }
            }
        }
    }

    /* renamed from: -$$Nest$mshowH, reason: not valid java name */
    public static void m10352$$Nest$mshowH(OpThreekeyDialogImpl opThreekeyDialogImpl, int i) throws Resources.NotFoundException {
        int rotation;
        H h = opThreekeyDialogImpl.mHandler;
        SeedlingPluginManager seedlingPluginManager = opThreekeyDialogImpl.mSeedlingPluginManager;
        boolean z = seedlingPluginManager.isPluginAvailable;
        if (opThreekeyDialogImpl.shouldShow()) {
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "showH r=", LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl");
            }
            h.removeMessages(1);
            h.removeMessages(2);
            if (seedlingPluginManager.isPluginAvailable) {
                opThreekeyDialogImpl.mOpThreeKeySeedling.updateThreeKeySeeding(opThreekeyDialogImpl.mContext, opThreekeyDialogImpl.getThreeKeyStateForSeedling());
                h.obtainMessage(2, 1, 0).sendToTarget();
                return;
            }
            opThreekeyDialogImpl.rescheduleTimeoutH();
            opThreekeyDialogImpl.registerOrientationListener(true);
            Display realDisplay = DisplayManagerGlobal.getInstance().getRealDisplay(0);
            if (realDisplay != null && (rotation = realDisplay.getRotation()) != opThreekeyDialogImpl.mOrientationType) {
                opThreekeyDialogImpl.mOrientationType = rotation;
                opThreekeyDialogImpl.updateThreekeyLayout();
            }
            if (LogUtil.getNormalDebug()) {
                ClipboardOverlayView$$ExternalSyntheticOutline0.m(opThreekeyDialogImpl.mOrientationType, LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", new StringBuilder("showH mOrientationType="));
            }
            opThreekeyDialogImpl.mDialog.show();
            OpThreekeyComponent opThreekeyComponent = opThreekeyDialogImpl.mListener;
            if (opThreekeyComponent != null) {
                opThreekeyComponent.mKeyguardViewMediator.userActivity();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.oplus.systemui.opthreekey.tips.OpThreekeyDialogImpl$3] */
    public OpThreekeyDialogImpl(Context context, ConfigurationController configurationController, ScreenLifecycle screenLifecycle, SeedlingPluginManager seedlingPluginManager, OpThreeKeySeedling opThreeKeySeedling, WakefulnessLifecycle wakefulnessLifecycle) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = anonymousClass1;
        this.mKeyguardStyleServiceCallback = new KeyguardStyleServiceCallbackImpl() { // from class: com.oplus.systemui.opthreekey.tips.OpThreekeyDialogImpl.2
            @Override // com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl
            public void onUiStateChanged(SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState, boolean z) {
                OpThreekeyDialogImpl.this.mAODType = smoothTransitionUiState;
            }
        };
        this.mConfigChanges = new InterestingConfigChanges(-1073741308);
        this.isRightTk = "".equals(VolumeFeatureOption.INSTANCE.getVolumeThreekeyLocation());
        this.viewOutlineProvider = new AnonymousClass4();
        this.mContext = context;
        this.mConfigurationController = configurationController;
        this.mOrientationListener = new OrientationEventListener(context) { // from class: com.oplus.systemui.opthreekey.tips.OpThreekeyDialogImpl.3
            @Override // android.view.OrientationEventListener
            public final void onOrientationChanged(int i) throws Resources.NotFoundException {
                int rotation;
                OpThreekeyDialogImpl opThreekeyDialogImpl = OpThreekeyDialogImpl.this;
                Display realDisplay = DisplayManagerGlobal.getInstance().getRealDisplay(0);
                if (realDisplay == null || (rotation = realDisplay.getRotation()) == opThreekeyDialogImpl.mOrientationType) {
                    return;
                }
                opThreekeyDialogImpl.mOrientationType = rotation;
                opThreekeyDialogImpl.updateThreekeyLayout();
            }
        };
        this.mScreenLifecycle = screenLifecycle;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mSeedlingPluginManager = seedlingPluginManager;
        this.mOpThreeKeySeedling = opThreeKeySeedling;
    }

    private int getThreeKeyStateForSeedling() {
        int i = this.mThreeKeystate;
        if (i == 2) {
            boolean z = VolumeSettingsValueProxy.getVibrateWhenSilentToggleState(this.mContext) != 0;
            VolumeFeatureOption.INSTANCE.getClass();
            if (!VolumeFeatureOption.isSupportsStealthMode() || z) {
                return 1;
            }
        } else if (i != 1) {
            return 2;
        }
        return 0;
    }

    public final void dismissH(int i) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "dismissH r=" + DISMISS_REASONS[i]);
        }
        H h = this.mHandler;
        h.removeMessages(1);
        h.removeMessages(2);
        registerOrientationListener(false);
        Dialog dialog = this.mDialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.mDialog.dismiss();
    }

    public final void initDialog() {
        Dialog dialog = this.mDialog;
        if (dialog != null && dialog.isShowing()) {
            this.mDialog.dismiss();
        }
        Dialog dialog2 = new Dialog(this.mContext);
        this.mDialog = dialog2;
        Window window = dialog2.getWindow();
        this.mWindow = window;
        window.requestFeature(1);
        this.mWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.mWindow.clearFlags(2);
        this.mWindow.addFlags(17563944);
        this.mDialog.setCanceledOnTouchOutside(false);
        WindowManager.LayoutParams attributes = this.mWindow.getAttributes();
        this.mWindowLayoutParams = attributes;
        attributes.type = this.mWindowType;
        attributes.format = -3;
        attributes.setTitle("OpThreekeyDialogImpl");
        WindowManager.LayoutParams layoutParams = this.mWindowLayoutParams;
        layoutParams.gravity = 8388661;
        layoutParams.y = this.mDialogPosition;
        this.mWindow.setAttributes(layoutParams);
        this.mWindow.setSoftInputMode(48);
        this.mDialog.setContentView(R.layout.op_threekey_dialog);
        this.mDialogView = (ViewGroup) this.mDialog.findViewById(R.id.threekey_layout);
        this.mThreeKeyIcon = (ImageView) this.mDialog.findViewById(R.id.threekey_icon);
        this.mThreeKeyText = (TextView) this.mDialog.findViewById(R.id.threekey_text);
        updateTheme(true);
        ViewGroup viewGroup = this.mDialogView;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.addOnAttachStateChangeListener(anonymousClass5);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) throws Resources.NotFoundException {
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("onConfigChanged, isDark:");
            Context context = this.mContext;
            int i = OpVolumeUtils.sOplusScreenResolution;
            sb.append(OpUtils.isGoogleDarkTheme(context));
            LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", sb.toString());
        }
        if (this.mConfigChanges.applyNewConfig(this.mContext.getResources())) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "onConfigChanged and initThreekeyDialog");
            }
            initDialog();
        }
        updateTheme(false);
        updateThreekeyLayout();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() throws Resources.NotFoundException {
        dismissH(1);
        initDialog();
        updateThreekeyLayout();
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOff() {
        Dialog dialog = this.mDialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.mDialog.dismiss();
    }

    public final void registerOrientationListener(boolean z) {
        AnonymousClass3 anonymousClass3 = this.mOrientationListener;
        if (anonymousClass3.canDetectOrientation() && z) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "Can detect orientation");
            }
            anonymousClass3.enable();
        } else {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "Cannot detect orientation");
            }
            anonymousClass3.disable();
        }
    }

    public final void rescheduleTimeoutH() {
        H h = this.mHandler;
        h.removeMessages(2);
        h.sendMessageDelayed(h.obtainMessage(2, 2, 0), 3000L);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "rescheduleTimeout 3000");
        }
        OpThreekeyComponent opThreekeyComponent = this.mListener;
        if (opThreekeyComponent != null) {
            opThreekeyComponent.mKeyguardViewMediator.userActivity();
        }
    }

    public final boolean shouldShow() {
        if (this.mThreeKeystate != 4) {
            VolumeFeatureOption volumeFeatureOption = VolumeFeatureOption.INSTANCE;
            volumeFeatureOption.getClass();
            if (!VolumeFeatureOption.isSupportsStealthMode() || this.mThreeKeystate != 1) {
                if (AodData.getInstance(this.mContext).mAodIsInShow && this.mAODType == SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "show threekey tips when showing PANORAMIC AOD");
                        return true;
                    }
                } else if (OplusOSAodManager.getInstance().mAodIsShow) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "don't show threekey tips when aod is showing, mAODType:" + this.mAODType);
                    }
                } else if ("1".equals(volumeFeatureOption.isOplusVolumeThreeKeyLocation())) {
                    FeatureOption.INSTANCE.getClass();
                    if (FeatureOption.isFoldDevice()) {
                        boolean zIsOpenOrHalfOpen = DeviceStateController.getInstance().isOpenOrHalfOpen();
                        if (LogUtil.getNormalDebug()) {
                            StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("Major isOpenOrHalfOpen: ", ", mAODType:", zIsOpenOrHalfOpen);
                            sbM.append(this.mAODType);
                            LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", sbM.toString());
                        }
                        return zIsOpenOrHalfOpen;
                    }
                }
            }
            return false;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "show send state for stealth guard");
            return true;
        }
        return true;
    }

    @Override // com.oplus.systemui.opthreekey.observer.ThreeKeyStateObserver
    public final void stateChange(int i) {
        int iConvertThreeKeyStatus = ConvertThreeKeyStateUtil.convertThreeKeyStatus(i);
        if (LogUtil.getNormalDebug()) {
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", ListPopupWindow$$ExternalSyntheticOutline0.m(iConvertThreeKeyStatus, "onThreeKeyStatus:", ", mIsDeviceOn:"), this.mIsDeviceOn);
        }
        H h = this.mHandler;
        h.obtainMessage(4, iConvertThreeKeyStatus, 0).sendToTarget();
        int i2 = this.mThreeKeystate;
        if (i2 == -1 || i2 == iConvertThreeKeyStatus) {
            return;
        }
        if (!this.mIsDeviceOn) {
            this.mIsThreekeyStateChangedWhenScreenOff = true;
        }
        h.obtainMessage(1, 0, 0).sendToTarget();
    }

    public final void updateTheme(boolean z) {
        Context context = this.mContext;
        int i = OpVolumeUtils.sOplusScreenResolution;
        boolean zIsGoogleDarkTheme = OpUtils.isGoogleDarkTheme(context);
        int themeAccentColor = OpUtils.getThemeAccentColor(this.mContext, false);
        Context context2 = OpUtils.sContext;
        boolean z2 = context2 != null && !OpUtils.isGoogleDarkTheme(context2) && -201206 == OpUtils.sContext.getResources().getColor(R.color.oplus_volume_seekbar_progress) && -16715521 == OpUtils.sContext.getResources().getColor(R.color.volume_row_name_text_color);
        boolean z3 = (this.mThemeMode == zIsGoogleDarkTheme && this.mAccentColor == themeAccentColor && this.mIsREDVersion == z2) ? false : true;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("updateTheme change:", ",force:", ",theme:", z3, z);
        sbM.append(zIsGoogleDarkTheme ? 1 : 0);
        sbM.append(",mIsREDVersion:");
        LogUtil.i(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", KeyguardLogger$$ExternalSyntheticOutline0.m(sbM, this.mIsREDVersion, ",isREDVersion:", z2));
        if (z3 || z) {
            if (zIsGoogleDarkTheme) {
                this.mThemeMode = 1;
            } else {
                this.mThemeMode = 2;
            }
            this.mIsREDVersion = z2;
            this.mAccentColor = themeAccentColor;
            Resources resources = this.mContext.getResources();
            if (this.mThemeMode != 1) {
                this.mThemeIconColor = this.mIsREDVersion ? resources.getColor(R.color.op_turquoise) : resources.getColor(R.color.oplus_contorl_text_color_primary_light);
                this.mThemeTextColor = this.mIsREDVersion ? resources.getColor(R.color.op_turquoise) : resources.getColor(R.color.oplus_contorl_text_color_primary_light);
                this.mThemeBgColor = this.mIsREDVersion ? resources.getColor(R.color.op_control_bg_color_control_dark) : resources.getColor(R.color.oplus_threekey_volume_dialog_blur_background);
            } else {
                this.mThemeIconColor = resources.getColor(R.color.oplus_contorl_text_color_primary_dark);
                this.mThemeTextColor = resources.getColor(R.color.oplus_contorl_text_color_primary_dark);
                this.mThemeBgColor = resources.getColor(R.color.oplus_threekey_volume_dialog_blur_background_dark);
            }
            TextView textView = this.mThreeKeyText;
            if (textView != null) {
                textView.setTextColor(this.mThemeTextColor);
                this.mThreeKeyText.setTextSize(0, OpVolumeUtils.getDimensionPixelSize(resources, R.dimen.threekey_guide_dialog_text_size, OpVolumeUtils.getScreenResolution()));
            }
            ImageView imageView = this.mThreeKeyIcon;
            if (imageView != null) {
                imageView.setColorFilter(this.mThemeIconColor);
            }
        }
    }

    public final void updateThreekeyLayout() throws Resources.NotFoundException {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int i;
        int i2;
        int i3;
        int dimensionPixelSize3;
        int i4;
        VolumeFeatureOption volumeFeatureOption = VolumeFeatureOption.INSTANCE;
        if ("2".equals(volumeFeatureOption.getVolumeThreekeyLocation())) {
            if (DeviceStateController.getInstance().isFolding()) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "The Screen is on STATE_CLOSED, isRightTk = true");
                }
                this.isRightTk = true;
            } else {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "The Screen is on STATE_NOT_CLOSED, isRightTk = false");
                }
                this.isRightTk = false;
            }
        }
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        Resources resources = context.getResources();
        int i5 = OpVolumeUtils.sOplusScreenResolution;
        OpVolumeUtils.sOplusScreenResolution = OpUtils.updateResolution();
        if (resources == null || this.mDialogView == null || this.mThreeKeyIcon == null || this.mThreeKeyText == null) {
            LogUtil.i(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "return, reason= res:" + resources + ",mDialogView:" + this.mDialogView + ",mThreeKeyIcon:" + this.mThreeKeyIcon + ",mThreeKeyText:" + this.mThreeKeyText);
            return;
        }
        updateTheme(false);
        this.mDialogView.requestLayout();
        int i6 = this.mWindowLayoutParams.y;
        if (LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mThreeKeystate, LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", new StringBuilder(" updateThreekeyLayout "));
        }
        int i7 = this.mThreeKeystate;
        int i8 = R.string.volume_footer_slient;
        int i9 = R.drawable.op_ic_silence;
        if (i7 != 1) {
            if (i7 == 2) {
                boolean z = VolumeSettingsValueProxy.getVibrateWhenSilentToggleState(this.mContext) != 0;
                if (!VolumeFeatureOption.isSupportsStealthMode() || z) {
                    i9 = R.drawable.op_ic_vibrate;
                    i8 = R.string.volume_vibrate;
                }
            } else {
                if (i7 != 3) {
                    return;
                }
                i9 = R.drawable.op_ic_ring;
                i8 = R.string.volume_footer_ring;
            }
        } else if (VolumeFeatureOption.isSupportsStealthMode()) {
            Dialog dialog = this.mDialog;
            if (dialog == null || !dialog.isShowing()) {
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "cancel current dialog tips for stealth guard");
            }
            H h = this.mHandler;
            h.sendMessageDelayed(h.obtainMessage(2, 0, 0), 0L);
            return;
        }
        int i10 = this.mOrientationType;
        if (i10 != 1) {
            if (i10 == 2) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "Surface.ROTATION_180");
                }
                if (this.isRightTk) {
                    dimensionPixelSize = resources.getDimensionPixelSize(17105798) + OpVolumeUtils.getDimensionPixelSize(resources, R.dimen.three_key_middle_dialog_position, OneHandedConstant.DEFAULT_SCREEN_WIDTH);
                    i3 = 83;
                } else {
                    dimensionPixelSize = OpVolumeUtils.getDimensionPixelSize(resources, R.dimen.three_key_middle_dialog_position, OneHandedConstant.DEFAULT_SCREEN_WIDTH);
                    i3 = 85;
                }
                i = i3;
            } else if (i10 != 3) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "Surface.ROTATION_0");
                }
                if (this.isRightTk) {
                    dimensionPixelSize = "2".equals(volumeFeatureOption.getVolumeThreekeyLocation()) ? OpVolumeUtils.getDimensionPixelSize(resources, R.dimen.three_key_middle_dialog_position, OneHandedConstant.DEFAULT_SCREEN_WIDTH) : OpVolumeUtils.getDimensionPixelSize(resources, R.dimen.three_key_middle_dialog_position, OneHandedConstant.DEFAULT_SCREEN_WIDTH) + resources.getDimensionPixelSize(17105798);
                    i = 53;
                } else {
                    dimensionPixelSize = OpVolumeUtils.getDimensionPixelSize(resources, R.dimen.three_key_middle_dialog_position, OneHandedConstant.DEFAULT_SCREEN_WIDTH);
                    i = 51;
                }
            } else {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "Surface.ROTATION_270");
                }
                dimensionPixelSize = OpVolumeUtils.getDimensionPixelSize(resources, R.dimen.three_key_up_dialog_position_deep_land, OneHandedConstant.DEFAULT_SCREEN_WIDTH);
                if (this.isRightTk) {
                    dimensionPixelSize3 = OpVolumeUtils.getDimensionPixelSize(resources, R.dimen.three_key_middle_dialog_position_l, OneHandedConstant.DEFAULT_SCREEN_WIDTH);
                    i4 = 85;
                } else {
                    dimensionPixelSize3 = OpVolumeUtils.getDimensionPixelSize(resources, R.dimen.three_key_middle_dialog_position_l, OneHandedConstant.DEFAULT_SCREEN_WIDTH);
                    dimensionPixelSize = resources.getDimensionPixelSize(17105798) + dimensionPixelSize;
                    i4 = 53;
                }
                i2 = dimensionPixelSize3;
                i = i4;
            }
            i2 = 0;
        } else {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", "Surface.ROTATION_90");
            }
            dimensionPixelSize = OpVolumeUtils.getDimensionPixelSize(resources, R.dimen.three_key_up_dialog_position_deep_land, OneHandedConstant.DEFAULT_SCREEN_WIDTH);
            if (this.isRightTk) {
                dimensionPixelSize2 = OpVolumeUtils.getDimensionPixelSize(resources, R.dimen.three_key_middle_dialog_position_l, OneHandedConstant.DEFAULT_SCREEN_WIDTH);
                dimensionPixelSize = resources.getDimensionPixelSize(17105798) + dimensionPixelSize;
                i = 51;
            } else {
                dimensionPixelSize2 = OpVolumeUtils.getDimensionPixelSize(resources, R.dimen.three_key_middle_dialog_position_l, OneHandedConstant.DEFAULT_SCREEN_WIDTH);
                i = 83;
            }
            i2 = dimensionPixelSize2;
        }
        if (this.mThreeKeystate != -1) {
            ImageView imageView = this.mThreeKeyIcon;
            if (imageView != null) {
                imageView.setImageResource(i9);
            }
            if (this.mThreeKeyText != null) {
                String string = resources.getString(i8);
                this.mThreeKeyText.setTypeface(Typeface.DEFAULT);
                this.mThreeKeyText.setText(string);
            }
            this.mDialogPosition = dimensionPixelSize;
        }
        int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.op_threekey_dialog_padding);
        WindowManager.LayoutParams layoutParams = this.mWindowLayoutParams;
        layoutParams.gravity = i;
        layoutParams.y = dimensionPixelSize - dimensionPixelSize4;
        layoutParams.x = i2 - dimensionPixelSize4;
        this.mWindow.setAttributes(layoutParams);
        rescheduleTimeoutH();
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("updateThreekeyLayout mThreeKeystate:");
            sb.append(this.mThreeKeystate);
            sb.append(" height ");
            sb.append(this.mWindowLayoutParams.height);
            sb.append(" width ");
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mWindowLayoutParams.width, LogUtil.TAG_VOLUME, "OpThreekeyDialogImpl", sb);
        }
    }
}
