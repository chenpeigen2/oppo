package com.android.systemui.plugins.statusbar;

import android.app.TaskInfo;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.annotations.DependsOn;
import com.android.systemui.plugins.annotations.ProtectedReturn;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(action = "com.android.systemui.action.OPLUS_PLUGIN_SEEDLING", version = 1)
@DependsOn(target = SysUiStateController.class)
/* loaded from: classes.dex */
public interface SeedlingPlugin extends Plugin {
    public static final String ACTION = "com.android.systemui.action.OPLUS_PLUGIN_SEEDLING";
    public static final int AFS_SEEDLING_EVENT_ID = 100;
    public static final int CAPSULE_CARD = 3;
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int FAKE_CAPSULE = 4;
    public static final String KET_STATE_ON_AOD_UNREGISTER = "onAodUnRegister";
    public static final int KEYGUARD_STATUS_BAR = 1;
    public static final String KEY_APP_SWITCH_EXIT_PKG = "app_switch_exit_pkg";
    public static final String KEY_APP_SWITCH_RESUME_ACTIVITY = "app_switch_resume_activity";
    public static final String KEY_APP_SWITCH_RESUME_PKG = "app_switch_resume_pkg";
    public static final String KEY_APP_SWITCH_RESUME_PKG_USER_ID = "app_switch_resume_pkg_user_id";
    public static final String KEY_APP_SWITCH_TRANSIENT_HIDE = "isTransientHide";
    public static final String KEY_APP_UID = "appUid";
    public static final String KEY_CAN_START_REMOTE = "startRemoteAnimator";
    public static final String KEY_CUR_ITEM = "curItem";
    public static final String KEY_CUR_LIFECYCLE = "curLifecycle";
    public static final String KEY_DISABLE_NTF_CONTENT_BG_COLOR = "disableNtfContentBgColor";
    public static final String KEY_DISMISS_POPUPMENU = "dismissPopupMenu";
    public static final String KEY_DISMISS_REASON = "dismissReason";
    public static final String KEY_HEADS_UP_NOTIFICATION_PKG = "headsUpNotificationPackage";
    public static final String KEY_IS_ANIMATION_RUNNING = "isAnimationRunning";
    public static final String KEY_IS_CHILDRENMODE = "isChildernMode";
    public static final String KEY_IS_DEVICEPROVISIONED = "isDeviceProvisioned";
    public static final String KEY_IS_EXP_REGION = "isExpRegion";
    public static final String KEY_IS_FROM = "isFrom";
    public static final String KEY_IS_HIDE_FOR_CHARGE = "isHideForCharge";
    public static final String KEY_IS_ON_KEYGUARD = "isOnKeyguard";
    public static final String KEY_IS_OVERLOCK_SCREEN = "isOverLockscreen";
    public static final String KEY_LAST_ITEM = "lastItem";
    public static final String KEY_LAST_LIFECYCLE = "lastLifecycle";
    public static final String KEY_LOCK_CAPSULE_MODE = "lockCapsuleMode";
    public static final String KEY_LOCK_NTF_MODE = "lockNtfMode";
    public static final String KEY_LOOP_START_ACTIVITY = "loopStartActivity";
    public static final String KEY_METHOD = "method";
    public static final String KEY_ON_EXPAND_FRACTION_NO_ANIM_AFTER = "onExpandFractionNoAnimAfter";
    public static final String KEY_ON_EXPAND_FRACTION_NO_ANIM_BEFORE = "onExpandFractionNoAnimBefore";
    public static final String KEY_ON_PANEL_EXPAND_FRACTION_CHANGE = "onPanelExpandFractionChange";
    public static final String KEY_ON_SEAMLESS_COLLAPSE_END = "onSeamlessCollapseEnd";
    public static final String KEY_ON_SEAMLESS_EXPAND_START = "onSeamlessExpandStart";
    public static final String KEY_OVERRIDE_TRANSITION = "overrideTransition";
    public static final String KEY_PANORAMIC_AOD_STATE_CHANGE = "panoramicAodStateChange";
    public static final String KEY_PLACEHOLDER_LOCATION = "placeholder_location";
    public static final String KEY_PLACEHOLDER_WIDTH = "placeholder_width";
    public static final String KEY_SERVICE_ID = "serviceId";
    public static final String KEY_SERVICE_KEY = "serviceKey";
    public static final String KEY_START_ACTIVITY = "startActivityAsUser";
    public static final String KEY_START_INTENT = "startIntent";
    public static final String KEY_START_INTENT_LIST = "intentList";
    public static final String KEY_START_SETTING_INTENT = "startSettingIntent";
    public static final String KEY_STATE = "state";
    public static final String KEY_STATE_HAS_CAPSULE = "hasCapsule";
    public static final String KEY_STATE_HEADS_UP_NOTIFICATION_PINNED_MODE = "headsUpNotificationPinnedMode";
    public static final String KEY_STATE_NOTIFY_APP_TRANSITION = "notifyAppTransition";
    public static final String KEY_STATE_ON_AOD_REGISTER = "onAodRegister";
    public static final String KEY_STATE_ON_FRONT_APP_SWITCH = "onFrontAppSwitched";
    public static final String KEY_STATE_ON_HOLE_RECT_CHANGED = "onHoleRectChanged";
    public static final String KEY_STATE_ON_OVERVIEW_PROXY_SERVICE_INIT = "onOverviewProxyServiceInit";
    public static final String KEY_STATE_ON_PROCESS_DIED = "onProcessDied";
    public static final String KEY_STATE_ON_SHOW_HEADS_UP_NOTIFICATION = "onShowHeadsUpNotification";
    public static final String KEY_STATE_ON_USERID_CHANGED = "onUserIdChanged";
    public static final String KEY_STATE_ON_WINDOW_VISIBLE_STATE_CHANGED = "onWindowVisibleStateChanged";
    public static final String LA_STATE_CAPSULE = "capsule";
    public static final String METHOD_AOD_CLICK = "aodClick";
    public static final String METHOD_CAN_SHOW_HEADS_UP_NOTIFICATION = "canShowHeadsUpNotification";
    public static final String METHOD_CHECK_AVAILABLE = "checkAvailable";
    public static final String METHOD_ENABLE_LA_STATE = "enableLAState";
    public static final String METHOD_ENABLE_SOURCE = "enableSource";
    public static final String METHOD_FORCE_STATUSBAR_VISIBLE = "setForceStatusBarVisible";
    public static final String METHOD_HAS_NOTIFICATION_SEEDING = "hasNotificationSeeding";
    public static final String METHOD_IMMERSIVE_STATE_CHANGE = "immersiveStateChange";
    public static final String METHOD_NOTIFY_CAPSULE_CHANGE_TO_LAUNCHER = "notifyCapsuleChangeToLauncher";
    public static final String METHOD_ON_AVAILABLE_CALLBACK = "onAvailableCallback";
    public static final String METHOD_ON_LOCK_CAPSULE_COLOR_CHANGED = "onLockCapsuleColorChanged";
    public static final String METHOD_ON_LOCK_NTF_MODE_CHANGE = "onLockNtfModeChanged";
    public static final String METHOD_ON_NTF_ANIMATION_STATE_CHANGE = "onLockNtfAnimationStateChanged";
    public static final String METHOD_ON_SHOW_SEEDLING_CARD = "onShowSeedlingCard";
    public static final String METHOD_PLUGIN_START_ACTIVITY = "pluginStartActivity";
    public static final String METHOD_REQUEST_IMMERSIVE_STATE = "requestImmersiveState";
    public static final String METHOD_RESET_MINI_CARD = "resetMiniCard";
    public static final String METHOD_RESET_PROCESS_FPS = "resetProcessFps";
    public static final String METHOD_SET_PROCESS_FPS = "setProcessFps";
    public static final String METHOD_SET_PROCESS_UX = "setProcessUx";
    public static final String METHOD_UPDATE_CACHE_MUSIC_ART = "updateCacheMusicArt";
    public static final String METHOD_UPDATE_CARD_CONFIG = "updateCardConfig";
    public static final String METHOD_UPDATE_LOCK_WALLPAPER = "updateLockWallpaper";
    public static final int NOTIFICATION_PANEL = 2;
    public static final String PARAM_ANIMATION_TYPE = "animationType";
    public static final String PARAM_AVAILABLE = "available";
    public static final String PARAM_ENABLE = "enable";
    public static final String PARAM_EVENT_TYPE = "eventType";
    public static final String PARAM_HAS_SYSTEM = "has_system";
    public static final String PARAM_ITEM = "item";
    public static final String PARAM_LA_REASON = "reason";
    public static final String PARAM_LA_STATE = "laState";
    public static final String PARAM_LITE_SEEDLING_ENABLE = "liteSeedlingEnable";
    public static final String PARAM_LOCK_WALLPAPER = "lockWallpaper";
    public static final String PARAM_MODE = "mode";
    public static final String PARAM_OPEN = "open";
    public static final String PARAM_PANEL_EXPAND_FRACTION = "expandFraction";
    public static final String PARAM_PANEL_EXPAND_FROM = "expandFrom";
    public static final String PARAM_PID = "pid";
    public static final String PARAM_PKG_NAME = "pkgName";
    public static final String PARAM_PREREQUISITE_FPS = "prerequisiteFps";
    public static final String PARAM_REASON = "reason";
    public static final String PARAM_RECT = "rect";
    public static final String PARAM_SEEDLING_ID = "seedlingId";
    public static final String PARAM_SUPPRESS_NOTIFICATION = "suppressNotification";
    public static final String PARAM_TARGET_FPS = "targetFps";
    public static final String PARAM_TYPE = "type";
    public static final String PARAM_UID = "uid";
    public static final String PARAM_USER_ID = "userId";
    public static final String PARAM_VISIBLE = "visible";
    public static final String PARAM_WINDOW_VISIBLE_STATE = "windowVisibleState";
    public static final String PROXY_CLASS_AOD_PLUGIN = "aodPlugin";
    public static final String PROXY_CLASS_TEMPLATE_FACTORY = "TemplateFactory";
    public static final String REASON_NOTIFICATION_ICONS_DISALLOWED = "notification_icons_disallowed";
    public static final int SCENE_EVENT_SEEDLING_ANIMATION = 3006;
    public static final int SCENE_EVENT_SEEDLING_EVENT_TRIGGERED = 3007;
    public static final int STATUS_BAR = 0;
    public static final int UX_TYPE_IMPORTANT_MSG = 2;
    public static final int UX_TYPE_JUMP = 1;
    public static final int UX_TYPE_LAUNCHER_TO_CAPSULE = 3;
    public static final int UX_TYPE_SHOW = 0;
    public static final String VALUE_AOD_CLICK_HANDLED = "aodClickHandled";
    public static final String VALUE_AOD_PKG = "aodPkg";
    public static final String VALUE_AOD_UI_STATE = "aodUiState";
    public static final String VALUE_CAN_SHOW = "canShow";
    public static final String VALUE_IS_CHILDRENMODE = "valueChildernMode";
    public static final String VALUE_IS_DEVICEPROVISIONED = "valueDeviceProvisioned";
    public static final String VALUE_IS_EXP_REGION = "valueExpRegion";
    public static final String VALUE_IS_HIDE_FOR_CHARGE = "valueHideForCharge";
    public static final String VALUE_IS_ON_KEYGUARD = "valueOnKeyguard";
    public static final String VALUE_NOTIFICATION_SEEDING = "NotificationSeeding";
    public static final String VALUE_PANORAMIC_AOD_STATE = "panoramicAodState";
    public static final String VALUE_PKG = "pkg";
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface ChangeListener {
        void onChangeCancel(Bundle bundle);

        void onChangeEnd(Bundle bundle);

        void onChangeStart(Bundle bundle);

        void onPreChange(Bundle bundle);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ACTION = "com.android.systemui.action.OPLUS_PLUGIN_SEEDLING";
        public static final int AFS_SEEDLING_EVENT_ID = 100;
        public static final int CAPSULE_CARD = 3;
        public static final int FAKE_CAPSULE = 4;
        public static final String KET_STATE_ON_AOD_UNREGISTER = "onAodUnRegister";
        public static final int KEYGUARD_STATUS_BAR = 1;
        public static final String KEY_APP_SWITCH_EXIT_PKG = "app_switch_exit_pkg";
        public static final String KEY_APP_SWITCH_RESUME_ACTIVITY = "app_switch_resume_activity";
        public static final String KEY_APP_SWITCH_RESUME_PKG = "app_switch_resume_pkg";
        public static final String KEY_APP_SWITCH_RESUME_PKG_USER_ID = "app_switch_resume_pkg_user_id";
        public static final String KEY_APP_SWITCH_TRANSIENT_HIDE = "isTransientHide";
        public static final String KEY_APP_UID = "appUid";
        public static final String KEY_CAN_START_REMOTE = "startRemoteAnimator";
        public static final String KEY_CUR_ITEM = "curItem";
        public static final String KEY_CUR_LIFECYCLE = "curLifecycle";
        public static final String KEY_DISABLE_NTF_CONTENT_BG_COLOR = "disableNtfContentBgColor";
        public static final String KEY_DISMISS_POPUPMENU = "dismissPopupMenu";
        public static final String KEY_DISMISS_REASON = "dismissReason";
        public static final String KEY_HEADS_UP_NOTIFICATION_PKG = "headsUpNotificationPackage";
        public static final String KEY_IS_ANIMATION_RUNNING = "isAnimationRunning";
        public static final String KEY_IS_CHILDRENMODE = "isChildernMode";
        public static final String KEY_IS_DEVICEPROVISIONED = "isDeviceProvisioned";
        public static final String KEY_IS_EXP_REGION = "isExpRegion";
        public static final String KEY_IS_FROM = "isFrom";
        public static final String KEY_IS_HIDE_FOR_CHARGE = "isHideForCharge";
        public static final String KEY_IS_ON_KEYGUARD = "isOnKeyguard";
        public static final String KEY_IS_OVERLOCK_SCREEN = "isOverLockscreen";
        public static final String KEY_LAST_ITEM = "lastItem";
        public static final String KEY_LAST_LIFECYCLE = "lastLifecycle";
        public static final String KEY_LOCK_CAPSULE_MODE = "lockCapsuleMode";
        public static final String KEY_LOCK_NTF_MODE = "lockNtfMode";
        public static final String KEY_LOOP_START_ACTIVITY = "loopStartActivity";
        public static final String KEY_METHOD = "method";
        public static final String KEY_ON_EXPAND_FRACTION_NO_ANIM_AFTER = "onExpandFractionNoAnimAfter";
        public static final String KEY_ON_EXPAND_FRACTION_NO_ANIM_BEFORE = "onExpandFractionNoAnimBefore";
        public static final String KEY_ON_PANEL_EXPAND_FRACTION_CHANGE = "onPanelExpandFractionChange";
        public static final String KEY_ON_SEAMLESS_COLLAPSE_END = "onSeamlessCollapseEnd";
        public static final String KEY_ON_SEAMLESS_EXPAND_START = "onSeamlessExpandStart";
        public static final String KEY_OVERRIDE_TRANSITION = "overrideTransition";
        public static final String KEY_PANORAMIC_AOD_STATE_CHANGE = "panoramicAodStateChange";
        public static final String KEY_PLACEHOLDER_LOCATION = "placeholder_location";
        public static final String KEY_PLACEHOLDER_WIDTH = "placeholder_width";
        public static final String KEY_SERVICE_ID = "serviceId";
        public static final String KEY_SERVICE_KEY = "serviceKey";
        public static final String KEY_START_ACTIVITY = "startActivityAsUser";
        public static final String KEY_START_INTENT = "startIntent";
        public static final String KEY_START_INTENT_LIST = "intentList";
        public static final String KEY_START_SETTING_INTENT = "startSettingIntent";
        public static final String KEY_STATE = "state";
        public static final String KEY_STATE_HAS_CAPSULE = "hasCapsule";
        public static final String KEY_STATE_HEADS_UP_NOTIFICATION_PINNED_MODE = "headsUpNotificationPinnedMode";
        public static final String KEY_STATE_NOTIFY_APP_TRANSITION = "notifyAppTransition";
        public static final String KEY_STATE_ON_AOD_REGISTER = "onAodRegister";
        public static final String KEY_STATE_ON_FRONT_APP_SWITCH = "onFrontAppSwitched";
        public static final String KEY_STATE_ON_HOLE_RECT_CHANGED = "onHoleRectChanged";
        public static final String KEY_STATE_ON_OVERVIEW_PROXY_SERVICE_INIT = "onOverviewProxyServiceInit";
        public static final String KEY_STATE_ON_PROCESS_DIED = "onProcessDied";
        public static final String KEY_STATE_ON_SHOW_HEADS_UP_NOTIFICATION = "onShowHeadsUpNotification";
        public static final String KEY_STATE_ON_USERID_CHANGED = "onUserIdChanged";
        public static final String KEY_STATE_ON_WINDOW_VISIBLE_STATE_CHANGED = "onWindowVisibleStateChanged";
        public static final String LA_STATE_CAPSULE = "capsule";
        public static final String METHOD_AOD_CLICK = "aodClick";
        public static final String METHOD_CAN_SHOW_HEADS_UP_NOTIFICATION = "canShowHeadsUpNotification";
        public static final String METHOD_CHECK_AVAILABLE = "checkAvailable";
        public static final String METHOD_ENABLE_LA_STATE = "enableLAState";
        public static final String METHOD_ENABLE_SOURCE = "enableSource";
        public static final String METHOD_FORCE_STATUSBAR_VISIBLE = "setForceStatusBarVisible";
        public static final String METHOD_HAS_NOTIFICATION_SEEDING = "hasNotificationSeeding";
        public static final String METHOD_IMMERSIVE_STATE_CHANGE = "immersiveStateChange";
        public static final String METHOD_NOTIFY_CAPSULE_CHANGE_TO_LAUNCHER = "notifyCapsuleChangeToLauncher";
        public static final String METHOD_ON_AVAILABLE_CALLBACK = "onAvailableCallback";
        public static final String METHOD_ON_LOCK_CAPSULE_COLOR_CHANGED = "onLockCapsuleColorChanged";
        public static final String METHOD_ON_LOCK_NTF_MODE_CHANGE = "onLockNtfModeChanged";
        public static final String METHOD_ON_NTF_ANIMATION_STATE_CHANGE = "onLockNtfAnimationStateChanged";
        public static final String METHOD_ON_SHOW_SEEDLING_CARD = "onShowSeedlingCard";
        public static final String METHOD_PLUGIN_START_ACTIVITY = "pluginStartActivity";
        public static final String METHOD_REQUEST_IMMERSIVE_STATE = "requestImmersiveState";
        public static final String METHOD_RESET_MINI_CARD = "resetMiniCard";
        public static final String METHOD_RESET_PROCESS_FPS = "resetProcessFps";
        public static final String METHOD_SET_PROCESS_FPS = "setProcessFps";
        public static final String METHOD_SET_PROCESS_UX = "setProcessUx";
        public static final String METHOD_UPDATE_CACHE_MUSIC_ART = "updateCacheMusicArt";
        public static final String METHOD_UPDATE_CARD_CONFIG = "updateCardConfig";
        public static final String METHOD_UPDATE_LOCK_WALLPAPER = "updateLockWallpaper";
        public static final int NOTIFICATION_PANEL = 2;
        public static final String PARAM_ANIMATION_TYPE = "animationType";
        public static final String PARAM_AVAILABLE = "available";
        public static final String PARAM_ENABLE = "enable";
        public static final String PARAM_EVENT_TYPE = "eventType";
        public static final String PARAM_HAS_SYSTEM = "has_system";
        public static final String PARAM_ITEM = "item";
        public static final String PARAM_LA_REASON = "reason";
        public static final String PARAM_LA_STATE = "laState";
        public static final String PARAM_LITE_SEEDLING_ENABLE = "liteSeedlingEnable";
        public static final String PARAM_LOCK_WALLPAPER = "lockWallpaper";
        public static final String PARAM_MODE = "mode";
        public static final String PARAM_OPEN = "open";
        public static final String PARAM_PANEL_EXPAND_FRACTION = "expandFraction";
        public static final String PARAM_PANEL_EXPAND_FROM = "expandFrom";
        public static final String PARAM_PID = "pid";
        public static final String PARAM_PKG_NAME = "pkgName";
        public static final String PARAM_PREREQUISITE_FPS = "prerequisiteFps";
        public static final String PARAM_REASON = "reason";
        public static final String PARAM_RECT = "rect";
        public static final String PARAM_SEEDLING_ID = "seedlingId";
        public static final String PARAM_SUPPRESS_NOTIFICATION = "suppressNotification";
        public static final String PARAM_TARGET_FPS = "targetFps";
        public static final String PARAM_TYPE = "type";
        public static final String PARAM_UID = "uid";
        public static final String PARAM_USER_ID = "userId";
        public static final String PARAM_VISIBLE = "visible";
        public static final String PARAM_WINDOW_VISIBLE_STATE = "windowVisibleState";
        public static final String PROXY_CLASS_AOD_PLUGIN = "aodPlugin";
        public static final String PROXY_CLASS_TEMPLATE_FACTORY = "TemplateFactory";
        public static final String REASON_NOTIFICATION_ICONS_DISALLOWED = "notification_icons_disallowed";
        public static final int SCENE_EVENT_SEEDLING_ANIMATION = 3006;
        public static final int SCENE_EVENT_SEEDLING_EVENT_TRIGGERED = 3007;
        public static final int STATUS_BAR = 0;
        public static final int UX_TYPE_IMPORTANT_MSG = 2;
        public static final int UX_TYPE_JUMP = 1;
        public static final int UX_TYPE_LAUNCHER_TO_CAPSULE = 3;
        public static final int UX_TYPE_SHOW = 0;
        public static final String VALUE_AOD_CLICK_HANDLED = "aodClickHandled";
        public static final String VALUE_AOD_PKG = "aodPkg";
        public static final String VALUE_AOD_UI_STATE = "aodUiState";
        public static final String VALUE_CAN_SHOW = "canShow";
        public static final String VALUE_IS_CHILDRENMODE = "valueChildernMode";
        public static final String VALUE_IS_DEVICEPROVISIONED = "valueDeviceProvisioned";
        public static final String VALUE_IS_EXP_REGION = "valueExpRegion";
        public static final String VALUE_IS_HIDE_FOR_CHARGE = "valueHideForCharge";
        public static final String VALUE_IS_ON_KEYGUARD = "valueOnKeyguard";
        public static final String VALUE_NOTIFICATION_SEEDING = "NotificationSeeding";
        public static final String VALUE_PANORAMIC_AOD_STATE = "panoramicAodState";
        public static final String VALUE_PKG = "pkg";
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static Object getProxy(SeedlingPlugin seedlingPlugin, String str) {
            return SeedlingPlugin.super.getProxy(str);
        }

        @ProtectedReturn(statement = "return -1;")
        @Deprecated
        public static int getVersion(SeedlingPlugin seedlingPlugin) {
            return SeedlingPlugin.super.getVersion();
        }

        @Deprecated
        public static void onCreate(SeedlingPlugin seedlingPlugin, Context context, Context context2) {
            SeedlingPlugin.super.onCreate(context, context2);
        }

        @Deprecated
        public static void onDestroy(SeedlingPlugin seedlingPlugin) {
            SeedlingPlugin.super.onDestroy();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface IStub {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class DefaultImpls {
            @Deprecated
            public static void addChangeListener(IStub iStub, ChangeListener changeListener) {
                IStub.super.addChangeListener(changeListener);
            }

            @Deprecated
            public static void removeChangeListener(IStub iStub, ChangeListener changeListener) {
                IStub.super.removeChangeListener(changeListener);
            }

            @Deprecated
            public static void updateMusicArtBg(IStub iStub, CustomRowEntry customRowEntry) {
                IStub.super.updateMusicArtBg(customRowEntry);
            }
        }

        default void addChangeListener(ChangeListener changeListener) {
        }

        Bundle call(Bundle bundle);

        void dispatchEvent(MotionEvent motionEvent);

        int getBackgroundColor(Context context, TaskInfo taskInfo);

        Object getProxy(String str);

        int onSeedingNotificationDataChange(List<? extends CustomRowEntry> list, boolean z);

        default void removeChangeListener(ChangeListener changeListener) {
        }

        void requestScreenState(View view, int i);

        void startPopupMenu(CustomRowEntry customRowEntry);

        default void updateMusicArtBg(CustomRowEntry customRowEntry) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes6.dex */
    public @interface Type {
    }

    static /* synthetic */ void onCreateView$default(SeedlingPlugin seedlingPlugin, int i, ViewGroup viewGroup, int i2, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: onCreateView");
            return;
        }
        if ((i2 & 2) != 0) {
            viewGroup = null;
        }
        seedlingPlugin.onCreateView(i, viewGroup);
    }

    void addChangeListener(ChangeListener changeListener);

    void bindStub(IStub iStub);

    Bundle call(Bundle bundle);

    void dump(PrintWriter printWriter, String[] strArr);

    default Object getProxy(String str) {
        return null;
    }

    void onCreateView(int i, ViewGroup viewGroup);

    void onStateChange(Bundle bundle);

    void removeChangeListener(ChangeListener changeListener);
}
