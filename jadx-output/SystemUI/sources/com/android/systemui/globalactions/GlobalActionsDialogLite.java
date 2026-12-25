package com.android.systemui.globalactions;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.Dialog;
import android.app.IActivityManager;
import android.app.trust.TrustManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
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
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.Trace;
import android.os.UserHandle;
import android.os.UserManager;
import android.sysprop.TelephonyProperties;
import android.telecom.TelecomManager;
import android.telephony.ServiceState;
import android.telephony.TelephonyCallback;
import android.util.Log;
import android.view.GestureDetector;
import android.view.IWindowManager;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.colorextraction.ColorExtractor;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.util.EmergencyAffordanceManager;
import com.android.internal.util.ScreenshotHelper;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.MultiListLayout;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepository;
import com.android.systemui.globalactions.domain.interactor.GlobalActionsInteractor;
import com.android.systemui.globalactions.shared.model.GlobalActionsEvent;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.GlobalActions;
import com.android.systemui.plugins.GlobalActionsPanelPlugin;
import com.android.systemui.scrim.ScrimDrawable;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.BaseShadeControllerImpl;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.phone.DialogDelegate;
import com.android.systemui.statusbar.phone.LightBarController;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.telephony.TelephonyListenerManager;
import com.android.systemui.topui.TopUiController;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.user.domain.interactor.UserLogoutInteractor;
import com.android.systemui.util.RingerModeTracker;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class GlobalActionsDialogLite implements DialogInterface.OnDismissListener, DialogInterface.OnShowListener, ConfigurationController.ConfigurationListener, GlobalActionsPanelPlugin.Callbacks, LifecycleOwner {
    public static final Intent FEEDBACK_INTENT = new Intent("com.android.internal.intent.action.REQUEST_FEEDBACK");

    @VisibleForTesting
    static final String GLOBAL_ACTION_KEY_FEEDBACK = "feedback";
    public final ActivityStarter mActivityStarter;
    public MyAdapter mAdapter;
    public final AnonymousClass9 mAirplaneModeObserver;
    public AirplaneModeAction mAirplaneModeOn;
    public final AudioManager mAudioManager;
    public final Executor mBackgroundExecutor;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final AnonymousClass7 mBroadcastReceiver;
    public final BroadcastSender mBroadcastSender;
    public final ConfigurationController mConfigurationController;
    public final Context mContext;

    @VisibleForTesting
    @Nullable
    ActionsDialogLiteDelegate mDelegate;
    public final ActionsDialogLiteDelegate.Factory mDelegateFactory;
    public CountDownLatch mDismissLatchForTesting;
    public final Lazy mDisplayWindowPropertiesRepositoryLazy;
    public final EmergencyAffordanceManager mEmergencyAffordanceManager;

    @VisibleForTesting
    @Nullable
    ComponentName mFirstFeedbackReceiver;
    public int mGlobalActionDialogTimeout;
    public final AnonymousClass9 mGlobalActionsTimeoutObserver;
    public final GlobalSettings mGlobalSettings;
    public final AnonymousClass2 mHandler;
    public final boolean mHasTelephonyCalling;
    public final boolean mHasVibrator;
    public final IActivityManager mIActivityManager;
    public final IWindowManager mIWindowManager;
    public final GlobalActionsInteractor mInteractor;
    public final boolean mIsTv;
    public final KeyguardStateController mKeyguardStateController;
    public final LockPatternUtils mLockPatternUtils;
    public final UserLogoutInteractor mLogoutInteractor;
    public final Handler mMainHandler;
    public final MetricsLogger mMetricsLogger;
    public final UserTracker.Callback mOnUserSwitched;
    public int mOrientation;
    public MyOverflowAdapter mOverflowAdapter;
    public final PackageManager mPackageManager;
    public final AnonymousClass8 mPhoneStateListener;
    public MyPowerOptionsAdapter mPowerAdapter;
    public final PowerManager mPowerManager;
    public final Resources mResources;
    public final RingerModeTracker mRingerModeTracker;
    public final ScreenshotHelper mScreenshotHelper;
    public final SecureSettings mSecureSettings;
    public final ShadeController mShadeController;
    public final boolean mShowSilentToggle;
    public Action mSilentModeAction;
    public int mSmallestScreenWidthDp;
    public final StatusBarWindowControllerStore mStatusBarWindowControllerStore;
    public final TelecomManager mTelecomManager;
    public final TelephonyListenerManager mTelephonyListenerManager;
    public final TrustManager mTrustManager;
    public final UiEventLogger mUiEventLogger;
    public final UserManager mUserManager;
    public final UserTracker mUserTracker;
    public final GlobalActions.GlobalActionsManager mWindowManagerFuncs;
    public final LifecycleRegistry mLifecycle = new LifecycleRegistry(this);

    @VisibleForTesting
    final ArrayList<Action> mItems = new ArrayList<>();

    @VisibleForTesting
    final ArrayList<Action> mOverflowItems = new ArrayList<>();

    @VisibleForTesting
    final ArrayList<Action> mPowerItems = new ArrayList<>();
    public boolean mDeviceProvisioned = false;
    public ToggleState mAirplaneState = ToggleState.Off;
    public boolean mIsWaitingForEcmExit = false;
    public int mDialogPressDelay = 850;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.globalactions.GlobalActionsDialogLite$3, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass3 extends SinglePressAction {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ GlobalActionsDialogLite this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(GlobalActionsDialogLite globalActionsDialogLite, int i) {
            super(R.drawable.jog_dial_arrow_short_right, R.string.keyguard_accessibility_widget_deleted);
            this.$r8$classId = i;
            switch (i) {
                case 1:
                    this.this$0 = globalActionsDialogLite;
                    super(R.drawable.ic_close, R.string.keyguard_accessibility_pin_unlock);
                    break;
                case 2:
                    this.this$0 = globalActionsDialogLite;
                    super(R.drawable.keyboard_key_feedback_more_background, R.string.keyguard_password_enter_pin_code);
                    break;
                case 3:
                    this.this$0 = globalActionsDialogLite;
                    super(com.android.systemui.R.drawable.ic_global_actions_logout, R.string.keyguard_accessibility_unlock_area_collapsed);
                    break;
                default:
                    this.this$0 = globalActionsDialogLite;
                    break;
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            int i = this.$r8$classId;
            GlobalActionsDialogLite globalActionsDialogLite = this.this$0;
            switch (i) {
                case 0:
                    Intent intent = new Intent("android.settings.SETTINGS");
                    intent.addFlags(335544320);
                    globalActionsDialogLite.mContext.startActivity(intent);
                    break;
                case 1:
                    Intent intent2 = new Intent("android.intent.action.ASSIST");
                    intent2.addFlags(335544320);
                    globalActionsDialogLite.mContext.startActivity(intent2);
                    break;
                case 2:
                    Intent intent3 = new Intent("android.intent.action.VOICE_ASSIST");
                    intent3.addFlags(335544320);
                    globalActionsDialogLite.mContext.startActivity(intent3);
                    break;
                default:
                    AnonymousClass2 anonymousClass2 = globalActionsDialogLite.mHandler;
                    UserLogoutInteractor userLogoutInteractor = globalActionsDialogLite.mLogoutInteractor;
                    Objects.requireNonNull(userLogoutInteractor);
                    GlobalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0 globalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0(0);
                    globalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0.f$0 = userLogoutInteractor;
                    VarHandle.storeStoreFence();
                    anonymousClass2.postDelayed(globalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0, globalActionsDialogLite.mDialogPressDelay);
                    break;
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            switch (this.$r8$classId) {
                case 0:
                    return true;
                case 1:
                    return true;
                case 2:
                    return true;
                default:
                    return false;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.globalactions.GlobalActionsDialogLite$6, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass6 extends SinglePressAction {
        public /* synthetic */ GlobalActionsDialogLite this$0;
        public /* synthetic */ UserInfo val$user;

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            try {
                this.this$0.mIActivityManager.switchUser(this.val$user.id);
            } catch (RemoteException e) {
                Log.e("GlobalActionsDialogLite", "Couldn't switch user " + e);
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.globalactions.GlobalActionsDialogLite$8, reason: invalid class name */
    public final class AnonymousClass8 implements TelephonyCallback.ServiceStateListener {
        public /* synthetic */ GlobalActionsDialogLite this$0;

        @Override // android.telephony.TelephonyCallback.ServiceStateListener
        public final void onServiceStateChanged(ServiceState serviceState) {
            GlobalActionsDialogLite globalActionsDialogLite = this.this$0;
            if (globalActionsDialogLite.mHasTelephonyCalling) {
                if (globalActionsDialogLite.mAirplaneModeOn == null) {
                    Log.d("GlobalActionsDialogLite", "Service changed before actions created");
                    return;
                }
                boolean z = serviceState.getState() == 3;
                GlobalActionsDialogLite globalActionsDialogLite2 = this.this$0;
                ToggleState toggleState = z ? ToggleState.On : ToggleState.Off;
                globalActionsDialogLite2.mAirplaneState = toggleState;
                globalActionsDialogLite2.mAirplaneModeOn.mState = toggleState;
                globalActionsDialogLite2.mAdapter.notifyDataSetChanged();
                this.this$0.mOverflowAdapter.notifyDataSetChanged();
                this.this$0.mPowerAdapter.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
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
    /* loaded from: classes6.dex */
    public final class ActionsDialogLiteDelegate implements DialogDelegate, ColorExtractor.OnColorsChangedListener {
        public final AccessibilityManager mAccessibilityManager;
        public final MyAdapter mAdapter;
        public ScrimDrawable mBackgroundDrawable;
        public final SysuiColorExtractor mColorExtractor;
        public final Context mContext;

        @VisibleForTesting
        @Nullable
        SystemUIDialog mCurrentDialog;
        public final DialogTransitionAnimator mDialogTransitionAnimator;
        public final GestureDetector mGestureDetector;

        @VisibleForTesting
        final GestureDetector.SimpleOnGestureListener mGestureListener;
        public GlobalActionsLayoutLite mGlobalActionsLayout;
        public float mInitialWindowDimAmount;
        public final boolean mKeyguardShowing;
        public final KeyguardStateController mKeyguardStateController;
        public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
        public final LightBarController mLightBarController;
        public final LockPatternUtils mLockPatternUtils;
        public final GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda5 mOnBackInvokedCallback;
        public final Runnable mOnRefreshCallback;
        public final MyOverflowAdapter mOverflowAdapter;
        public GlobalActionsPopupMenu mOverflowPopup;
        public final MyPowerOptionsAdapter mPowerOptionsAdapter;
        public Dialog mPowerOptionsDialog;
        public final Runnable mRescheduleBurnInTimeout;
        public final SelectedUserInteractor mSelectedUserInteractor;
        public final ShadeController mShadeController;
        public final StatusBarWindowController mStatusBarWindowController;
        public final SystemUIDialog.Factory mSystemUIDialogFactory;
        public final TopUiController mTopUiController;
        public final UiEventLogger mUiEventLogger;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes3.dex */
        public interface Factory {
            ActionsDialogLiteDelegate create(Context context, MyAdapter myAdapter, MyOverflowAdapter myOverflowAdapter, MyPowerOptionsAdapter myPowerOptionsAdapter, StatusBarWindowController statusBarWindowController, boolean z, Runnable runnable, Runnable runnable2);
        }

        /* renamed from: -$$Nest$mopenShadeAndDismiss, reason: not valid java name */
        public static void m5781$$Nest$mopenShadeAndDismiss(ActionsDialogLiteDelegate actionsDialogLiteDelegate) {
            actionsDialogLiteDelegate.mUiEventLogger.log(GlobalActionsEvent.GA_CLOSE_TAP_OUTSIDE);
            boolean z = ((KeyguardStateControllerImpl) actionsDialogLiteDelegate.mKeyguardStateController).mShowing;
            ShadeController shadeController = actionsDialogLiteDelegate.mShadeController;
            if (z) {
                ((BaseShadeControllerImpl) shadeController).animateExpandQs();
            } else {
                ((BaseShadeControllerImpl) shadeController).animateExpandShade();
            }
            actionsDialogLiteDelegate.dismiss();
        }

        public ActionsDialogLiteDelegate(Context context, MyAdapter myAdapter, MyOverflowAdapter myOverflowAdapter, MyPowerOptionsAdapter myPowerOptionsAdapter, StatusBarWindowController statusBarWindowController, boolean z, Runnable runnable, Runnable runnable2, SysuiColorExtractor sysuiColorExtractor, LightBarController lightBarController, KeyguardStateController keyguardStateController, TopUiController topUiController, UiEventLogger uiEventLogger, ShadeController shadeController, KeyguardUpdateMonitor keyguardUpdateMonitor, LockPatternUtils lockPatternUtils, SelectedUserInteractor selectedUserInteractor, AccessibilityManager accessibilityManager, DialogTransitionAnimator dialogTransitionAnimator, SystemUIDialog.Factory factory, DeviceEntryInteractor deviceEntryInteractor) {
            GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda5 globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda5 = new GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda5();
            globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            this.mOnBackInvokedCallback = globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda5;
            GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.globalactions.GlobalActionsDialogLite.ActionsDialogLiteDelegate.1
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public final boolean onDown(MotionEvent motionEvent) {
                    return true;
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (f2 <= 0.0f || Math.abs(f2) <= Math.abs(f) || motionEvent == null || motionEvent.getY() > ((StatusBarWindowControllerImpl) ActionsDialogLiteDelegate.this.mStatusBarWindowController).getStatusBarHeight()) {
                        return false;
                    }
                    ActionsDialogLiteDelegate.m5781$$Nest$mopenShadeAndDismiss(ActionsDialogLiteDelegate.this);
                    return true;
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (f2 >= 0.0f || f2 <= f || motionEvent == null || motionEvent.getY() > ((StatusBarWindowControllerImpl) ActionsDialogLiteDelegate.this.mStatusBarWindowController).getStatusBarHeight()) {
                        return false;
                    }
                    ActionsDialogLiteDelegate.m5781$$Nest$mopenShadeAndDismiss(ActionsDialogLiteDelegate.this);
                    return true;
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public final boolean onSingleTapUp(MotionEvent motionEvent) {
                    ActionsDialogLiteDelegate.this.mUiEventLogger.log(GlobalActionsEvent.GA_CLOSE_TAP_OUTSIDE);
                    SystemUIDialog systemUIDialog = ActionsDialogLiteDelegate.this.mCurrentDialog;
                    if (systemUIDialog == null) {
                        return false;
                    }
                    systemUIDialog.cancel();
                    return false;
                }
            };
            this.mGestureListener = simpleOnGestureListener;
            this.mContext = context;
            this.mAdapter = myAdapter;
            this.mOverflowAdapter = myOverflowAdapter;
            this.mPowerOptionsAdapter = myPowerOptionsAdapter;
            this.mStatusBarWindowController = statusBarWindowController;
            this.mKeyguardShowing = z;
            this.mOnRefreshCallback = runnable;
            this.mRescheduleBurnInTimeout = runnable2;
            this.mColorExtractor = sysuiColorExtractor;
            this.mLightBarController = lightBarController;
            this.mKeyguardStateController = keyguardStateController;
            this.mTopUiController = topUiController;
            this.mUiEventLogger = uiEventLogger;
            this.mShadeController = shadeController;
            this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
            this.mLockPatternUtils = lockPatternUtils;
            this.mSelectedUserInteractor = selectedUserInteractor;
            this.mAccessibilityManager = accessibilityManager;
            this.mDialogTransitionAnimator = dialogTransitionAnimator;
            this.mSystemUIDialogFactory = factory;
            this.mGestureDetector = new GestureDetector(context, simpleOnGestureListener);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
            super.beforeCreate(dialog, bundle);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
            super.beforeDismiss(dialog);
        }

        public final void dismiss() {
            if (this.mCurrentDialog == null) {
                return;
            }
            GlobalActionsPopupMenu globalActionsPopupMenu = this.mOverflowPopup;
            if (globalActionsPopupMenu != null) {
                globalActionsPopupMenu.dismiss();
            }
            Dialog dialog = this.mPowerOptionsDialog;
            if (dialog != null) {
                dialog.dismiss();
            }
            this.mTopUiController.setRequestTopUi(false, "GlobalActionsDialogLite");
            this.mCurrentDialog.dismiss();
        }

        public final void dismissWithoutAnimation() {
            if (this.mCurrentDialog == null) {
                return;
            }
            GlobalActionsPopupMenu globalActionsPopupMenu = this.mOverflowPopup;
            if (globalActionsPopupMenu != null) {
                globalActionsPopupMenu.dismiss();
            }
            Dialog dialog = this.mPowerOptionsDialog;
            if (dialog != null) {
                dialog.dismiss();
            }
            this.mTopUiController.setRequestTopUi(false, "GlobalActionsDialogLite");
            this.mCurrentDialog.dismissWithoutAnimation();
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public final boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
            this.mRescheduleBurnInTimeout.run();
            return false;
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
            return super.getBackAnimationSpec(function0);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public final /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
            return -1;
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public final /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
            return -1;
        }

        public final void onColorsChanged(ColorExtractor colorExtractor, int i) {
            SystemUIDialog systemUIDialog = this.mCurrentDialog;
            if (systemUIDialog == null) {
                return;
            }
            if (this.mKeyguardShowing) {
                if ((i & 2) != 0) {
                    updateColors(systemUIDialog, colorExtractor.getColors(2), true);
                }
            } else if ((i & 1) != 0) {
                updateColors(systemUIDialog, colorExtractor.getColors(1), true);
            }
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
            super.onConfigurationChanged(dialog, configuration);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public final void onCreate(Dialog dialog, Bundle bundle) {
            final SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
            Window window = systemUIDialog.getWindow();
            window.setTitle(systemUIDialog.getContext().getString(com.android.systemui.R.string.accessibility_quick_settings_power_menu));
            systemUIDialog.setContentView(com.android.systemui.R.layout.global_actions_grid_lite);
            ViewGroup viewGroup = (ViewGroup) systemUIDialog.findViewById(R.id.content);
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            viewGroup2.setClipChildren(false);
            viewGroup2.setClipToPadding(false);
            GlobalActionsLayoutLite globalActionsLayoutLite = (GlobalActionsLayoutLite) systemUIDialog.findViewById(com.android.systemui.R.id.global_actions_view);
            this.mGlobalActionsLayout = globalActionsLayoutLite;
            globalActionsLayoutLite.setListViewAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.systemui.globalactions.GlobalActionsDialogLite.ActionsDialogLiteDelegate.2
                @Override // android.view.View.AccessibilityDelegate
                public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                    accessibilityEvent.getText().add(systemUIDialog.getContext().getString(R.string.keyguard_password_enter_pin_password_code));
                    return true;
                }
            });
            this.mGlobalActionsLayout.setImportantForAccessibility(2);
            GlobalActionsLayoutLite globalActionsLayoutLite2 = this.mGlobalActionsLayout;
            GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda0 globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda0();
            globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            globalActionsLayoutLite2.setRotationListener(globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda0);
            this.mGlobalActionsLayout.setAdapter(this.mAdapter);
            WindowRootViewBlurInteractor blurInteractor = systemUIDialog.getBlurInteractor();
            GlobalActionsLayoutLite globalActionsLayoutLite3 = this.mGlobalActionsLayout;
            StateFlow stateFlowIsBlurCurrentlySupported = blurInteractor.isBlurCurrentlySupported();
            GlobalActionsLayoutLite globalActionsLayoutLite4 = this.mGlobalActionsLayout;
            Objects.requireNonNull(globalActionsLayoutLite4);
            GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda1 globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda1 = new GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda1();
            globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda1.f$0 = globalActionsLayoutLite4;
            VarHandle.storeStoreFence();
            JavaAdapterKt.collectFlow(globalActionsLayoutLite3, stateFlowIsBlurCurrentlySupported, globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda1);
            this.mGlobalActionsLayout.setIsBlurSupported(((Boolean) blurInteractor.isBlurCurrentlySupported().getValue()).booleanValue());
            ViewGroup viewGroup3 = (ViewGroup) systemUIDialog.findViewById(com.android.systemui.R.id.global_actions_container);
            GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda2 globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda2 = new GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda2();
            globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            viewGroup3.setOnTouchListener(globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda2);
            View viewFindViewById = systemUIDialog.findViewById(com.android.systemui.R.id.global_actions_overflow_button);
            if (viewFindViewById != null) {
                if (this.mOverflowAdapter.getCount() > 0) {
                    GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda3 globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda3 = new GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda3();
                    globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda3.f$0 = this;
                    globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda3.f$1 = systemUIDialog;
                    VarHandle.storeStoreFence();
                    viewFindViewById.setOnClickListener(globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda3);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mGlobalActionsLayout.getLayoutParams();
                    layoutParams.setMarginEnd(0);
                    this.mGlobalActionsLayout.setLayoutParams(layoutParams);
                } else {
                    viewFindViewById.setVisibility(8);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.mGlobalActionsLayout.getLayoutParams();
                    layoutParams2.setMarginEnd(systemUIDialog.getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.global_actions_side_margin));
                    this.mGlobalActionsLayout.setLayoutParams(layoutParams2);
                }
            }
            if (this.mBackgroundDrawable == null) {
                this.mBackgroundDrawable = new ScrimDrawable();
            }
            int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
            boolean userHasTrust = this.mKeyguardUpdateMonitor.getUserHasTrust(selectedUserId);
            if (this.mKeyguardShowing && userHasTrust) {
                this.mLockPatternUtils.requireCredentialEntry(selectedUserId);
                final View viewInflate = LayoutInflater.from(systemUIDialog.getContext()).inflate(com.android.systemui.R.layout.global_actions_toast, viewGroup3, false);
                final int recommendedTimeoutMillis = this.mAccessibilityManager.getRecommendedTimeoutMillis(3500, 2);
                viewInflate.setVisibility(0);
                viewInflate.setAlpha(0.0f);
                viewGroup3.addView(viewInflate);
                viewInflate.animate().alpha(1.0f).setDuration(333L).setListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.globalactions.GlobalActionsDialogLite.ActionsDialogLiteDelegate.3
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        viewInflate.animate().alpha(0.0f).setDuration(333L).setStartDelay(recommendedTimeoutMillis).setListener(null);
                    }
                });
            }
            this.mInitialWindowDimAmount = window.getAttributes().dimAmount;
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public final void onStart(Dialog dialog) {
            SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
            this.mGlobalActionsLayout.updateList();
            ((LightBarControllerImpl) this.mLightBarController).setGlobalActionsVisible(true);
            this.mColorExtractor.addOnColorsChangedListener(this);
            updateColors(systemUIDialog, this.mColorExtractor.getNeutralColors(), false);
            systemUIDialog.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.mOnBackInvokedCallback);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public final void onStop(Dialog dialog) {
            ((LightBarControllerImpl) this.mLightBarController).setGlobalActionsVisible(false);
            this.mColorExtractor.removeOnColorsChangedListener(this);
            ((SystemUIDialog) dialog).getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.mOnBackInvokedCallback);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public final boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
            return this.mGestureDetector.onTouchEvent(motionEvent);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
            super.onWindowFocusChanged(dialog, z);
        }

        public final void refreshDialog() {
            this.mOnRefreshCallback.run();
            GlobalActionsPopupMenu globalActionsPopupMenu = this.mOverflowPopup;
            if (globalActionsPopupMenu != null) {
                globalActionsPopupMenu.dismiss();
            }
            Dialog dialog = this.mPowerOptionsDialog;
            if (dialog != null) {
                dialog.dismiss();
            }
            this.mGlobalActionsLayout.updateList();
        }

        public final void startAnimation(SystemUIDialog systemUIDialog, boolean z, final GlobalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0 globalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0) throws Resources.NotFoundException {
            float dimension;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            Resources resources = systemUIDialog.getContext().getResources();
            if (z) {
                dimension = resources.getDimension(R.dimen.text_size_title_material_toolbar);
                valueAnimatorOfFloat.setInterpolator(Interpolators.STANDARD);
                valueAnimatorOfFloat.setDuration(resources.getInteger(R.integer.config_autoBrightnessShortTermModelTimeout));
            } else {
                dimension = resources.getDimension(R.dimen.text_view_end_margin);
                valueAnimatorOfFloat.setInterpolator(Interpolators.STANDARD_ACCELERATE);
                valueAnimatorOfFloat.setDuration(resources.getInteger(R.integer.config_autoGroupAtCount));
            }
            Window window = systemUIDialog.getWindow();
            int rotation = systemUIDialog.getContext().getDisplay().getRotation();
            GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda6 globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda6 = new GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda6();
            globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda6.f$0 = this;
            globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda6.f$1 = z;
            globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda6.f$2 = window;
            globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda6.f$3 = dimension;
            globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda6.f$4 = rotation;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(globalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda6);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.globalactions.GlobalActionsDialogLite.ActionsDialogLiteDelegate.4
                public int mPreviousLayerType;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ActionsDialogLiteDelegate.this.mGlobalActionsLayout.setLayerType(this.mPreviousLayerType, null);
                    Runnable runnable = globalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0;
                    if (runnable != null) {
                        runnable.run();
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator, boolean z2) {
                    this.mPreviousLayerType = ActionsDialogLiteDelegate.this.mGlobalActionsLayout.getLayerType();
                    ActionsDialogLiteDelegate.this.mGlobalActionsLayout.setLayerType(2, null);
                }
            });
            valueAnimatorOfFloat.start();
        }

        public final void updateColors(SystemUIDialog systemUIDialog, ColorExtractor.GradientColors gradientColors, boolean z) {
            ScrimDrawable scrimDrawable = this.mBackgroundDrawable;
            if (scrimDrawable == null) {
                return;
            }
            scrimDrawable.setColor(-16777216, z);
            View decorView = systemUIDialog.getWindow().getDecorView();
            if (gradientColors.supportsDarkText()) {
                decorView.setSystemUiVisibility(8208);
            } else {
                decorView.setSystemUiVisibility(0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class AirplaneModeAction extends ToggleAction {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ GlobalActionsDialogLite this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AirplaneModeAction(GlobalActionsDialogLite globalActionsDialogLite, int i) {
            super(R.drawable.ic_media_route_connected_dark_22_mtrl, R.drawable.ic_media_route_connected_dark_24_mtrl, R.string.keyguard_password_enter_puk_code, R.string.keyguard_password_enter_pin_prompt);
            this.$r8$classId = i;
            switch (i) {
                case 1:
                    this.this$0 = globalActionsDialogLite;
                    super(R.drawable.ic_corp_icon, R.drawable.ic_corp_badge_off, R.string.keyguard_accessibility_widget_reorder_end, R.string.keyguard_accessibility_widget_empty_slot);
                    break;
                default:
                    this.this$0 = globalActionsDialogLite;
                    break;
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.ToggleAction
        public void changeStateFromPress(boolean z) {
            switch (this.$r8$classId) {
                case 0:
                    GlobalActionsDialogLite globalActionsDialogLite = this.this$0;
                    if (globalActionsDialogLite.mHasTelephonyCalling && !((Boolean) TelephonyProperties.in_ecm_mode().orElse(Boolean.FALSE)).booleanValue()) {
                        ToggleState toggleState = z ? ToggleState.TurningOn : ToggleState.TurningOff;
                        this.mState = toggleState;
                        globalActionsDialogLite.mAirplaneState = toggleState;
                        break;
                    }
                    break;
                default:
                    super.changeStateFromPress(z);
                    break;
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.ToggleAction
        public final void onToggle(boolean z) {
            int i = this.$r8$classId;
            GlobalActionsDialogLite globalActionsDialogLite = this.this$0;
            switch (i) {
                case 0:
                    if (!globalActionsDialogLite.mHasTelephonyCalling || !((Boolean) TelephonyProperties.in_ecm_mode().orElse(Boolean.FALSE)).booleanValue()) {
                        GlobalActionsDialogLite.m5778$$Nest$mchangeAirplaneModeSystemSetting(globalActionsDialogLite, z);
                        break;
                    } else {
                        globalActionsDialogLite.mIsWaitingForEcmExit = true;
                        Intent intent = new Intent("android.telephony.action.SHOW_NOTICE_ECM_BLOCK_OTHERS", (Uri) null);
                        intent.addFlags(268435456);
                        globalActionsDialogLite.mContext.startActivity(intent);
                        break;
                    }
                    break;
                default:
                    AudioManager audioManager = globalActionsDialogLite.mAudioManager;
                    if (!z) {
                        audioManager.setRingerMode(2);
                        break;
                    } else {
                        audioManager.setRingerMode(0);
                        break;
                    }
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            switch (this.$r8$classId) {
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    class BugReportAction extends SinglePressAction implements LongPressAction {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.globalactions.GlobalActionsDialogLite$BugReportAction$1, reason: invalid class name */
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
                            GlobalActionsDialogLite.this.mMetricsLogger.action(292);
                            GlobalActionsDialogLite.this.mUiEventLogger.log(GlobalActionsEvent.GA_BUGREPORT_PRESS);
                            if (!GlobalActionsDialogLite.this.mIActivityManager.launchBugReportHandlerApp()) {
                                Log.w("GlobalActionsDialogLite", "Bugreport handler could not be launched");
                                Trace.instantForTrack(4096L, "bugreport", "BugReportAction#requestingInteractiveBugReport");
                                Log.d("GlobalActionsDialogLite", "BugReportAction#requestingInteractiveBugReport");
                                GlobalActionsDialogLite.this.mIActivityManager.requestInteractiveBugReport();
                                break;
                            }
                        } catch (RemoteException unused) {
                            return;
                        }
                        break;
                    default:
                        GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
                        globalActionsDialogLite.mScreenshotHelper.takeScreenshot(0, globalActionsDialogLite.mHandler, (Consumer) null);
                        GlobalActionsDialogLite.this.mMetricsLogger.action(1282);
                        GlobalActionsDialogLite.this.mUiEventLogger.log(GlobalActionsEvent.GA_SCREENSHOT_PRESS);
                        break;
                }
            }
        }

        public BugReportAction() {
            super(com.android.systemui.R.drawable.ic_global_actions_bugreport, R.string.config_defaultAmbientContextDetectionService);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.LongPressAction
        public final boolean onLongPress() {
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            if (!ActivityManager.isUserAMonkey()) {
                try {
                    globalActionsDialogLite.mMetricsLogger.action(293);
                    globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_BUGREPORT_LONG_PRESS);
                    Trace.instantForTrack(4096L, "bugreport", "BugReportAction#requestingFullBugReport");
                    Log.d("GlobalActionsDialogLite", "BugReportAction#requestingFullBugReport");
                    globalActionsDialogLite.mIActivityManager.requestFullBugReport();
                } catch (RemoteException unused) {
                }
            }
            return false;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            if (ActivityManager.isUserAMonkey()) {
                return;
            }
            Trace.instantForTrack(4096L, "bugreport", "BugReportAction#onPress");
            Log.d("GlobalActionsDialogLite", "BugReportAction#onPress");
            AnonymousClass2 anonymousClass2 = GlobalActionsDialogLite.this.mHandler;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$1 = this;
            VarHandle.storeStoreFence();
            anonymousClass2.postDelayed(anonymousClass1, r0.mDialogPressDelay);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            if (Build.isDebuggable()) {
                GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
                if (globalActionsDialogLite.mSecureSettings.getIntForUser("bugreport_in_power_menu", 0, globalActionsDialogLite.mUserTracker.getUserId()) != 0 && globalActionsDialogLite.mUserTracker.getUserInfo().isAdmin()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class CurrentUserProvider {
        public boolean mFetched;
        public UserInfo mUserInfo;
        public /* synthetic */ GlobalActionsDialogLite this$0;

        @Nullable
        public UserInfo get() {
            if (!this.mFetched) {
                this.mFetched = true;
                this.mUserInfo = this.this$0.mUserTracker.getUserInfo();
            }
            return this.mUserInfo;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    abstract class EmergencyAction extends SinglePressAction {
        public EmergencyAction(int i) {
            super(i, R.string.keyguard_accessibility_sim_puk_unlock);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.SinglePressAction, com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final View create(Context context, View view, ViewGroup viewGroup, LayoutInflater layoutInflater) throws Resources.NotFoundException {
            View viewCreate = super.create(context, view, viewGroup, layoutInflater);
            int color = context.getResources().getColor(R.color.primary_text_holo_light);
            int color2 = context.getResources().getColor(com.android.systemui.R.color.global_actions_lite_emergency_icon);
            int color3 = context.getResources().getColor(com.android.systemui.R.color.global_actions_lite_emergency_background);
            TextView textView = (TextView) viewCreate.findViewById(R.id.message);
            textView.setTextColor(color);
            textView.setSelected(true);
            ImageView imageView = (ImageView) viewCreate.findViewById(R.id.icon);
            imageView.getDrawable().setTint(color2);
            imageView.setBackgroundTintList(ColorStateList.valueOf(color3));
            viewCreate.setBackgroundTintList(ColorStateList.valueOf(color3));
            return viewCreate;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class EmergencyAffordanceAction extends EmergencyAction {
        public EmergencyAffordanceAction() {
            super(R.drawable.gallery_unselected_default);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            GlobalActionsDialogLite.this.mEmergencyAffordanceManager.performEmergencyCall();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    class EmergencyDialerAction extends EmergencyAction {
        public EmergencyDialerAction() {
            super(com.android.systemui.R.drawable.ic_global_actions_emergency);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mMetricsLogger.action(1569);
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_EMERGENCY_DIALER_PRESS);
            if (globalActionsDialogLite.mTelecomManager != null) {
                globalActionsDialogLite.mShadeController.cancelExpansionAndCollapseShade();
                Intent intentCreateLaunchEmergencyDialerIntent = globalActionsDialogLite.mTelecomManager.createLaunchEmergencyDialerIntent(null);
                intentCreateLaunchEmergencyDialerIntent.addFlags(343932928);
                intentCreateLaunchEmergencyDialerIntent.putExtra("com.android.phone.EmergencyDialer.extra.ENTRY_TYPE", 2);
                globalActionsDialogLite.mContext.startActivityAsUser(intentCreateLaunchEmergencyDialerIntent, globalActionsDialogLite.mUserTracker.getUserHandle());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    class LockAction extends SinglePressAction {
        public LockAction() {
            super(com.android.systemui.R.drawable.ic_global_actions_lockdown, R.string.keyguard_password_enter_password_code);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_LOCK_PRESS);
            try {
                globalActionsDialogLite.mIWindowManager.lockNow((Bundle) null);
                Executor executor = globalActionsDialogLite.mBackgroundExecutor;
                GlobalActionsDialogLite$$ExternalSyntheticLambda4 globalActionsDialogLite$$ExternalSyntheticLambda4 = new GlobalActionsDialogLite$$ExternalSyntheticLambda4(4);
                globalActionsDialogLite$$ExternalSyntheticLambda4.f$0 = globalActionsDialogLite;
                VarHandle.storeStoreFence();
                executor.execute(globalActionsDialogLite$$ExternalSyntheticLambda4);
            } catch (RemoteException e) {
                Log.e("GlobalActionsDialogLite", "Error while trying to lock device.", e);
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean shouldShow() {
            KeyguardStateController keyguardStateController = GlobalActionsDialogLite.this.mKeyguardStateController;
            return ((KeyguardStateControllerImpl) keyguardStateController).mSecure && keyguardStateController.isUnlocked();
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    class LockDownAction extends SinglePressAction {
        public LockDownAction() {
            super(com.android.systemui.R.drawable.ic_global_actions_lockdown, R.string.keyguard_accessibility_status);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mLockPatternUtils.requireStrongAuth(32, -1);
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_LOCKDOWN_PRESS);
            try {
                globalActionsDialogLite.mIWindowManager.lockNow((Bundle) null);
                Executor executor = globalActionsDialogLite.mBackgroundExecutor;
                GlobalActionsDialogLite$$ExternalSyntheticLambda4 globalActionsDialogLite$$ExternalSyntheticLambda4 = new GlobalActionsDialogLite$$ExternalSyntheticLambda4(4);
                globalActionsDialogLite$$ExternalSyntheticLambda4.f$0 = globalActionsDialogLite;
                VarHandle.storeStoreFence();
                executor.execute(globalActionsDialogLite$$ExternalSyntheticLambda4);
            } catch (RemoteException e) {
                Log.e("GlobalActionsDialogLite", "Error while trying to lock device.", e);
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface LongPressAction extends Action {
        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        /* synthetic */ CharSequence getMessage();

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        /* synthetic */ int getMessageResId();

        boolean onLongPress();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class MyAdapter extends MultiListLayout.MultiListAdapter {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.globalactions.GlobalActionsDialogLite$MyAdapter$1, reason: invalid class name */
        public final class AnonymousClass1 extends View.AccessibilityDelegate {
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(Button.class.getName());
            }
        }

        public MyAdapter() {
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean areAllItemsEnabled() {
            return false;
        }

        public final int countItems(boolean z) {
            int i = 0;
            for (int i2 = 0; i2 < GlobalActionsDialogLite.this.mItems.size(); i2++) {
                GlobalActionsDialogLite.this.mItems.get(i2).getClass();
                if (!z) {
                    i++;
                }
            }
            return i;
        }

        @Override // com.android.systemui.MultiListLayout.MultiListAdapter
        public final int countSeparatedItems() {
            return countItems(true);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return countItems(false) + countItems(true);
        }

        @Override // android.widget.Adapter
        public final Action getItem(int i) {
            int i2 = 0;
            for (int i3 = 0; i3 < GlobalActionsDialogLite.this.mItems.size(); i3++) {
                Action action = GlobalActionsDialogLite.this.mItems.get(i3);
                if ((GlobalActionsDialogLite.this.mDeviceProvisioned || action.showBeforeProvisioning()) ? action.shouldShow() : false) {
                    if (i2 == i) {
                        return action;
                    }
                    i2++;
                }
            }
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "position ", " out of range of showable actions, filtered count=");
            sbM.append(getCount());
            sbM.append(", keyguardShowing=false, provisioned=");
            sbM.append(GlobalActionsDialogLite.this.mDeviceProvisioned);
            throw new IllegalArgumentException(sbM.toString());
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            Action item = getItem(i);
            Context context = viewGroup.getContext();
            View viewCreate = item.create(context, view, viewGroup, LayoutInflater.from(context));
            if (GlobalActionsDialogLite.this.mResources.getBoolean(R.bool.config_guestUserAllowEphemeralStateChange)) {
                Drawable drawable = context.getDrawable(com.android.systemui.R.drawable.global_focus_indicator_rounded_rectangle);
                GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0 globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0();
                globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0.f$0 = drawable;
                VarHandle.storeStoreFence();
                viewCreate.setOnFocusChangeListener(globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0);
            }
            viewCreate.setAccessibilityDelegate(new AnonymousClass1());
            GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1 globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1 = new GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1(0);
            globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1.f$0 = this;
            globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            viewCreate.setOnClickListener(globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1);
            if (item instanceof LongPressAction) {
                GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda2 globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda2 = new GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda2(0);
                globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda2.f$0 = this;
                globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda2.f$1 = i;
                VarHandle.storeStoreFence();
                viewCreate.setOnLongClickListener(globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda2);
            }
            return viewCreate;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean isEnabled(int i) {
            return getItem(i).isEnabled();
        }

        @Override // com.android.systemui.MultiListLayout.MultiListAdapter
        public final boolean shouldBeSeparated(int i) {
            getItem(i);
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class MyOverflowAdapter extends BaseAdapter {
        public MyOverflowAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return GlobalActionsDialogLite.this.mOverflowItems.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            return GlobalActionsDialogLite.this.mOverflowItems.get(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            Action action = GlobalActionsDialogLite.this.mOverflowItems.get(i);
            if (action == null) {
                RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "No overflow action found at position: ", "GlobalActionsDialogLite");
                return null;
            }
            if (view == null) {
                view = LayoutInflater.from(GlobalActionsDialogLite.this.mContext).inflate(com.android.systemui.R.layout.controls_more_item, viewGroup, false);
            }
            TextView textView = (TextView) view;
            if (action.getMessageResId() != 0) {
                textView.setText(action.getMessageResId());
            } else {
                textView.setText(action.getMessage());
            }
            textView.setTypeface(Typeface.create("variable-label-large-emphasized", 0));
            return textView;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class MyPowerOptionsAdapter extends BaseAdapter {
        public MyPowerOptionsAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return GlobalActionsDialogLite.this.mPowerItems.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            return GlobalActionsDialogLite.this.mPowerItems.get(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            Action action = GlobalActionsDialogLite.this.mPowerItems.get(i);
            if (action == null) {
                RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "No power options action found at position: ", "GlobalActionsDialogLite");
                return null;
            }
            if (view == null) {
                view = LayoutInflater.from(GlobalActionsDialogLite.this.mContext).inflate(com.android.systemui.R.layout.global_actions_power_item, viewGroup, false);
            }
            GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1 globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1 = new GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1(1);
            globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1.f$0 = this;
            globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            view.setOnClickListener(globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1);
            if (action instanceof LongPressAction) {
                GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda2 globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda2 = new GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda2(1);
                globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda2.f$0 = this;
                globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda2.f$1 = i;
                VarHandle.storeStoreFence();
                view.setOnLongClickListener(globalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda2);
            }
            ImageView imageView = (ImageView) view.findViewById(R.id.icon);
            TextView textView = (TextView) view.findViewById(R.id.message);
            textView.setSelected(true);
            textView.setTypeface(Typeface.create("variable-label-large-emphasized", 0));
            imageView.setImageDrawable(action.getIcon(GlobalActionsDialogLite.this.mContext));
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
    /* loaded from: classes6.dex */
    public final class PowerOptionsAction extends SinglePressAction {
        public PowerOptionsAction() {
            super(com.android.systemui.R.drawable.ic_settings_power, R.string.keyguard_accessibility_user_selector);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            ActionsDialogLiteDelegate actionsDialogLiteDelegate = GlobalActionsDialogLite.this.mDelegate;
            if (actionsDialogLiteDelegate != null) {
                Context context = actionsDialogLiteDelegate.mContext;
                MyPowerOptionsAdapter myPowerOptionsAdapter = actionsDialogLiteDelegate.mPowerOptionsAdapter;
                ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(com.android.systemui.R.layout.global_actions_power_dialog, (ViewGroup) null);
                for (int i = 0; i < myPowerOptionsAdapter.getCount(); i++) {
                    viewGroup.addView(myPowerOptionsAdapter.getView(i, null, viewGroup));
                }
                Resources resources = context.getResources();
                Dialog dialog = new Dialog(context);
                dialog.requestWindowFeature(1);
                dialog.setContentView(viewGroup);
                Window window = dialog.getWindow();
                window.setType(2020);
                window.setTitle("");
                window.setBackgroundDrawable(resources.getDrawable(com.android.systemui.R.drawable.control_background, context.getTheme()));
                window.addFlags(131072);
                actionsDialogLiteDelegate.mPowerOptionsDialog = dialog;
                dialog.show();
            }
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    final class RestartAction extends SinglePressAction implements LongPressAction {
        public RestartAction() {
            super(com.android.systemui.R.drawable.ic_global_actions_restart, R.string.keyguard_accessibility_widget);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.LongPressAction
        public final boolean onLongPress() {
            if (ActivityManager.isUserAMonkey()) {
                return false;
            }
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_REBOOT_LONG_PRESS);
            if (globalActionsDialogLite.mUserManager.hasUserRestrictionForUser("no_safe_boot", globalActionsDialogLite.mUserTracker.getUserHandle())) {
                return false;
            }
            globalActionsDialogLite.mWindowManagerFuncs.reboot(true);
            return true;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            if (ActivityManager.isUserAMonkey()) {
                return;
            }
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_REBOOT_PRESS);
            globalActionsDialogLite.mWindowManagerFuncs.reboot(false);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    class ScreenshotAction extends SinglePressAction {
        public ScreenshotAction() {
            super(com.android.systemui.R.drawable.ic_global_actions_screenshot, R.string.keyguard_accessibility_widget_changed);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            AnonymousClass2 anonymousClass2 = GlobalActionsDialogLite.this.mHandler;
            BugReportAction.AnonymousClass1 anonymousClass1 = new BugReportAction.AnonymousClass1(1);
            anonymousClass1.this$1 = this;
            VarHandle.storeStoreFence();
            anonymousClass2.postDelayed(anonymousClass1, r0.mDialogPressDelay);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean shouldShow() {
            return 1 == GlobalActionsDialogLite.this.mContext.getResources().getInteger(R.integer.config_satellite_modem_image_switching_duration_millis);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    class SendFeedbackAction extends SinglePressAction {
        public final ComponentName mReceiver;

        public SendFeedbackAction(ComponentName componentName) {
            super(com.android.systemui.R.drawable.ic_send_feedback, R.string.keyguard_accessibility_slide_area);
            this.mReceiver = componentName;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_FEEDBACK_PRESS);
            globalActionsDialogLite.mBroadcastSender.sendBroadcastAsUser(new Intent(GlobalActionsDialogLite.FEEDBACK_INTENT).addFlags(268435456).setComponent(this.mReceiver), globalActionsDialogLite.mUserTracker.getUserHandle());
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    final class ShutDownAction extends SinglePressAction implements LongPressAction {
        public ShutDownAction() {
            super(com.android.systemui.R.drawable.ic_global_actions_power_off, R.string.keyguard_accessibility_unlock_area_expanded);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.LongPressAction
        public final boolean onLongPress() {
            if (ActivityManager.isUserAMonkey()) {
                return false;
            }
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_SHUTDOWN_LONG_PRESS);
            if (globalActionsDialogLite.mUserManager.hasUserRestrictionForUser("no_safe_boot", globalActionsDialogLite.mUserTracker.getUserHandle())) {
                return false;
            }
            globalActionsDialogLite.mWindowManagerFuncs.reboot(true);
            return true;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            if (ActivityManager.isUserAMonkey()) {
                return;
            }
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_SHUTDOWN_PRESS);
            globalActionsDialogLite.mWindowManagerFuncs.shutdown();
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class SilentModeTriStateAction implements Action, View.OnClickListener {
        public static final int[] ITEM_IDS = {R.id.resolver_empty_state_button, R.id.resolver_empty_state_container, R.id.resolver_empty_state_icon};
        public AudioManager mAudioManager;
        public AnonymousClass2 mHandler;

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final View create(Context context, View view, ViewGroup viewGroup, LayoutInflater layoutInflater) {
            View viewInflate = layoutInflater.inflate(R.layout.input_method_nav_home_handle, viewGroup, false);
            int ringerMode = this.mAudioManager.getRingerMode();
            int i = 0;
            while (i < 3) {
                View viewFindViewById = viewInflate.findViewById(ITEM_IDS[i]);
                viewFindViewById.setSelected(ringerMode == i);
                viewFindViewById.setTag(Integer.valueOf(i));
                viewFindViewById.setOnClickListener(this);
                i++;
            }
            return viewInflate;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final Drawable getIcon(Context context) {
            return null;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public CharSequence getMessage() {
            return null;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public int getMessageResId() {
            return 0;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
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

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    abstract class SinglePressAction implements Action {
        public int mIconResId;
        public int mMessageResId;
        public CharSequence mMessage = null;
        public Drawable mIcon = null;

        @VisibleForTesting
        ImageView mIconView = null;

        public SinglePressAction(int i, int i2) {
            this.mIconResId = i;
            this.mMessageResId = i2;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public View create(Context context, View view, ViewGroup viewGroup, LayoutInflater layoutInflater) {
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            View viewInflate = layoutInflater.inflate(globalActionsDialogLite.getGridItemLayoutResource(), viewGroup, false);
            viewInflate.setId(View.generateViewId());
            this.mIconView = (ImageView) viewInflate.findViewById(R.id.icon);
            TextView textView = (TextView) viewInflate.findViewById(R.id.message);
            textView.setTypeface(Typeface.create("variable-label-large-emphasized", 0));
            textView.setSelected(true);
            this.mIconView.setImageDrawable(getIcon(context));
            this.mIconView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            if (globalActionsDialogLite.mIsTv) {
                this.mIconView.setFocusable(true);
                this.mIconView.setClickable(true);
                this.mIconView.setBackground(globalActionsDialogLite.mContext.getDrawable(com.android.systemui.R.drawable.global_actions_lite_button_background));
                ImageView imageView = this.mIconView;
                GlobalActionsDialogLite$SinglePressAction$$ExternalSyntheticLambda0 globalActionsDialogLite$SinglePressAction$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$SinglePressAction$$ExternalSyntheticLambda0();
                globalActionsDialogLite$SinglePressAction$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                imageView.setOnClickListener(globalActionsDialogLite$SinglePressAction$$ExternalSyntheticLambda0);
                if (globalActionsDialogLite.mItems.get(0) == this) {
                    this.mIconView.requestFocus();
                }
            }
            CharSequence charSequence = this.mMessage;
            if (charSequence != null) {
                textView.setText(charSequence);
                return viewInflate;
            }
            textView.setText(this.mMessageResId);
            return viewInflate;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final Drawable getIcon(Context context) {
            Drawable drawable = this.mIcon;
            return drawable != null ? drawable : context.getDrawable(this.mIconResId);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public CharSequence getMessage() {
            return this.mMessage;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public int getMessageResId() {
            return this.mMessageResId;
        }

        public String getStatus() {
            return null;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean isEnabled() {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    class StandbyAction extends SinglePressAction {
        public StandbyAction() {
            super(R.drawable.jog_tab_left_confirm_green, R.string.keyguard_accessibility_widget_reorder_start);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            AnonymousClass2 anonymousClass2 = GlobalActionsDialogLite.this.mHandler;
            GlobalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0 globalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0(0);
            globalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            anonymousClass2.postDelayed(globalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0, r0.mDialogPressDelay);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    final class SystemUpdateAction extends SinglePressAction {
        public SystemUpdateAction() {
            super(com.android.systemui.R.drawable.ic_system_update, com.android.systemui.R.string.system_update_settings_list_item_title);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
            globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_SYSTEM_UPDATE_PRESS);
            Intent intent = new Intent("android.settings.SYSTEM_UPDATE_SETTINGS");
            intent.addFlags(270532608);
            globalActionsDialogLite.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0);
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean showBeforeProvisioning() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract class ToggleAction implements Action {
        public final int mDisabledIconResId;
        public final int mDisabledStatusMessageResId;
        public final int mEnabledIconResId;
        public final int mEnabledStatusMessageResId;
        public ToggleState mState = ToggleState.Off;

        public ToggleAction(int i, int i2, int i3, int i4) {
            this.mEnabledIconResId = i;
            this.mDisabledIconResId = i2;
            this.mEnabledStatusMessageResId = i3;
            this.mDisabledStatusMessageResId = i4;
        }

        private int getIconResId() {
            ToggleState toggleState = this.mState;
            return (toggleState == ToggleState.On || toggleState == ToggleState.TurningOn) ? this.mEnabledIconResId : this.mDisabledIconResId;
        }

        public void changeStateFromPress(boolean z) {
            this.mState = z ? ToggleState.On : ToggleState.Off;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final View create(Context context, View view, ViewGroup viewGroup, LayoutInflater layoutInflater) {
            View viewInflate = layoutInflater.inflate(com.android.systemui.R.layout.global_actions_grid_item_v2, viewGroup, false);
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            layoutParams.width = -2;
            viewInflate.setLayoutParams(layoutParams);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.icon);
            TextView textView = (TextView) viewInflate.findViewById(R.id.message);
            boolean zIsEnabled = isEnabled();
            if (textView != null) {
                textView.setTypeface(Typeface.create("variable-label-large-emphasized", 0));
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

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final Drawable getIcon(Context context) {
            return context.getDrawable(getIconResId());
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public CharSequence getMessage() {
            return null;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public int getMessageResId() {
            ToggleState toggleState = this.mState;
            return (toggleState == ToggleState.On || toggleState == ToggleState.TurningOn) ? this.mEnabledStatusMessageResId : this.mDisabledStatusMessageResId;
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final boolean isEnabled() {
            return !this.mState.inTransition();
        }

        @Override // com.android.systemui.globalactions.GlobalActionsDialogLite.Action
        public final void onPress() {
            if (this.mState.inTransition()) {
                Log.w("GlobalActionsDialogLite", "shouldn't be able to toggle when in transition");
                return;
            }
            boolean z = this.mState != ToggleState.On;
            onToggle(z);
            changeStateFromPress(z);
        }

        public abstract void onToggle(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    enum ToggleState {
        Off(false),
        TurningOn(true),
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

    /* renamed from: -$$Nest$mchangeAirplaneModeSystemSetting, reason: not valid java name */
    public static void m5778$$Nest$mchangeAirplaneModeSystemSetting(GlobalActionsDialogLite globalActionsDialogLite, boolean z) {
        globalActionsDialogLite.mGlobalSettings.putInt(QsSettingsValueProxy.AIRPLANE_MODE_ON, z ? 1 : 0);
        Intent intent = new Intent("android.intent.action.AIRPLANE_MODE");
        intent.addFlags(536870912);
        intent.putExtra("state", z);
        globalActionsDialogLite.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        if (globalActionsDialogLite.mHasTelephonyCalling) {
            return;
        }
        globalActionsDialogLite.mAirplaneState = z ? ToggleState.On : ToggleState.Off;
    }

    /* renamed from: -$$Nest$mlockProfiles, reason: not valid java name */
    public static void m5780$$Nest$mlockProfiles(GlobalActionsDialogLite globalActionsDialogLite) {
        int userId = globalActionsDialogLite.mUserTracker.getUserId();
        for (int i : globalActionsDialogLite.mUserManager.getEnabledProfileIds(userId)) {
            if (i != userId) {
                globalActionsDialogLite.mTrustManager.setDeviceLockedForUser(i, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11, types: [com.android.systemui.globalactions.GlobalActionsDialogLite$2] */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.database.ContentObserver, com.android.systemui.globalactions.GlobalActionsDialogLite$9] */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.content.BroadcastReceiver, com.android.systemui.globalactions.GlobalActionsDialogLite$7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.database.ContentObserver, com.android.systemui.globalactions.GlobalActionsDialogLite$9] */
    public GlobalActionsDialogLite(Context context, GlobalActions.GlobalActionsManager globalActionsManager, AudioManager audioManager, LockPatternUtils lockPatternUtils, BroadcastDispatcher broadcastDispatcher, TelephonyListenerManager telephonyListenerManager, GlobalSettings globalSettings, SecureSettings secureSettings, VibratorHelper vibratorHelper, Resources resources, ConfigurationController configurationController, ActivityStarter activityStarter, UserTracker userTracker, KeyguardStateController keyguardStateController, UserManager userManager, TrustManager trustManager, IActivityManager iActivityManager, @Nullable TelecomManager telecomManager, MetricsLogger metricsLogger, StatusBarWindowControllerStore statusBarWindowControllerStore, IWindowManager iWindowManager, Executor executor, UiEventLogger uiEventLogger, RingerModeTracker ringerModeTracker, Handler handler, PackageManager packageManager, ShadeController shadeController, UserLogoutInteractor userLogoutInteractor, GlobalActionsInteractor globalActionsInteractor, Lazy lazy, PowerManager powerManager, BroadcastSender broadcastSender, EmergencyAffordanceManager emergencyAffordanceManager, ScreenshotHelper screenshotHelper, ActionsDialogLiteDelegate.Factory factory) throws Resources.NotFoundException {
        final int i = 0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnUserSwitched = anonymousClass1;
        ?? r7 = new BroadcastReceiver() { // from class: com.android.systemui.globalactions.GlobalActionsDialogLite.7
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action) || "android.intent.action.SCREEN_OFF".equals(action)) {
                    String stringExtra = intent.getStringExtra("reason");
                    if ("globalactions".equals(stringExtra)) {
                        return;
                    }
                    AnonymousClass2 anonymousClass2 = GlobalActionsDialogLite.this.mHandler;
                    anonymousClass2.sendMessage(anonymousClass2.obtainMessage(0, 1, 0, stringExtra));
                    return;
                }
                if (!"android.intent.action.EMERGENCY_CALLBACK_MODE_CHANGED".equals(action) || intent.getBooleanExtra("android.telephony.extra.PHONE_IN_ECM_STATE", false)) {
                    return;
                }
                GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
                if (globalActionsDialogLite.mIsWaitingForEcmExit) {
                    globalActionsDialogLite.mIsWaitingForEcmExit = false;
                    GlobalActionsDialogLite.m5778$$Nest$mchangeAirplaneModeSystemSetting(globalActionsDialogLite, true);
                }
            }
        };
        this.mBroadcastReceiver = r7;
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        anonymousClass8.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPhoneStateListener = anonymousClass8;
        ?? r9 = new ContentObserver(this, this.mMainHandler) { // from class: com.android.systemui.globalactions.GlobalActionsDialogLite.9
            public final /* synthetic */ GlobalActionsDialogLite this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) throws Resources.NotFoundException {
                switch (i) {
                    case 0:
                        GlobalActionsDialogLite globalActionsDialogLite = this.this$0;
                        Intent intent = GlobalActionsDialogLite.FEEDBACK_INTENT;
                        globalActionsDialogLite.onAirplaneModeChanged();
                        break;
                    default:
                        GlobalActionsDialogLite globalActionsDialogLite2 = this.this$0;
                        Intent intent2 = GlobalActionsDialogLite.FEEDBACK_INTENT;
                        globalActionsDialogLite2.mGlobalActionDialogTimeout = globalActionsDialogLite2.mGlobalSettings.getInt("global_actions_timeout_ms", globalActionsDialogLite2.mContext.getResources().getInteger(R.integer.config_maxUiWidth));
                        break;
                }
            }
        };
        this.mAirplaneModeObserver = r9;
        final int i2 = 1;
        ?? r6 = new ContentObserver(this, this.mMainHandler) { // from class: com.android.systemui.globalactions.GlobalActionsDialogLite.9
            public final /* synthetic */ GlobalActionsDialogLite this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) throws Resources.NotFoundException {
                switch (i2) {
                    case 0:
                        GlobalActionsDialogLite globalActionsDialogLite = this.this$0;
                        Intent intent = GlobalActionsDialogLite.FEEDBACK_INTENT;
                        globalActionsDialogLite.onAirplaneModeChanged();
                        break;
                    default:
                        GlobalActionsDialogLite globalActionsDialogLite2 = this.this$0;
                        Intent intent2 = GlobalActionsDialogLite.FEEDBACK_INTENT;
                        globalActionsDialogLite2.mGlobalActionDialogTimeout = globalActionsDialogLite2.mGlobalSettings.getInt("global_actions_timeout_ms", globalActionsDialogLite2.mContext.getResources().getInteger(R.integer.config_maxUiWidth));
                        break;
                }
            }
        };
        this.mGlobalActionsTimeoutObserver = r6;
        this.mContext = context;
        this.mWindowManagerFuncs = globalActionsManager;
        this.mAudioManager = audioManager;
        this.mLockPatternUtils = lockPatternUtils;
        this.mTelephonyListenerManager = telephonyListenerManager;
        this.mKeyguardStateController = keyguardStateController;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mBroadcastSender = broadcastSender;
        this.mGlobalSettings = globalSettings;
        this.mSecureSettings = secureSettings;
        this.mResources = resources;
        this.mConfigurationController = configurationController;
        this.mActivityStarter = activityStarter;
        this.mUserTracker = userTracker;
        this.mUserManager = userManager;
        this.mTrustManager = trustManager;
        this.mIActivityManager = iActivityManager;
        this.mTelecomManager = telecomManager;
        this.mMetricsLogger = metricsLogger;
        this.mUiEventLogger = uiEventLogger;
        this.mStatusBarWindowControllerStore = statusBarWindowControllerStore;
        this.mIWindowManager = iWindowManager;
        this.mBackgroundExecutor = executor;
        this.mRingerModeTracker = ringerModeTracker;
        this.mMainHandler = handler;
        this.mSmallestScreenWidthDp = resources.getConfiguration().smallestScreenWidthDp;
        this.mOrientation = resources.getConfiguration().orientation;
        this.mShadeController = shadeController;
        this.mLogoutInteractor = userLogoutInteractor;
        this.mInteractor = globalActionsInteractor;
        this.mDisplayWindowPropertiesRepositoryLazy = lazy;
        this.mPowerManager = powerManager;
        this.mPackageManager = packageManager;
        this.mDelegateFactory = factory;
        resources.getBoolean(com.android.systemui.R.bool.config_translucentStandalonePowerMenu);
        this.mHandler = new Handler(handler.getLooper()) { // from class: com.android.systemui.globalactions.GlobalActionsDialogLite.2
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                SystemUIDialog systemUIDialog;
                int i3 = message.what;
                GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
                if (i3 != 0) {
                    if (i3 == 1) {
                        Intent intent = GlobalActionsDialogLite.FEEDBACK_INTENT;
                        globalActionsDialogLite.refreshSilentMode();
                        globalActionsDialogLite.mAdapter.notifyDataSetChanged();
                        return;
                    } else if (i3 != 2) {
                        return;
                    } else {
                        globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_CLOSE_TIMEOUT);
                    }
                }
                if (globalActionsDialogLite.mDelegate != null) {
                    if ("dream".equals(message.obj) && (systemUIDialog = globalActionsDialogLite.mDelegate.mCurrentDialog) != null) {
                        systemUIDialog.hide();
                    }
                    int i4 = message.arg1;
                    ActionsDialogLiteDelegate actionsDialogLiteDelegate = globalActionsDialogLite.mDelegate;
                    if (i4 == 1) {
                        actionsDialogLiteDelegate.dismissWithoutAnimation();
                    } else {
                        actionsDialogLiteDelegate.dismiss();
                    }
                    globalActionsDialogLite.mDelegate = null;
                }
                CountDownLatch countDownLatch = globalActionsDialogLite.mDismissLatchForTesting;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    globalActionsDialogLite.mDismissLatchForTesting = null;
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.EMERGENCY_CALLBACK_MODE_CHANGED");
        broadcastDispatcher.registerReceiver(r7, intentFilter);
        this.mHasTelephonyCalling = packageManager.hasSystemFeature("android.hardware.telephony.calling");
        this.mIsTv = packageManager.hasSystemFeature("android.software.leanback");
        updateFeedbackReceiverState();
        telephonyListenerManager.mTelephonyCallback.mServiceStateListeners.add(anonymousClass8);
        telephonyListenerManager.updateListening();
        Uri uriFor = globalSettings.getUriFor(QsSettingsValueProxy.AIRPLANE_MODE_ON);
        GlobalActionsDialogLite$$ExternalSyntheticLambda4 globalActionsDialogLite$$ExternalSyntheticLambda4 = new GlobalActionsDialogLite$$ExternalSyntheticLambda4(3);
        globalActionsDialogLite$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        globalSettings.registerContentObserverAsync(uriFor, true, (ContentObserver) r9, (Runnable) globalActionsDialogLite$$ExternalSyntheticLambda4);
        globalSettings.registerContentObserverAsync(globalSettings.getUriFor("global_actions_timeout_ms"), true, (ContentObserver) r6);
        this.mHasVibrator = vibratorHelper.hasVibrator();
        boolean z = resources.getBoolean(17892058);
        this.mShowSilentToggle = !z;
        if (!z) {
            LiveData ringerMode = ringerModeTracker.getRingerMode();
            GlobalActionsDialogLite$$ExternalSyntheticLambda3 globalActionsDialogLite$$ExternalSyntheticLambda3 = new GlobalActionsDialogLite$$ExternalSyntheticLambda3();
            globalActionsDialogLite$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            ringerMode.observe(this, globalActionsDialogLite$$ExternalSyntheticLambda3);
        }
        this.mEmergencyAffordanceManager = emergencyAffordanceManager;
        this.mScreenshotHelper = screenshotHelper;
        configurationController.addCallback(this);
    }

    private Action getAssistAction() {
        return new AnonymousClass3(this, 1);
    }

    private String[] getDefaultActions() {
        return this.mResources.getStringArray(R.array.config_minimumBrightnessCurveLux);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getGridItemLayoutResource() {
        return com.android.systemui.R.layout.global_actions_grid_item_lite;
    }

    private int getMaxShownPowerItems() throws Resources.NotFoundException {
        return this.mResources.getInteger(com.android.systemui.R.integer.power_menu_lite_max_rows) * this.mResources.getInteger(com.android.systemui.R.integer.power_menu_lite_max_columns);
    }

    private Action getSettingsAction() {
        return new AnonymousClass3(this, 0);
    }

    private Action getVoiceAssistAction() {
        return new AnonymousClass3(this, 2);
    }

    public final void addIfShouldShowAction(List list, Action action) {
        if ((this.mDeviceProvisioned || action.showBeforeProvisioning()) ? action.shouldShow() : false) {
            list.add(action);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0186, code lost:
    
        r13 = r2;
     */
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void createActionItems() {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.globalactions.GlobalActionsDialogLite.createActionItems():void");
    }

    public final SystemUIDialog createDialog(int i) {
        Context context;
        try {
            context = ((DisplayWindowPropertiesRepository) this.mDisplayWindowPropertiesRepositoryLazy.get()).get(i, FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT).getContext();
        } catch (Exception unused) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Couldn't get context for displayId=", "GlobalActionsDialogLite");
            context = this.mContext;
        }
        Context context2 = context;
        createActionItems();
        this.mAdapter = new MyAdapter();
        this.mOverflowAdapter = new MyOverflowAdapter();
        MyPowerOptionsAdapter myPowerOptionsAdapter = new MyPowerOptionsAdapter();
        this.mPowerAdapter = myPowerOptionsAdapter;
        ActionsDialogLiteDelegate.Factory factory = this.mDelegateFactory;
        MyAdapter myAdapter = this.mAdapter;
        MyOverflowAdapter myOverflowAdapter = this.mOverflowAdapter;
        StatusBarWindowController statusBarWindowController = (StatusBarWindowController) this.mStatusBarWindowControllerStore.forDisplay(context2.getDisplayId());
        GlobalActionsDialogLite$$ExternalSyntheticLambda4 globalActionsDialogLite$$ExternalSyntheticLambda4 = new GlobalActionsDialogLite$$ExternalSyntheticLambda4(1);
        globalActionsDialogLite$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        GlobalActionsDialogLite$$ExternalSyntheticLambda4 globalActionsDialogLite$$ExternalSyntheticLambda42 = new GlobalActionsDialogLite$$ExternalSyntheticLambda4(2);
        globalActionsDialogLite$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        ActionsDialogLiteDelegate actionsDialogLiteDelegateCreate = factory.create(context2, myAdapter, myOverflowAdapter, myPowerOptionsAdapter, statusBarWindowController, false, globalActionsDialogLite$$ExternalSyntheticLambda4, globalActionsDialogLite$$ExternalSyntheticLambda42);
        this.mDelegate = actionsDialogLiteDelegateCreate;
        SystemUIDialog systemUIDialogCreate = actionsDialogLiteDelegateCreate.mSystemUIDialogFactory.create(actionsDialogLiteDelegateCreate, actionsDialogLiteDelegateCreate.mContext, com.android.systemui.R.style.Theme_SystemUI_Dialog_GlobalActionsLite, false, true);
        actionsDialogLiteDelegateCreate.mCurrentDialog = systemUIDialogCreate;
        systemUIDialogCreate.setOnDismissListener(this);
        systemUIDialogCreate.setOnShowListener(this);
        return systemUIDialogCreate;
    }

    @VisibleForTesting
    public ActionsDialogLiteDelegate createDialogDelegate() {
        createDialog(this.mContext.getDisplayId());
        return this.mDelegate;
    }

    public final void destroy() {
        this.mBroadcastDispatcher.unregisterReceiver(this.mBroadcastReceiver);
        TelephonyListenerManager telephonyListenerManager = this.mTelephonyListenerManager;
        telephonyListenerManager.mTelephonyCallback.mServiceStateListeners.remove(this.mPhoneStateListener);
        telephonyListenerManager.updateListening();
        this.mGlobalSettings.unregisterContentObserverAsync(this.mAirplaneModeObserver);
        this.mGlobalSettings.unregisterContentObserverAsync(this.mGlobalActionsTimeoutObserver);
        this.mConfigurationController.removeCallback(this);
        if (!this.mShowSilentToggle) {
            return;
        }
        LiveData ringerMode = this.mRingerModeTracker.getRingerMode();
        ringerMode.getClass();
        LiveData.assertMainThread("removeObservers");
        Iterator it = ringerMode.mObservers.iterator();
        while (true) {
            SafeIterableMap.AscendingIterator ascendingIterator = (SafeIterableMap.AscendingIterator) it;
            if (!ascendingIterator.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) ascendingIterator.next();
            if (((LiveData.ObserverWrapper) entry.getValue()).isAttachedTo(this)) {
                ringerMode.removeObserver((Observer) entry.getKey());
            }
        }
    }

    @Override // com.android.systemui.plugins.GlobalActionsPanelPlugin.Callbacks
    public final void dismissGlobalActionsMenu() {
        removeMessages(0);
        sendEmptyMessage(0);
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.mLifecycle;
    }

    public final void onAirplaneModeChanged() {
        if (this.mHasTelephonyCalling || this.mAirplaneModeOn == null) {
            return;
        }
        ToggleState toggleState = this.mGlobalSettings.getInt(QsSettingsValueProxy.AIRPLANE_MODE_ON, 0) == 1 ? ToggleState.On : ToggleState.Off;
        this.mAirplaneState = toggleState;
        this.mAirplaneModeOn.mState = toggleState;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        SystemUIDialog systemUIDialog;
        ActionsDialogLiteDelegate actionsDialogLiteDelegate = this.mDelegate;
        if (actionsDialogLiteDelegate == null || (systemUIDialog = actionsDialogLiteDelegate.mCurrentDialog) == null || !systemUIDialog.isShowing()) {
            return;
        }
        int i = configuration.smallestScreenWidthDp;
        if (i == this.mSmallestScreenWidthDp && configuration.orientation == this.mOrientation) {
            return;
        }
        this.mSmallestScreenWidthDp = i;
        this.mOrientation = configuration.orientation;
        this.mDelegate.refreshDialog();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ActionsDialogLiteDelegate actionsDialogLiteDelegate = this.mDelegate;
        if (actionsDialogLiteDelegate != null && actionsDialogLiteDelegate.mCurrentDialog == dialogInterface) {
            this.mDelegate = null;
        }
        CountDownLatch countDownLatch = this.mDismissLatchForTesting;
        if (countDownLatch != null) {
            countDownLatch.countDown();
            this.mDismissLatchForTesting = null;
        }
        this.mUiEventLogger.log(GlobalActionsEvent.GA_POWER_MENU_CLOSE);
        this.mWindowManagerFuncs.onGlobalActionsHidden();
        this.mLifecycle.setCurrentState(Lifecycle.State.CREATED);
        this.mInteractor.onDismissed();
        this.mUserTracker.removeCallback(this.mOnUserSwitched);
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        this.mMetricsLogger.visible(1568);
        this.mUiEventLogger.log(GlobalActionsEvent.GA_POWER_MENU_OPEN);
        this.mInteractor.onShown();
    }

    public final void refreshSilentMode() {
        if (this.mHasVibrator) {
            return;
        }
        Integer num = (Integer) this.mRingerModeTracker.getRingerMode().getValue();
        boolean z = (num == null || num.intValue() == 2) ? false : true;
        ((ToggleAction) this.mSilentModeAction).mState = z ? ToggleState.On : ToggleState.Off;
    }

    @VisibleForTesting
    public void setDismissLatchForTesting(CountDownLatch countDownLatch) {
        this.mDismissLatchForTesting = countDownLatch;
    }

    @VisibleForTesting
    public void setZeroDialogPressDelayForTesting() {
        this.mDialogPressDelay = 0;
    }

    public final void showOrHideDialog(Expandable expandable, int i) throws Resources.NotFoundException {
        SystemUIDialog systemUIDialog;
        int i2 = 1;
        this.mDeviceProvisioned = true;
        ActionsDialogLiteDelegate actionsDialogLiteDelegate = this.mDelegate;
        if (actionsDialogLiteDelegate != null && (systemUIDialog = actionsDialogLiteDelegate.mCurrentDialog) != null && systemUIDialog.isShowing()) {
            this.mWindowManagerFuncs.onGlobalActionsShown();
            this.mDelegate.dismiss();
            this.mDelegate = null;
            CountDownLatch countDownLatch = this.mDismissLatchForTesting;
            if (countDownLatch != null) {
                countDownLatch.countDown();
                this.mDismissLatchForTesting = null;
                return;
            }
            return;
        }
        SystemUIDialog systemUIDialogCreateDialog = createDialog(i);
        refreshSilentMode();
        this.mAirplaneModeOn.mState = this.mAirplaneState;
        this.mAdapter.notifyDataSetChanged();
        this.mLifecycle.setCurrentState(Lifecycle.State.RESUMED);
        WindowManager.LayoutParams attributes = systemUIDialogCreateDialog.getWindow().getAttributes();
        attributes.setTitle("GlobalActionsDialogLite");
        attributes.layoutInDisplayCutoutMode = 3;
        systemUIDialogCreateDialog.getWindow().setAttributes(attributes);
        systemUIDialogCreateDialog.getWindow().addFlags(131072);
        this.mUserTracker.addCallback(this.mOnUserSwitched, this.mBackgroundExecutor);
        ActionsDialogLiteDelegate actionsDialogLiteDelegate2 = this.mDelegate;
        if (actionsDialogLiteDelegate2.mCurrentDialog != null) {
            DialogTransitionAnimator.Controller controllerDialogTransitionController = expandable != null ? expandable.dialogTransitionController(new DialogCuj(58, "global_actions")) : null;
            if (controllerDialogTransitionController != null) {
                TransitionAnimator.Companion.getClass();
                actionsDialogLiteDelegate2.mDialogTransitionAnimator.show(actionsDialogLiteDelegate2.mCurrentDialog, controllerDialogTransitionController);
            } else {
                actionsDialogLiteDelegate2.mCurrentDialog.show();
            }
            actionsDialogLiteDelegate2.mTopUiController.setRequestTopUi(true, "GlobalActionsDialogLite");
            if (actionsDialogLiteDelegate2.mCurrentDialog.getWindow().getAttributes().windowAnimations == 0) {
                actionsDialogLiteDelegate2.startAnimation(actionsDialogLiteDelegate2.mCurrentDialog, true, null);
                SystemUIDialog systemUIDialog2 = actionsDialogLiteDelegate2.mCurrentDialog;
                GlobalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0 globalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0(i2);
                globalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0.f$0 = actionsDialogLiteDelegate2;
                VarHandle.storeStoreFence();
                systemUIDialog2.setDismissOverride(globalActionsDialogLite$LogoutAction$$ExternalSyntheticLambda0);
            }
        }
        this.mWindowManagerFuncs.onGlobalActionsShown();
        int i3 = this.mGlobalActionDialogTimeout;
        if (i3 > 0) {
            removeMessages(2);
            sendEmptyMessageDelayed(2, i3);
        }
    }

    public final void updateFeedbackReceiverState() {
        if (Arrays.asList(getDefaultActions()).contains(GLOBAL_ACTION_KEY_FEEDBACK)) {
            Executor executor = this.mBackgroundExecutor;
            GlobalActionsDialogLite$$ExternalSyntheticLambda4 globalActionsDialogLite$$ExternalSyntheticLambda4 = new GlobalActionsDialogLite$$ExternalSyntheticLambda4(0);
            globalActionsDialogLite$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(globalActionsDialogLite$$ExternalSyntheticLambda4);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.globalactions.GlobalActionsDialogLite$1, reason: invalid class name */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ GlobalActionsDialogLite this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onBeforeUserSwitching(int i) {
            GlobalActionsDialogLite globalActionsDialogLite = this.this$0;
            globalActionsDialogLite.mHandler.removeMessages(0);
            globalActionsDialogLite.mHandler.sendEmptyMessage(0);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            GlobalActionsDialogLite globalActionsDialogLite = this.this$0;
            Intent intent = GlobalActionsDialogLite.FEEDBACK_INTENT;
            globalActionsDialogLite.updateFeedbackReceiverState();
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }
    }
}
