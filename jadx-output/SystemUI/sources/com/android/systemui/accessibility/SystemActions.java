package com.android.systemui.accessibility;

import android.R;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.drawable.Icon;
import android.hardware.input.InputManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.IWindowManager;
import android.view.KeyEvent;
import android.view.WindowManagerGlobal;
import android.view.accessibility.AccessibilityManager;
import com.android.internal.accessibility.util.AccessibilityUtils;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.util.ScreenshotHelper;
import com.android.systemui.CoreStartable;
import com.android.systemui.recents.Recents;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.BaseShadeControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.phone.StatusBarWindowCallback;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.Assert;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class SystemActions implements CoreStartable, ConfigurationController.ConfigurationListener {
    public final AccessibilityManager mA11yManager;
    public final Context mContext;
    public boolean mDismissNotificationShadeActionRegistered;
    public final DisplayTracker mDisplayTracker;
    public final KeyguardStateController mKeyguardStateController;
    public Locale mLocale;
    public final StatusBarWindowCallback mNotificationShadeCallback;
    public final NotificationShadeWindowController mNotificationShadeController;
    public final Lazy mPanelExpansionInteractor;
    public final SystemActionsBroadcastReceiver mReceiver = new SystemActionsBroadcastReceiver();
    public final Optional mRecentsOptional;
    public final ScreenshotHelper mScreenshotHelper;
    public final ShadeController mShadeController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class SystemActionsBroadcastReceiver extends BroadcastReceiver {
        public static final /* synthetic */ int $r8$clinit = 0;

        public SystemActionsBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            action.hashCode();
            switch (action) {
                case "SYSTEM_ACTION_BACK":
                    SystemActions.this.sendDownAndUpKeyEvents(4);
                    break;
                case "SYSTEM_ACTION_HOME":
                    SystemActions.this.sendDownAndUpKeyEvents(3);
                    break;
                case "SYSTEM_ACTION_MENU":
                    SystemActions.this.handleMenu();
                    break;
                case "SYSTEM_ACTION_MEDIA_PLAY_PAUSE":
                    SystemActions.this.handleMediaPlayPause();
                    break;
                case "SYSTEM_ACTION_POWER_DIALOG":
                    try {
                        WindowManagerGlobal.getWindowManagerService().showGlobalActions();
                        break;
                    } catch (RemoteException unused) {
                        Log.e("SystemActions", "failed to display power dialog.");
                        return;
                    }
                case "SYSTEM_ACTION_NOTIFICATIONS":
                    ((BaseShadeControllerImpl) SystemActions.this.mShadeController).animateExpandShade();
                    break;
                case "SYSTEM_ACTION_ACCESSIBILITY_SHORTCUT":
                    SystemActions.this.mA11yManager.performAccessibilityShortcut();
                    break;
                case "SYSTEM_ACTION_LOCK_SCREEN":
                    SystemActions systemActions = SystemActions.this;
                    IWindowManager windowManagerService = WindowManagerGlobal.getWindowManagerService();
                    Log.d("SystemActions", "going to sleep for accessibility");
                    ((PowerManager) systemActions.mContext.getSystemService(PowerManager.class)).goToSleep(SystemClock.uptimeMillis(), 7, 0);
                    try {
                        windowManagerService.lockNow((Bundle) null);
                        break;
                    } catch (RemoteException unused2) {
                        Log.e("SystemActions", "failed to lock screen.");
                        return;
                    }
                case "SYSTEM_ACTION_RECENTS":
                    SystemActions.this.mRecentsOptional.ifPresent(new SystemActions$$ExternalSyntheticLambda1());
                    break;
                case "SYSTEM_ACTION_ACCESSIBILITY_BUTTON_MENU":
                    SystemActions systemActions2 = SystemActions.this;
                    systemActions2.mA11yManager.notifyAccessibilityButtonLongClicked(systemActions2.mDisplayTracker.getDefaultDisplayId());
                    break;
                case "SYSTEM_ACTION_DPAD_CENTER":
                    SystemActions.this.sendDownAndUpKeyEvents(23);
                    break;
                case "SYSTEM_ACTION_DPAD_UP":
                    SystemActions.this.sendDownAndUpKeyEvents(19);
                    break;
                case "SYSTEM_ACTION_ACCESSIBILITY_BUTTON":
                    SystemActions systemActions3 = SystemActions.this;
                    systemActions3.mA11yManager.notifyAccessibilityButtonClicked(systemActions3.mDisplayTracker.getDefaultDisplayId());
                    break;
                case "SYSTEM_ACTION_HEADSET_HOOK":
                    SystemActions.this.handleHeadsetHook();
                    break;
                case "SYSTEM_ACTION_TAKE_SCREENSHOT":
                    SystemActions.this.mScreenshotHelper.takeScreenshot(4, new Handler(Looper.getMainLooper()), (Consumer) null);
                    break;
                case "SYSTEM_ACTION_QUICK_SETTINGS":
                    ((BaseShadeControllerImpl) SystemActions.this.mShadeController).animateExpandQs();
                    break;
                case "SYSTEM_ACTION_DPAD_RIGHT":
                    SystemActions.this.sendDownAndUpKeyEvents(22);
                    break;
                case "SYSTEM_ACTION_ACCESSIBILITY_DISMISS_NOTIFICATION_SHADE":
                    SystemActions.this.mShadeController.animateCollapseShade(0);
                    break;
                case "SYSTEM_ACTION_DPAD_DOWN":
                    SystemActions.this.sendDownAndUpKeyEvents(20);
                    break;
                case "SYSTEM_ACTION_DPAD_LEFT":
                    SystemActions.this.sendDownAndUpKeyEvents(21);
                    break;
            }
        }
    }

    public SystemActions(Context context, UserTracker userTracker, NotificationShadeWindowController notificationShadeWindowController, KeyguardStateController keyguardStateController, ShadeController shadeController, Lazy lazy, Optional<Recents> optional, DisplayTracker displayTracker) {
        this.mContext = context;
        this.mKeyguardStateController = keyguardStateController;
        this.mShadeController = shadeController;
        this.mPanelExpansionInteractor = lazy;
        this.mRecentsOptional = optional;
        this.mDisplayTracker = displayTracker;
        this.mLocale = context.getResources().getConfiguration().getLocales().get(0);
        this.mA11yManager = (AccessibilityManager) context.getSystemService("accessibility");
        this.mNotificationShadeController = notificationShadeWindowController;
        SystemActions$$ExternalSyntheticLambda0 systemActions$$ExternalSyntheticLambda0 = new SystemActions$$ExternalSyntheticLambda0();
        systemActions$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mNotificationShadeCallback = systemActions$$ExternalSyntheticLambda0;
        this.mScreenshotHelper = new ScreenshotHelper(context);
    }

    public final RemoteAction createRemoteAction(int i, String str) {
        Context context;
        PendingIntent broadcast;
        Icon iconCreateWithResource = Icon.createWithResource(this.mContext, R.drawable.ic_info);
        String string = this.mContext.getString(i);
        String string2 = this.mContext.getString(i);
        context = this.mContext;
        int i2 = SystemActionsBroadcastReceiver.$r8$clinit;
        this.mReceiver.getClass();
        str.hashCode();
        switch (str) {
            case "SYSTEM_ACTION_BACK":
            case "SYSTEM_ACTION_HOME":
            case "SYSTEM_ACTION_MENU":
            case "SYSTEM_ACTION_MEDIA_PLAY_PAUSE":
            case "SYSTEM_ACTION_POWER_DIALOG":
            case "SYSTEM_ACTION_NOTIFICATIONS":
            case "SYSTEM_ACTION_ACCESSIBILITY_SHORTCUT":
            case "SYSTEM_ACTION_LOCK_SCREEN":
            case "SYSTEM_ACTION_RECENTS":
            case "SYSTEM_ACTION_ACCESSIBILITY_BUTTON_MENU":
            case "SYSTEM_ACTION_DPAD_CENTER":
            case "SYSTEM_ACTION_DPAD_UP":
            case "SYSTEM_ACTION_ACCESSIBILITY_BUTTON":
            case "SYSTEM_ACTION_HEADSET_HOOK":
            case "SYSTEM_ACTION_TAKE_SCREENSHOT":
            case "SYSTEM_ACTION_QUICK_SETTINGS":
            case "SYSTEM_ACTION_DPAD_RIGHT":
            case "SYSTEM_ACTION_ACCESSIBILITY_DISMISS_NOTIFICATION_SHADE":
            case "SYSTEM_ACTION_DPAD_DOWN":
            case "SYSTEM_ACTION_DPAD_LEFT":
                broadcast = PendingIntent.getBroadcast(context, 0, SystemActionsHelper.createIntent(context, str), 67108864);
                break;
            default:
                broadcast = null;
                break;
        }
        return new RemoteAction(iconCreateWithResource, string, string2, broadcast);
    }

    @VisibleForTesting
    public void handleHeadsetHook() {
        if (AccessibilityUtils.interceptHeadsetHookForActiveCall(this.mContext)) {
            return;
        }
        sendDownAndUpKeyEvents(79);
    }

    @VisibleForTesting
    public void handleMediaPlayPause() {
        sendDownAndUpKeyEvents(85);
    }

    @VisibleForTesting
    public void handleMenu() {
        sendDownAndUpKeyEvents(82);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        Locale locale = this.mContext.getResources().getConfiguration().getLocales().get(0);
        if (locale.equals(this.mLocale)) {
            return;
        }
        this.mLocale = locale;
        registerActions();
    }

    public final void registerActions() {
        RemoteAction remoteActionCreateRemoteAction = createRemoteAction(R.string.action_menu_overflow_description, "SYSTEM_ACTION_BACK");
        RemoteAction remoteActionCreateRemoteAction2 = createRemoteAction(R.string.activitychooserview_choose_application_error, "SYSTEM_ACTION_HOME");
        RemoteAction remoteActionCreateRemoteAction3 = createRemoteAction(R.string.aerr_application, "SYSTEM_ACTION_RECENTS");
        RemoteAction remoteActionCreateRemoteAction4 = createRemoteAction(R.string.adbwifi_active_notification_message, "SYSTEM_ACTION_NOTIFICATIONS");
        RemoteAction remoteActionCreateRemoteAction5 = createRemoteAction(R.string.add_account_label, "SYSTEM_ACTION_QUICK_SETTINGS");
        RemoteAction remoteActionCreateRemoteAction6 = createRemoteAction(R.string.add_account_button_label, "SYSTEM_ACTION_POWER_DIALOG");
        RemoteAction remoteActionCreateRemoteAction7 = createRemoteAction(R.string.adb_active_notification_message, "SYSTEM_ACTION_LOCK_SCREEN");
        RemoteAction remoteActionCreateRemoteAction8 = createRemoteAction(R.string.aerr_application_repeated, "SYSTEM_ACTION_TAKE_SCREENSHOT");
        RemoteAction remoteActionCreateRemoteAction9 = createRemoteAction(R.string.activitychooserview_choose_application, "SYSTEM_ACTION_HEADSET_HOOK");
        RemoteAction remoteActionCreateRemoteAction10 = createRemoteAction(R.string.activity_resolver_work_profiles_support, "SYSTEM_ACTION_ACCESSIBILITY_SHORTCUT");
        RemoteAction remoteActionCreateRemoteAction11 = createRemoteAction(R.string.activity_resolver_use_once, "SYSTEM_ACTION_DPAD_UP");
        RemoteAction remoteActionCreateRemoteAction12 = createRemoteAction(R.string.activity_chooser_view_see_all, "SYSTEM_ACTION_DPAD_DOWN");
        RemoteAction remoteActionCreateRemoteAction13 = createRemoteAction(R.string.activity_list_empty, "SYSTEM_ACTION_DPAD_LEFT");
        RemoteAction remoteActionCreateRemoteAction14 = createRemoteAction(R.string.activity_resolver_use_always, "SYSTEM_ACTION_DPAD_RIGHT");
        RemoteAction remoteActionCreateRemoteAction15 = createRemoteAction(R.string.activity_chooser_view_dialog_title_default, "SYSTEM_ACTION_DPAD_CENTER");
        RemoteAction remoteActionCreateRemoteAction16 = createRemoteAction(R.string.adb_debugging_notification_channel_tv, "SYSTEM_ACTION_MENU");
        RemoteAction remoteActionCreateRemoteAction17 = createRemoteAction(R.string.adb_active_notification_title, "SYSTEM_ACTION_MEDIA_PLAY_PAUSE");
        this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction, 1);
        this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction2, 2);
        this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction3, 3);
        if (this.mShadeController.isShadeEnabled()) {
            this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction4, 4);
            this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction5, 5);
        }
        this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction6, 6);
        this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction7, 8);
        this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction8, 9);
        this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction9, 10);
        this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction10, 13);
        this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction11, 16);
        this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction12, 17);
        this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction13, 18);
        this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction14, 19);
        this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction15, 20);
        this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction16, 21);
        this.mA11yManager.registerSystemAction(remoteActionCreateRemoteAction17, 22);
        registerOrUnregisterDismissNotificationShadeAction();
    }

    public final void registerOrUnregisterDismissNotificationShadeAction() {
        Assert.isMainThread();
        if (!((PanelExpansionInteractor) this.mPanelExpansionInteractor.get()).isPanelExpanded() || ((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing) {
            if (this.mDismissNotificationShadeActionRegistered) {
                this.mA11yManager.unregisterSystemAction(15);
                this.mDismissNotificationShadeActionRegistered = false;
                return;
            }
            return;
        }
        if (this.mDismissNotificationShadeActionRegistered) {
            return;
        }
        this.mA11yManager.registerSystemAction(createRemoteAction(R.string.action_mode_done, SystemActionsHelper.INTENT_ACTION_ACCESSIBILITY_DISMISS_NOTIFICATION_SHADE), 15);
        this.mDismissNotificationShadeActionRegistered = true;
    }

    public final void sendDownAndUpKeyEvents(int i) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        sendKeyEventIdentityCleared(jUptimeMillis, i, jUptimeMillis, 0);
        sendKeyEventIdentityCleared(jUptimeMillis, i, SystemClock.uptimeMillis(), 1);
    }

    public final void sendKeyEventIdentityCleared(long j, int i, long j2, int i2) {
        KeyEvent keyEventObtain = KeyEvent.obtain(j, j2, i2, i, 0, 0, -1, 0, 8, 257, null);
        ((InputManager) this.mContext.getSystemService(InputManager.class)).injectInputEvent(keyEventObtain, 0);
        keyEventObtain.recycle();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ((NotificationShadeWindowControllerImpl) this.mNotificationShadeController).registerCallback(this.mNotificationShadeCallback);
        Context context = this.mContext;
        int i = SystemActionsBroadcastReceiver.$r8$clinit;
        SystemActionsBroadcastReceiver systemActionsBroadcastReceiver = this.mReceiver;
        systemActionsBroadcastReceiver.getClass();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("SYSTEM_ACTION_BACK");
        intentFilter.addAction("SYSTEM_ACTION_HOME");
        intentFilter.addAction("SYSTEM_ACTION_RECENTS");
        intentFilter.addAction("SYSTEM_ACTION_NOTIFICATIONS");
        intentFilter.addAction("SYSTEM_ACTION_QUICK_SETTINGS");
        intentFilter.addAction("SYSTEM_ACTION_POWER_DIALOG");
        intentFilter.addAction("SYSTEM_ACTION_LOCK_SCREEN");
        intentFilter.addAction("SYSTEM_ACTION_TAKE_SCREENSHOT");
        intentFilter.addAction("SYSTEM_ACTION_HEADSET_HOOK");
        intentFilter.addAction("SYSTEM_ACTION_ACCESSIBILITY_BUTTON");
        intentFilter.addAction("SYSTEM_ACTION_ACCESSIBILITY_BUTTON_MENU");
        intentFilter.addAction("SYSTEM_ACTION_ACCESSIBILITY_SHORTCUT");
        intentFilter.addAction(SystemActionsHelper.INTENT_ACTION_ACCESSIBILITY_DISMISS_NOTIFICATION_SHADE);
        intentFilter.addAction("SYSTEM_ACTION_DPAD_UP");
        intentFilter.addAction("SYSTEM_ACTION_DPAD_DOWN");
        intentFilter.addAction("SYSTEM_ACTION_DPAD_LEFT");
        intentFilter.addAction("SYSTEM_ACTION_DPAD_RIGHT");
        intentFilter.addAction("SYSTEM_ACTION_DPAD_CENTER");
        intentFilter.addAction("SYSTEM_ACTION_MENU");
        intentFilter.addAction("SYSTEM_ACTION_MEDIA_PLAY_PAUSE");
        context.registerReceiverForAllUsers(systemActionsBroadcastReceiver, intentFilter, "com.android.systemui.permission.SELF", null, 2);
        registerActions();
    }
}
