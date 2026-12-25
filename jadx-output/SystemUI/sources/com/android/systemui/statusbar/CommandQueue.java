package com.android.systemui.statusbar;

import android.R;
import android.annotation.Nullable;
import android.app.ITransientNotificationCallback;
import android.app.motioncues.MotionCuesSettings;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.biometrics.IBiometricSysuiReceiver;
import android.hardware.biometrics.PromptInfo;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.inputmethodservice.InputMethodService;
import android.media.INearbyMediaDevicesProvider;
import android.media.MediaRoute2Info;
import android.media.session.MediaSession;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Pair;
import android.util.SparseArray;
import android.view.KeyEvent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.android.internal.annotations.KeepForWeakReference;
import com.android.internal.os.SomeArgs;
import com.android.internal.statusbar.DisableStates;
import com.android.internal.statusbar.IAddTileResultCallback;
import com.android.internal.statusbar.IStatusBar;
import com.android.internal.statusbar.IUndoMediaTransferCallback;
import com.android.internal.statusbar.LetterboxDetails;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.internal.util.GcUtils;
import com.android.internal.view.AppearanceRegion;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.dump.DumpHandler;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.policy.CallbackController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class CommandQueue extends IStatusBar.Stub implements CallbackController {
    public static final int FLAG_EXCLUDE_COMPAT_MODE_PANEL = 16;
    public static final int FLAG_EXCLUDE_INPUT_METHODS_PANEL = 8;
    public static final int FLAG_EXCLUDE_NONE = 0;
    public static final int FLAG_EXCLUDE_NOTIFICATION_PANEL = 4;
    public static final int FLAG_EXCLUDE_RECENTS_PANEL = 2;
    public static final int FLAG_EXCLUDE_SEARCH_PANEL = 1;
    private static final int INDEX_MASK = 65535;
    private static final int MSG_ABORT_TRANSIENT = 3211264;
    private static final int MSG_ADD_QS_TILE = 1769472;
    private static final int MSG_APP_TRANSITION_CANCELLED = 1310720;
    private static final int MSG_APP_TRANSITION_FINISHED = 2031616;
    private static final int MSG_APP_TRANSITION_PENDING = 1245184;
    private static final int MSG_APP_TRANSITION_STARTING = 1376256;
    private static final int MSG_ASSIST_DISCLOSURE = 1441792;
    private static final int MSG_BIOMETRIC_AUTHENTICATED = 2621440;
    private static final int MSG_BIOMETRIC_ERROR = 2752512;
    private static final int MSG_BIOMETRIC_HELP = 2686976;
    private static final int MSG_BIOMETRIC_HIDE = 2818048;
    private static final int MSG_BIOMETRIC_SHOW = 2555904;
    private static final int MSG_CAMERA_LAUNCH_GESTURE = 1572864;
    private static final int MSG_CANCEL_PRELOAD_RECENT_APPS = 720896;
    private static final int MSG_CLICK_QS_TILE = 1900544;
    private static final int MSG_COLLAPSE_PANELS = 262144;
    private static final int MSG_CONFIRM_IMMERSIVE_PROMPT = 5046272;
    private static final int MSG_DISABLE = 131072;
    private static final int MSG_DISABLE_ALL = 5636096;
    private static final int MSG_DISMISS_INATTENTIVE_SLEEP_WARNING = 3342336;
    private static final int MSG_DISMISS_KEYBOARD_SHORTCUTS = 2097152;
    private static final int MSG_DISPLAY_ADD_SYSTEM_DECORATIONS = 458752;
    private static final int MSG_DISPLAY_REMOVE_SYSTEM_DECORATIONS = 5570560;
    private static final int MSG_EMERGENCY_ACTION_LAUNCH_GESTURE = 3801088;
    private static final int MSG_END_MOTION_CUES = 5832704;
    private static final int MSG_ENTER_DESKTOP = 5242880;
    private static final int MSG_EXPAND_NOTIFICATIONS = 196608;
    private static final int MSG_EXPAND_SETTINGS = 327680;
    private static final int MSG_HANDLE_SYSTEM_KEY = 2162688;
    private static final int MSG_HIDE_RECENT_APPS = 917504;
    private static final int MSG_HIDE_TOAST = 3473408;
    private static final int MSG_ICON = 65536;
    private static final int MSG_IMMERSIVE_CHANGED = 5111808;
    private static final int MSG_LOCK_TASK_MODE_CHANGED = 4915200;
    private static final int MSG_MASK = -65536;
    private static final int MSG_MEDIA_TRANSFER_RECEIVER_STATE = 4259840;
    private static final int MSG_MEDIA_TRANSFER_SENDER_STATE = 4194304;
    private static final int MSG_MOVE_FOCUSED_TASK_TO_FULLSCREEN = 4587520;
    private static final int MSG_MOVE_FOCUSED_TASK_TO_STAGE_SPLIT = 4653056;
    private static final int MSG_ON_CONFIGURATION_CHANGED = 5963776;
    private static final int MSG_ON_DISPLAY_INFO_CHANGED = 5898240;
    private static final int MSG_PRELOAD_RECENT_APPS = 655360;
    private static final int MSG_RECENTS_ANIMATION_STATE_CHANGED = 3080192;
    private static final int MSG_REGISTER_NEARBY_MEDIA_DEVICE_PROVIDER = 4325376;
    private static final int MSG_REMOVE_QS_TILE = 1835008;
    private static final int MSG_REQUEST_MAGNIFICATION_CONNECTION = 3670016;
    private static final int MSG_ROTATION_PROPOSAL = 2490368;
    private static final int MSG_SETTING_CHANGED = 4849664;
    private static final int MSG_SET_BIOMETRICS_LISTENER = 4128768;
    private static final int MSG_SET_IME_WINDOW_STATUS = 524288;
    private static final int MSG_SET_NAVIGATION_BAR_LUMA_SAMPLING_ENABLED = 3866624;
    private static final int MSG_SET_QS_TILES = 5177344;
    private static final int MSG_SET_SPLITSCREEN_FOCUS = 5308416;
    private static final int MSG_SET_TOP_APP_HIDES_STATUS_BAR = 2424832;
    private static final int MSG_SET_UDFPS_REFRESH_RATE_CALLBACK = 3932160;
    private static final int MSG_SET_WINDOW_STATE = 786432;
    private static final int MSG_SHIFT = 16;
    private static final int MSG_SHOW_CHARGING_ANIMATION = 2883584;
    private static final int MSG_SHOW_GLOBAL_ACTIONS = 5701632;
    private static final int MSG_SHOW_INATTENTIVE_SLEEP_WARNING = 3276800;
    private static final int MSG_SHOW_MEDIA_OUTPUT_SWITCHER = 4718592;
    private static final int MSG_SHOW_OR_HIDE_GLOBAL_ACTIONS = 2228224;
    private static final int MSG_SHOW_PICTURE_IN_PICTURE_MENU = 1703936;
    private static final int MSG_SHOW_PINNING_TOAST_ENTER_EXIT = 2949120;
    private static final int MSG_SHOW_PINNING_TOAST_ESCAPE = 3014656;
    private static final int MSG_SHOW_REAR_DISPLAY_DIALOG = 4521984;
    private static final int MSG_SHOW_RECENT_APPS = 851968;
    private static final int MSG_SHOW_SCREEN_PIN_REQUEST = 1179648;
    private static final int MSG_SHOW_SHUTDOWN_UI = 2359296;
    private static final int MSG_SHOW_TOAST = 3407872;
    private static final int MSG_SHOW_TRANSIENT = 3145728;
    private static final int MSG_START_ASSIST = 1507328;
    private static final int MSG_START_MOTION_CUES = 5767168;
    private static final int MSG_SUPPRESS_AMBIENT_DISPLAY = 3604480;
    private static final int MSG_SYSTEM_BAR_CHANGED = 393216;
    private static final int MSG_TILE_SERVICE_REQUEST_ADD = 3997696;
    private static final int MSG_TILE_SERVICE_REQUEST_CANCEL = 4063232;
    private static final int MSG_TILE_SERVICE_REQUEST_LISTENING_STATE = 4456448;
    private static final int MSG_TOGGLE_APP_SPLIT_SCREEN = 1966080;
    private static final int MSG_TOGGLE_KEYBOARD_SHORTCUTS = 1638400;
    private static final int MSG_TOGGLE_NOTIFICATION_PANEL = 2293760;
    private static final int MSG_TOGGLE_QUICK_SETTINGS_PANEL = 5373952;
    private static final int MSG_TOGGLE_RECENT_APPS = 589824;
    private static final int MSG_TOGGLE_TASKBAR = 4784128;
    private static final int MSG_TRACING_STATE_CHANGED = 3538944;
    private static final int MSG_UNREGISTER_NEARBY_MEDIA_DEVICE_PROVIDER = 4390912;
    private static final int MSG_WALLET_ACTION_LAUNCH_GESTURE = 5439488;
    private static final int OP_REMOVE_ICON = 2;
    private static final int OP_SET_ICON = 1;
    private static final String SHOW_IME_SWITCHER_KEY = "showImeSwitcherKey";
    private static final String TAG = "CommandQueue";
    private final CopyOnWriteArrayList<Callbacks> mCallbacks;
    private final Context mContext;
    private final SparseArray<Pair<Integer, Integer>> mDisplayDisabled;
    SparseArray<SomeArgs> mDisplaySystemBarChangeMsgArgs;
    private final DisplayTracker mDisplayTracker;

    @KeepForWeakReference
    private final DisplayTracker.Callback mDisplayTrackerCallback;

    @Nullable
    private final DumpHandler mDumpHandler;
    private final Handler mHandler;
    private int mLastUpdatedImeDisplayId;
    private final Object mLock;

    @Nullable
    private final Lazy mPowerInteractor;

    @Nullable
    private final CommandRegistry mRegistry;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.CommandQueue$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements DisplayTracker.Callback {
        public /* synthetic */ CommandQueue this$0;

        @Override // com.android.systemui.settings.DisplayTracker.Callback
        public final void onDisplayRemoved(int i) {
            synchronized (this.this$0.mLock) {
                this.this$0.mDisplayDisabled.remove(i);
                this.this$0.mDisplaySystemBarChangeMsgArgs.remove(i);
            }
            Iterator it = this.this$0.mCallbacks.iterator();
            while (it.hasNext()) {
                ((Callbacks) it.next()).onDisplayRemoved(i);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callbacks {
        default void abortTransient(int i, int i2) {
        }

        default void addQsTileToFrontOrEnd(ComponentName componentName, boolean z) {
        }

        default void animateCollapsePanels(int i, boolean z) {
        }

        default void animateExpandNotificationsPanel() {
        }

        default void animateExpandSettingsPanel(String str) {
        }

        default void appTransitionCancelled(int i) {
        }

        default void appTransitionFinished(int i) {
        }

        default void appTransitionPending(int i, boolean z) {
        }

        default void appTransitionStarting(int i, long j, long j2, boolean z) {
        }

        default void cancelPreloadRecentApps() {
        }

        default void cancelRequestAddTile(String str) {
        }

        default void clickTile(ComponentName componentName) {
        }

        default void confirmImmersivePrompt() {
        }

        default void disable(int i, int i2, int i3, boolean z) {
        }

        default void dismissInattentiveSleepWarning(boolean z) {
        }

        default void dismissKeyboardShortcutsMenu() {
        }

        default void endMotionCuesSession() {
        }

        default void handleShowGlobalActionsMenu() {
        }

        default void handleShowOrHideGlobalActionsMenu() {
        }

        default void handleShowShutdownUi(String str, boolean z) {
        }

        default void handleSystemKey(KeyEvent keyEvent) {
        }

        default void hideAuthenticationDialog(long j) {
        }

        default void hideRecentApps(boolean z, boolean z2) {
        }

        default void hideToast(String str, IBinder iBinder) {
        }

        default void immersiveModeChanged(int i, boolean z, int i2) {
        }

        default void moveFocusedTaskToDesktop(int i) {
        }

        default void moveFocusedTaskToFullscreen(int i) {
        }

        default void moveFocusedTaskToStageSplit(int i, boolean z) {
        }

        default void onBiometricAuthenticated(int i) {
        }

        default void onBiometricError(int i, int i2, int i3) {
        }

        default void onBiometricHelp(int i, String str) {
        }

        default void onCameraLaunchGestureDetected(int i) {
        }

        default void onDisplayAddSystemDecorations(int i) {
        }

        default void onDisplayRemoveSystemDecorations(int i) {
        }

        default void onDisplayRemoved(int i) {
        }

        default void onEmergencyActionLaunchGestureDetected() {
        }

        default void onRecentsAnimationStateChanged(boolean z) {
        }

        default void onRotationProposal(int i, boolean z) {
        }

        default void onSystemBarAttributesChanged(int i, int i2, AppearanceRegion[] appearanceRegionArr, boolean z, int i3, int i4, String str, LetterboxDetails[] letterboxDetailsArr) {
        }

        default void onWalletLaunchGestureDetected() {
        }

        default void preloadRecentApps() {
        }

        default void registerNearbyMediaDevicesProvider(INearbyMediaDevicesProvider iNearbyMediaDevicesProvider) {
        }

        default void remQsTile(ComponentName componentName) {
        }

        default void removeIcon(String str) {
        }

        default void requestAddTile(int i, ComponentName componentName, CharSequence charSequence, CharSequence charSequence2, Icon icon, IAddTileResultCallback iAddTileResultCallback) {
        }

        default void requestMagnificationConnection(boolean z) {
        }

        default void requestTileServiceListeningState(ComponentName componentName) {
        }

        default void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        }

        default void setIcon(String str, StatusBarIcon statusBarIcon) {
        }

        default void setImeWindowStatus(int i, int i2, int i3, boolean z) {
        }

        default void setNavigationBarLumaSamplingEnabled(int i, boolean z) {
        }

        default void setQsTiles(String[] strArr) {
        }

        default void setSplitscreenFocus(boolean z) {
        }

        default void setTopAppHidesStatusBar(boolean z) {
        }

        default void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        }

        default void setWindowState(int i, int i2, int i3) {
        }

        default void showAssistDisclosure() {
        }

        default void showAuthenticationDialog(PromptInfo promptInfo, IBiometricSysuiReceiver iBiometricSysuiReceiver, int[] iArr, boolean z, boolean z2, int i, long j, String str, long j2) {
        }

        default void showInattentiveSleepWarning() {
        }

        default void showMediaOutputSwitcher(String str, UserHandle userHandle, MediaSession.Token token) {
        }

        default void showPictureInPictureMenu() {
        }

        default void showPinningEnterExitToast(boolean z) {
        }

        default void showPinningEscapeToast() {
        }

        default void showRearDisplayDialog(int i) {
        }

        default void showRecentApps(boolean z) {
        }

        default void showScreenPinningRequest(int i) {
        }

        default void showToast(int i, String str, IBinder iBinder, CharSequence charSequence, IBinder iBinder2, int i2, ITransientNotificationCallback iTransientNotificationCallback, int i3) {
        }

        default void showTransient(int i, int i2, boolean z) {
        }

        default void showWirelessChargingAnimation(int i) {
        }

        default void startAssist(Bundle bundle) {
        }

        default void startMotionCuesSession(ComponentName componentName, int i, MotionCuesSettings motionCuesSettings) {
        }

        default void suppressAmbientDisplay(boolean z) {
        }

        default void toggleKeyboardShortcutsMenu(int i) {
        }

        default void toggleNotificationsPanel() {
        }

        default void toggleQuickSettingsPanel() {
        }

        default void toggleRecentApps() {
        }

        default void toggleTaskbar() {
        }

        default void unregisterNearbyMediaDevicesProvider(INearbyMediaDevicesProvider iNearbyMediaDevicesProvider) {
        }

        default void updateMediaTapToTransferReceiverDisplay(int i, MediaRoute2Info mediaRoute2Info, Icon icon, CharSequence charSequence) {
        }

        default void updateMediaTapToTransferSenderDisplay(int i, MediaRoute2Info mediaRoute2Info, IUndoMediaTransferCallback iUndoMediaTransferCallback) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class H extends Handler {
        public H(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean z;
            int i = message.what & CommandQueue.MSG_MASK;
            CommandQueue commandQueue = CommandQueue.this;
            switch (i) {
                case 65536:
                    int i2 = message.arg1;
                    if (i2 == 1) {
                        Pair pair = (Pair) message.obj;
                        Iterator it = commandQueue.mCallbacks.iterator();
                        while (it.hasNext()) {
                            ((Callbacks) it.next()).setIcon((String) pair.first, (StatusBarIcon) pair.second);
                        }
                        break;
                    } else if (i2 == 2) {
                        Iterator it2 = commandQueue.mCallbacks.iterator();
                        while (it2.hasNext()) {
                            ((Callbacks) it2.next()).removeIcon((String) message.obj);
                        }
                        break;
                    }
                    break;
                case CommandQueue.MSG_DISABLE /* 131072 */:
                    SomeArgs someArgs = (SomeArgs) message.obj;
                    Iterator it3 = commandQueue.mCallbacks.iterator();
                    while (it3.hasNext()) {
                        ((Callbacks) it3.next()).disable(someArgs.argi1, someArgs.argi2, someArgs.argi3, someArgs.argi4 != 0);
                    }
                    break;
                case CommandQueue.MSG_EXPAND_NOTIFICATIONS /* 196608 */:
                    Iterator it4 = commandQueue.mCallbacks.iterator();
                    while (it4.hasNext()) {
                        ((Callbacks) it4.next()).animateExpandNotificationsPanel();
                    }
                    break;
                case 262144:
                    Iterator it5 = commandQueue.mCallbacks.iterator();
                    while (it5.hasNext()) {
                        ((Callbacks) it5.next()).animateCollapsePanels(message.arg1, message.arg2 != 0);
                    }
                    break;
                case CommandQueue.MSG_EXPAND_SETTINGS /* 327680 */:
                    Iterator it6 = commandQueue.mCallbacks.iterator();
                    while (it6.hasNext()) {
                        ((Callbacks) it6.next()).animateExpandSettingsPanel((String) message.obj);
                    }
                    break;
                case CommandQueue.MSG_SYSTEM_BAR_CHANGED /* 393216 */:
                    SomeArgs someArgs2 = (SomeArgs) message.obj;
                    Iterator it7 = commandQueue.mCallbacks.iterator();
                    while (it7.hasNext()) {
                        ((Callbacks) it7.next()).onSystemBarAttributesChanged(someArgs2.argi1, someArgs2.argi2, (AppearanceRegion[]) someArgs2.arg1, someArgs2.argi3 == 1, someArgs2.argi4, someArgs2.argi5, (String) someArgs2.arg3, (LetterboxDetails[]) someArgs2.arg4);
                    }
                    someArgs2.recycle();
                    break;
                case CommandQueue.MSG_DISPLAY_ADD_SYSTEM_DECORATIONS /* 458752 */:
                    Iterator it8 = commandQueue.mCallbacks.iterator();
                    while (it8.hasNext()) {
                        ((Callbacks) it8.next()).onDisplayAddSystemDecorations(message.arg1);
                    }
                    break;
                case 524288:
                    SomeArgs someArgs3 = (SomeArgs) message.obj;
                    commandQueue.handleSetImeWindowStatus(someArgs3.argi1, someArgs3.argi2, someArgs3.argi3, someArgs3.argi4 != 0);
                    someArgs3.recycle();
                    break;
                case CommandQueue.MSG_TOGGLE_RECENT_APPS /* 589824 */:
                    Iterator it9 = commandQueue.mCallbacks.iterator();
                    while (it9.hasNext()) {
                        ((Callbacks) it9.next()).toggleRecentApps();
                    }
                    break;
                case CommandQueue.MSG_PRELOAD_RECENT_APPS /* 655360 */:
                    Iterator it10 = commandQueue.mCallbacks.iterator();
                    while (it10.hasNext()) {
                        ((Callbacks) it10.next()).preloadRecentApps();
                    }
                    break;
                case CommandQueue.MSG_CANCEL_PRELOAD_RECENT_APPS /* 720896 */:
                    Iterator it11 = commandQueue.mCallbacks.iterator();
                    while (it11.hasNext()) {
                        ((Callbacks) it11.next()).cancelPreloadRecentApps();
                    }
                    break;
                case CommandQueue.MSG_SET_WINDOW_STATE /* 786432 */:
                    Iterator it12 = commandQueue.mCallbacks.iterator();
                    while (it12.hasNext()) {
                        ((Callbacks) it12.next()).setWindowState(message.arg1, message.arg2, ((Integer) message.obj).intValue());
                    }
                    break;
                case CommandQueue.MSG_SHOW_RECENT_APPS /* 851968 */:
                    Iterator it13 = commandQueue.mCallbacks.iterator();
                    while (it13.hasNext()) {
                        ((Callbacks) it13.next()).showRecentApps(message.arg1 != 0);
                    }
                    break;
                case CommandQueue.MSG_HIDE_RECENT_APPS /* 917504 */:
                    Iterator it14 = commandQueue.mCallbacks.iterator();
                    while (it14.hasNext()) {
                        ((Callbacks) it14.next()).hideRecentApps(message.arg1 != 0, message.arg2 != 0);
                    }
                    break;
                case CommandQueue.MSG_SHOW_SCREEN_PIN_REQUEST /* 1179648 */:
                    Iterator it15 = commandQueue.mCallbacks.iterator();
                    while (it15.hasNext()) {
                        ((Callbacks) it15.next()).showScreenPinningRequest(message.arg1);
                    }
                    break;
                case CommandQueue.MSG_APP_TRANSITION_PENDING /* 1245184 */:
                    Iterator it16 = commandQueue.mCallbacks.iterator();
                    while (it16.hasNext()) {
                        ((Callbacks) it16.next()).appTransitionPending(message.arg1, message.arg2 != 0);
                    }
                    break;
                case CommandQueue.MSG_APP_TRANSITION_CANCELLED /* 1310720 */:
                    Iterator it17 = commandQueue.mCallbacks.iterator();
                    while (it17.hasNext()) {
                        ((Callbacks) it17.next()).appTransitionCancelled(message.arg1);
                    }
                    break;
                case CommandQueue.MSG_APP_TRANSITION_STARTING /* 1376256 */:
                    SomeArgs someArgs4 = (SomeArgs) message.obj;
                    Iterator it18 = commandQueue.mCallbacks.iterator();
                    while (it18.hasNext()) {
                        ((Callbacks) it18.next()).appTransitionStarting(someArgs4.argi1, ((Long) someArgs4.arg1).longValue(), ((Long) someArgs4.arg2).longValue(), someArgs4.argi2 != 0);
                    }
                    break;
                case CommandQueue.MSG_ASSIST_DISCLOSURE /* 1441792 */:
                    Iterator it19 = commandQueue.mCallbacks.iterator();
                    while (it19.hasNext()) {
                        ((Callbacks) it19.next()).showAssistDisclosure();
                    }
                    break;
                case CommandQueue.MSG_START_ASSIST /* 1507328 */:
                    Iterator it20 = commandQueue.mCallbacks.iterator();
                    while (it20.hasNext()) {
                        ((Callbacks) it20.next()).startAssist((Bundle) message.obj);
                    }
                    break;
                case CommandQueue.MSG_CAMERA_LAUNCH_GESTURE /* 1572864 */:
                    Iterator it21 = commandQueue.mCallbacks.iterator();
                    while (it21.hasNext()) {
                        ((Callbacks) it21.next()).onCameraLaunchGestureDetected(message.arg1);
                    }
                    break;
                case CommandQueue.MSG_TOGGLE_KEYBOARD_SHORTCUTS /* 1638400 */:
                    Iterator it22 = commandQueue.mCallbacks.iterator();
                    while (it22.hasNext()) {
                        ((Callbacks) it22.next()).toggleKeyboardShortcutsMenu(message.arg1);
                    }
                    break;
                case CommandQueue.MSG_SHOW_PICTURE_IN_PICTURE_MENU /* 1703936 */:
                    Iterator it23 = commandQueue.mCallbacks.iterator();
                    while (it23.hasNext()) {
                        ((Callbacks) it23.next()).showPictureInPictureMenu();
                    }
                    break;
                case CommandQueue.MSG_ADD_QS_TILE /* 1769472 */:
                    SomeArgs someArgs5 = (SomeArgs) message.obj;
                    Iterator it24 = commandQueue.mCallbacks.iterator();
                    while (it24.hasNext()) {
                        ((Callbacks) it24.next()).addQsTileToFrontOrEnd((ComponentName) someArgs5.arg1, ((Boolean) someArgs5.arg2).booleanValue());
                    }
                    someArgs5.recycle();
                    break;
                case CommandQueue.MSG_REMOVE_QS_TILE /* 1835008 */:
                    Iterator it25 = commandQueue.mCallbacks.iterator();
                    while (it25.hasNext()) {
                        ((Callbacks) it25.next()).remQsTile((ComponentName) message.obj);
                    }
                    break;
                case CommandQueue.MSG_CLICK_QS_TILE /* 1900544 */:
                    Iterator it26 = commandQueue.mCallbacks.iterator();
                    while (it26.hasNext()) {
                        ((Callbacks) it26.next()).clickTile((ComponentName) message.obj);
                    }
                    break;
                case CommandQueue.MSG_TOGGLE_APP_SPLIT_SCREEN /* 1966080 */:
                    Iterator it27 = commandQueue.mCallbacks.iterator();
                    while (it27.hasNext()) {
                        ((Callbacks) it27.next()).getClass();
                    }
                    break;
                case CommandQueue.MSG_APP_TRANSITION_FINISHED /* 2031616 */:
                    Iterator it28 = commandQueue.mCallbacks.iterator();
                    while (it28.hasNext()) {
                        ((Callbacks) it28.next()).appTransitionFinished(message.arg1);
                    }
                    break;
                case CommandQueue.MSG_DISMISS_KEYBOARD_SHORTCUTS /* 2097152 */:
                    Iterator it29 = commandQueue.mCallbacks.iterator();
                    while (it29.hasNext()) {
                        ((Callbacks) it29.next()).dismissKeyboardShortcutsMenu();
                    }
                    break;
                case CommandQueue.MSG_HANDLE_SYSTEM_KEY /* 2162688 */:
                    Iterator it30 = commandQueue.mCallbacks.iterator();
                    while (it30.hasNext()) {
                        ((Callbacks) it30.next()).handleSystemKey((KeyEvent) message.obj);
                    }
                    break;
                case CommandQueue.MSG_SHOW_OR_HIDE_GLOBAL_ACTIONS /* 2228224 */:
                    Iterator it31 = commandQueue.mCallbacks.iterator();
                    while (it31.hasNext()) {
                        ((Callbacks) it31.next()).handleShowOrHideGlobalActionsMenu();
                    }
                    break;
                case CommandQueue.MSG_TOGGLE_NOTIFICATION_PANEL /* 2293760 */:
                    Iterator it32 = commandQueue.mCallbacks.iterator();
                    while (it32.hasNext()) {
                        ((Callbacks) it32.next()).toggleNotificationsPanel();
                    }
                    break;
                case CommandQueue.MSG_SHOW_SHUTDOWN_UI /* 2359296 */:
                    Iterator it33 = commandQueue.mCallbacks.iterator();
                    while (it33.hasNext()) {
                        ((Callbacks) it33.next()).handleShowShutdownUi((String) message.obj, message.arg1 != 0);
                    }
                    break;
                case CommandQueue.MSG_SET_TOP_APP_HIDES_STATUS_BAR /* 2424832 */:
                    Iterator it34 = commandQueue.mCallbacks.iterator();
                    while (it34.hasNext()) {
                        ((Callbacks) it34.next()).setTopAppHidesStatusBar(message.arg1 != 0);
                    }
                    break;
                case CommandQueue.MSG_ROTATION_PROPOSAL /* 2490368 */:
                    Iterator it35 = commandQueue.mCallbacks.iterator();
                    while (it35.hasNext()) {
                        ((Callbacks) it35.next()).onRotationProposal(message.arg1, message.arg2 != 0);
                    }
                    break;
                case CommandQueue.MSG_BIOMETRIC_SHOW /* 2555904 */:
                    commandQueue.mHandler.removeMessages(CommandQueue.MSG_BIOMETRIC_ERROR);
                    commandQueue.mHandler.removeMessages(CommandQueue.MSG_BIOMETRIC_HELP);
                    commandQueue.mHandler.removeMessages(CommandQueue.MSG_BIOMETRIC_AUTHENTICATED);
                    SomeArgs someArgs6 = (SomeArgs) message.obj;
                    Iterator it36 = commandQueue.mCallbacks.iterator();
                    while (it36.hasNext()) {
                        ((Callbacks) it36.next()).showAuthenticationDialog((PromptInfo) someArgs6.arg1, (IBiometricSysuiReceiver) someArgs6.arg2, (int[]) someArgs6.arg3, ((Boolean) someArgs6.arg4).booleanValue(), ((Boolean) someArgs6.arg5).booleanValue(), someArgs6.argi1, someArgs6.argl1, (String) someArgs6.arg6, someArgs6.argl2);
                    }
                    someArgs6.recycle();
                    break;
                case CommandQueue.MSG_BIOMETRIC_AUTHENTICATED /* 2621440 */:
                    SomeArgs someArgs7 = (SomeArgs) message.obj;
                    Iterator it37 = commandQueue.mCallbacks.iterator();
                    while (it37.hasNext()) {
                        ((Callbacks) it37.next()).onBiometricAuthenticated(someArgs7.argi1);
                    }
                    someArgs7.recycle();
                    break;
                case CommandQueue.MSG_BIOMETRIC_HELP /* 2686976 */:
                    SomeArgs someArgs8 = (SomeArgs) message.obj;
                    Iterator it38 = commandQueue.mCallbacks.iterator();
                    while (it38.hasNext()) {
                        ((Callbacks) it38.next()).onBiometricHelp(someArgs8.argi1, (String) someArgs8.arg1);
                    }
                    someArgs8.recycle();
                    break;
                case CommandQueue.MSG_BIOMETRIC_ERROR /* 2752512 */:
                    SomeArgs someArgs9 = (SomeArgs) message.obj;
                    Iterator it39 = commandQueue.mCallbacks.iterator();
                    while (it39.hasNext()) {
                        ((Callbacks) it39.next()).onBiometricError(someArgs9.argi1, someArgs9.argi2, someArgs9.argi3);
                    }
                    someArgs9.recycle();
                    break;
                case CommandQueue.MSG_BIOMETRIC_HIDE /* 2818048 */:
                    SomeArgs someArgs10 = (SomeArgs) message.obj;
                    Iterator it40 = commandQueue.mCallbacks.iterator();
                    while (it40.hasNext()) {
                        ((Callbacks) it40.next()).hideAuthenticationDialog(someArgs10.argl1);
                    }
                    someArgs10.recycle();
                    break;
                case CommandQueue.MSG_SHOW_CHARGING_ANIMATION /* 2883584 */:
                    Iterator it41 = commandQueue.mCallbacks.iterator();
                    while (it41.hasNext()) {
                        ((Callbacks) it41.next()).showWirelessChargingAnimation(message.arg1);
                    }
                    break;
                case CommandQueue.MSG_SHOW_PINNING_TOAST_ENTER_EXIT /* 2949120 */:
                    Iterator it42 = commandQueue.mCallbacks.iterator();
                    while (it42.hasNext()) {
                        ((Callbacks) it42.next()).showPinningEnterExitToast(((Boolean) message.obj).booleanValue());
                    }
                    break;
                case CommandQueue.MSG_SHOW_PINNING_TOAST_ESCAPE /* 3014656 */:
                    Iterator it43 = commandQueue.mCallbacks.iterator();
                    while (it43.hasNext()) {
                        ((Callbacks) it43.next()).showPinningEscapeToast();
                    }
                    break;
                case CommandQueue.MSG_RECENTS_ANIMATION_STATE_CHANGED /* 3080192 */:
                    Iterator it44 = commandQueue.mCallbacks.iterator();
                    while (it44.hasNext()) {
                        ((Callbacks) it44.next()).onRecentsAnimationStateChanged(message.arg1 > 0);
                    }
                    break;
                case CommandQueue.MSG_SHOW_TRANSIENT /* 3145728 */:
                    SomeArgs someArgs11 = (SomeArgs) message.obj;
                    int i3 = someArgs11.argi1;
                    int i4 = someArgs11.argi2;
                    z = someArgs11.argi3 != 0;
                    someArgs11.recycle();
                    Iterator it45 = commandQueue.mCallbacks.iterator();
                    while (it45.hasNext()) {
                        ((Callbacks) it45.next()).showTransient(i3, i4, z);
                    }
                    break;
                case CommandQueue.MSG_ABORT_TRANSIENT /* 3211264 */:
                    SomeArgs someArgs12 = (SomeArgs) message.obj;
                    int i5 = someArgs12.argi1;
                    int i6 = someArgs12.argi2;
                    someArgs12.recycle();
                    Iterator it46 = commandQueue.mCallbacks.iterator();
                    while (it46.hasNext()) {
                        ((Callbacks) it46.next()).abortTransient(i5, i6);
                    }
                    break;
                case CommandQueue.MSG_SHOW_INATTENTIVE_SLEEP_WARNING /* 3276800 */:
                    Iterator it47 = commandQueue.mCallbacks.iterator();
                    while (it47.hasNext()) {
                        ((Callbacks) it47.next()).showInattentiveSleepWarning();
                    }
                    break;
                case CommandQueue.MSG_DISMISS_INATTENTIVE_SLEEP_WARNING /* 3342336 */:
                    Iterator it48 = commandQueue.mCallbacks.iterator();
                    while (it48.hasNext()) {
                        ((Callbacks) it48.next()).dismissInattentiveSleepWarning(((Boolean) message.obj).booleanValue());
                    }
                    break;
                case CommandQueue.MSG_SHOW_TOAST /* 3407872 */:
                    SomeArgs someArgs13 = (SomeArgs) message.obj;
                    String str = (String) someArgs13.arg1;
                    IBinder iBinder = (IBinder) someArgs13.arg2;
                    CharSequence charSequence = (CharSequence) someArgs13.arg3;
                    IBinder iBinder2 = (IBinder) someArgs13.arg4;
                    ITransientNotificationCallback iTransientNotificationCallback = (ITransientNotificationCallback) someArgs13.arg5;
                    int i7 = someArgs13.argi1;
                    int i8 = someArgs13.argi2;
                    int i9 = someArgs13.argi3;
                    Iterator it49 = commandQueue.mCallbacks.iterator();
                    while (it49.hasNext()) {
                        ((Callbacks) it49.next()).showToast(i7, str, iBinder, charSequence, iBinder2, i8, iTransientNotificationCallback, i9);
                    }
                    break;
                case CommandQueue.MSG_HIDE_TOAST /* 3473408 */:
                    SomeArgs someArgs14 = (SomeArgs) message.obj;
                    String str2 = (String) someArgs14.arg1;
                    IBinder iBinder3 = (IBinder) someArgs14.arg2;
                    Iterator it50 = commandQueue.mCallbacks.iterator();
                    while (it50.hasNext()) {
                        ((Callbacks) it50.next()).hideToast(str2, iBinder3);
                    }
                    break;
                case CommandQueue.MSG_TRACING_STATE_CHANGED /* 3538944 */:
                    Iterator it51 = commandQueue.mCallbacks.iterator();
                    while (it51.hasNext()) {
                        Callbacks callbacks = (Callbacks) it51.next();
                        ((Boolean) message.obj).getClass();
                        callbacks.getClass();
                    }
                    break;
                case CommandQueue.MSG_SUPPRESS_AMBIENT_DISPLAY /* 3604480 */:
                    Iterator it52 = commandQueue.mCallbacks.iterator();
                    while (it52.hasNext()) {
                        ((Callbacks) it52.next()).suppressAmbientDisplay(((Boolean) message.obj).booleanValue());
                    }
                    break;
                case CommandQueue.MSG_REQUEST_MAGNIFICATION_CONNECTION /* 3670016 */:
                    Iterator it53 = commandQueue.mCallbacks.iterator();
                    while (it53.hasNext()) {
                        ((Callbacks) it53.next()).requestMagnificationConnection(((Boolean) message.obj).booleanValue());
                    }
                    break;
                case CommandQueue.MSG_EMERGENCY_ACTION_LAUNCH_GESTURE /* 3801088 */:
                    Iterator it54 = commandQueue.mCallbacks.iterator();
                    while (it54.hasNext()) {
                        ((Callbacks) it54.next()).onEmergencyActionLaunchGestureDetected();
                    }
                    break;
                case CommandQueue.MSG_SET_NAVIGATION_BAR_LUMA_SAMPLING_ENABLED /* 3866624 */:
                    Iterator it55 = commandQueue.mCallbacks.iterator();
                    while (it55.hasNext()) {
                        ((Callbacks) it55.next()).setNavigationBarLumaSamplingEnabled(message.arg1, message.arg2 != 0);
                    }
                    break;
                case CommandQueue.MSG_SET_UDFPS_REFRESH_RATE_CALLBACK /* 3932160 */:
                    Iterator it56 = commandQueue.mCallbacks.iterator();
                    while (it56.hasNext()) {
                        ((Callbacks) it56.next()).setUdfpsRefreshRateCallback((IUdfpsRefreshRateRequestCallback) message.obj);
                    }
                    break;
                case CommandQueue.MSG_TILE_SERVICE_REQUEST_ADD /* 3997696 */:
                    SomeArgs someArgs15 = (SomeArgs) message.obj;
                    ComponentName componentName = (ComponentName) someArgs15.arg1;
                    CharSequence charSequence2 = (CharSequence) someArgs15.arg2;
                    CharSequence charSequence3 = (CharSequence) someArgs15.arg3;
                    Icon icon = (Icon) someArgs15.arg4;
                    IAddTileResultCallback iAddTileResultCallback = (IAddTileResultCallback) someArgs15.arg5;
                    int iIntValue = ((Integer) someArgs15.arg6).intValue();
                    Iterator it57 = commandQueue.mCallbacks.iterator();
                    while (it57.hasNext()) {
                        ((Callbacks) it57.next()).requestAddTile(iIntValue, componentName, charSequence2, charSequence3, icon, iAddTileResultCallback);
                    }
                    someArgs15.recycle();
                    break;
                case CommandQueue.MSG_TILE_SERVICE_REQUEST_CANCEL /* 4063232 */:
                    String str3 = (String) message.obj;
                    Iterator it58 = commandQueue.mCallbacks.iterator();
                    while (it58.hasNext()) {
                        ((Callbacks) it58.next()).cancelRequestAddTile(str3);
                    }
                    break;
                case CommandQueue.MSG_SET_BIOMETRICS_LISTENER /* 4128768 */:
                    Iterator it59 = commandQueue.mCallbacks.iterator();
                    while (it59.hasNext()) {
                        ((Callbacks) it59.next()).setBiometricContextListener((IBiometricContextListener) message.obj);
                    }
                    break;
                case CommandQueue.MSG_MEDIA_TRANSFER_SENDER_STATE /* 4194304 */:
                    SomeArgs someArgs16 = (SomeArgs) message.obj;
                    int iIntValue2 = ((Integer) someArgs16.arg1).intValue();
                    MediaRoute2Info mediaRoute2Info = (MediaRoute2Info) someArgs16.arg2;
                    IUndoMediaTransferCallback iUndoMediaTransferCallback = (IUndoMediaTransferCallback) someArgs16.arg3;
                    Iterator it60 = commandQueue.mCallbacks.iterator();
                    while (it60.hasNext()) {
                        ((Callbacks) it60.next()).updateMediaTapToTransferSenderDisplay(iIntValue2, mediaRoute2Info, iUndoMediaTransferCallback);
                    }
                    someArgs16.recycle();
                    break;
                case CommandQueue.MSG_MEDIA_TRANSFER_RECEIVER_STATE /* 4259840 */:
                    SomeArgs someArgs17 = (SomeArgs) message.obj;
                    int iIntValue3 = ((Integer) someArgs17.arg1).intValue();
                    MediaRoute2Info mediaRoute2Info2 = (MediaRoute2Info) someArgs17.arg2;
                    Icon icon2 = (Icon) someArgs17.arg3;
                    CharSequence charSequence4 = (CharSequence) someArgs17.arg4;
                    Iterator it61 = commandQueue.mCallbacks.iterator();
                    while (it61.hasNext()) {
                        ((Callbacks) it61.next()).updateMediaTapToTransferReceiverDisplay(iIntValue3, mediaRoute2Info2, icon2, charSequence4);
                    }
                    someArgs17.recycle();
                    break;
                case CommandQueue.MSG_REGISTER_NEARBY_MEDIA_DEVICE_PROVIDER /* 4325376 */:
                    INearbyMediaDevicesProvider iNearbyMediaDevicesProvider = (INearbyMediaDevicesProvider) message.obj;
                    Iterator it62 = commandQueue.mCallbacks.iterator();
                    while (it62.hasNext()) {
                        ((Callbacks) it62.next()).registerNearbyMediaDevicesProvider(iNearbyMediaDevicesProvider);
                    }
                    break;
                case CommandQueue.MSG_UNREGISTER_NEARBY_MEDIA_DEVICE_PROVIDER /* 4390912 */:
                    INearbyMediaDevicesProvider iNearbyMediaDevicesProvider2 = (INearbyMediaDevicesProvider) message.obj;
                    Iterator it63 = commandQueue.mCallbacks.iterator();
                    while (it63.hasNext()) {
                        ((Callbacks) it63.next()).unregisterNearbyMediaDevicesProvider(iNearbyMediaDevicesProvider2);
                    }
                    break;
                case CommandQueue.MSG_TILE_SERVICE_REQUEST_LISTENING_STATE /* 4456448 */:
                    ComponentName componentName2 = (ComponentName) message.obj;
                    Iterator it64 = commandQueue.mCallbacks.iterator();
                    while (it64.hasNext()) {
                        ((Callbacks) it64.next()).requestTileServiceListeningState(componentName2);
                    }
                    break;
                case CommandQueue.MSG_SHOW_REAR_DISPLAY_DIALOG /* 4521984 */:
                    Iterator it65 = commandQueue.mCallbacks.iterator();
                    while (it65.hasNext()) {
                        ((Callbacks) it65.next()).showRearDisplayDialog(((Integer) message.obj).intValue());
                    }
                    break;
                case CommandQueue.MSG_MOVE_FOCUSED_TASK_TO_FULLSCREEN /* 4587520 */:
                    int i10 = ((SomeArgs) message.obj).argi1;
                    Iterator it66 = commandQueue.mCallbacks.iterator();
                    while (it66.hasNext()) {
                        ((Callbacks) it66.next()).moveFocusedTaskToFullscreen(i10);
                    }
                    break;
                case CommandQueue.MSG_MOVE_FOCUSED_TASK_TO_STAGE_SPLIT /* 4653056 */:
                    SomeArgs someArgs18 = (SomeArgs) message.obj;
                    int i11 = someArgs18.argi1;
                    z = someArgs18.argi2 != 0;
                    Iterator it67 = commandQueue.mCallbacks.iterator();
                    while (it67.hasNext()) {
                        ((Callbacks) it67.next()).moveFocusedTaskToStageSplit(i11, z);
                    }
                    break;
                case CommandQueue.MSG_SHOW_MEDIA_OUTPUT_SWITCHER /* 4718592 */:
                    SomeArgs someArgs19 = (SomeArgs) message.obj;
                    String str4 = (String) someArgs19.arg1;
                    UserHandle userHandle = (UserHandle) someArgs19.arg2;
                    MediaSession.Token token = (MediaSession.Token) someArgs19.arg3;
                    Iterator it68 = commandQueue.mCallbacks.iterator();
                    while (it68.hasNext()) {
                        ((Callbacks) it68.next()).showMediaOutputSwitcher(str4, userHandle, token);
                    }
                    break;
                case CommandQueue.MSG_TOGGLE_TASKBAR /* 4784128 */:
                    Iterator it69 = commandQueue.mCallbacks.iterator();
                    while (it69.hasNext()) {
                        ((Callbacks) it69.next()).toggleTaskbar();
                    }
                    break;
                case CommandQueue.MSG_CONFIRM_IMMERSIVE_PROMPT /* 5046272 */:
                    Iterator it70 = commandQueue.mCallbacks.iterator();
                    while (it70.hasNext()) {
                        ((Callbacks) it70.next()).confirmImmersivePrompt();
                    }
                    break;
                case CommandQueue.MSG_IMMERSIVE_CHANGED /* 5111808 */:
                    SomeArgs someArgs20 = (SomeArgs) message.obj;
                    int i12 = someArgs20.argi1;
                    z = someArgs20.argi2 != 0;
                    int i13 = someArgs20.argi3;
                    Iterator it71 = commandQueue.mCallbacks.iterator();
                    while (it71.hasNext()) {
                        ((Callbacks) it71.next()).immersiveModeChanged(i12, z, i13);
                    }
                    break;
                case CommandQueue.MSG_SET_QS_TILES /* 5177344 */:
                    Iterator it72 = commandQueue.mCallbacks.iterator();
                    while (it72.hasNext()) {
                        ((Callbacks) it72.next()).setQsTiles((String[]) message.obj);
                    }
                    break;
                case CommandQueue.MSG_ENTER_DESKTOP /* 5242880 */:
                    int i14 = ((SomeArgs) message.obj).argi1;
                    Iterator it73 = commandQueue.mCallbacks.iterator();
                    while (it73.hasNext()) {
                        ((Callbacks) it73.next()).moveFocusedTaskToDesktop(i14);
                    }
                    break;
                case CommandQueue.MSG_SET_SPLITSCREEN_FOCUS /* 5308416 */:
                    Iterator it74 = commandQueue.mCallbacks.iterator();
                    while (it74.hasNext()) {
                        ((Callbacks) it74.next()).setSplitscreenFocus(((Boolean) message.obj).booleanValue());
                    }
                    break;
                case CommandQueue.MSG_TOGGLE_QUICK_SETTINGS_PANEL /* 5373952 */:
                    Iterator it75 = commandQueue.mCallbacks.iterator();
                    while (it75.hasNext()) {
                        ((Callbacks) it75.next()).toggleQuickSettingsPanel();
                    }
                    break;
                case CommandQueue.MSG_WALLET_ACTION_LAUNCH_GESTURE /* 5439488 */:
                    Iterator it76 = commandQueue.mCallbacks.iterator();
                    while (it76.hasNext()) {
                        ((Callbacks) it76.next()).onWalletLaunchGestureDetected();
                    }
                    break;
                case CommandQueue.MSG_DISPLAY_REMOVE_SYSTEM_DECORATIONS /* 5570560 */:
                    Iterator it77 = commandQueue.mCallbacks.iterator();
                    while (it77.hasNext()) {
                        ((Callbacks) it77.next()).onDisplayRemoveSystemDecorations(message.arg1);
                    }
                    break;
                case CommandQueue.MSG_DISABLE_ALL /* 5636096 */:
                    DisableStates disableStates = (DisableStates) message.obj;
                    boolean z2 = disableStates.animate;
                    for (Map.Entry entry : disableStates.displaysWithStates.entrySet()) {
                        int iIntValue4 = ((Integer) entry.getKey()).intValue();
                        Pair pair2 = (Pair) entry.getValue();
                        Iterator it78 = commandQueue.mCallbacks.iterator();
                        while (it78.hasNext()) {
                            ((Callbacks) it78.next()).disable(iIntValue4, ((Integer) pair2.first).intValue(), ((Integer) pair2.second).intValue(), z2);
                        }
                    }
                    break;
                case CommandQueue.MSG_SHOW_GLOBAL_ACTIONS /* 5701632 */:
                    Iterator it79 = commandQueue.mCallbacks.iterator();
                    while (it79.hasNext()) {
                        ((Callbacks) it79.next()).handleShowGlobalActionsMenu();
                    }
                    break;
                case CommandQueue.MSG_START_MOTION_CUES /* 5767168 */:
                    SomeArgs someArgs21 = (SomeArgs) message.obj;
                    ComponentName componentName3 = (ComponentName) someArgs21.arg1;
                    int iIntValue5 = ((Integer) someArgs21.arg2).intValue();
                    MotionCuesSettings motionCuesSettings = (MotionCuesSettings) someArgs21.arg3;
                    Iterator it80 = commandQueue.mCallbacks.iterator();
                    while (it80.hasNext()) {
                        ((Callbacks) it80.next()).startMotionCuesSession(componentName3, iIntValue5, motionCuesSettings);
                    }
                    break;
                case CommandQueue.MSG_END_MOTION_CUES /* 5832704 */:
                    Iterator it81 = commandQueue.mCallbacks.iterator();
                    while (it81.hasNext()) {
                        ((Callbacks) it81.next()).endMotionCuesSession();
                    }
                    break;
                case CommandQueue.MSG_ON_DISPLAY_INFO_CHANGED /* 5898240 */:
                    Iterator it82 = commandQueue.mCallbacks.iterator();
                    while (it82.hasNext()) {
                        ((Callbacks) it82.next()).getClass();
                    }
                    break;
                case CommandQueue.MSG_ON_CONFIGURATION_CHANGED /* 5963776 */:
                    Iterator it83 = commandQueue.mCallbacks.iterator();
                    while (it83.hasNext()) {
                        ((Callbacks) it83.next()).getClass();
                    }
                    break;
            }
        }
    }

    public CommandQueue(Context context, DisplayTracker displayTracker, CommandRegistry commandRegistry, DumpHandler dumpHandler, Lazy lazy) {
        this.mLock = new Object();
        this.mCallbacks = new CopyOnWriteArrayList<>();
        H h = new H(Looper.getMainLooper());
        this.mHandler = h;
        this.mDisplayDisabled = new SparseArray<>();
        this.mLastUpdatedImeDisplayId = -1;
        this.mDisplaySystemBarChangeMsgArgs = new SparseArray<>();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayTrackerCallback = anonymousClass1;
        this.mContext = context;
        this.mDisplayTracker = displayTracker;
        this.mRegistry = commandRegistry;
        this.mDumpHandler = dumpHandler;
        displayTracker.addDisplayChangeCallback(anonymousClass1, new HandlerExecutor(h));
        setDisabled(displayTracker.getDefaultDisplayId(), 0, 0);
        this.mPowerInteractor = lazy;
    }

    private Pair<Integer, Integer> getDisabled(int i) {
        Pair<Integer, Integer> pair = this.mDisplayDisabled.get(i);
        if (pair != null) {
            return pair;
        }
        Pair<Integer, Integer> pair2 = new Pair<>(0, 0);
        this.mDisplayDisabled.put(i, pair2);
        return pair2;
    }

    private int getDisabled1(int i) {
        return ((Integer) getDisabled(i).first).intValue();
    }

    private int getDisabled2(int i) {
        return ((Integer) getDisabled(i).second).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSetImeWindowStatus(int i, @InputMethodService.ImeWindowVisibility int i2, int i3, boolean z) {
        int i4;
        if (i == -1) {
            return;
        }
        if ((!UserManager.isVisibleBackgroundUsersEnabled() || !this.mContext.getResources().getBoolean(R.bool.config_perDisplayFocusEnabled)) && (i4 = this.mLastUpdatedImeDisplayId) != i && i4 != -1) {
            sendImeNotVisibleStatusForPrevNavBar();
        }
        Iterator<Callbacks> it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            it.next().setImeWindowStatus(i, i2, i3, z);
        }
        this.mLastUpdatedImeDisplayId = i;
    }

    private void sendImeNotVisibleStatusForPrevNavBar() {
        Iterator<Callbacks> it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            it.next().setImeWindowStatus(this.mLastUpdatedImeDisplayId, 0, 0, false);
        }
    }

    private void setDisabled(int i, int i2, int i3) {
        this.mDisplayDisabled.put(i, new Pair<>(Integer.valueOf(i2), Integer.valueOf(i3)));
    }

    public void abortTransient(int i, int i2) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = i2;
            this.mHandler.obtainMessage(MSG_ABORT_TRANSIENT, someArgsObtain).sendToTarget();
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(Callbacks callbacks) {
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d(TAG, "addCallback callbacks = " + callbacks);
        }
        this.mCallbacks.add(callbacks);
        for (int i = 0; i < this.mDisplayDisabled.size(); i++) {
            int iKeyAt = this.mDisplayDisabled.keyAt(i);
            callbacks.disable(iKeyAt, getDisabled1(iKeyAt), getDisabled2(iKeyAt), false);
        }
    }

    public void addQsTile(ComponentName componentName) {
        addQsTileToFrontOrEnd(componentName, false);
    }

    public void addQsTileToFrontOrEnd(ComponentName componentName, boolean z) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.arg1 = componentName;
            someArgsObtain.arg2 = Boolean.valueOf(z);
            this.mHandler.obtainMessage(MSG_ADD_QS_TILE, someArgsObtain).sendToTarget();
        }
    }

    public void animateCollapsePanels() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(262144);
            this.mHandler.obtainMessage(262144, 0, 0).sendToTarget();
        }
    }

    public void animateExpandNotificationsPanel() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_EXPAND_NOTIFICATIONS);
            this.mHandler.sendEmptyMessage(MSG_EXPAND_NOTIFICATIONS);
        }
    }

    public void animateExpandSettingsPanel(String str) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_EXPAND_SETTINGS);
            this.mHandler.obtainMessage(MSG_EXPAND_SETTINGS, str).sendToTarget();
        }
    }

    public void appTransitionCancelled(int i) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_APP_TRANSITION_CANCELLED, i, 0).sendToTarget();
        }
    }

    public void appTransitionFinished(int i) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_APP_TRANSITION_FINISHED, i, 0).sendToTarget();
        }
    }

    public void appTransitionPending(int i, boolean z) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_APP_TRANSITION_PENDING, i, z ? 1 : 0).sendToTarget();
        }
    }

    public void appTransitionStarting(int i, long j, long j2, boolean z) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = z ? 1 : 0;
            someArgsObtain.arg1 = Long.valueOf(j);
            someArgsObtain.arg2 = Long.valueOf(j2);
            this.mHandler.obtainMessage(MSG_APP_TRANSITION_STARTING, someArgsObtain).sendToTarget();
        }
    }

    public void cancelPreloadRecentApps() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_CANCEL_PRELOAD_RECENT_APPS);
            this.mHandler.obtainMessage(MSG_CANCEL_PRELOAD_RECENT_APPS, 0, 0, null).sendToTarget();
        }
    }

    public void cancelRequestAddTile(String str) {
        this.mHandler.obtainMessage(MSG_TILE_SERVICE_REQUEST_CANCEL, str).sendToTarget();
    }

    public void clickQsTile(ComponentName componentName) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_CLICK_QS_TILE, componentName).sendToTarget();
        }
    }

    public void confirmImmersivePrompt() {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_CONFIRM_IMMERSIVE_PROMPT).sendToTarget();
        }
    }

    public void disable(int i, int i2, int i3, boolean z) {
        synchronized (this.mLock) {
            try {
                setDisabled(i, i2, i3);
                this.mHandler.removeMessages(MSG_DISABLE);
                SomeArgs someArgsObtain = SomeArgs.obtain();
                someArgsObtain.argi1 = i;
                someArgsObtain.argi2 = i2;
                someArgsObtain.argi3 = i3;
                someArgsObtain.argi4 = z ? 1 : 0;
                Message messageObtainMessage = this.mHandler.obtainMessage(MSG_DISABLE, someArgsObtain);
                if (Looper.myLooper() == this.mHandler.getLooper()) {
                    this.mHandler.handleMessage(messageObtainMessage);
                    messageObtainMessage.recycle();
                } else {
                    messageObtainMessage.sendToTarget();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void disableForAllDisplays(DisableStates disableStates) {
        synchronized (this.mLock) {
            try {
                for (Map.Entry entry : disableStates.displaysWithStates.entrySet()) {
                    int iIntValue = ((Integer) entry.getKey()).intValue();
                    Pair pair = (Pair) entry.getValue();
                    setDisabled(iIntValue, ((Integer) pair.first).intValue(), ((Integer) pair.second).intValue());
                }
                this.mHandler.removeMessages(MSG_DISABLE_ALL);
                Message messageObtainMessage = this.mHandler.obtainMessage(MSG_DISABLE_ALL, disableStates);
                if (Looper.myLooper() == this.mHandler.getLooper()) {
                    this.mHandler.handleMessage(messageObtainMessage);
                    messageObtainMessage.recycle();
                } else {
                    messageObtainMessage.sendToTarget();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void dismissInattentiveSleepWarning(boolean z) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_DISMISS_INATTENTIVE_SLEEP_WARNING, Boolean.valueOf(z)).sendToTarget();
        }
    }

    public void dismissKeyboardShortcutsMenu() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_DISMISS_KEYBOARD_SHORTCUTS);
            this.mHandler.obtainMessage(MSG_DISMISS_KEYBOARD_SHORTCUTS).sendToTarget();
        }
    }

    public void dumpProto(String[] strArr, ParcelFileDescriptor parcelFileDescriptor) {
        new AnonymousClass2(parcelFileDescriptor.getFileDescriptor(), strArr, parcelFileDescriptor).start();
    }

    public void endMotionCuesSession() {
        this.mHandler.obtainMessage(MSG_END_MOTION_CUES).sendToTarget();
    }

    public void handleSystemKey(KeyEvent keyEvent) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_HANDLE_SYSTEM_KEY, keyEvent).sendToTarget();
        }
    }

    public void hideAuthenticationDialog(long j) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argl1 = j;
            this.mHandler.obtainMessage(MSG_BIOMETRIC_HIDE, someArgsObtain).sendToTarget();
        }
    }

    public void hideRecentApps(boolean z, boolean z2) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_HIDE_RECENT_APPS);
            this.mHandler.obtainMessage(MSG_HIDE_RECENT_APPS, z ? 1 : 0, z2 ? 1 : 0, null).sendToTarget();
        }
    }

    public void hideToast(String str, IBinder iBinder) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.arg1 = str;
            someArgsObtain.arg2 = iBinder;
            this.mHandler.obtainMessage(MSG_HIDE_TOAST, someArgsObtain).sendToTarget();
        }
    }

    public void immersiveModeChanged(int i, boolean z, int i2) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = z ? 1 : 0;
            someArgsObtain.argi3 = i2;
            this.mHandler.obtainMessage(MSG_IMMERSIVE_CHANGED, someArgsObtain).sendToTarget();
        }
    }

    public void moveFocusedTaskToDesktop(int i) {
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.argi1 = i;
        this.mHandler.obtainMessage(MSG_ENTER_DESKTOP, someArgsObtain).sendToTarget();
    }

    public void moveFocusedTaskToFullscreen(int i) {
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.argi1 = i;
        this.mHandler.obtainMessage(MSG_MOVE_FOCUSED_TASK_TO_FULLSCREEN, someArgsObtain).sendToTarget();
    }

    public void moveFocusedTaskToStageSplit(int i, boolean z) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = z ? 1 : 0;
            this.mHandler.obtainMessage(MSG_MOVE_FOCUSED_TASK_TO_STAGE_SPLIT, someArgsObtain).sendToTarget();
        }
    }

    public Object observe(LifecycleOwner lifecycleOwner, Object obj) {
        return observe(lifecycleOwner.getLifecycle(), obj);
    }

    public void onBiometricAuthenticated(int i) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            this.mHandler.obtainMessage(MSG_BIOMETRIC_AUTHENTICATED, someArgsObtain).sendToTarget();
        }
    }

    public void onBiometricError(int i, int i2, int i3) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = i2;
            someArgsObtain.argi3 = i3;
            this.mHandler.obtainMessage(MSG_BIOMETRIC_ERROR, someArgsObtain).sendToTarget();
        }
    }

    public void onBiometricHelp(int i, String str) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.arg1 = str;
            this.mHandler.obtainMessage(MSG_BIOMETRIC_HELP, someArgsObtain).sendToTarget();
        }
    }

    public void onCameraLaunchGestureDetected(int i) {
        synchronized (this.mLock) {
            try {
                Lazy lazy = this.mPowerInteractor;
                if (lazy != null) {
                    ((PowerInteractor) lazy.get()).onCameraLaunchGestureDetected();
                }
                this.mHandler.removeMessages(MSG_CAMERA_LAUNCH_GESTURE);
                this.mHandler.obtainMessage(MSG_CAMERA_LAUNCH_GESTURE, i, 0).sendToTarget();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onConfigurationChanged() {
        this.mHandler.obtainMessage(MSG_ON_CONFIGURATION_CHANGED).sendToTarget();
    }

    public void onDisplayAddSystemDecorations(int i) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_DISPLAY_ADD_SYSTEM_DECORATIONS, i, 0).sendToTarget();
        }
    }

    public void onDisplayInfoChanged() {
        this.mHandler.obtainMessage(MSG_ON_DISPLAY_INFO_CHANGED).sendToTarget();
    }

    public void onDisplayRemoveSystemDecorations(int i) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_DISPLAY_REMOVE_SYSTEM_DECORATIONS, i, 0).sendToTarget();
        }
    }

    public void onEmergencyActionLaunchGestureDetected() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_EMERGENCY_ACTION_LAUNCH_GESTURE);
            this.mHandler.obtainMessage(MSG_EMERGENCY_ACTION_LAUNCH_GESTURE).sendToTarget();
        }
    }

    public void onProposedRotationChanged(int i, boolean z) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_ROTATION_PROPOSAL);
            this.mHandler.obtainMessage(MSG_ROTATION_PROPOSAL, i, z ? 1 : 0, null).sendToTarget();
        }
    }

    public void onRecentsAnimationStateChanged(boolean z) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_RECENTS_ANIMATION_STATE_CHANGED, z ? 1 : 0, 0).sendToTarget();
        }
    }

    public void onSystemBarAttributesChanged(int i, int i2, AppearanceRegion[] appearanceRegionArr, boolean z, int i3, int i4, String str, LetterboxDetails[] letterboxDetailsArr) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi5 = 1;
            this.mHandler.removeMessages(MSG_SYSTEM_BAR_CHANGED, this.mDisplaySystemBarChangeMsgArgs.get(i, someArgsObtain));
            someArgsObtain.recycle();
            SomeArgs someArgsObtain2 = SomeArgs.obtain();
            someArgsObtain2.argi1 = i;
            someArgsObtain2.argi2 = i2;
            someArgsObtain2.argi3 = z ? 1 : 0;
            someArgsObtain2.arg1 = appearanceRegionArr;
            someArgsObtain2.argi4 = i3;
            someArgsObtain2.argi5 = i4;
            someArgsObtain2.arg3 = str;
            someArgsObtain2.arg4 = letterboxDetailsArr;
            Handler handler = this.mHandler;
            handler.sendMessageAtFrontOfQueue(handler.obtainMessage(MSG_SYSTEM_BAR_CHANGED, someArgsObtain2));
            this.mDisplaySystemBarChangeMsgArgs.put(i, someArgsObtain2);
        }
    }

    public void onWalletLaunchGestureDetected() {
        synchronized (this.mLock) {
            try {
                Lazy lazy = this.mPowerInteractor;
                if (lazy != null) {
                    ((PowerInteractor) lazy.get()).onWalletLaunchGestureDetected();
                }
                this.mHandler.removeMessages(MSG_WALLET_ACTION_LAUNCH_GESTURE);
                this.mHandler.obtainMessage(MSG_WALLET_ACTION_LAUNCH_GESTURE).sendToTarget();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean panelsEnabled() {
        return (getDisabled1(this.mDisplayTracker.getDefaultDisplayId()) & 65536) == 0 && (getDisabled2(this.mDisplayTracker.getDefaultDisplayId()) & 4) == 0;
    }

    public void passThroughShellCommand(String[] strArr, ParcelFileDescriptor parcelFileDescriptor) {
        new AnonymousClass2(new PrintWriter(new FileOutputStream(parcelFileDescriptor.getFileDescriptor())), strArr, parcelFileDescriptor).start();
    }

    public void preloadRecentApps() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_PRELOAD_RECENT_APPS);
            this.mHandler.obtainMessage(MSG_PRELOAD_RECENT_APPS, 0, 0, null).sendToTarget();
        }
    }

    public void recomputeDisableFlags(int i, boolean z) {
        synchronized (this.mLock) {
            disable(i, getDisabled1(i), getDisabled2(i), z);
        }
    }

    public void registerNearbyMediaDevicesProvider(INearbyMediaDevicesProvider iNearbyMediaDevicesProvider) {
        this.mHandler.obtainMessage(MSG_REGISTER_NEARBY_MEDIA_DEVICE_PROVIDER, iNearbyMediaDevicesProvider).sendToTarget();
    }

    public void remQsTile(ComponentName componentName) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_REMOVE_QS_TILE, componentName).sendToTarget();
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(Callbacks callbacks) {
        KgdLogUtil.i(TAG, "removeCallback callbacks = " + callbacks);
        this.mCallbacks.remove(callbacks);
    }

    public void removeIcon(String str) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(65536, 2, 0, str).sendToTarget();
        }
    }

    public void requestAddTile(int i, ComponentName componentName, CharSequence charSequence, CharSequence charSequence2, Icon icon, IAddTileResultCallback iAddTileResultCallback) {
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.arg1 = componentName;
        someArgsObtain.arg2 = charSequence;
        someArgsObtain.arg3 = charSequence2;
        someArgsObtain.arg4 = icon;
        someArgsObtain.arg5 = iAddTileResultCallback;
        someArgsObtain.arg6 = Integer.valueOf(i);
        this.mHandler.obtainMessage(MSG_TILE_SERVICE_REQUEST_ADD, someArgsObtain).sendToTarget();
    }

    public void requestMagnificationConnection(boolean z) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_REQUEST_MAGNIFICATION_CONNECTION, Boolean.valueOf(z)).sendToTarget();
        }
    }

    public void requestTileServiceListeningState(ComponentName componentName) {
        this.mHandler.obtainMessage(MSG_TILE_SERVICE_REQUEST_LISTENING_STATE, componentName).sendToTarget();
    }

    public void runGcForTest() {
        GcUtils.runGcAndFinalizersSync();
    }

    public void setBiometicContextListener(IBiometricContextListener iBiometricContextListener) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_SET_BIOMETRICS_LISTENER, iBiometricContextListener).sendToTarget();
        }
    }

    public void setIcon(String str, StatusBarIcon statusBarIcon) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(65536, 1, 0, new Pair(str, statusBarIcon)).sendToTarget();
        }
    }

    public void setImeWindowStatus(int i, @InputMethodService.ImeWindowVisibility int i2, int i3, boolean z) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(524288);
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = i2;
            someArgsObtain.argi3 = i3;
            someArgsObtain.argi4 = z ? 1 : 0;
            this.mHandler.obtainMessage(524288, someArgsObtain).sendToTarget();
        }
    }

    public void setNavigationBarLumaSamplingEnabled(int i, boolean z) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_SET_NAVIGATION_BAR_LUMA_SAMPLING_ENABLED, i, z ? 1 : 0).sendToTarget();
        }
    }

    public void setQsTiles(String[] strArr) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_SET_QS_TILES, strArr).sendToTarget();
        }
    }

    public void setSplitscreenFocus(boolean z) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_SET_SPLITSCREEN_FOCUS, Boolean.valueOf(z)).sendToTarget();
        }
    }

    public void setTopAppHidesStatusBar(boolean z) {
        this.mHandler.removeMessages(MSG_SET_TOP_APP_HIDES_STATUS_BAR);
        this.mHandler.obtainMessage(MSG_SET_TOP_APP_HIDES_STATUS_BAR, z ? 1 : 0, 0).sendToTarget();
    }

    public void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_SET_UDFPS_REFRESH_RATE_CALLBACK, iUdfpsRefreshRateRequestCallback).sendToTarget();
        }
    }

    public void setWindowState(int i, int i2, int i3) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_SET_WINDOW_STATE, i, i2, Integer.valueOf(i3)).sendToTarget();
        }
    }

    public void showAssistDisclosure() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_ASSIST_DISCLOSURE);
            this.mHandler.obtainMessage(MSG_ASSIST_DISCLOSURE).sendToTarget();
        }
    }

    public void showAuthenticationDialog(PromptInfo promptInfo, IBiometricSysuiReceiver iBiometricSysuiReceiver, int[] iArr, boolean z, boolean z2, int i, long j, String str, long j2) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.arg1 = promptInfo;
            someArgsObtain.arg2 = iBiometricSysuiReceiver;
            someArgsObtain.arg3 = iArr;
            someArgsObtain.arg4 = Boolean.valueOf(z);
            someArgsObtain.arg5 = Boolean.valueOf(z2);
            someArgsObtain.argi1 = i;
            someArgsObtain.arg6 = str;
            someArgsObtain.argl1 = j;
            someArgsObtain.argl2 = j2;
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricViewCreateFactory().adjustUxFlag(this.mContext, true);
            OplusSysUiSchedMgr.getInstance().requestSysResource(OplusSysUiSchedMgr.UafSceneEvent.SYSTEMUI_SHOW_BIOMETRIC_PROMPT);
            Message messageObtainMessage = this.mHandler.obtainMessage(MSG_BIOMETRIC_SHOW, someArgsObtain);
            messageObtainMessage.setAsynchronous(true);
            messageObtainMessage.sendToTarget();
        }
    }

    public void showGlobalActionsMenu() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_SHOW_GLOBAL_ACTIONS);
            this.mHandler.obtainMessage(MSG_SHOW_GLOBAL_ACTIONS).sendToTarget();
        }
    }

    public void showInattentiveSleepWarning() {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_SHOW_INATTENTIVE_SLEEP_WARNING).sendToTarget();
        }
    }

    public void showMediaOutputSwitcher(String str, UserHandle userHandle, @Nullable MediaSession.Token token) {
        int callingUid = Binder.getCallingUid();
        if (callingUid != 0 && callingUid != 1000) {
            throw new SecurityException("Call only allowed from system server.");
        }
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.arg1 = str;
            someArgsObtain.arg2 = userHandle;
            someArgsObtain.arg3 = token;
            this.mHandler.obtainMessage(MSG_SHOW_MEDIA_OUTPUT_SWITCHER, someArgsObtain).sendToTarget();
        }
    }

    public void showOrHideGlobalActionsMenu() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_SHOW_OR_HIDE_GLOBAL_ACTIONS);
            this.mHandler.obtainMessage(MSG_SHOW_OR_HIDE_GLOBAL_ACTIONS).sendToTarget();
        }
    }

    public void showPictureInPictureMenu() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_SHOW_PICTURE_IN_PICTURE_MENU);
            this.mHandler.obtainMessage(MSG_SHOW_PICTURE_IN_PICTURE_MENU).sendToTarget();
        }
    }

    public void showPinningEnterExitToast(boolean z) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_SHOW_PINNING_TOAST_ENTER_EXIT, Boolean.valueOf(z)).sendToTarget();
        }
    }

    public void showPinningEscapeToast() {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_SHOW_PINNING_TOAST_ESCAPE).sendToTarget();
        }
    }

    public void showRearDisplayDialog(int i) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_SHOW_REAR_DISPLAY_DIALOG, Integer.valueOf(i)).sendToTarget();
        }
    }

    public void showRecentApps(boolean z) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_SHOW_RECENT_APPS);
            this.mHandler.obtainMessage(MSG_SHOW_RECENT_APPS, z ? 1 : 0, 0, null).sendToTarget();
        }
    }

    public void showScreenPinningRequest(int i) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_SHOW_SCREEN_PIN_REQUEST, i, 0, null).sendToTarget();
        }
    }

    public void showShutdownUi(boolean z, String str) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_SHOW_SHUTDOWN_UI);
            this.mHandler.obtainMessage(MSG_SHOW_SHUTDOWN_UI, z ? 1 : 0, 0, str).sendToTarget();
        }
    }

    public void showToast(int i, String str, IBinder iBinder, CharSequence charSequence, IBinder iBinder2, int i2, @Nullable ITransientNotificationCallback iTransientNotificationCallback, int i3) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.arg1 = str;
            someArgsObtain.arg2 = iBinder;
            someArgsObtain.arg3 = charSequence;
            someArgsObtain.arg4 = iBinder2;
            someArgsObtain.arg5 = iTransientNotificationCallback;
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = i2;
            someArgsObtain.argi3 = i3;
            this.mHandler.obtainMessage(MSG_SHOW_TOAST, someArgsObtain).sendToTarget();
        }
    }

    public void showTransient(int i, int i2, boolean z) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = i2;
            someArgsObtain.argi3 = z ? 1 : 0;
            this.mHandler.obtainMessage(MSG_SHOW_TRANSIENT, someArgsObtain).sendToTarget();
        }
    }

    public void showWirelessChargingAnimation(int i) {
        this.mHandler.removeMessages(MSG_SHOW_CHARGING_ANIMATION);
        this.mHandler.obtainMessage(MSG_SHOW_CHARGING_ANIMATION, i, 0).sendToTarget();
    }

    public void startAssist(Bundle bundle) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_START_ASSIST);
            this.mHandler.obtainMessage(MSG_START_ASSIST, bundle).sendToTarget();
        }
    }

    public void startMotionCuesSession(ComponentName componentName, int i, MotionCuesSettings motionCuesSettings) {
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.arg1 = componentName;
        someArgsObtain.arg2 = Integer.valueOf(i);
        someArgsObtain.arg3 = motionCuesSettings;
        this.mHandler.obtainMessage(MSG_START_MOTION_CUES, someArgsObtain).sendToTarget();
    }

    public void startTracing() {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_TRACING_STATE_CHANGED, Boolean.TRUE).sendToTarget();
        }
    }

    public void stopTracing() {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_TRACING_STATE_CHANGED, Boolean.FALSE).sendToTarget();
        }
    }

    public void suppressAmbientDisplay(boolean z) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(MSG_SUPPRESS_AMBIENT_DISPLAY, Boolean.valueOf(z)).sendToTarget();
        }
    }

    public void toggleKeyboardShortcutsMenu(int i) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_TOGGLE_KEYBOARD_SHORTCUTS);
            this.mHandler.obtainMessage(MSG_TOGGLE_KEYBOARD_SHORTCUTS, i, 0).sendToTarget();
        }
    }

    public void toggleNotificationsPanel() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_TOGGLE_NOTIFICATION_PANEL);
            this.mHandler.obtainMessage(MSG_TOGGLE_NOTIFICATION_PANEL, 0, 0).sendToTarget();
        }
    }

    public void toggleQuickSettingsPanel() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_TOGGLE_QUICK_SETTINGS_PANEL);
            this.mHandler.obtainMessage(MSG_TOGGLE_QUICK_SETTINGS_PANEL, 0, 0).sendToTarget();
        }
    }

    public void toggleRecentApps() {
        LogUtil.i(LogUtil.TAG_NAVBAR, TAG, "toggleRecentApps from input  not handler");
        ArrayList arrayList = new ArrayList(this.mCallbacks);
        for (int i = 0; i < arrayList.size(); i++) {
            ((Callbacks) arrayList.get(i)).toggleRecentApps();
        }
    }

    public void toggleSplitScreen() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_TOGGLE_APP_SPLIT_SCREEN);
            this.mHandler.obtainMessage(MSG_TOGGLE_APP_SPLIT_SCREEN, 0, 0, null).sendToTarget();
        }
    }

    public void toggleTaskbar() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(MSG_TOGGLE_TASKBAR);
            this.mHandler.obtainMessage(MSG_TOGGLE_TASKBAR, 0, 0, null).sendToTarget();
        }
    }

    public void unregisterNearbyMediaDevicesProvider(INearbyMediaDevicesProvider iNearbyMediaDevicesProvider) {
        this.mHandler.obtainMessage(MSG_UNREGISTER_NEARBY_MEDIA_DEVICE_PROVIDER, iNearbyMediaDevicesProvider).sendToTarget();
    }

    public void updateMediaTapToTransferReceiverDisplay(int i, MediaRoute2Info mediaRoute2Info, @Nullable Icon icon, @Nullable CharSequence charSequence) {
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.arg1 = Integer.valueOf(i);
        someArgsObtain.arg2 = mediaRoute2Info;
        someArgsObtain.arg3 = icon;
        someArgsObtain.arg4 = charSequence;
        this.mHandler.obtainMessage(MSG_MEDIA_TRANSFER_RECEIVER_STATE, someArgsObtain).sendToTarget();
    }

    public void updateMediaTapToTransferSenderDisplay(int i, MediaRoute2Info mediaRoute2Info, IUndoMediaTransferCallback iUndoMediaTransferCallback) {
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.arg1 = Integer.valueOf(i);
        someArgsObtain.arg2 = mediaRoute2Info;
        someArgsObtain.arg3 = iUndoMediaTransferCallback;
        this.mHandler.obtainMessage(MSG_MEDIA_TRANSFER_SENDER_STATE, someArgsObtain).sendToTarget();
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public /* bridge */ /* synthetic */ Object observe(Lifecycle lifecycle, Object obj) {
        super.observe(lifecycle, obj);
        return obj;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.CommandQueue$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 extends Thread {
        public final /* synthetic */ int $r8$classId = 1;
        public final /* synthetic */ String[] val$args;
        public final /* synthetic */ ParcelFileDescriptor val$pfd;
        public final /* synthetic */ Object val$pw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PrintWriter printWriter, String[] strArr, ParcelFileDescriptor parcelFileDescriptor) {
            super("Sysui.passThroughShellCommand");
            this.val$pw = printWriter;
            this.val$args = strArr;
            this.val$pfd = parcelFileDescriptor;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() throws IOException {
            switch (this.$r8$classId) {
                case 0:
                    try {
                        if (CommandQueue.this.mRegistry != null) {
                            CommandQueue.this.mRegistry.onShellCommand((PrintWriter) this.val$pw, this.val$args);
                        }
                        try {
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    } finally {
                        ((PrintWriter) this.val$pw).flush();
                        try {
                            this.val$pfd.close();
                        } catch (Exception unused2) {
                        }
                    }
                default:
                    try {
                        if (CommandQueue.this.mDumpHandler != null) {
                            CommandQueue.this.mDumpHandler.dump((FileDescriptor) this.val$pw, new PrintWriter(new CommandQueue$3$1()), this.val$args);
                        }
                        try {
                            this.val$pfd.close();
                            return;
                        } catch (Exception unused3) {
                            return;
                        }
                    } finally {
                        try {
                            this.val$pfd.close();
                        } catch (Exception unused4) {
                        }
                    }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FileDescriptor fileDescriptor, String[] strArr, ParcelFileDescriptor parcelFileDescriptor) {
            super("Sysui.dumpProto");
            this.val$pw = fileDescriptor;
            this.val$args = strArr;
            this.val$pfd = parcelFileDescriptor;
        }
    }

    public void appTransitionPending(int i) {
        appTransitionPending(i, false);
    }

    public void animateCollapsePanels(int i, boolean z) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(262144);
            this.mHandler.obtainMessage(262144, i, z ? 1 : 0).sendToTarget();
        }
    }

    public void appTransitionStarting(int i, long j, long j2) {
        appTransitionStarting(i, j, j2, false);
    }

    public void disable(int i, int i2, int i3) {
        disable(i, i2, i3, true);
    }

    public CommandQueue(Context context, DisplayTracker displayTracker) {
        this(context, displayTracker, null, null, null);
    }
}
