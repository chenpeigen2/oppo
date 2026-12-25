package com.oplus.systemui.shutdown;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.Dialog;
import android.app.IActivityManager;
import android.app.PendingIntent;
import android.app.admin.DevicePolicyManager;
import android.app.trust.TrustManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Binder;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.service.dreams.IDreamManager;
import android.telecom.TelecomManager;
import android.util.Log;
import android.view.IWindowManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.PathInterpolator;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import com.android.app.animation.Interpolators;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.colorextraction.ColorExtractor;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.util.EmergencyAffordanceManager;
import com.android.internal.util.ScreenshotHelper;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.MultiListLayout;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.plugins.GlobalActions;
import com.android.systemui.plugins.GlobalActionsPanelPlugin;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shutdown.GlobalActionsDialogEx;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.telephony.TelephonyListenerManager;
import com.android.systemui.topui.TopUiController;
import com.android.systemui.util.RingerModeTracker;
import com.android.systemui.util.leak.RotationUtils;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.os.OplusBuild;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplus.systemui.separate.OplusSeparateQSManager;
import com.oplus.systemui.shutdown.ShutdownBiometricPrompt;
import com.oplus.systemui.shutdown.ShutdownFlashLightHelper.H;
import com.oplus.systemui.shutdown.ShutdownViewControl;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.systemui.util.OplusEmergencySosUtils;
import com.oplus.systemui.wallpaperblur.WallpaperBlurDrawable;
import com.oplus.systemui.wallpaperblur.WallpaperBlurManager;
import com.oplus.view.OplusWindowAttributesManager;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.GlobalActionsUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusGlobalActionsDialog extends GlobalActionsDialogEx implements DialogInterface.OnDismissListener, DialogInterface.OnShowListener, ConfigurationController.ConfigurationListener, GlobalActionsPanelPlugin.Callbacks, LifecycleOwner {

    @VisibleForTesting
    static final String GLOBAL_ACTION_KEY_POWER = "power";
    public static OplusShutdownView mOplusShutdownView;
    public static ConstraintLayout mOplusShutdownViewContainer;
    public MyAdapter mAdapter;
    public final AudioManager mAudioManager;
    public AnonymousClass3 mAuthListener;
    public Runnable mAuthRecoverAction;
    public final Executor mBackgroundExecutor;
    public final AnonymousClass12 mBroadcastReceiver;
    public CancellationSignal mCancelSignal;
    public final ConfigurationController mConfigurationController;
    public final Context mContext;

    @VisibleForTesting
    protected ActionsDialog mDialog;
    public int mDialogPressDelay;
    public final IDreamManager mDreamManager;
    public final BaseGlobalActionsDialogExt mExt;
    public final AnonymousClass13 mHandler;
    public final boolean mHasVibrator;
    public final IActivityManager mIActivityManager;
    public final KeyguardStateController mKeyguardStateController;
    public final LockPatternUtils mLockPatternUtils;
    public final Handler mMainHandler;
    public final MetricsLogger mMetricsLogger;
    public final AnonymousClass3 mOnCancel;
    public final AnonymousClass3 mOnEmergency;
    public final AnonymousClass3 mOnReboot;
    public final AnonymousClass3 mOnShutdown;
    public final OplusSubDisplayUtils mOplusSubDisplayUtils;
    public final PanelInteractor mPanelInteractor;
    public final Resources mResources;
    public final RingerModeTracker mRingerModeTracker;
    public int mRotation;
    public final OplusSeparateNotificationAndQSState mSeparateNotificationAndQSState;
    public final OplusSeparateQSManager mSeparateQSManager;

    @VisibleForTesting
    boolean mShowLockScreenCardsAndControls;
    public ShutdownViewControl mShutdownViewControl;
    public Action mSilentModeAction;
    public int mSmallestScreenWidthDp;
    public final AnonymousClass15 mStateChangedListener;
    public final IStatusBarService mStatusBarService;
    public final SysUiState mSysUiState;
    public final SysuiColorExtractor mSysuiColorExtractor;
    public final TelecomManager mTelecomManager;
    public final TopUiController mTopUiController;
    public final TrustManager mTrustManager;
    public final UiEventLogger mUiEventLogger;
    public final UserManager mUserManager;
    public final UserTracker mUserTracker;
    public final GlobalActions.GlobalActionsManager mWindowManagerFuncs;
    public final LifecycleRegistry mLifecycle = new LifecycleRegistry(this);

    @VisibleForTesting
    protected final ArrayList<Action> mItems = new ArrayList<>();

    @VisibleForTesting
    protected final ArrayList<Action> mOverflowItems = new ArrayList<>();

    @VisibleForTesting
    protected final ArrayList<Action> mPowerItems = new ArrayList<>();
    public boolean mKeyguardShowing = false;
    public boolean mDeviceProvisioned = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.OplusGlobalActionsDialog$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ OplusGlobalActionsDialog this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onUnlockedChanged() {
            OplusGlobalActionsDialog oplusGlobalActionsDialog = this.this$0;
            if (oplusGlobalActionsDialog.mDialog != null) {
                oplusGlobalActionsDialog.mKeyguardStateController.getClass();
                ActionsDialog actionsDialog = oplusGlobalActionsDialog.mDialog;
                int i = ActionsDialog.$r8$clinit;
                actionsDialog.getClass();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.OplusGlobalActionsDialog$14, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass14 extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.OplusGlobalActionsDialog$15, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass15 implements DeviceStateController.StateChangedListener {
        public /* synthetic */ OplusGlobalActionsDialog this$0;

        @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
        public final void onStateChanged(int i) {
            OplusGlobalActionsDialog oplusGlobalActionsDialog = this.this$0;
            if (i == 2 || i == 3 || i == 0) {
                ActionsDialog actionsDialog = oplusGlobalActionsDialog.mDialog;
                if (actionsDialog != null && actionsDialog.isShowing() && oplusGlobalActionsDialog.mOplusSubDisplayUtils.getSupportSubDisplay()) {
                    oplusGlobalActionsDialog.dismissDialog();
                    return;
                }
                if (i == 2 || i == 3) {
                    AnonymousClass13 anonymousClass13 = oplusGlobalActionsDialog.mHandler;
                    OplusGlobalActionsDialog$15$$ExternalSyntheticLambda0 oplusGlobalActionsDialog$15$$ExternalSyntheticLambda0 = new OplusGlobalActionsDialog$15$$ExternalSyntheticLambda0(0);
                    oplusGlobalActionsDialog$15$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    anonymousClass13.post(oplusGlobalActionsDialog$15$$ExternalSyntheticLambda0);
                    return;
                }
                AnonymousClass13 anonymousClass132 = oplusGlobalActionsDialog.mHandler;
                OplusGlobalActionsDialog$15$$ExternalSyntheticLambda0 oplusGlobalActionsDialog$15$$ExternalSyntheticLambda02 = new OplusGlobalActionsDialog$15$$ExternalSyntheticLambda0(1);
                oplusGlobalActionsDialog$15$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                anonymousClass132.post(oplusGlobalActionsDialog$15$$ExternalSyntheticLambda02);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.OplusGlobalActionsDialog$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 implements ShutdownViewControl.OnCancelListener, ShutdownViewControl.OnEmergencyListener, AuthenticationListener, ShutdownViewControl.OnShutdownListener, ShutdownViewControl.OnRebootListener {
        public /* synthetic */ OplusGlobalActionsDialog this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.shutdown.OplusGlobalActionsDialog$3$1, reason: invalid class name */
        /* loaded from: classes8.dex */
        public final class AnonymousClass1 implements ShutdownBiometricPrompt.AuthenticationCallback {
            public /* synthetic */ AnonymousClass3 this$1;
            public /* synthetic */ Runnable val$action;
            public /* synthetic */ Runnable val$recoverAction;

            @Override // com.oplus.systemui.shutdown.ShutdownBiometricPrompt.AuthenticationCallback
            public final void onAuthenticationError() {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d("Keyguard", "GlobalActionsDialog", "onAuthenticationError");
                }
                OplusGlobalActionsDialog oplusGlobalActionsDialog = this.this$1.this$0;
                oplusGlobalActionsDialog.mCancelSignal = null;
                if (oplusGlobalActionsDialog.mAuthRecoverAction != null) {
                    oplusGlobalActionsDialog.mAuthRecoverAction = null;
                    oplusGlobalActionsDialog.mHandler.post(this.val$recoverAction);
                }
            }

            @Override // com.oplus.systemui.shutdown.ShutdownBiometricPrompt.AuthenticationCallback
            public final void onAuthenticationSucceeded() {
                this.this$1.this$0.mAuthRecoverAction = null;
                this.val$action.run();
            }
        }

        public boolean handleAuthentication(Runnable runnable, Runnable runnable2) {
            OplusGlobalActionsDialog oplusGlobalActionsDialog = this.this$0;
            boolean zIsEnable = ShutdownBiometricPrompt.isEnable(oplusGlobalActionsDialog.mContext);
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("handleAuthentication isEnable = ", "Keyguard", "GlobalActionsDialog", zIsEnable);
            }
            if (!zIsEnable) {
                return false;
            }
            ActionsDialog actionsDialog = oplusGlobalActionsDialog.mDialog;
            if (actionsDialog != null) {
                actionsDialog.mShutDownOrRestart = true;
            }
            oplusGlobalActionsDialog.mAuthRecoverAction = runnable2;
            oplusGlobalActionsDialog.mCancelSignal = new CancellationSignal();
            ShutdownBiometricPrompt shutdownBiometricPromptCreate = ShutdownBiometricPrompt.create(oplusGlobalActionsDialog.mContext);
            CancellationSignal cancellationSignal = oplusGlobalActionsDialog.mCancelSignal;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$1 = this;
            anonymousClass1.val$action = runnable;
            anonymousClass1.val$recoverAction = runnable2;
            VarHandle.storeStoreFence();
            shutdownBiometricPromptCreate.authenticate(false, cancellationSignal, anonymousClass1);
            return true;
        }

        public void onCancel() {
            OplusGlobalActionsDialog oplusGlobalActionsDialog = this.this$0;
            ActionsDialog actionsDialog = oplusGlobalActionsDialog.mDialog;
            if (actionsDialog == null || !actionsDialog.mShutDownOrRestart) {
                oplusGlobalActionsDialog.dismissDialog();
            } else if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialog", "mOnCancel mShutDownOrRestart is true");
            }
        }

        public void onEmergency() {
            OplusGlobalActionsDialog oplusGlobalActionsDialog = this.this$0;
            if (!((KeyguardStateControllerImpl) oplusGlobalActionsDialog.mKeyguardStateController).mShowing) {
                ((PanelInteractorImpl) oplusGlobalActionsDialog.mPanelInteractor).forceCollapsePanels();
            } else if (((Boolean) oplusGlobalActionsDialog.mSeparateNotificationAndQSState.getEnableSeparateNotificationAndQS().getValue()).booleanValue()) {
                OplusGlobalActionsDialog$$ExternalSyntheticLambda1 oplusGlobalActionsDialog$$ExternalSyntheticLambda1 = new OplusGlobalActionsDialog$$ExternalSyntheticLambda1(2);
                oplusGlobalActionsDialog$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(oplusGlobalActionsDialog$$ExternalSyntheticLambda1);
            } else {
                ((PanelInteractorImpl) oplusGlobalActionsDialog.mPanelInteractor).animateCollapseQs();
            }
            try {
                oplusGlobalActionsDialog.mContext.startActivityAsUser(OplusEmergencySosUtils.createEmergencyDialerIntent(oplusGlobalActionsDialog.mContext, "from_power_page"), UserHandle.CURRENT);
            } catch (Exception e) {
                LogUtil.e(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialog", "OnEmergencyListener, startActivityAsUser error, cannot launch emergency " + e);
            }
            ActionsDialog actionsDialog = oplusGlobalActionsDialog.mDialog;
            if (actionsDialog != null) {
                actionsDialog.dismiss();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.OplusGlobalActionsDialog$4, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass4 extends SinglePressAction {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ OplusGlobalActionsDialog this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(OplusGlobalActionsDialog oplusGlobalActionsDialog, int i) {
            super(R.drawable.jog_dial_arrow_short_right, R.string.keyguard_accessibility_widget_deleted);
            this.$r8$classId = i;
            switch (i) {
                case 1:
                    this.this$0 = oplusGlobalActionsDialog;
                    super(R.drawable.ic_close, R.string.keyguard_accessibility_pin_unlock);
                    break;
                case 2:
                    this.this$0 = oplusGlobalActionsDialog;
                    super(R.drawable.keyboard_key_feedback_more_background, R.string.keyguard_password_enter_pin_code);
                    break;
                default:
                    this.this$0 = oplusGlobalActionsDialog;
                    break;
            }
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final void onPress() {
            int i = this.$r8$classId;
            OplusGlobalActionsDialog oplusGlobalActionsDialog = this.this$0;
            switch (i) {
                case 0:
                    Intent intent = new Intent("android.settings.SETTINGS");
                    intent.addFlags(335544320);
                    oplusGlobalActionsDialog.mContext.startActivity(intent);
                    break;
                case 1:
                    Intent intent2 = new Intent("android.intent.action.ASSIST");
                    intent2.addFlags(335544320);
                    oplusGlobalActionsDialog.mContext.startActivity(intent2);
                    break;
                default:
                    Intent intent3 = new Intent("android.intent.action.VOICE_ASSIST");
                    intent3.addFlags(335544320);
                    oplusGlobalActionsDialog.mContext.startActivity(intent3);
                    break;
            }
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean showBeforeProvisioning() {
            switch (this.$r8$classId) {
            }
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface Action {
        View create(Context context, View view, ViewGroup viewGroup, LayoutInflater layoutInflater);

        Drawable getIcon(Context context);

        CharSequence getMessage();

        int getMessageResId();

        boolean isEnabled();

        void onPress();

        default boolean shouldShow() {
            return true;
        }

        boolean showBeforeProvisioning();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes4.dex */
    final class ActionsDialog extends Dialog implements DialogInterface, ColorExtractor.OnColorsChangedListener {
        public static final /* synthetic */ int $r8$clinit = 0;
        public MyAdapter mAdapter;
        public ScrimDrawable mAlphaLayerDrawable;
        public AnimatorSet mAnimatorSetOnShow;
        public Drawable mBackgroundDrawable;
        public View mBlurBackgroundView;
        public SysuiColorExtractor mColorExtractor;
        public ViewGroup mContainer;
        public Context mContext;
        public Handler mDialogHandler;
        public TopUiController mDialogTopUiController;
        public MultiListLayout mGlobalActionsLayout;
        public boolean mKeyguardShowing;
        public OplusGlobalActionsDialog$$ExternalSyntheticLambda1 mOnRotateCallback;
        public float mScrimAlpha;
        public boolean mShowing;
        public boolean mShutDownOrRestart;
        public ShutdownFlashLightHelper mShutdownFlashLightHelper;
        public IStatusBarService mStatusBarService;
        public SysUiState mSysUiState;
        public IBinder mToken;
        public GlobalActions.GlobalActionsManager mWindowManagerFuncs;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.shutdown.OplusGlobalActionsDialog$ActionsDialog$2, reason: invalid class name */
        /* loaded from: classes8.dex */
        public final class AnonymousClass2 implements View.OnAttachStateChangeListener {
            public /* synthetic */ ActionsDialog this$0;

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                Drawable drawable = this.this$0.mBackgroundDrawable;
                if (drawable instanceof AutoBlurDrawable) {
                    ((AutoBlurDrawable) drawable).getViewBlurProxy().setBlurAmount(0.6f);
                }
                ActionsDialog actionsDialog = this.this$0;
                float animationOffsetX = actionsDialog.mGlobalActionsLayout.getAnimationOffsetX();
                PathInterpolator pathInterpolator = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionsDialog.mContainer, "alpha", 1.0f, 1.0f);
                objectAnimatorOfFloat.setInterpolator(pathInterpolator);
                objectAnimatorOfFloat.setDuration(417L);
                OplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda2 oplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda2 = new OplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda2(1);
                oplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda2.f$0 = actionsDialog;
                VarHandle.storeStoreFence();
                objectAnimatorOfFloat.addUpdateListener(oplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda2);
                objectAnimatorOfFloat.addListener(new AnonymousClass3(actionsDialog, 0));
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionsDialog.mContainer, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, animationOffsetX, 0.0f);
                objectAnimatorOfFloat2.setInterpolator(Interpolators.LINEAR_OUT_SLOW_IN);
                objectAnimatorOfFloat2.setDuration(350L);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(actionsDialog.mContainer, MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.9f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(actionsDialog.mContainer, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.9f, 1.0f);
                objectAnimatorOfFloat3.setDuration(417L);
                objectAnimatorOfFloat4.setDuration(417L);
                objectAnimatorOfFloat3.setInterpolator(pathInterpolator);
                objectAnimatorOfFloat4.setInterpolator(pathInterpolator);
                AnimatorSet animatorSet = new AnimatorSet();
                actionsDialog.mAnimatorSetOnShow = animatorSet;
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                actionsDialog.mAnimatorSetOnShow.start();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                AnimatorSet animatorSet = this.this$0.mAnimatorSetOnShow;
                if (animatorSet != null && animatorSet.isRunning()) {
                    this.this$0.mAnimatorSetOnShow.cancel();
                }
                this.this$0.mBlurBackgroundView.setBackground(null);
                ActionsDialog actionsDialog = this.this$0;
                actionsDialog.mBackgroundDrawable = null;
                actionsDialog.mBlurBackgroundView.removeOnAttachStateChangeListener(this);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.shutdown.OplusGlobalActionsDialog$ActionsDialog$3, reason: invalid class name */
        /* loaded from: classes8.dex */
        public final class AnonymousClass3 extends AnimatorListenerAdapter {
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ ActionsDialog this$0;

            public /* synthetic */ AnonymousClass3(ActionsDialog actionsDialog, int i) {
                this.$r8$classId = i;
                this.this$0 = actionsDialog;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                switch (this.$r8$classId) {
                    case 0:
                        ActionsDialog actionsDialog = this.this$0;
                        Drawable drawable = actionsDialog.mBackgroundDrawable;
                        if (drawable != null) {
                            if (!(drawable instanceof AutoBlurDrawable)) {
                                if (!(drawable instanceof WallpaperBlurDrawable)) {
                                    drawable.setAlpha((int) (actionsDialog.mScrimAlpha * 255.0f));
                                    break;
                                } else {
                                    drawable.setAlpha(255);
                                    break;
                                }
                            } else {
                                ((AutoBlurDrawable) drawable).getViewBlurProxy().setBlurAmount(1.0f);
                                break;
                            }
                        }
                        break;
                    default:
                        ActionsDialog.m10477$$Nest$mcompleteDismiss(this.this$0);
                        break;
                }
            }
        }

        /* renamed from: -$$Nest$mcompleteDismiss, reason: not valid java name */
        public static void m10477$$Nest$mcompleteDismiss(ActionsDialog actionsDialog) {
            actionsDialog.mShowing = false;
            actionsDialog.setRotationSuggestionsEnabled(true);
            actionsDialog.mDialogTopUiController.setRequestTopUi(false, "GlobalActionsDialog");
            ((SysUiStateImpl) actionsDialog.mSysUiState.setFlag(32768L, false)).commitUpdate(actionsDialog.mContext.getDisplayId());
            if (Dependency.sDependency.getDependencyInner(KeyguardStateController.class) != null && !((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing) {
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().showOrHideFingerprintIconTemporarily(true, "GlobalActionsDialog, GlobalActionDialog completeDismiss");
            }
            actionsDialog.mShutdownFlashLightHelper.stop();
            if (ScrimUtil.isBAnimLevel(false) && !ScrimUtil.isWallpaperBlurDisable()) {
                ((WallpaperBlurManager) DependencyEx.sDependency.getDependency(WallpaperBlurManager.class)).releaseWallpaperBlurDrawableForView(actionsDialog.mBlurBackgroundView);
            }
            super.dismiss();
        }

        private int getGlobalActionsContainerWidth() {
            return this.mContext.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.global_actions_container_width);
        }

        private int getLandscapeOffset() {
            if (RotationUtils.getRotation(this.mContext) == 1) {
                return getStatusBarHeight();
            }
            return 0;
        }

        private int getPortraitOffset() {
            return getStatusBarHeight();
        }

        private int getStatusBarHeight() {
            int identifier = this.mContext.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                return this.mContext.getResources().getDimensionPixelSize(identifier);
            }
            return 0;
        }

        private void setManuallyLockedOn(boolean z) {
            GlobalActionsUtils.setManuallyLockedOn(z);
        }

        private void setRotationSuggestionsEnabled(boolean z) {
            try {
                this.mStatusBarService.disable2ForUser(z ? 0 : 16, this.mToken, this.mContext.getPackageName(), Binder.getCallingUserHandle().getIdentifier());
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public final void dismiss() {
            if (this.mShutDownOrRestart) {
                this.mShutDownOrRestart = false;
                return;
            }
            ShutdownBlurManager.INSTANCE.tryTakeScreenshotForShutdownBlur(this.mContext, false);
            OplusGlobalActionsDialog$$ExternalSyntheticLambda1 oplusGlobalActionsDialog$$ExternalSyntheticLambda1 = new OplusGlobalActionsDialog$$ExternalSyntheticLambda1(1);
            oplusGlobalActionsDialog$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            if (this.mShowing) {
                this.mShowing = false;
                oplusGlobalActionsDialog$$ExternalSyntheticLambda1.run();
            }
            if (Dependency.sDependency.getDependencyInner(KeyguardStateController.class) != null && !((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing) {
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().showOrHideFingerprintIconTemporarily(true, "GlobalActionsDialog, GlobalActionDialog dismiss");
            }
            this.mShutdownFlashLightHelper.stop();
            Log.d("GlobalActionsDialog", "GlobalActionsDialog dismiss");
        }

        public final void initializeLayout() {
            setContentView(com.android.systemui.R.layout.global_actions_grid_v2);
            LogUtil.i(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialog", "GlobalActionsDialog initializeLayout");
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.content);
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            viewGroup2.setClipChildren(false);
            viewGroup2.setClipToPadding(false);
            MultiListLayout multiListLayout = (MultiListLayout) findViewById(com.android.systemui.R.id.global_actions_view);
            this.mGlobalActionsLayout = multiListLayout;
            multiListLayout.setListViewAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.oplus.systemui.shutdown.OplusGlobalActionsDialog.ActionsDialog.1
                @Override // android.view.View.AccessibilityDelegate
                public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                    accessibilityEvent.getText().add(ActionsDialog.this.mContext.getString(R.string.keyguard_password_enter_pin_password_code));
                    return true;
                }
            });
            MultiListLayout multiListLayout2 = this.mGlobalActionsLayout;
            OplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda3 oplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda3 = new OplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda3();
            oplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            multiListLayout2.setRotationListener(oplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda3);
            this.mGlobalActionsLayout.setAdapter(this.mAdapter);
            ViewGroup viewGroup3 = (ViewGroup) findViewById(com.android.systemui.R.id.global_actions_container);
            this.mContainer = viewGroup3;
            if (viewGroup3 != null) {
                OplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda4 oplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda4 = new OplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda4();
                oplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda4.f$0 = this;
                VarHandle.storeStoreFence();
                viewGroup3.setOnClickListener(oplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda4);
                OplusGlobalActionsDialog.mOplusShutdownView.setContainerView(this.mContainer);
            }
            View decorView = getWindow().getDecorView();
            this.mBlurBackgroundView = decorView;
            if (this.mBackgroundDrawable == null) {
                this.mScrimAlpha = 1.0f;
                this.mBackgroundDrawable = ShutdownBlurManager.INSTANCE.getShutdownBackground(this.mContext, decorView, this.mDialogHandler);
            }
            Drawable drawable = this.mBackgroundDrawable;
            if (!(drawable instanceof AutoBlurDrawable) && !(drawable instanceof WallpaperBlurDrawable)) {
                getWindow().setBackgroundDrawable(this.mBackgroundDrawable);
                return;
            }
            ScrimDrawable scrimDrawable = this.mAlphaLayerDrawable;
            if (scrimDrawable == null) {
                ScrimDrawable scrimDrawable2 = new ScrimDrawable();
                this.mAlphaLayerDrawable = scrimDrawable2;
                scrimDrawable2.setColor(-16777216, false);
                this.mAlphaLayerDrawable.setAlpha(0);
                View view = this.mBlurBackgroundView;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = this;
                VarHandle.storeStoreFence();
                view.addOnAttachStateChangeListener(anonymousClass2);
            } else {
                scrimDrawable.setAlpha(0);
            }
            ViewGroup viewGroup4 = this.mContainer;
            if (viewGroup4 != null) {
                viewGroup4.setBackground(this.mAlphaLayerDrawable);
            }
            OplusGlobalActionsDialog.mOplusShutdownView.setActionsBackgroundDrawable(this.mAlphaLayerDrawable);
            this.mBlurBackgroundView.setBackground(this.mBackgroundDrawable);
        }

        public final void onColorsChanged(ColorExtractor colorExtractor, int i) {
            if (this.mKeyguardShowing) {
                if ((i & 2) != 0) {
                    updateColors(colorExtractor.getColors(2), true);
                }
            } else if ((i & 1) != 0) {
                updateColors(colorExtractor.getColors(1), true);
            }
        }

        @Override // android.app.Dialog
        public final void onStart() {
            setCanceledOnTouchOutside(true);
            super.onStart();
            this.mGlobalActionsLayout.updateList();
            if (this.mBackgroundDrawable instanceof ScrimDrawable) {
                this.mColorExtractor.addOnColorsChangedListener(this);
                updateColors(this.mColorExtractor.getNeutralColors(), false);
            }
        }

        @Override // android.app.Dialog
        public final void onStop() {
            super.onStop();
            this.mColorExtractor.removeOnColorsChangedListener(this);
        }

        public final void refreshDialog() {
            LogUtil.i(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialog", "GlobalActionsDialog refreshDialog");
            initializeLayout();
            this.mGlobalActionsLayout.updateList();
        }

        public void setAuthenticationListener(AuthenticationListener authenticationListener) {
        }

        public void setKeyguardShowing(boolean z) {
            this.mKeyguardShowing = z;
        }

        public void setShutdownView(OplusShutdownView oplusShutdownView) {
            OplusGlobalActionsDialog.mOplusShutdownView = oplusShutdownView;
        }

        @Override // android.app.Dialog
        public final void show() {
            super.show();
            ShutdownBlurManager.INSTANCE.tryTakeScreenshotForShutdownBlur(this.mContext, true);
            this.mShowing = true;
            this.mDialogTopUiController.setRequestTopUi(true, "GlobalActionsDialog");
            ((SysUiStateImpl) this.mSysUiState.setFlag(32768L, true)).commitUpdate(this.mContext.getDisplayId());
            ViewGroup viewGroup = (ViewGroup) this.mGlobalActionsLayout.getRootView();
            OplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda0 oplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda0 = new OplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda0();
            oplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            viewGroup.setOnApplyWindowInsetsListener(oplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda0);
            ShutdownFlashLightHelper shutdownFlashLightHelper = this.mShutdownFlashLightHelper;
            if (shutdownFlashLightHelper.isFlavorOneShutdownFlashLightEnable()) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_GLOBALACTIONS, "ShutdownFlashLightHelper", "message show light");
                }
                if (shutdownFlashLightHelper.mLightBgHandler == null) {
                    synchronized (shutdownFlashLightHelper) {
                        try {
                            if (shutdownFlashLightHelper.mLightBgHandler == null) {
                                HandlerThread handlerThread = new HandlerThread("ShutDownLight");
                                shutdownFlashLightHelper.mHandlerThread = handlerThread;
                                handlerThread.start();
                                shutdownFlashLightHelper.mLightBgHandler = shutdownFlashLightHelper.new H(shutdownFlashLightHelper.mHandlerThread.getLooper());
                            }
                        } finally {
                        }
                    }
                }
                shutdownFlashLightHelper.mLightBgHandler.sendEmptyMessage(4);
            }
        }

        public final void updateColors(ColorExtractor.GradientColors gradientColors, boolean z) {
            Drawable drawable = this.mBackgroundDrawable;
            if (drawable instanceof ScrimDrawable) {
                ((ScrimDrawable) drawable).setColor(this.mContext.getResources().getColor(com.android.systemui.R.color.oplus_actions_dialog_background_color), z);
                View decorView = getWindow().getDecorView();
                if (gradientColors.supportsDarkText()) {
                    decorView.setSystemUiVisibility(8208);
                } else {
                    decorView.setSystemUiVisibility(0);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface AuthenticationListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes8.dex */
    class BugReportAction extends SinglePressAction implements LongPressAction {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.shutdown.OplusGlobalActionsDialog$BugReportAction$1, reason: invalid class name */
        public final class AnonymousClass1 implements Runnable {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ SinglePressAction this$1;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (this.$r8$classId) {
                    case 0:
                        try {
                            OplusGlobalActionsDialog.this.mMetricsLogger.action(292);
                            OplusGlobalActionsDialog.this.mUiEventLogger.log(GlobalActionsEvent.GA_BUGREPORT_PRESS);
                            if (!OplusGlobalActionsDialog.this.mIActivityManager.launchBugReportHandlerApp()) {
                                Log.w("GlobalActionsDialog", "Bugreport handler could not be launched");
                                OplusGlobalActionsDialog.this.mIActivityManager.requestInteractiveBugReport();
                                break;
                            }
                        } catch (RemoteException unused) {
                            return;
                        }
                        break;
                    default:
                        OplusGlobalActionsDialog.this.mMetricsLogger.action(1282);
                        OplusGlobalActionsDialog.this.mUiEventLogger.log(GlobalActionsEvent.GA_SCREENSHOT_PRESS);
                        break;
                }
            }
        }

        public BugReportAction() {
            super(R.drawable.ic_media_route_connected_dark_27_mtrl, R.string.config_defaultAmbientContextDetectionService);
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.LongPressAction
        public final boolean onLongPress() {
            OplusGlobalActionsDialog oplusGlobalActionsDialog = OplusGlobalActionsDialog.this;
            if (!ActivityManager.isUserAMonkey()) {
                try {
                    oplusGlobalActionsDialog.mMetricsLogger.action(293);
                    oplusGlobalActionsDialog.mUiEventLogger.log(GlobalActionsEvent.GA_BUGREPORT_LONG_PRESS);
                    oplusGlobalActionsDialog.mIActivityManager.requestFullBugReport();
                } catch (RemoteException unused) {
                }
            }
            return false;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final void onPress() {
            if (ActivityManager.isUserAMonkey()) {
                return;
            }
            AnonymousClass13 anonymousClass13 = OplusGlobalActionsDialog.this.mHandler;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$1 = this;
            VarHandle.storeStoreFence();
            anonymousClass13.postDelayed(anonymousClass1, r0.mDialogPressDelay);
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes8.dex */
    public abstract class EmergencyAction extends SinglePressAction {
        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.SinglePressAction, com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final View create(Context context, View view, ViewGroup viewGroup, LayoutInflater layoutInflater) throws Resources.NotFoundException {
            View viewCreate = super.create(context, view, viewGroup, layoutInflater);
            viewCreate.setBackgroundTintList(ColorStateList.valueOf(viewCreate.getResources().getColor(com.android.systemui.R.color.global_actions_emergency_background)));
            int color = viewCreate.getResources().getColor(com.android.systemui.R.color.global_actions_emergency_text);
            TextView textView = (TextView) viewCreate.findViewById(R.id.message);
            textView.setTextColor(color);
            textView.setSelected(true);
            ((ImageView) viewCreate.findViewById(R.id.icon)).getDrawable().setTint(color);
            return viewCreate;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes8.dex */
    class EmergencyDialerAction extends EmergencyAction {
        public EmergencyDialerAction() {
            super(com.android.systemui.R.drawable.ic_emergency_star, R.string.keyguard_accessibility_sim_puk_unlock);
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final void onPress() {
            OplusGlobalActionsDialog oplusGlobalActionsDialog = OplusGlobalActionsDialog.this;
            oplusGlobalActionsDialog.mMetricsLogger.action(1569);
            oplusGlobalActionsDialog.mUiEventLogger.log(GlobalActionsEvent.GA_EMERGENCY_DIALER_PRESS);
            TelecomManager telecomManager = oplusGlobalActionsDialog.mTelecomManager;
            if (telecomManager != null) {
                Intent intentCreateLaunchEmergencyDialerIntent = telecomManager.createLaunchEmergencyDialerIntent(null);
                intentCreateLaunchEmergencyDialerIntent.addFlags(343932928);
                intentCreateLaunchEmergencyDialerIntent.putExtra("com.android.phone.EmergencyDialer.extra.ENTRY_TYPE", 2);
                oplusGlobalActionsDialog.mContext.startActivityAsUser(intentCreateLaunchEmergencyDialerIntent, UserHandle.CURRENT);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes8.dex */
    public enum GlobalActionsEvent implements UiEventLogger.UiEventEnum {
        GA_POWER_MENU_OPEN(337),
        GA_POWER_MENU_CLOSE(471),
        GA_BUGREPORT_PRESS(344),
        GA_BUGREPORT_LONG_PRESS(345),
        GA_EMERGENCY_DIALER_PRESS(346),
        GA_SCREENSHOT_PRESS(347),
        /* JADX INFO: Fake field, exist only in values array */
        GA_SCREENSHOT_LONG_PRESS(348);

        private final int mId;

        GlobalActionsEvent(int i) {
            this.mId = i;
        }

        public int getId() {
            return this.mId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes8.dex */
    class LockDownAction extends SinglePressAction {
        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final void onPress() {
            throw null;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface LongPressAction extends Action {
        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        /* synthetic */ CharSequence getMessage();

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        /* synthetic */ int getMessageResId();

        boolean onLongPress();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class MyAdapter extends MultiListLayout.MultiListAdapter {
        public MyAdapter() {
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean areAllItemsEnabled() {
            return false;
        }

        public final int countItems$1(boolean z) {
            int i = 0;
            for (int i2 = 0; i2 < OplusGlobalActionsDialog.this.mItems.size(); i2++) {
                OplusGlobalActionsDialog.this.mItems.get(i2).getClass();
                if (!z) {
                    i++;
                }
            }
            return i;
        }

        @Override // com.android.systemui.MultiListLayout.MultiListAdapter
        public final int countSeparatedItems() {
            return countItems$1(true);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return countItems$1(false) + countItems$1(true);
        }

        @Override // android.widget.Adapter
        public final Action getItem(int i) {
            int i2 = 0;
            for (int i3 = 0; i3 < OplusGlobalActionsDialog.this.mItems.size(); i3++) {
                Action action = OplusGlobalActionsDialog.this.mItems.get(i3);
                if (OplusGlobalActionsDialog.this.shouldShowAction(action)) {
                    if (i2 == i) {
                        return action;
                    }
                    i2++;
                }
            }
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "position ", " out of range of showable actions, filtered count=");
            sbM.append(getCount());
            sbM.append(", keyguardshowing=");
            sbM.append(OplusGlobalActionsDialog.this.mKeyguardShowing);
            sbM.append(", provisioned=");
            sbM.append(OplusGlobalActionsDialog.this.mDeviceProvisioned);
            throw new IllegalArgumentException(sbM.toString());
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            Action item = getItem(i);
            Context context = OplusGlobalActionsDialog.this.mContext;
            View viewCreate = item.create(context, view, viewGroup, LayoutInflater.from(context));
            OplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda0 oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda0 = new OplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda0(0);
            oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda0.f$0 = this;
            oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            viewCreate.setOnClickListener(oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda0);
            if (item instanceof LongPressAction) {
                OplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda1 oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda1 = new OplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda1(0);
                oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda1.f$0 = this;
                oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda1.f$1 = i;
                VarHandle.storeStoreFence();
                viewCreate.setOnLongClickListener(oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda1);
            }
            return viewCreate;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean isEnabled(int i) {
            return getItem(i).isEnabled();
        }

        @Override // com.android.systemui.MultiListLayout.MultiListAdapter
        public final boolean shouldBeSeparated(int i) {
            getItem(i).getClass();
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class MyOverflowAdapter extends BaseAdapter {
        public MyOverflowAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return OplusGlobalActionsDialog.this.mOverflowItems.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            return OplusGlobalActionsDialog.this.mOverflowItems.get(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            Action action = OplusGlobalActionsDialog.this.mOverflowItems.get(i);
            if (action == null) {
                RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "No overflow action found at position: ", "GlobalActionsDialog");
                return null;
            }
            if (view == null) {
                view = LayoutInflater.from(OplusGlobalActionsDialog.this.mContext).inflate(com.android.systemui.R.layout.controls_more_item, viewGroup, false);
            }
            TextView textView = (TextView) view;
            if (action.getMessageResId() != 0) {
                textView.setText(action.getMessageResId());
                return textView;
            }
            textView.setText(action.getMessage());
            return textView;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class MyPowerOptionsAdapter extends BaseAdapter {
        public MyPowerOptionsAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return OplusGlobalActionsDialog.this.mPowerItems.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            return OplusGlobalActionsDialog.this.mPowerItems.get(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            Action action = OplusGlobalActionsDialog.this.mPowerItems.get(i);
            if (action == null) {
                RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "No power options action found at position: ", "GlobalActionsDialog");
                return null;
            }
            if (view == null) {
                view = LayoutInflater.from(OplusGlobalActionsDialog.this.mContext).inflate(com.android.systemui.R.layout.global_actions_power_item, viewGroup, false);
            }
            OplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda0 oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda0 = new OplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda0(1);
            oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda0.f$0 = this;
            oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            view.setOnClickListener(oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda0);
            if (action instanceof LongPressAction) {
                OplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda1 oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda1 = new OplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda1(1);
                oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda1.f$0 = this;
                oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda1.f$1 = i;
                VarHandle.storeStoreFence();
                view.setOnLongClickListener(oplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda1);
            }
            ImageView imageView = (ImageView) view.findViewById(R.id.icon);
            TextView textView = (TextView) view.findViewById(R.id.message);
            textView.setSelected(true);
            Drawable icon = action.getIcon(OplusGlobalActionsDialog.this.mContext);
            if (icon != null) {
                imageView.setImageDrawable(icon);
            }
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            if (action.getMessage() != null) {
                textView.setText(action.getMessage());
                return view;
            }
            textView.setText(action.getMessageResId());
            return view;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class OplusShutdownAction implements Action, LongPressAction {
        public /* synthetic */ OplusGlobalActionsDialog this$0;

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final View create(Context context, View view, ViewGroup viewGroup, LayoutInflater layoutInflater) {
            OplusGlobalActionsDialog oplusGlobalActionsDialog = this.this$0;
            oplusGlobalActionsDialog.mShutdownViewControl.setOnShutdownListener(oplusGlobalActionsDialog.mOnShutdown);
            oplusGlobalActionsDialog.mShutdownViewControl.setOnRebootListener(oplusGlobalActionsDialog.mOnReboot);
            oplusGlobalActionsDialog.mShutdownViewControl.setOnCancelListener(oplusGlobalActionsDialog.mOnCancel);
            oplusGlobalActionsDialog.mShutdownViewControl.setOnEmergencyListener(oplusGlobalActionsDialog.mOnEmergency);
            FlavorOneFeatureOption.INSTANCE.getClass();
            if (FlavorOneFeatureOption.isFlavorOneDevice()) {
                BaseGlobalActionsDialogExt baseGlobalActionsDialogExt = oplusGlobalActionsDialog.mExt;
                LockPatternUtils lockPatternUtils = oplusGlobalActionsDialog.mLockPatternUtils;
                ActionsDialog actionsDialog = oplusGlobalActionsDialog.mDialog;
                ShutdownViewControl shutdownViewControl = oplusGlobalActionsDialog.mShutdownViewControl;
                baseGlobalActionsDialogExt.mLockPatternUtils = lockPatternUtils;
                baseGlobalActionsDialogExt.mDialog = actionsDialog;
                if (shutdownViewControl != null) {
                    shutdownViewControl.setOnManuallyLockListener(baseGlobalActionsDialogExt.mOnManuallyLock);
                }
            }
            oplusGlobalActionsDialog.mShutdownViewControl.getClass();
            return OplusGlobalActionsDialog.mOplusShutdownViewContainer;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final Drawable getIcon(Context context) {
            return null;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public CharSequence getMessage() {
            return null;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public int getMessageResId() {
            return 0;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean isEnabled() {
            return true;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.LongPressAction
        public final boolean onLongPress() {
            return false;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final void onPress() {
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes8.dex */
    public final class PowerOptionsAction extends SinglePressAction {
        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final void onPress() {
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes8.dex */
    final class RestartAction extends SinglePressAction implements LongPressAction {
        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.LongPressAction
        public final boolean onLongPress() {
            throw null;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final void onPress() {
            throw null;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes8.dex */
    class ScreenshotAction extends SinglePressAction {
        public ScreenshotAction() {
            super(R.drawable.item_background_material_dark, R.string.keyguard_accessibility_widget_changed);
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final void onPress() {
            AnonymousClass13 anonymousClass13 = OplusGlobalActionsDialog.this.mHandler;
            BugReportAction.AnonymousClass1 anonymousClass1 = new BugReportAction.AnonymousClass1(1);
            anonymousClass1.this$1 = this;
            VarHandle.storeStoreFence();
            anonymousClass13.postDelayed(anonymousClass1, r0.mDialogPressDelay);
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean shouldShow() {
            return 1 == OplusGlobalActionsDialog.this.mContext.getResources().getInteger(R.integer.config_satellite_modem_image_switching_duration_millis);
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes8.dex */
    final class ShutDownAction extends SinglePressAction implements LongPressAction {
        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.LongPressAction
        public final boolean onLongPress() {
            throw null;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final void onPress() {
            throw null;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class SilentModeToggleAction extends ToggleAction {
        public /* synthetic */ OplusGlobalActionsDialog this$0;

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class SilentModeTriStateAction implements Action, View.OnClickListener {
        public int[] ITEM_IDS;
        public AudioManager mAudioManager;
        public AnonymousClass13 mHandler;

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final View create(Context context, View view, ViewGroup viewGroup, LayoutInflater layoutInflater) {
            View viewInflate = layoutInflater.inflate(R.layout.input_method_nav_home_handle, viewGroup, false);
            int ringerMode = this.mAudioManager.getRingerMode();
            int i = 0;
            while (i < 3) {
                View viewFindViewById = viewInflate.findViewById(this.ITEM_IDS[i]);
                viewFindViewById.setSelected(ringerMode == i);
                viewFindViewById.setTag(Integer.valueOf(i));
                viewFindViewById.setOnClickListener(this);
                i++;
            }
            return viewInflate;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final Drawable getIcon(Context context) {
            return null;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public CharSequence getMessage() {
            return null;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public int getMessageResId() {
            return 0;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean isEnabled() {
            return true;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (view.getTag() instanceof Integer) {
                this.mAudioManager.setRingerMode(((Integer) view.getTag()).intValue());
                sendEmptyMessageDelayed(0, 300L);
            }
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final void onPress() {
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract class SinglePressAction implements Action {
        public final int mIconResId;
        public final int mMessageResId;

        public SinglePressAction(int i, int i2) {
            this.mIconResId = i;
            this.mMessageResId = i2;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public View create(Context context, View view, ViewGroup viewGroup, LayoutInflater layoutInflater) {
            View viewInflate = layoutInflater.inflate(com.android.systemui.R.layout.global_actions_grid_item_v2, viewGroup, false);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.icon);
            TextView textView = (TextView) viewInflate.findViewById(R.id.message);
            textView.setSelected(true);
            imageView.setImageDrawable(context.getDrawable(this.mIconResId));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            textView.setText(this.mMessageResId);
            return viewInflate;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final Drawable getIcon(Context context) {
            return context.getDrawable(this.mIconResId);
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public CharSequence getMessage() {
            return null;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public int getMessageResId() {
            return this.mMessageResId;
        }

        public String getStatus() {
            return null;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean isEnabled() {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract class ToggleAction implements Action {
        public int mDisabledIconResid;
        public int mDisabledStatusMessageResId;
        public int mEnabledIconResId;
        public int mEnabledStatusMessageResId;
        public ToggleState mState;

        private int getIconResId() {
            ToggleState toggleState = this.mState;
            return (toggleState == ToggleState.On || toggleState == ToggleState.TurningOn) ? this.mEnabledIconResId : this.mDisabledIconResid;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final View create(Context context, View view, ViewGroup viewGroup, LayoutInflater layoutInflater) {
            View viewInflate = layoutInflater.inflate(com.android.systemui.R.layout.global_actions_grid_item_v2, viewGroup, false);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.icon);
            TextView textView = (TextView) viewInflate.findViewById(R.id.message);
            boolean zIsEnabled = isEnabled();
            if (textView != null) {
                textView.setText(getMessageResId());
                textView.setEnabled(zIsEnabled);
                textView.setSelected(true);
            }
            if (imageView != null) {
                imageView.setImageDrawable(context.getDrawable(getIconResId()));
                imageView.setEnabled(zIsEnabled);
            }
            viewInflate.setEnabled(zIsEnabled);
            return viewInflate;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final Drawable getIcon(Context context) {
            return context.getDrawable(getIconResId());
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public CharSequence getMessage() {
            return null;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public int getMessageResId() {
            ToggleState toggleState = this.mState;
            return (toggleState == ToggleState.On || toggleState == ToggleState.TurningOn) ? this.mEnabledStatusMessageResId : this.mDisabledStatusMessageResId;
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final boolean isEnabled() {
            return !this.mState.inTransition();
        }

        @Override // com.oplus.systemui.shutdown.OplusGlobalActionsDialog.Action
        public final void onPress() {
            if (this.mState.inTransition()) {
                Log.w("GlobalActionsDialog", "shouldn't be able to toggle when in transition");
                return;
            }
            ToggleState toggleState = this.mState;
            ToggleState toggleState2 = ToggleState.On;
            boolean z = toggleState != toggleState2;
            AudioManager audioManager = ((SilentModeToggleAction) this).this$0.mAudioManager;
            if (z) {
                audioManager.setRingerMode(0);
            } else {
                audioManager.setRingerMode(2);
            }
            if (!z) {
                toggleState2 = ToggleState.Off;
            }
            this.mState = toggleState2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    enum ToggleState {
        Off(false),
        TurningOn(true),
        /* JADX INFO: Fake field, exist only in values array */
        TurningOff(true),
        On(false);

        private final boolean mInTransition;

        ToggleState(boolean z) {
            this.mInTransition = z;
        }

        public final boolean inTransition() {
            return this.mInTransition;
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.oplus.systemui.shutdown.OplusGlobalActionsDialog$13] */
    public OplusGlobalActionsDialog(Context context, GlobalActions.GlobalActionsManager globalActionsManager, AudioManager audioManager, IDreamManager iDreamManager, DevicePolicyManager devicePolicyManager, LockPatternUtils lockPatternUtils, BroadcastDispatcher broadcastDispatcher, TelephonyListenerManager telephonyListenerManager, GlobalSettings globalSettings, SecureSettings secureSettings, VibratorHelper vibratorHelper, Resources resources, ConfigurationController configurationController, UserTracker userTracker, KeyguardStateController keyguardStateController, UserManager userManager, TrustManager trustManager, IActivityManager iActivityManager, @Nullable TelecomManager telecomManager, MetricsLogger metricsLogger, SysuiColorExtractor sysuiColorExtractor, IStatusBarService iStatusBarService, NotificationShadeWindowController notificationShadeWindowController, IWindowManager iWindowManager, Executor executor, UiEventLogger uiEventLogger, RingerModeTracker ringerModeTracker, SysUiState sysUiState, Handler handler, PackageManager packageManager, Optional<CentralSurfaces> optional, KeyguardUpdateMonitor keyguardUpdateMonitor, PanelInteractor panelInteractor, OplusSeparateQSManager oplusSeparateQSManager, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, DialogTransitionAnimator dialogTransitionAnimator, TopUiController topUiController) {
        boolean z = false;
        new ArrayList();
        this.mDialogPressDelay = 850;
        this.mShowLockScreenCardsAndControls = false;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnShutdown = anonymousClass3;
        AnonymousClass3 anonymousClass32 = new AnonymousClass3();
        anonymousClass32.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnReboot = anonymousClass32;
        AnonymousClass3 anonymousClass33 = new AnonymousClass3();
        anonymousClass33.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnCancel = anonymousClass33;
        AnonymousClass3 anonymousClass34 = new AnonymousClass3();
        anonymousClass34.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnEmergency = anonymousClass34;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.shutdown.OplusGlobalActionsDialog.12
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                if (!"android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action) && !"android.intent.action.SCREEN_OFF".equals(action)) {
                    if ("android.intent.action.EMERGENCY_CALLBACK_MODE_CHANGED".equals(action)) {
                        intent.getBooleanExtra("android.telephony.extra.PHONE_IN_ECM_STATE", false);
                        return;
                    }
                    return;
                }
                if (action.equals("android.intent.action.SCREEN_OFF") && LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_COMMON, "GlobalActionsDialog", "receive ACTION_SCREEN_OFF start");
                }
                String stringExtra = intent.getStringExtra("reason");
                if (!"globalactions".equals(stringExtra)) {
                    AnonymousClass13 anonymousClass13 = OplusGlobalActionsDialog.this.mHandler;
                    anonymousClass13.sendMessage(anonymousClass13.obtainMessage(0, stringExtra));
                }
                if (action.equals("android.intent.action.SCREEN_OFF") && LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_COMMON, "GlobalActionsDialog", "receive ACTION_SCREEN_OFF end");
                }
            }
        };
        this.mHandler = new Handler() { // from class: com.oplus.systemui.shutdown.OplusGlobalActionsDialog.13
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i = message.what;
                OplusGlobalActionsDialog oplusGlobalActionsDialog = OplusGlobalActionsDialog.this;
                if (i != 0) {
                    if (i != 1) {
                        return;
                    }
                    oplusGlobalActionsDialog.refreshSilentMode$1();
                    oplusGlobalActionsDialog.mAdapter.notifyDataSetChanged();
                    return;
                }
                if (oplusGlobalActionsDialog.mDialog != null) {
                    if (oplusGlobalActionsDialog.mCancelSignal != null) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialog", "cancelShutdownAuthentication");
                        }
                        oplusGlobalActionsDialog.mCancelSignal.cancel();
                        oplusGlobalActionsDialog.mCancelSignal = null;
                    }
                    oplusGlobalActionsDialog.mAuthRecoverAction = null;
                    boolean zEquals = "dream".equals(message.obj);
                    ActionsDialog actionsDialog = oplusGlobalActionsDialog.mDialog;
                    if (zEquals) {
                        ActionsDialog.m10477$$Nest$mcompleteDismiss(actionsDialog);
                    } else {
                        if (actionsDialog.mShutDownOrRestart) {
                            LogUtil.i(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialog", "forceDismiss clear mShutDownOrRestart");
                            actionsDialog.mShutDownOrRestart = false;
                        }
                        actionsDialog.dismiss();
                    }
                    oplusGlobalActionsDialog.mDialog = null;
                }
            }
        };
        AnonymousClass15 anonymousClass15 = new AnonymousClass15();
        anonymousClass15.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStateChangedListener = anonymousClass15;
        this.mContext = context;
        this.mPanelInteractor = panelInteractor;
        this.mSeparateNotificationAndQSState = oplusSeparateNotificationAndQSState;
        this.mSeparateQSManager = oplusSeparateQSManager;
        this.mWindowManagerFuncs = globalActionsManager;
        this.mAudioManager = audioManager;
        this.mDreamManager = iDreamManager;
        this.mLockPatternUtils = lockPatternUtils;
        this.mKeyguardStateController = keyguardStateController;
        this.mResources = resources;
        this.mConfigurationController = configurationController;
        this.mUserTracker = userTracker;
        this.mIActivityManager = iActivityManager;
        this.mTelecomManager = telecomManager;
        this.mMetricsLogger = metricsLogger;
        this.mUiEventLogger = uiEventLogger;
        this.mTopUiController = topUiController;
        this.mSysuiColorExtractor = sysuiColorExtractor;
        this.mStatusBarService = iStatusBarService;
        this.mBackgroundExecutor = executor;
        this.mRingerModeTracker = ringerModeTracker;
        this.mSysUiState = sysUiState;
        this.mMainHandler = handler;
        this.mSmallestScreenWidthDp = resources.getConfiguration().smallestScreenWidthDp;
        this.mOplusSubDisplayUtils = OplusSubDisplayUtils.Companion.getInstance(context);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.EMERGENCY_CALLBACK_MODE_CHANGED");
        broadcastDispatcher.registerReceiver(broadcastReceiver, intentFilter);
        context.getPackageManager().hasSystemFeature("android.hardware.telephony");
        if (vibratorHelper != null && vibratorHelper.hasVibrator()) {
            z = true;
        }
        this.mHasVibrator = z;
        if (!resources.getBoolean(17892058)) {
            LiveData ringerMode = ringerModeTracker.getRingerMode();
            OplusGlobalActionsDialog$$ExternalSyntheticLambda0 oplusGlobalActionsDialog$$ExternalSyntheticLambda0 = new OplusGlobalActionsDialog$$ExternalSyntheticLambda0();
            oplusGlobalActionsDialog$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ringerMode.observe(this, oplusGlobalActionsDialog$$ExternalSyntheticLambda0);
        }
        new EmergencyAffordanceManager(context);
        new ScreenshotHelper(context);
        configurationController.addCallback(this);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) anonymousClass1);
        ObserverDispatcher.getInstance().registerObserver(Settings.Secure.getUriFor("power_menu_locked_show_content"), new ContentObserver(handler) { // from class: com.oplus.systemui.shutdown.OplusGlobalActionsDialog.2
            @Override // android.database.ContentObserver
            public final void onChange(boolean z2) {
            }
        });
        this.mExt = BaseGlobalActionsDialogExt.getInstance();
    }

    private Action getAssistAction() {
        return new AnonymousClass4(this, 1);
    }

    private UserInfo getCurrentUser() {
        return this.mUserTracker.getUserInfo();
    }

    private Action getSettingsAction() {
        return new AnonymousClass4(this, 0);
    }

    private Action getVoiceAssistAction() {
        return new AnonymousClass4(this, 2);
    }

    @Nullable
    private GlobalActionsPanelPlugin.PanelViewController getWalletViewController() {
        Log.d("GlobalActionsDialog", "getWalletViewController: mWallerPlugin is null");
        return null;
    }

    @VisibleForTesting
    public void createActionItems() {
        if (this.mHasVibrator) {
            AudioManager audioManager = this.mAudioManager;
            AnonymousClass13 anonymousClass13 = this.mHandler;
            SilentModeTriStateAction silentModeTriStateAction = new SilentModeTriStateAction();
            silentModeTriStateAction.ITEM_IDS = new int[]{R.id.resolver_empty_state_button, R.id.resolver_empty_state_container, R.id.resolver_empty_state_icon};
            silentModeTriStateAction.mAudioManager = audioManager;
            silentModeTriStateAction.mHandler = anonymousClass13;
            VarHandle.storeStoreFence();
            this.mSilentModeAction = silentModeTriStateAction;
        } else {
            SilentModeToggleAction silentModeToggleAction = new SilentModeToggleAction();
            silentModeToggleAction.this$0 = this;
            silentModeToggleAction.mState = ToggleState.Off;
            silentModeToggleAction.mEnabledIconResId = R.drawable.ic_corp_icon;
            silentModeToggleAction.mDisabledIconResid = R.drawable.ic_corp_badge_off;
            silentModeToggleAction.mEnabledStatusMessageResId = R.string.keyguard_accessibility_widget_reorder_end;
            silentModeToggleAction.mDisabledStatusMessageResId = R.string.keyguard_accessibility_widget_empty_slot;
            VarHandle.storeStoreFence();
            this.mSilentModeAction = silentModeToggleAction;
        }
        ShutdownViewControl shutdownViewControl = new ShutdownViewControl(this.mContext);
        this.mShutdownViewControl = shutdownViewControl;
        mOplusShutdownView = shutdownViewControl.getShutdownView();
        mOplusShutdownViewContainer = this.mShutdownViewControl.getShutdownViewContainer();
        this.mItems.clear();
        this.mOverflowItems.clear();
        this.mPowerItems.clear();
        ArrayList<Action> arrayList = this.mItems;
        OplusShutdownAction oplusShutdownAction = new OplusShutdownAction();
        oplusShutdownAction.this$0 = this;
        VarHandle.storeStoreFence();
        arrayList.add(oplusShutdownAction);
    }

    @Override // com.android.systemui.shutdown.GlobalActionsDialogEx
    public final void destroy() {
        this.mConfigurationController.removeCallback(this);
    }

    @Override // com.android.systemui.shutdown.GlobalActionsDialogEx
    public final void dismissDialog() {
        removeMessages(0);
        sendEmptyMessage(0);
    }

    public ActionsDialog getActionsDialog() {
        return this.mDialog;
    }

    @VisibleForTesting
    public String[] getDefaultActions() {
        return this.mResources.getStringArray(R.array.config_minimumBrightnessCurveLux);
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.mLifecycle;
    }

    @VisibleForTesting
    public int getMaxShownPowerItems() {
        return 0;
    }

    public final void handleShow() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        IDreamManager iDreamManager = this.mDreamManager;
        if (iDreamManager != null) {
            try {
                if (iDreamManager.isDreaming()) {
                    this.mDreamManager.awaken();
                }
            } catch (RemoteException unused) {
            }
        }
        createActionItems();
        this.mAdapter = new MyAdapter();
        new MyOverflowAdapter();
        new MyPowerOptionsAdapter();
        Context contextCreateConfigurationContext = this.mContext.createConfigurationContext(this.mContext.getResources().getConfiguration());
        MyAdapter myAdapter = this.mAdapter;
        SysuiColorExtractor sysuiColorExtractor = this.mSysuiColorExtractor;
        IStatusBarService iStatusBarService = this.mStatusBarService;
        OplusGlobalActionsDialog$$ExternalSyntheticLambda1 oplusGlobalActionsDialog$$ExternalSyntheticLambda1 = new OplusGlobalActionsDialog$$ExternalSyntheticLambda1(0);
        oplusGlobalActionsDialog$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        boolean z = this.mKeyguardShowing;
        SysUiState sysUiState = this.mSysUiState;
        GlobalActions.GlobalActionsManager globalActionsManager = this.mWindowManagerFuncs;
        OplusShutdownView oplusShutdownView = mOplusShutdownView;
        ConstraintLayout constraintLayout = mOplusShutdownViewContainer;
        Handler handler = this.mMainHandler;
        TopUiController topUiController = this.mTopUiController;
        ActionsDialog actionsDialog = new ActionsDialog(contextCreateConfigurationContext, com.android.systemui.R.style.Theme_SystemUI_Dialog_GlobalActions);
        actionsDialog.mToken = new Binder();
        actionsDialog.mContext = contextCreateConfigurationContext;
        actionsDialog.mAdapter = myAdapter;
        actionsDialog.mColorExtractor = sysuiColorExtractor;
        actionsDialog.mStatusBarService = iStatusBarService;
        actionsDialog.mSysUiState = sysUiState;
        actionsDialog.mOnRotateCallback = oplusGlobalActionsDialog$$ExternalSyntheticLambda1;
        actionsDialog.mKeyguardShowing = z;
        mOplusShutdownView = oplusShutdownView;
        mOplusShutdownViewContainer = constraintLayout;
        actionsDialog.mDialogHandler = handler;
        actionsDialog.mDialogTopUiController = topUiController;
        Window window = actionsDialog.getWindow();
        window.requestFeature(1);
        window.getDecorView();
        window.getAttributes().systemUiVisibility |= 1792;
        window.setLayout(-1, -1);
        window.clearFlags(2);
        window.addFlags(17629472);
        window.setType(2020);
        window.getAttributes().setFitInsetsTypes(0);
        actionsDialog.setTitle(R.string.keyguard_password_enter_pin_password_code);
        actionsDialog.mWindowManagerFuncs = globalActionsManager;
        if (Dependency.sDependency.getDependencyInner(KeyguardStateController.class) != null && !((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing) {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().showOrHideFingerprintIconTemporarily(false, "GlobalActionsDialog, Show GlobalActionDialog");
        }
        actionsDialog.mShutdownFlashLightHelper = new ShutdownFlashLightHelper(contextCreateConfigurationContext);
        actionsDialog.initializeLayout();
        VarHandle.storeStoreFence();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAuthListener = anonymousClass3;
        actionsDialog.setAuthenticationListener(anonymousClass3);
        actionsDialog.setCanceledOnTouchOutside(false);
        actionsDialog.setOnDismissListener(this);
        actionsDialog.setOnShowListener(this);
        this.mDialog = actionsDialog;
        refreshSilentMode$1();
        this.mAdapter.notifyDataSetChanged();
        this.mLifecycle.setCurrentState(Lifecycle.State.RESUMED);
        WindowManager.LayoutParams attributes = this.mDialog.getWindow().getAttributes();
        attributes.setTitle("ActionsDialog");
        attributes.layoutInDisplayCutoutMode = 3;
        if (!DeviceUtil.shouldUseLargeFoldConfig(this.mResources)) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isTablet()) {
                attributes.screenOrientation = 1;
            }
        }
        int i = OplusBuild.VERSION.SDK_VERSION;
        if (i >= 27 && OplusBuild.VERSION.SDK_SUB_VERSION >= 19) {
            OplusWindowAttributesManager.setBackGestureRestriction(this.mDialog.getWindow(), 2);
        } else if (i >= 26) {
            try {
                Class<?> cls = Class.forName("com.oplus.view.OplusWindowAttributesManager");
                cls.getMethod("setBackGestureRestriction", Window.class, Integer.TYPE).invoke(cls, this.mDialog.getWindow(), 2);
            } catch (Exception e) {
                LogUtil.e(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialog", "setBackGestureRestriction e=" + e);
            }
        }
        this.mDialog.getWindow().setAttributes(attributes);
        this.mDialog.getWindow().setFlags(131072, 131072);
        this.mDialog.show();
        this.mWindowManagerFuncs.onGlobalActionsShown();
    }

    @Override // com.android.systemui.shutdown.GlobalActionsDialogEx
    public final boolean isGlobalActionsShowing() {
        ActionsDialog actionsDialog = this.mDialog;
        return actionsDialog != null && actionsDialog.isShowing();
    }

    @VisibleForTesting
    public BugReportAction makeBugReportActionForTesting() {
        return new BugReportAction();
    }

    @VisibleForTesting
    public EmergencyDialerAction makeEmergencyDialerActionForTesting() {
        return new EmergencyDialerAction();
    }

    @VisibleForTesting
    public ScreenshotAction makeScreenshotActionForTesting() {
        return new ScreenshotAction();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        int i;
        ActionsDialog actionsDialog = this.mDialog;
        if (actionsDialog != null && actionsDialog.isShowing() && ((i = configuration.smallestScreenWidthDp) != this.mSmallestScreenWidthDp || this.mRotation != configuration.orientation)) {
            this.mSmallestScreenWidthDp = i;
            ActionsDialog actionsDialog2 = this.mDialog;
            actionsDialog2.mContext.getResources().getConfiguration().orientation = this.mContext.getResources().getConfiguration().orientation;
            this.mDialog.refreshDialog();
        }
        this.mRotation = configuration.orientation;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        CancellationSignal cancellationSignal = this.mCancelSignal;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
            this.mCancelSignal = null;
        }
        this.mAuthRecoverAction = null;
        if (this.mDialog == dialogInterface) {
            this.mDialog = null;
        }
        this.mUiEventLogger.log(GlobalActionsEvent.GA_POWER_MENU_CLOSE);
        this.mWindowManagerFuncs.onGlobalActionsHidden();
        this.mLifecycle.setCurrentState(Lifecycle.State.CREATED);
        DeviceStateController.getInstance().removeCallback(this.mStateChangedListener);
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        this.mMetricsLogger.visible(1568);
        this.mUiEventLogger.log(GlobalActionsEvent.GA_POWER_MENU_OPEN);
        DeviceStateController.getInstance().addCallback(this.mStateChangedListener);
        boolean z = Settings.System.getInt(this.mContext.getApplicationContext().getContentResolver(), "warning_tone_playing_state", 0) == 1;
        BluetoothUtils$$ExternalSyntheticOutline0.m("isWarningTonePlayingState: ", "GlobalActionsDialog", z);
        ShutdownViewControl shutdownViewControl = this.mShutdownViewControl;
        if (shutdownViewControl != null) {
            shutdownViewControl.setWarningTonePlayingState(z);
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    @VisibleForTesting
    public void onUiModeChanged() {
        this.mContext.getTheme().applyStyle(this.mContext.getThemeResId(), true);
        ActionsDialog actionsDialog = this.mDialog;
        if (actionsDialog == null || !actionsDialog.isShowing()) {
            return;
        }
        this.mDialog.refreshDialog();
    }

    public final void refreshSilentMode$1() {
        if (this.mHasVibrator) {
            return;
        }
        Integer num = (Integer) this.mRingerModeTracker.getRingerMode().getValue();
        boolean z = (num == null || num.intValue() == 2) ? false : true;
        ((ToggleAction) this.mSilentModeAction).mState = z ? ToggleState.On : ToggleState.Off;
    }

    @VisibleForTesting
    public void setZeroDialogPressDelayForTesting() {
        this.mDialogPressDelay = 0;
    }

    @VisibleForTesting
    public boolean shouldDisplayLockdown(UserInfo userInfo) {
        if (userInfo == null) {
            return false;
        }
        int i = userInfo.id;
        if (!((KeyguardStateControllerImpl) this.mKeyguardStateController).mSecure) {
            return false;
        }
        int strongAuthForUser = this.mLockPatternUtils.getStrongAuthForUser(i);
        return strongAuthForUser == 0 || strongAuthForUser == 4;
    }

    @VisibleForTesting
    public boolean shouldShowAction(Action action) {
        if (this.mKeyguardShowing) {
            action.getClass();
        }
        if (this.mDeviceProvisioned || action.showBeforeProvisioning()) {
            return action.shouldShow();
        }
        return false;
    }

    @Override // com.android.systemui.shutdown.GlobalActionsDialogEx
    public final void showDialog(boolean z, boolean z2) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        this.mKeyguardShowing = z;
        this.mDeviceProvisioned = z2;
        ActionsDialog actionsDialog = this.mDialog;
        if (actionsDialog == null || !actionsDialog.isShowing()) {
            handleShow();
        }
    }

    @Override // com.android.systemui.shutdown.GlobalActionsDialogEx
    public final void showOrHideDialog(boolean z, boolean z2) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        this.mKeyguardShowing = z;
        this.mDeviceProvisioned = z2;
        ActionsDialog actionsDialog = this.mDialog;
        if (actionsDialog == null || !actionsDialog.isShowing()) {
            handleShow();
            return;
        }
        if (!this.mDialog.mShutDownOrRestart && this.mCancelSignal == null) {
            this.mWindowManagerFuncs.onGlobalActionsShown();
            this.mDialog.dismiss();
            this.mDialog = null;
            return;
        }
        LogUtil.i(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialog", "showOrHideDialog during auth, cancel auth and keep dialog");
        this.mWindowManagerFuncs.onGlobalActionsShown();
        if (this.mCancelSignal != null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialog", "cancelShutdownAuthentication");
            }
            this.mCancelSignal.cancel();
            this.mCancelSignal = null;
        }
        Runnable runnable = this.mAuthRecoverAction;
        this.mAuthRecoverAction = null;
        if (runnable != null) {
            post(runnable);
            return;
        }
        ActionsDialog actionsDialog2 = this.mDialog;
        if (actionsDialog2 != null) {
            actionsDialog2.mShutDownOrRestart = false;
        }
    }

    @Override // com.android.systemui.plugins.GlobalActionsPanelPlugin.Callbacks
    public final void startPendingIntentDismissingKeyguard(PendingIntent pendingIntent) {
    }
}
