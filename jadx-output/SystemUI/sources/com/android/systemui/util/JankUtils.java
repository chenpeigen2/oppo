package com.android.systemui.util;

import android.content.Context;
import android.os.Trace;
import android.util.Log;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.wm.shell.putt.OnePuttTransitionHandler;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.view.IJankManager;
import com.oplus.view.JankManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import oplus.util.IOplusGcSupressionExt;
import system.ext.loader.core.ExtLoader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class JankUtils {
    public static final String BANNER_NF_APPEAR = "BANNER_NF_APPEAR";
    public static final String BANNER_NF_APPEAR_L1 = "BANNER_NF_APPEAR_L1";
    public static final String BANNER_NF_APPEAR_L2 = "BANNER_NF_APPEAR_L2";
    public static final String BANNER_NF_DISAPPEAR = "BANNER_NF_DISAPPEAR";
    public static final String BANNER_NF_OPEN = "BANNER_NF_OPEN";
    public static final String BANNER_NF_OPEN_L1 = "BANNER_NF_OPEN_L1";
    public static final String BANNER_NF_REPLY = "BANNER_NF_REPLY";
    public static final String BANNER_NF_SW_OPEN = "BANNER_NF_SW_OPEN";
    public static final String BLUETOOTH_PANEL_L1_DESC = "BLUETOOTH_PANEL_L1";
    public static final String BLUETOOTH_PANEL_L2_DESC = "BLUETOOTH_PANEL_L2";
    public static final String BLUETOOTH_SWITCH_L1_DESC = "BLUETOOTH_SWITCH_L1";
    public static final String CLICK_TO_BLUETOOTH_SECOND_PAGE = "Click To Bluetooth Second Page";
    public static final String CLICK_TO_WLAN_SECOND_PAGE = "Click To Wlan Second Page";
    public static final String DESC_KEYGUARD_OCCLUDE = "Occlude Animation";
    public static final String DESC_KEYGUARD_UNOCCLUDE = "UnOcclude Animation";
    public static final String FACE_UNLOCK_DESC = "face unlock";
    public static final String FINGERPRINT_UNLOCK_DESC = "fingerprint unlock";
    public static final String GOTO_LOCKSCREEN_NTF_CAPSULE_STATE_DESC = "Entering capsule state";
    public static final String GOTO_LOCKSCREEN_NTF_STACK_STATE_DESC = "Enter stack notification";
    public static final String KEYGUARD_SCREEN_ON_ANIMATION = "screen on animation";
    public static final String KEYGUARD_UNLOCK_ANIMATION = "unlock animation";
    public static final String KEYGUARD_WAKINGUP_DESC = "Keyguard WakingUp";
    public static final String LOCKPATTERN_QS_SCROLL_DESC = "QS scroll";
    public static final String LOCKPATTERN_UNLOCK_DESC = "LockPattern unlock";
    public static final String LOCK_SCREEN_CAPSULE_TRANSITION = "LOCK_SCREEN_CAPSULE_TRANSITION";
    public static final String LOCK_SCREEN_NF_OPEN = "LOCK_SCREEN_NF_OPEN";
    public static final String LOCK_SCREEN_NF_OPEN_L1 = "LOCK_SCREEN_NF_OPEN_L1";
    public static final String MOBILE_DATA_SWITCH_L1_DESC = "MOBILE_DATA_SWITCH_L1";
    public static final String MUSIC_PANEL_CLOSE_DESC = "MUSIC_PANEL_CLOSE";
    public static final String MUSIC_PANEL_L1_DESC = "MUSIC_PANEL_L1";
    public static final String MUSIC_PANEL_L2_DESC = "MUSIC_PANEL_L2";
    public static final String MUSIC_PANEL_OPEN_DESC = "MUSIC_PANEL_OPEN";
    public static final String NC_TO_QS = "NC_TO_QS";
    public static final String NFG_EXPAND = "NFG_EXPAND";
    public static final String NFG_FOLD = "NFG_FOLD";
    public static final String NF_EXPAND = "NF_EXPAND";
    public static final String NF_FOLD = "NF_FOLD";
    public static final String NIGHT_SWITCH_L1_DESC = "FADE_SWITCH_L1";
    public static final String NOTIFICATION_CLICK_DESC = "notification click";
    public static final String NOTIFICATION_SCROLL_DESC = "notification scroll";
    public static final String NS_CLOSE = "NS_CLOSE";
    public static final String PANEL_CLOSE = "PANEL_CLOSE";
    public static final String PANEL_CLOSE_DESC = "QS_CLOSE";
    public static final String PANEL_NF_OPEN = "PANEL_NF_OPEN";
    public static final String PANEL_NF_OPEN_L1 = "PANEL_NF_OPEN_L1";
    public static final String PLUGINSEEDLING_CAPSULELAUNCH_DESC = "PluginSeedling Capsule Launch";
    public static final String PLUGINSEEDLING_CARD_LAUNCH_DESC = "PluginSeedling Card Launch";
    public static final String PLUGINSEEDLING_FADEOUT_DESC = "PluginSeedling fadeOut";
    public static final String PLUGINSEEDLING_STARTCAPSULE_DESC = "PluginSeedling Capsule Appears";
    public static final String POSITION_SWITCH_L1_DESC = "POSITION_SWITCH_L1";
    public static final String PULL_DOWN_QS_DESC = "pull down QS";
    public static final String PULL_DOWN_SEPARATE_NOTIFICATION_DESC = "pull down separate notification";
    public static final String PULL_DOWN_STATUS_BAR_DESC = "pull down statusbar";
    public static final String QS_CLOSE_DESC = "QS_CLOSE";
    public static final String QS_PULL_DESC = "QS PULL";
    public static final String QS_TO_NC = "QS_TO_NC";
    public static final String ROTATION_SWITCH_L1_DESC = "ROTATION_SWITCH_L1";
    public static final String SCENE_BLUETOOTH_DESC = "bt";
    public static final String SCENE_CELL_DESC = "cell";
    public static final String SCENE_LOCATION_DESC = "location";
    public static final String SCENE_ROTATION_DESC = "rotation";
    public static final String SCENE_WLAN_DESC = "wifi";
    public static final String SEPERATE_QS_SCROLL = "SEPERATE_QS_SCROLL";
    public static final String SWIPE_UP_ENTER_NOTIFICATION_CENTER_DESC = "Swipe up to enter the notification center";
    private static final String TAG = "JankUtils";
    public static final String VOLUMEDIALOG_SHOW_DESC = "VolumeDialog show";
    public static final String VOLUME_BAR_SHOWING_DESC = "Volume Bar Showing";
    public static final String VOLUME_PANEL_SHOWING_DESC = "Volume Panel Showing";
    public static final String WLAN_PANEL_L1_DESC = "WLAN_PANEL_L1";
    public static final String WLAN_PANEL_L2_DESC = "WLAN_PANEL_L2";
    public static final String WLAN_SWITCH_L1_DESC = "WLAN_SWITCH_L1";
    public static final JankUtils INSTANCE = new JankUtils();
    public static final int[] IGNORE_EXPAND_TYPE = {100, AFConstants.ACTION_DEVICE_ERROR, 132};
    private static final IOplusGcSupressionExt gcSupressionExt = (IOplusGcSupressionExt) ExtLoader.create(IOplusGcSupressionExt.class);

    public static final void asyncLatencySceneAppend(String str, int i, String str2) {
        JankManager.getInstance().asyncLatencySceneEnd(str, i, 4, str2);
    }

    public static final void asyncLatencySceneBegin(String str, int i, String str2) {
        Trace.traceBegin(8L, "asyncLatencyBegin_" + str2);
        IJankManager.SceneInfo sceneInfo = new IJankManager.SceneInfo();
        sceneInfo.initBasicInfo((Context) null, 0, i, str2);
        sceneInfo.setPackageName(str);
        JankManager.getInstance().asyncLatencySceneBegin(sceneInfo);
        Trace.traceEnd(8L);
    }

    public static final void asyncLatencySceneEnd(String str, int i, String str2) {
        JankManager.getInstance().asyncLatencySceneEnd(str, i, 8, str2);
    }

    public static final void bluetoothPanelSceneBegin(Context context) {
        latencySceneBegin(context, OnePuttTransitionHandler.ANIM_SECOND_DURATION, BLUETOOTH_PANEL_L1_DESC, 1000L);
        latencySceneBegin(context, 434, BLUETOOTH_PANEL_L2_DESC, 2000L);
    }

    public static final void bluetoothSwitchSceneBegin(Context context) {
        latencySceneBegin(context, 451, BLUETOOTH_SWITCH_L1_DESC, 500L);
    }

    public static final void bluetoothSwitchSceneEnd(Context context) {
        latencySceneEnd(context, 451);
    }

    public static final void callGcSupression(int i) {
        IOplusGcSupressionExt iOplusGcSupressionExt = gcSupressionExt;
        iOplusGcSupressionExt.callGcDesupression(3);
        iOplusGcSupressionExt.callGcSupression(3, i);
    }

    public static final void cellularSwitchSceneBegin(Context context) {
        latencySceneBegin(context, 455, MOBILE_DATA_SWITCH_L1_DESC, 500L);
    }

    public static final void cellularSwitchSceneEnd(Context context) {
        latencySceneEnd(context, 455);
    }

    public static final void darkModeChangeSceneBegin(Context context) {
        latencySceneBegin(context, 461, NIGHT_SWITCH_L1_DESC, 2000L);
    }

    public static final void darkModeChangeSceneEnd(Context context) {
        latencySceneEnd(context, 461);
    }

    public static final void gfxSceneBegin(Context context, int i, String str, long j, long j2, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "JankUtils-->".concat("gfxSceneBegin; scene: " + i + "; sceneDes: " + str));
        }
        AnimAfsManager.INSTANCE.scheduleAnimationCtrl(i, true);
        IJankManager.SceneInfo sceneInfo = new IJankManager.SceneInfo();
        sceneInfo.initBasicInfo(context, 2, i, str);
        sceneInfo.updateThreshold(j, 0L, 0, 0L, z ? 8 : 4, j2);
        JankManager.getInstance().gfxSceneBegin(context, sceneInfo);
    }

    public static final void gfxSceneEnd(Context context, int... iArr) {
        for (int i : iArr) {
            AnimAfsManager.INSTANCE.scheduleAnimationCtrl(i, false);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                KeyguardService$$ExternalSyntheticOutline0.m(i, "gfxSceneEnd; scene: ", "JankUtils-->", "SystemUi--Common");
            }
            JankManager.getInstance().gfxSceneEnd(context, i);
        }
    }

    public static final void latencySceneBegin(Context context, int i, String str, long j) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "JankUtils-->".concat("latencySceneBegin; scene: " + i + "; sceneDes: " + str));
        }
        IJankManager.SceneInfo sceneInfo = new IJankManager.SceneInfo();
        sceneInfo.initBasicInfo(context, 0, i, str);
        sceneInfo.setLatencyThresholdMs(j);
        JankManager.getInstance().latencySceneBegin(context, sceneInfo);
    }

    public static final void latencySceneEnd(Context context, int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "latencySceneEnd; scene: ", "JankUtils-->", "SystemUi--Common");
        }
        JankManager.getInstance().latencySceneEnd(context, i, new ArrayList());
    }

    public static final void locationSwitchSceneBegin(Context context) {
        latencySceneBegin(context, 457, POSITION_SWITCH_L1_DESC, 500L);
    }

    public static final void locationSwitchSceneEnd(Context context) {
        latencySceneEnd(context, 457);
    }

    public static final void rotationSwitchSceneBegin(Context context) {
        latencySceneBegin(context, 459, ROTATION_SWITCH_L1_DESC, 500L);
    }

    public static final void rotationSwitchSceneEnd(Context context) {
        latencySceneEnd(context, 459);
    }

    public static final void wlanPanelSceneBegin(Context context) {
        latencySceneBegin(context, 331, WLAN_PANEL_L1_DESC, 500L);
        latencySceneBegin(context, 432, WLAN_PANEL_L2_DESC, 2000L);
    }

    public static final void wlanSwitchSceneBegin(Context context) {
        latencySceneBegin(context, 453, WLAN_SWITCH_L1_DESC, 500L);
    }

    public static final void wlanSwitchSceneEnd(Context context) {
        latencySceneEnd(context, 453);
    }
}
