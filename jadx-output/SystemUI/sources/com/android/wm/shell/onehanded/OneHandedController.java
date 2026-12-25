package com.android.wm.shell.onehanded;

import android.annotation.SuppressLint;
import android.app.OplusActivityTaskManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.Slog;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TaskStackListenerCallback;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.onehanded.IOneHanded;
import com.android.wm.shell.shared.annotations.ExternalThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import com.oplus.app.IOplusSplitScreenObserver;
import com.oplus.app.OplusAppInfo;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.onehanded.OneHandedHelper;
import com.oplus.splitscreen.OplusSplitScreenManager;
import com.oplus.splitscreen.SplitToggleHelper;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OneHandedController implements RemoteCallable<OneHandedController>, DisplayChangeController.OnDisplayChangingListener, ConfigurationChangeListener, KeyguardChangeListener, UserChangeListener {
    private static final int DISPLAY_AREA_READY_RETRY_MS = 10;
    private static final String EVENT_SPLIT_SCREEN_MINIMIZED_CHANGED = "splitScreenModeChange";
    private static final boolean IS_FOLD_DEVICE = OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.fold");
    private static final String KEY_IS_IN_SPLIT_SCREEN_MODE = "isInSplitScreenMode";
    private static final String ONE_HANDED_MODE_OFFSET_PERCENTAGE = "persist.debug.one_handed_offset_percentage";
    public static final String SUPPORT_ONE_HANDED_MODE = "ro.support_one_handed_mode";
    private static final int SYSTEM_FOLDING_MODE_CLOSE = 0;
    private static final String SYSTEM_FOLDING_MODE_KEYS = "oplus_system_folding_mode";
    private static final String TAG = "OneHandedController";
    private final AccessibilityManager mAccessibilityManager;
    private AccessibilityManager.AccessibilityStateChangeListener mAccessibilityStateChangeListener;
    private final ContentObserver mActivatedObserver;
    private Configuration mConfig;
    private Context mContext;
    private OneHandedDisplayAreaOrganizer mDisplayAreaOrganizer;
    private final DisplayController mDisplayController;
    private final DisplayController.OnDisplaysChangedListener mDisplaysChangedListener;
    private final ContentObserver mEnabledObserver;
    private OneHandedEventCallback mEventCallback;
    private boolean mIsInSplitScreenMode;
    private boolean mIsOneHandedEnabled;
    private boolean mIsShortcutEnabled;
    private boolean mIsSwipeToNotificationEnabled;
    private boolean mKeyguardShowing;
    private boolean mLockedDisabled;
    private final ShellExecutor mMainExecutor;
    private final Handler mMainHandler;
    private float mOffSetFraction;
    private final OneHandedAccessibilityUtil mOneHandedAccessibilityUtil;
    private final OneHandedSettingsUtil mOneHandedSettingsUtil;
    private OneHandedUiEventLogger mOneHandedUiEventLogger;
    private final ShellCommandHandler mShellCommandHandler;
    private final ShellController mShellController;
    private final ContentObserver mShortcutEnabledObserver;
    private final OneHandedState mState;
    private final ContentObserver mSwipeToNotificationEnabledObserver;
    private boolean mTaskChangeToExit;
    private final TaskStackListenerImpl mTaskStackListener;
    private final TaskStackListenerCallback mTaskStackListenerCallback;
    private final OneHandedTimeoutHandler mTimeoutHandler;
    private final OneHandedTouchHandler mTouchHandler;
    private final OneHandedTransitionCallback mTransitionCallBack;
    private final OneHandedTutorialHandler mTutorialHandler;
    private int mUserId;
    private final OneHandedImpl mImpl = new OneHandedImpl(this, 0);
    private int mRetryCount = 0;
    private final DeviceStateManager.DeviceStateCallback mDeviceStateCallback = new DeviceStateManager.DeviceStateCallback() { // from class: com.android.wm.shell.onehanded.OneHandedController.1
        public void onDeviceStateChanged(DeviceState deviceState) {
            if (OneHandedController.this.mState.getState() == 0 || !OneHandedController.this.mDisplayAreaOrganizer.isReady()) {
                return;
            }
            Slog.d(OneHandedController.TAG, "stop One Handed when device state changed");
            OneHandedController.this.lambda$updateOneHandedEnabled$3();
            OneHandedController.this.mDisplayAreaOrganizer.resetWindowsOffset();
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class IOneHandedImpl extends IOneHanded.Stub implements ExternalInterfaceBinder {
        private OneHandedController mController;

        public IOneHandedImpl(OneHandedController oneHandedController) {
            this.mController = oneHandedController;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$startOneHanded$0(OneHandedController oneHandedController) {
            Slog.d(OneHandedController.TAG, "startOneHanded success From Remote " + Debug.getCallers(10));
            oneHandedController.startOneHanded();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$stopOneHanded$1(OneHandedController oneHandedController) {
            oneHandedController.lambda$updateOneHandedEnabled$3();
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public void invalidate() {
            this.mController = null;
        }

        @Override // com.android.wm.shell.onehanded.IOneHanded
        public void startOneHanded() {
            executeRemoteCallWithTaskPermission(this.mController, "startOneHanded", new OneHandedController$IOneHandedImpl$$ExternalSyntheticLambda0(0));
        }

        @Override // com.android.wm.shell.onehanded.IOneHanded
        public void stopOneHanded() {
            executeRemoteCallWithTaskPermission(this.mController, "stopOneHanded", new OneHandedController$IOneHandedImpl$$ExternalSyntheticLambda0(1));
        }
    }

    public OneHandedController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, DisplayController displayController, OneHandedDisplayAreaOrganizer oneHandedDisplayAreaOrganizer, OneHandedTouchHandler oneHandedTouchHandler, OneHandedTutorialHandler oneHandedTutorialHandler, OneHandedSettingsUtil oneHandedSettingsUtil, OneHandedAccessibilityUtil oneHandedAccessibilityUtil, OneHandedTimeoutHandler oneHandedTimeoutHandler, OneHandedState oneHandedState, OneHandedUiEventLogger oneHandedUiEventLogger, TaskStackListenerImpl taskStackListenerImpl, ShellExecutor shellExecutor, Handler handler) {
        DisplayController.OnDisplaysChangedListener onDisplaysChangedListener = new DisplayController.OnDisplaysChangedListener() { // from class: com.android.wm.shell.onehanded.OneHandedController.2
            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onDisplayAdded(int i) {
                if (i == 0 && OneHandedController.this.isInitialized()) {
                    OneHandedController.this.updateDisplayLayout(i);
                }
            }

            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onDisplayConfigurationChanged(int i, Configuration configuration) {
                if (i == 0 && OneHandedController.this.isInitialized()) {
                    OneHandedController.this.updateDisplayLayout(i);
                }
            }
        };
        this.mDisplaysChangedListener = onDisplaysChangedListener;
        this.mAccessibilityStateChangeListener = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: com.android.wm.shell.onehanded.OneHandedController.3
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public void onAccessibilityStateChanged(boolean z) {
                if (OneHandedController.this.isInitialized()) {
                    OneHandedController oneHandedController = OneHandedController.this;
                    if (!z) {
                        oneHandedController.mTimeoutHandler.setTimeout(OneHandedController.this.mOneHandedSettingsUtil.getSettingsOneHandedModeTimeout(OneHandedController.this.mContext.getContentResolver(), OneHandedController.this.mUserId));
                        return;
                    }
                    OneHandedController.this.mTimeoutHandler.setTimeout(OneHandedController.this.mAccessibilityManager.getRecommendedTimeoutMillis(oneHandedController.mOneHandedSettingsUtil.getSettingsOneHandedModeTimeout(OneHandedController.this.mContext.getContentResolver(), OneHandedController.this.mUserId) * 1000, 4) / 1000);
                }
            }
        };
        this.mTransitionCallBack = new OneHandedTransitionCallback() { // from class: com.android.wm.shell.onehanded.OneHandedController.4
            @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
            public void onStartFinished(Rect rect) {
                OneHandedController.this.mState.setState(2);
                OneHandedController.this.notifyShortcutStateChanged(2);
            }

            @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
            public void onStopFinished(Rect rect) {
                OneHandedController.this.mState.setState(0);
                OneHandedController.this.notifyShortcutStateChanged(0);
            }
        };
        this.mTaskStackListenerCallback = new TaskStackListenerCallback() { // from class: com.android.wm.shell.onehanded.OneHandedController.5
            @Override // com.android.wm.shell.common.TaskStackListenerCallback
            public void onTaskCreated(int i, ComponentName componentName) {
                OneHandedController.this.stopOneHanded(5);
            }

            @Override // com.android.wm.shell.common.TaskStackListenerCallback
            public void onTaskMovedToFront(int i) {
                if (OneHandedController.this.mState.getState() == 2) {
                    if (OneHandedController.this.isInZoomMode(i)) {
                        KeyguardService$$ExternalSyntheticOutline0.m(i, "onTaskMovedToFront() skip stop onehande for zoom window with task Id = ", OneHandedController.TAG);
                        return;
                    } else if (OneHandedController.this.mIsInSplitScreenMode) {
                        KeyguardService$$ExternalSyntheticOutline0.m(i, "onTaskMovedToFront() skip stop onehande for split window with task Id = ", OneHandedController.TAG);
                        return;
                    }
                }
                OneHandedController.this.stopOneHanded(5);
            }
        };
        this.mContext = context;
        this.mShellCommandHandler = shellCommandHandler;
        this.mShellController = shellController;
        this.mOneHandedSettingsUtil = oneHandedSettingsUtil;
        this.mOneHandedAccessibilityUtil = oneHandedAccessibilityUtil;
        this.mDisplayAreaOrganizer = oneHandedDisplayAreaOrganizer;
        this.mDisplayController = displayController;
        this.mTouchHandler = oneHandedTouchHandler;
        this.mState = oneHandedState;
        this.mTutorialHandler = oneHandedTutorialHandler;
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mOneHandedUiEventLogger = oneHandedUiEventLogger;
        this.mTaskStackListener = taskStackListenerImpl;
        this.mAccessibilityManager = AccessibilityManager.getInstance(context);
        SystemProperties.getInt(ONE_HANDED_MODE_OFFSET_PERCENTAGE, Math.round(context.getResources().getFraction(R.fraction.config_one_handed_offset, 1, 1) * 100.0f));
        this.mUserId = UserHandle.myUserId();
        displayController.addDisplayWindowListener(onDisplaysChangedListener);
        this.mDisplayAreaOrganizer.setUserId(this.mUserId);
        this.mOffSetFraction = 0.5f;
        this.mConfig = new Configuration(this.mContext.getResources().getConfiguration());
        this.mIsOneHandedEnabled = oneHandedSettingsUtil.getSettingsOneHandedModeEnabled(context.getContentResolver(), this.mUserId);
        this.mIsSwipeToNotificationEnabled = oneHandedSettingsUtil.getSettingsSwipeToNotificationEnabled(context.getContentResolver(), this.mUserId);
        this.mTimeoutHandler = oneHandedTimeoutHandler;
        OneHandedController$$ExternalSyntheticLambda2 oneHandedController$$ExternalSyntheticLambda2 = new OneHandedController$$ExternalSyntheticLambda2(5);
        oneHandedController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mActivatedObserver = getObserver(oneHandedController$$ExternalSyntheticLambda2);
        OneHandedController$$ExternalSyntheticLambda2 oneHandedController$$ExternalSyntheticLambda22 = new OneHandedController$$ExternalSyntheticLambda2(6);
        oneHandedController$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.mEnabledObserver = getObserver(oneHandedController$$ExternalSyntheticLambda22);
        OneHandedController$$ExternalSyntheticLambda2 oneHandedController$$ExternalSyntheticLambda23 = new OneHandedController$$ExternalSyntheticLambda2(7);
        oneHandedController$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSwipeToNotificationEnabledObserver = getObserver(oneHandedController$$ExternalSyntheticLambda23);
        OneHandedController$$ExternalSyntheticLambda2 oneHandedController$$ExternalSyntheticLambda24 = new OneHandedController$$ExternalSyntheticLambda2(1);
        oneHandedController$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        this.mShortcutEnabledObserver = getObserver(oneHandedController$$ExternalSyntheticLambda24);
        OneHandedController$$ExternalSyntheticLambda2 oneHandedController$$ExternalSyntheticLambda25 = new OneHandedController$$ExternalSyntheticLambda2(2);
        oneHandedController$$ExternalSyntheticLambda25.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(oneHandedController$$ExternalSyntheticLambda25, this);
    }

    public static OneHandedController create(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, WindowManager windowManager, DisplayController displayController, DisplayLayout displayLayout, TaskStackListenerImpl taskStackListenerImpl, InteractionJankMonitor interactionJankMonitor, UiEventLogger uiEventLogger, ShellExecutor shellExecutor, @ShellMainThread Handler handler) {
        OneHandedSettingsUtil oneHandedSettingsUtil = new OneHandedSettingsUtil();
        OneHandedAccessibilityUtil oneHandedAccessibilityUtil = new OneHandedAccessibilityUtil(context);
        OneHandedTimeoutHandler oneHandedTimeoutHandler = new OneHandedTimeoutHandler(shellExecutor);
        OneHandedState oneHandedState = new OneHandedState();
        OneHandedTutorialHandler oneHandedTutorialHandler = new OneHandedTutorialHandler(context, oneHandedSettingsUtil, windowManager, new BackgroundWindowManager(context));
        OneHandedAnimationController oneHandedAnimationController = new OneHandedAnimationController(context);
        OneHandedController oneHandedController = new OneHandedController(context, shellInit, shellCommandHandler, shellController, displayController, new OneHandedDisplayAreaOrganizer(context, displayLayout, oneHandedSettingsUtil, oneHandedAnimationController, oneHandedTutorialHandler, interactionJankMonitor, shellExecutor, handler), new OneHandedTouchHandler(oneHandedTimeoutHandler, shellExecutor), oneHandedTutorialHandler, oneHandedSettingsUtil, oneHandedAccessibilityUtil, oneHandedTimeoutHandler, oneHandedState, new OneHandedUiEventLogger(uiEventLogger), taskStackListenerImpl, shellExecutor, handler);
        OneHandedHelper.getInstance().init(oneHandedController, shellExecutor, handler, windowManager);
        oneHandedController.registerStateCallback();
        return oneHandedController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ExternalInterfaceBinder createExternalInterface() {
        return new IOneHandedImpl(this);
    }

    private ContentObserver getObserver(final Runnable runnable) {
        return new ContentObserver(this, this.mMainHandler) { // from class: com.android.wm.shell.onehanded.OneHandedController.6
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                runnable.run();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isInZoomMode(int i) {
        List allTopAppInfos;
        OplusActivityTaskManager oplusActivityTaskManager = OplusActivityTaskManager.getInstance();
        if (oplusActivityTaskManager == null) {
            Slog.e(TAG, "atms init fail");
            return false;
        }
        try {
            allTopAppInfos = oplusActivityTaskManager.getAllTopAppInfos();
        } catch (RemoteException e) {
            e.printStackTrace();
            allTopAppInfos = null;
        }
        if (allTopAppInfos == null) {
            Slog.e(TAG, "topAppInfos is null!");
            return false;
        }
        for (int i2 = 0; i2 < allTopAppInfos.size(); i2++) {
            if (((OplusAppInfo) allTopAppInfos.get(i2)).taskId == i && ((OplusAppInfo) allTopAppInfos.get(i2)).windowingMode == 100) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isInitialized() {
        if (this.mDisplayAreaOrganizer != null && this.mDisplayController != null && this.mOneHandedSettingsUtil != null) {
            return true;
        }
        Slog.w(TAG, "Components may not initialized yet!");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyExpandNotification$1() {
        this.mEventCallback.notifyExpandNotification();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupCallback$0() {
        stopOneHanded(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupTimeoutListener$2(int i) {
        stopOneHanded(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        OneHandedController$$ExternalSyntheticLambda4 oneHandedController$$ExternalSyntheticLambda4 = new OneHandedController$$ExternalSyntheticLambda4();
        oneHandedController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(oneHandedController$$ExternalSyntheticLambda4, this);
        this.mDisplayController.addDisplayWindowListener(this.mDisplaysChangedListener);
        this.mDisplayController.addDisplayChangingController(this);
        setupCallback();
        registerSettingObservers(this.mUserId);
        setupTimeoutListener();
        updateSettings();
        updateDisplayLayout(this.mContext.getDisplayId());
        this.mAccessibilityManager.addAccessibilityStateChangeListener(this.mAccessibilityStateChangeListener);
        this.mState.addSListeners(this.mTutorialHandler);
        this.mShellController.addConfigurationChangeListener(this);
        this.mShellController.addKeyguardChangeListener(this);
        this.mShellController.addUserChangeListener(this);
        ShellController shellController = this.mShellController;
        OneHandedController$$ExternalSyntheticLambda5 oneHandedController$$ExternalSyntheticLambda5 = new OneHandedController$$ExternalSyntheticLambda5();
        oneHandedController$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        shellController.addExternalInterface(IOneHanded.DESCRIPTOR, oneHandedController$$ExternalSyntheticLambda5, this);
        OplusSplitScreenManager.getInstance().registerSplitScreenObserver(new SplitScreenStateObserver(this, 0));
    }

    private void registerSettingObservers(int i) {
        this.mOneHandedSettingsUtil.registerSettingsKeyObserver("one_handed_mode_activated", this.mContext.getContentResolver(), this.mActivatedObserver, i);
        this.mOneHandedSettingsUtil.registerSettingsKeyObserver("one_handed_mode_enabled", this.mContext.getContentResolver(), this.mEnabledObserver, i);
        this.mOneHandedSettingsUtil.registerSettingsKeyObserver("swipe_bottom_to_notification_enabled", this.mContext.getContentResolver(), this.mSwipeToNotificationEnabledObserver, i);
        this.mOneHandedSettingsUtil.registerSettingsKeyObserver("accessibility_button_targets", this.mContext.getContentResolver(), this.mShortcutEnabledObserver, i);
        this.mOneHandedSettingsUtil.registerSettingsKeyObserver("accessibility_shortcut_target_service", this.mContext.getContentResolver(), this.mShortcutEnabledObserver, i);
    }

    private void setupCallback() {
        OneHandedTouchHandler oneHandedTouchHandler = this.mTouchHandler;
        OneHandedController$$ExternalSyntheticLambda1 oneHandedController$$ExternalSyntheticLambda1 = new OneHandedController$$ExternalSyntheticLambda1();
        oneHandedController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        oneHandedTouchHandler.registerTouchEventListener(oneHandedController$$ExternalSyntheticLambda1);
        this.mDisplayAreaOrganizer.registerTransitionCallback(this.mTouchHandler);
        this.mDisplayAreaOrganizer.registerTransitionCallback(this.mTutorialHandler);
        this.mDisplayAreaOrganizer.registerTransitionCallback(this.mTransitionCallBack);
        if (this.mTaskChangeToExit) {
            this.mTaskStackListener.addListener(this.mTaskStackListenerCallback);
        }
    }

    private void setupTimeoutListener() {
        OneHandedTimeoutHandler oneHandedTimeoutHandler = this.mTimeoutHandler;
        OneHandedController$$ExternalSyntheticLambda0 oneHandedController$$ExternalSyntheticLambda0 = new OneHandedController$$ExternalSyntheticLambda0();
        oneHandedController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        oneHandedTimeoutHandler.registerTimeoutListener(oneHandedController$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopOneHanded(int i) {
        if (i == 7 && this.mState.getState() == 1) {
            this.mTimeoutHandler.removeTimer();
            this.mDisplayAreaOrganizer.abortEnteringAndResetOffset();
            OneHandedAccessibilityUtil oneHandedAccessibilityUtil = this.mOneHandedAccessibilityUtil;
            oneHandedAccessibilityUtil.announcementForScreenReader(oneHandedAccessibilityUtil.getOneHandedStopDescription());
            this.mOneHandedUiEventLogger.writeEvent(i);
            return;
        }
        if (this.mState.isTransitioning() || this.mState.getState() == 0) {
            return;
        }
        this.mState.setState(3);
        OneHandedAccessibilityUtil oneHandedAccessibilityUtil2 = this.mOneHandedAccessibilityUtil;
        oneHandedAccessibilityUtil2.announcementForScreenReader(oneHandedAccessibilityUtil2.getOneHandedStopDescription());
        this.mDisplayAreaOrganizer.scheduleOffset(0, 0);
        this.mTimeoutHandler.removeTimer();
        this.mOneHandedUiEventLogger.writeEvent(i);
    }

    private void unregisterSettingObservers() {
        this.mOneHandedSettingsUtil.unregisterSettingsKeyObserver(this.mContext.getContentResolver(), this.mEnabledObserver);
        this.mOneHandedSettingsUtil.unregisterSettingsKeyObserver(this.mContext.getContentResolver(), this.mSwipeToNotificationEnabledObserver);
        this.mOneHandedSettingsUtil.unregisterSettingsKeyObserver(this.mContext.getContentResolver(), this.mShortcutEnabledObserver);
    }

    private void updateOneHandedEnabled() {
        int i = 3;
        if (this.mState.getState() == 1 || this.mState.getState() == 2) {
            ShellExecutor shellExecutor = this.mMainExecutor;
            OneHandedController$$ExternalSyntheticLambda2 oneHandedController$$ExternalSyntheticLambda2 = new OneHandedController$$ExternalSyntheticLambda2(i);
            oneHandedController$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oneHandedController$$ExternalSyntheticLambda2);
        }
        Slog.d(TAG, "mIsOneHandedEnabled = " + this.mIsOneHandedEnabled);
        if (isOneHandedEnabled() && !isSwipeToNotificationEnabled()) {
            notifyShortcutStateChanged(this.mState.getState());
        }
        this.mTouchHandler.onOneHandedEnabled(this.mIsOneHandedEnabled);
        boolean z = this.mIsOneHandedEnabled;
        OneHandedDisplayAreaOrganizer oneHandedDisplayAreaOrganizer = this.mDisplayAreaOrganizer;
        if (!z) {
            oneHandedDisplayAreaOrganizer.unregisterOrganizer();
        } else if (oneHandedDisplayAreaOrganizer.getDisplayAreaTokenMap().isEmpty()) {
            this.mDisplayAreaOrganizer.registerOrganizer(3);
        }
    }

    private void updateSettings() {
        setOneHandedEnabled(this.mOneHandedSettingsUtil.getSettingsOneHandedModeEnabled(this.mContext.getContentResolver(), this.mUserId));
        this.mTimeoutHandler.setTimeout(this.mOneHandedSettingsUtil.getSettingsOneHandedModeTimeout(this.mContext.getContentResolver(), this.mUserId));
        setTaskChangeToExit(this.mOneHandedSettingsUtil.getSettingsTapsAppToExit(this.mContext.getContentResolver(), this.mUserId));
        setSwipeToNotificationEnabled(this.mOneHandedSettingsUtil.getSettingsSwipeToNotificationEnabled(this.mContext.getContentResolver(), this.mUserId));
        onShortcutEnabledChanged();
    }

    public OneHanded asOneHanded() {
        return this.mImpl;
    }

    public void dump(PrintWriter printWriter, String str) {
        printWriter.println();
        printWriter.println(TAG);
        printWriter.print("  mOffSetFraction=");
        printWriter.println(this.mOffSetFraction);
        printWriter.print("  mLockedDisabled=");
        printWriter.println(this.mLockedDisabled);
        printWriter.print("  mUserId=");
        printWriter.println(this.mUserId);
        printWriter.print("  isShortcutEnabled=");
        printWriter.println(isShortcutEnabled());
        printWriter.print("  mIsSwipeToNotificationEnabled=");
        printWriter.println(this.mIsSwipeToNotificationEnabled);
        OneHandedDisplayAreaOrganizer oneHandedDisplayAreaOrganizer = this.mDisplayAreaOrganizer;
        if (oneHandedDisplayAreaOrganizer != null) {
            oneHandedDisplayAreaOrganizer.dump(printWriter);
        }
        OneHandedTouchHandler oneHandedTouchHandler = this.mTouchHandler;
        if (oneHandedTouchHandler != null) {
            oneHandedTouchHandler.dump(printWriter);
        }
        OneHandedTimeoutHandler oneHandedTimeoutHandler = this.mTimeoutHandler;
        if (oneHandedTimeoutHandler != null) {
            oneHandedTimeoutHandler.dump(printWriter);
        }
        OneHandedState oneHandedState = this.mState;
        if (oneHandedState != null) {
            oneHandedState.dump(printWriter);
        }
        OneHandedTutorialHandler oneHandedTutorialHandler = this.mTutorialHandler;
        if (oneHandedTutorialHandler != null) {
            oneHandedTutorialHandler.dump(printWriter);
        }
        OneHandedAccessibilityUtil oneHandedAccessibilityUtil = this.mOneHandedAccessibilityUtil;
        if (oneHandedAccessibilityUtil != null) {
            oneHandedAccessibilityUtil.dump(printWriter);
        }
        this.mOneHandedSettingsUtil.dump(printWriter, "  ", this.mContext.getContentResolver(), this.mUserId);
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    public boolean isInOneHanded() {
        OneHandedState oneHandedState = this.mState;
        if (oneHandedState != null) {
            return oneHandedState.isInOneHanded();
        }
        return false;
    }

    public boolean isLockedDisabled() {
        return this.mLockedDisabled;
    }

    public boolean isOneHandedEnabled() {
        return this.mIsOneHandedEnabled;
    }

    public boolean isShortcutEnabled() {
        return this.mIsShortcutEnabled;
    }

    public boolean isSwipeToNotificationEnabled() {
        return false;
    }

    public void notifyExpandNotification() {
        if (this.mEventCallback != null) {
            ShellExecutor shellExecutor = this.mMainExecutor;
            OneHandedController$$ExternalSyntheticLambda2 oneHandedController$$ExternalSyntheticLambda2 = new OneHandedController$$ExternalSyntheticLambda2(4);
            oneHandedController$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oneHandedController$$ExternalSyntheticLambda2);
        }
    }

    public void notifyShortcutStateChanged(int i) {
        this.mOneHandedSettingsUtil.setOneHandedModeActivated(this.mContext.getContentResolver(), i == 2 ? 1 : 0, this.mUserId);
    }

    public void onActivatedActionChanged() {
        if (!isShortcutEnabled()) {
            Slog.w(TAG, "Shortcut not enabled, skip onActivatedActionChanged()");
            return;
        }
        if (!isOneHandedEnabled()) {
            Slog.d(TAG, "Auto enabled One-handed mode by shortcut trigger, success=" + this.mOneHandedSettingsUtil.setOneHandedModeEnabled(this.mContext.getContentResolver(), 1, this.mUserId));
        }
        if (isSwipeToNotificationEnabled()) {
            notifyExpandNotification();
            return;
        }
        boolean z = this.mState.getState() == 2;
        boolean oneHandedModeActivated = this.mOneHandedSettingsUtil.getOneHandedModeActivated(this.mContext.getContentResolver(), this.mUserId);
        if (z ^ oneHandedModeActivated) {
            if (oneHandedModeActivated) {
                Slog.d(TAG, "onActivatedActionChanged startOneHanded");
                startOneHanded();
            } else {
                Slog.d(TAG, "onActivatedActionChanged stopOneHanded");
                lambda$updateOneHandedEnabled$3();
            }
        }
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.mConfig;
        if (configuration2 != null && configuration != null && (configuration2.diff(configuration) & 536875008) != 0) {
            this.mDisplayAreaOrganizer.onConfigurationChanged();
        }
        this.mConfig.setTo(configuration);
        if (this.mTutorialHandler == null) {
            return;
        }
        if (configuration.orientation == 2) {
            Slog.d(TAG, "remove one Hand Layer when orientation changed!");
            this.mTutorialHandler.removeBackgroundSurface();
        }
        if (!this.mIsOneHandedEnabled || configuration.orientation == 2) {
            return;
        }
        this.mTutorialHandler.onConfigurationChanged();
    }

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        if (isInitialized() && this.mOneHandedSettingsUtil.getSettingsOneHandedModeEnabled(this.mContext.getContentResolver(), this.mUserId) && !this.mOneHandedSettingsUtil.getSettingsSwipeToNotificationEnabled(this.mContext.getContentResolver(), this.mUserId)) {
            if (this.mState.getState() == 2) {
                this.mOneHandedUiEventLogger.writeEvent(4);
            }
            this.mDisplayAreaOrganizer.onRotateDisplay(this.mContext, i3, windowContainerTransaction);
            this.mOneHandedUiEventLogger.writeEvent(4);
        }
    }

    public void onEnabledSettingChanged() {
        boolean settingsOneHandedModeEnabled = this.mOneHandedSettingsUtil.getSettingsOneHandedModeEnabled(this.mContext.getContentResolver(), this.mUserId);
        this.mOneHandedUiEventLogger.writeEvent(settingsOneHandedModeEnabled ? 8 : 9);
        Slog.d(TAG, "onEnabledSettingChanged mUserId = " + this.mUserId + ", enabled = " + settingsOneHandedModeEnabled);
        setOneHandedEnabled(settingsOneHandedModeEnabled);
    }

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        this.mKeyguardShowing = z;
        lambda$updateOneHandedEnabled$3();
    }

    public void onShortcutEnabledChanged() {
        boolean shortcutEnabled = this.mOneHandedSettingsUtil.getShortcutEnabled(this.mContext.getContentResolver(), this.mUserId);
        this.mIsShortcutEnabled = shortcutEnabled;
        this.mOneHandedUiEventLogger.writeEvent(shortcutEnabled ? 20 : 21);
    }

    public void onSwipeToNotificationEnabledChanged() {
        boolean settingsSwipeToNotificationEnabled = this.mOneHandedSettingsUtil.getSettingsSwipeToNotificationEnabled(this.mContext.getContentResolver(), this.mUserId);
        setSwipeToNotificationEnabled(settingsSwipeToNotificationEnabled);
        notifyShortcutStateChanged(this.mState.getState());
        this.mOneHandedUiEventLogger.writeEvent(settingsSwipeToNotificationEnabled ? 18 : 19);
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public void onUserChanged(int i, Context context) {
        unregisterSettingObservers();
        this.mUserId = i;
        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mUserId, TAG, new StringBuilder("onUserChanged mUserId = "));
        this.mDisplayAreaOrganizer.setUserId(this.mUserId);
        this.mLockedDisabled = false;
        registerSettingObservers(i);
        updateSettings();
        updateOneHandedEnabled();
    }

    public void registerEventCallback(OneHandedEventCallback oneHandedEventCallback) {
        this.mEventCallback = oneHandedEventCallback;
    }

    @SuppressLint({"WrongConstant"})
    public void registerStateCallback() {
        Slog.i(TAG, "registerStateCallback");
        ((DeviceStateManager) this.mContext.getSystemService("device_state")).registerCallback(this.mMainExecutor, this.mDeviceStateCallback);
    }

    public void registerTransitionCallback(OneHandedTransitionCallback oneHandedTransitionCallback) {
        this.mDisplayAreaOrganizer.registerTransitionCallback(oneHandedTransitionCallback);
    }

    public void setLockedDisabled(boolean z, boolean z2) {
        boolean z3 = this.mIsOneHandedEnabled || this.mIsSwipeToNotificationEnabled;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("setLockedDisabled locked = ", ", enabled = ", " ,FeatureEnabled = ", z, z2);
        sbM.append(z3);
        Slog.d(TAG, sbM.toString());
        if (z2 == z3) {
            return;
        }
        this.mLockedDisabled = z && !z2;
    }

    public void setOneHandedEnabled(boolean z) {
        this.mIsOneHandedEnabled = z;
        updateOneHandedEnabled();
    }

    public void setSwipeToNotificationEnabled(boolean z) {
        this.mIsSwipeToNotificationEnabled = z;
    }

    public void setTaskChangeToExit(boolean z) {
        TaskStackListenerImpl taskStackListenerImpl = this.mTaskStackListener;
        if (z) {
            taskStackListenerImpl.addListener(this.mTaskStackListenerCallback);
        } else {
            taskStackListenerImpl.removeListener(this.mTaskStackListenerCallback);
        }
        this.mTaskChangeToExit = z;
    }

    public void startOneHanded() {
        if (isLockedDisabled() || this.mKeyguardShowing) {
            Slog.d(TAG, "Temporary lock disabled");
            return;
        }
        int i = 0;
        if (!this.mDisplayAreaOrganizer.isReady()) {
            int i2 = this.mRetryCount;
            if (i2 > 3) {
                return;
            }
            this.mRetryCount = i2 + 1;
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mRetryCount, TAG, new StringBuilder("DisplayAreaOrganizer is not ready execute delay for 10 mRetryCount = "));
            ShellExecutor shellExecutor = this.mMainExecutor;
            OneHandedController$$ExternalSyntheticLambda2 oneHandedController$$ExternalSyntheticLambda2 = new OneHandedController$$ExternalSyntheticLambda2(i);
            oneHandedController$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.executeDelayed(oneHandedController$$ExternalSyntheticLambda2, 10L);
            return;
        }
        this.mRetryCount = 0;
        if (this.mState.isTransitioning() || this.mState.isInOneHanded()) {
            return;
        }
        if (this.mDisplayAreaOrganizer.getDisplayLayout().isLandscape()) {
            Slog.w(TAG, "One handed mode only support portrait mode");
            return;
        }
        if (IS_FOLD_DEVICE && !SplitToggleHelper.getInstance().mIsFlipDevice && Settings.Global.getInt(this.mContext.getContentResolver(), "oplus_system_folding_mode", -1) != 0) {
            Slog.w(TAG, "One handed mode is disabled on fold device if it is unfold");
            return;
        }
        this.mState.setState(1);
        int iRound = Math.round(this.mDisplayAreaOrganizer.getDisplayLayout().height() * this.mOffSetFraction);
        OneHandedAccessibilityUtil oneHandedAccessibilityUtil = this.mOneHandedAccessibilityUtil;
        oneHandedAccessibilityUtil.announcementForScreenReader(oneHandedAccessibilityUtil.getOneHandedStartDescription());
        this.mDisplayAreaOrganizer.scheduleOffset(0, iRound);
        this.mTimeoutHandler.resetTimer();
        this.mOneHandedUiEventLogger.writeEvent(0);
    }

    @SuppressLint({"WrongConstant"})
    public void unregisterStateCallback() {
        Slog.i(TAG, "unregisterStateCallback");
        ((DeviceStateManager) this.mContext.getSystemService("device_state")).unregisterCallback(this.mDeviceStateCallback);
    }

    public void updateDisplayLayout(int i) {
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i);
        if (displayLayout == null) {
            Slog.w(TAG, "Failed to get new DisplayLayout.");
            return;
        }
        int iWidth = this.mDisplayAreaOrganizer.getDisplayLayout().width();
        int iHeight = this.mDisplayAreaOrganizer.getDisplayLayout().height();
        int iWidth2 = displayLayout.width();
        int iHeight2 = displayLayout.height();
        if ((iWidth == iWidth2 && iHeight == iHeight2) || this.mState.getState() == 0) {
            this.mDisplayAreaOrganizer.setDisplayLayout(displayLayout);
            this.mTutorialHandler.onDisplayChanged(displayLayout);
        } else {
            this.mTimeoutHandler.removeTimer();
            this.mOneHandedUiEventLogger.writeEvent(4);
            this.mDisplayAreaOrganizer.resetOffsetForResolutionChange(displayLayout);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ExternalThread
    class OneHandedImpl implements OneHanded {
        private OneHandedImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onConfigChanged$6(Configuration configuration) {
            OneHandedController.this.onConfigurationChanged(configuration);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onKeyguardVisibilityChanged$8(boolean z) {
            OneHandedController.this.onKeyguardVisibilityChanged(z, false, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onUserSwitch$7(int i) {
            OneHandedController oneHandedController = OneHandedController.this;
            oneHandedController.onUserChanged(i, oneHandedController.mContext);
            if (i != 0) {
                OneHandedController.this.setLockedDisabled(false, true);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$registerEventCallback$4(OneHandedEventCallback oneHandedEventCallback) {
            OneHandedController.this.registerEventCallback(oneHandedEventCallback);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$registerTransitionCallback$5(OneHandedTransitionCallback oneHandedTransitionCallback) {
            OneHandedController.this.registerTransitionCallback(oneHandedTransitionCallback);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setLockedDisabled$3(boolean z, boolean z2) {
            OneHandedController.this.setLockedDisabled(z, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startOneHanded$0() {
            OneHandedController.this.startOneHanded();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$stopOneHanded$1() {
            OneHandedController.this.lambda$updateOneHandedEnabled$3();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$stopOneHanded$2(int i) {
            OneHandedController.this.stopOneHanded(i);
        }

        @Override // com.android.wm.shell.onehanded.OneHanded
        public boolean isOneHandedEnabled() {
            return OneHandedController.this.mIsOneHandedEnabled;
        }

        @Override // com.android.wm.shell.onehanded.OneHanded
        public void onConfigChanged(Configuration configuration) {
            ShellExecutor shellExecutor = OneHandedController.this.mMainExecutor;
            OneHandedController$OneHandedImpl$$ExternalSyntheticLambda3 oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3 = new OneHandedController$OneHandedImpl$$ExternalSyntheticLambda3(1);
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3.f$0 = this;
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3.f$1 = configuration;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.onehanded.OneHanded
        public void onKeyguardVisibilityChanged(boolean z) {
            ShellExecutor shellExecutor = OneHandedController.this.mMainExecutor;
            OneHandedController$OneHandedImpl$$ExternalSyntheticLambda6 oneHandedController$OneHandedImpl$$ExternalSyntheticLambda6 = new OneHandedController$OneHandedImpl$$ExternalSyntheticLambda6();
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda6.f$0 = this;
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda6.f$1 = z;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oneHandedController$OneHandedImpl$$ExternalSyntheticLambda6);
        }

        @Override // com.android.wm.shell.onehanded.OneHanded
        public void onUserSwitch(int i) {
            ShellExecutor shellExecutor = OneHandedController.this.mMainExecutor;
            OneHandedController$OneHandedImpl$$ExternalSyntheticLambda1 oneHandedController$OneHandedImpl$$ExternalSyntheticLambda1 = new OneHandedController$OneHandedImpl$$ExternalSyntheticLambda1(0);
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda1.f$0 = this;
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oneHandedController$OneHandedImpl$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.onehanded.OneHanded
        public void registerEventCallback(OneHandedEventCallback oneHandedEventCallback) {
            ShellExecutor shellExecutor = OneHandedController.this.mMainExecutor;
            OneHandedController$OneHandedImpl$$ExternalSyntheticLambda3 oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3 = new OneHandedController$OneHandedImpl$$ExternalSyntheticLambda3(2);
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3.f$0 = this;
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3.f$1 = oneHandedEventCallback;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.onehanded.OneHanded
        public void registerTransitionCallback(OneHandedTransitionCallback oneHandedTransitionCallback) {
            ShellExecutor shellExecutor = OneHandedController.this.mMainExecutor;
            OneHandedController$OneHandedImpl$$ExternalSyntheticLambda3 oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3 = new OneHandedController$OneHandedImpl$$ExternalSyntheticLambda3(0);
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3.f$0 = this;
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3.f$1 = oneHandedTransitionCallback;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.onehanded.OneHanded
        public void setLockedDisabled(boolean z, boolean z2) {
            ShellExecutor shellExecutor = OneHandedController.this.mMainExecutor;
            OneHandedController$OneHandedImpl$$ExternalSyntheticLambda5 oneHandedController$OneHandedImpl$$ExternalSyntheticLambda5 = new OneHandedController$OneHandedImpl$$ExternalSyntheticLambda5();
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda5.f$0 = this;
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda5.f$1 = z;
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda5.f$2 = z2;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oneHandedController$OneHandedImpl$$ExternalSyntheticLambda5);
        }

        @Override // com.android.wm.shell.onehanded.OneHanded
        public void startOneHanded() {
            ShellExecutor shellExecutor = OneHandedController.this.mMainExecutor;
            OneHandedController$OneHandedImpl$$ExternalSyntheticLambda0 oneHandedController$OneHandedImpl$$ExternalSyntheticLambda0 = new OneHandedController$OneHandedImpl$$ExternalSyntheticLambda0(0);
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oneHandedController$OneHandedImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.onehanded.OneHanded
        public void stopOneHanded(int i) {
            ShellExecutor shellExecutor = OneHandedController.this.mMainExecutor;
            OneHandedController$OneHandedImpl$$ExternalSyntheticLambda1 oneHandedController$OneHandedImpl$$ExternalSyntheticLambda1 = new OneHandedController$OneHandedImpl$$ExternalSyntheticLambda1(1);
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda1.f$0 = this;
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oneHandedController$OneHandedImpl$$ExternalSyntheticLambda1);
        }

        public /* synthetic */ OneHandedImpl(OneHandedController oneHandedController, int i) {
            this();
        }

        @Override // com.android.wm.shell.onehanded.OneHanded
        public void stopOneHanded() {
            ShellExecutor shellExecutor = OneHandedController.this.mMainExecutor;
            OneHandedController$OneHandedImpl$$ExternalSyntheticLambda0 oneHandedController$OneHandedImpl$$ExternalSyntheticLambda0 = new OneHandedController$OneHandedImpl$$ExternalSyntheticLambda0(1);
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oneHandedController$OneHandedImpl$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class SplitScreenStateObserver extends IOplusSplitScreenObserver.Stub {
        private SplitScreenStateObserver() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStateChanged$0(String str, Bundle bundle) {
            if (!OneHandedController.EVENT_SPLIT_SCREEN_MINIMIZED_CHANGED.equals(str) || bundle == null) {
                return;
            }
            OneHandedController.this.mIsInSplitScreenMode = bundle.getBoolean(OneHandedController.KEY_IS_IN_SPLIT_SCREEN_MODE, false);
            Slog.d(OneHandedController.TAG, "onStateChanged: event = " + str + " , mState = " + OneHandedController.this.mState.getState() + " , mIsInSplitScreenMode = " + OneHandedController.this.mIsInSplitScreenMode);
            if (OneHandedController.this.mIsInSplitScreenMode && OneHandedController.this.mState.getState() == 2) {
                OneHandedController.this.lambda$updateOneHandedEnabled$3();
            }
        }

        public void onStateChanged(String str, Bundle bundle) {
            Handler handler = OneHandedController.this.mMainHandler;
            OneHandedController$SplitScreenStateObserver$$ExternalSyntheticLambda0 oneHandedController$SplitScreenStateObserver$$ExternalSyntheticLambda0 = new OneHandedController$SplitScreenStateObserver$$ExternalSyntheticLambda0();
            oneHandedController$SplitScreenStateObserver$$ExternalSyntheticLambda0.f$0 = this;
            oneHandedController$SplitScreenStateObserver$$ExternalSyntheticLambda0.f$1 = str;
            oneHandedController$SplitScreenStateObserver$$ExternalSyntheticLambda0.f$2 = bundle;
            VarHandle.storeStoreFence();
            handler.post(oneHandedController$SplitScreenStateObserver$$ExternalSyntheticLambda0);
        }

        public /* synthetic */ SplitScreenStateObserver(OneHandedController oneHandedController, int i) {
            this();
        }
    }

    /* renamed from: stopOneHanded, reason: merged with bridge method [inline-methods] */
    public void lambda$updateOneHandedEnabled$3() {
        stopOneHanded(1);
    }
}
