package com.oplus.systemui.navigationbar.gesture.proxy;

import android.content.Context;
import android.util.ArraySet;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NavBarBackupRestoreProxy extends AbsBackupRestoreProxy {
    private static final String ASSIST_LONG_PRESS_HOME_ENABLE = "assist_long_press_home_enabled";
    private static final String BUTTONS_POSITION = "navigation_buttons_position";
    private static final String BUTTONS_POSITION_SWITCH = "navigation_buttons_switch_direct";
    public static final Companion Companion = new Companion();
    private static final String KEY_VIRTUAL_KEY_LONG_PRESS_HOME = "oplus_home_button_cui_enable";
    private static final String NAV_STATE = "navigate_mode";
    private static final String NEED_SHOW_GESTURE_GUIDE = "need_show_learn_gesture_guide";
    private static final String OPLUS_HOME_BUTTON_WAKE_UP_OCR = "oplus_home_button_wake_up_ocr_enable";
    private static final String OPLUS_HOME_HANDLE_WAKE_UP_OCR = "oplus_home_handle_wake_up_ocr_enable";
    private static final String SWIPE_SIDE_GESTURE_BACK_VIBRATE_ENABLE = "gesture_side_back_vibrate_enable";
    private static final String SWIPE_SIDE_GESTURE_HANDLE_CUI = "oplus_gesture_handle_cui_enable";
    private static final String SWIPE_SIDE_GESTURE_HAS_FEATURE = "has_feature_gesture_side";
    private static final String SWIPE_SIDE_GESTURE_HIDE_BAR_ENABLE = "hide_gesture_side_bar_enable";
    private static final String SWIPE_SIDE_GESTURE_MISTOUCH_PREVENTION_ENABLE = "mistouch_prevetion_side_enable";
    private static final String SWIPE_SIDE_GESTURE_MISTOUCH_PREVENTION_TYPE = "mistouch_prevetion_side_type";
    private static final String SWIPE_UP_GESTURE_BAR_TYPE = "hide_gesture_bar_enable";
    private static final String SWIPE_UP_GESTURE_KEYS_MODE = "navigate_gesture_mode";
    private static final String SWIPE_UP_GESTURE_MISTOUCH_PREVENTION_ENABLE = "mistouch_prevetion_enable";
    private static final String VIRTUAL_KEY_COMBINATION_TYPE = "navigate_botton_combination";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy
    public ArraySet<String> loadKeys(Context context) {
        ArraySet<String> arraySet = new ArraySet<>();
        arraySet.add(NAV_STATE);
        arraySet.add(VIRTUAL_KEY_COMBINATION_TYPE);
        arraySet.add(SWIPE_UP_GESTURE_KEYS_MODE);
        arraySet.add("hide_gesture_bar_enable");
        arraySet.add(SWIPE_UP_GESTURE_MISTOUCH_PREVENTION_ENABLE);
        arraySet.add(SWIPE_SIDE_GESTURE_MISTOUCH_PREVENTION_ENABLE);
        arraySet.add(SWIPE_SIDE_GESTURE_MISTOUCH_PREVENTION_TYPE);
        arraySet.add(SWIPE_SIDE_GESTURE_HIDE_BAR_ENABLE);
        arraySet.add("oplus_gesture_handle_cui_enable");
        arraySet.add("oplus_home_button_cui_enable");
        arraySet.add("oplus_home_button_wake_up_ocr_enable");
        arraySet.add("oplus_home_handle_wake_up_ocr_enable");
        arraySet.add("gesture_side_back_vibrate_enable");
        arraySet.add("has_feature_gesture_side");
        arraySet.add("need_show_learn_gesture_guide");
        arraySet.add("assist_long_press_home_enabled");
        arraySet.add("navigation_buttons_position");
        arraySet.add("navigation_buttons_switch_direct");
        return arraySet;
    }

    @Override // com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy
    public HashMap<String, String> onBackup(Context context) {
        String str;
        String str2;
        LogUtil.i$default(LogUtil.TAG_NAVBAR, getTAG(), "doBackup", null, 8);
        HashMap<String, String> map = new HashMap<>();
        NavBarSettingsValueProxy.Companion companion = NavBarSettingsValueProxy.Companion;
        String strValueOf = String.valueOf(companion.getNavState(context));
        String strValueOf2 = String.valueOf(companion.getVirtualKeyCombinationType(context));
        String strValueOf3 = String.valueOf(companion.getSwipeUpGestureKeysMode(context));
        String strValueOf4 = String.valueOf(companion.getSwipeUpGestureBarType(context));
        String strValueOf5 = String.valueOf(companion.getSwipeUpGestureMistouchPreventionEnable(context));
        String strValueOf6 = String.valueOf(companion.getSwipeSideGestureMistouchPreventionEnable(context));
        String strValueOf7 = String.valueOf(companion.getSwipeSideGestureMistouchPreventionType(context));
        String strValueOf8 = String.valueOf(companion.getSwipeSideGestureBarType(context));
        String strValueOf9 = String.valueOf(companion.getNavbarHandlerCuiEnable(context));
        String strValueOf10 = String.valueOf(companion.getVirtualKeyLongPressHomeCuiEnable(context));
        String strValueOf11 = String.valueOf(companion.getVirtualKeyLongPressHomeOcrEnable(context));
        String strValueOf12 = String.valueOf(companion.getNavbarHandlerOcrEnable(context));
        String tag = getTAG();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            str2 = strValueOf10;
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR);
            str = strValueOf9;
            sbM16m.append("onBackup oplusHomeButtonWakeUpOcr:" + strValueOf11 + " oplusHomeHandleWakeUpOcr:" + strValueOf12);
            Log.d("SystemUi--NavBar", sbM16m.toString());
        } else {
            str = strValueOf9;
            str2 = strValueOf10;
        }
        String strValueOf13 = String.valueOf(companion.getSwipeSideEnableBackVibrate(context));
        String strValueOf14 = String.valueOf(companion.getNeedShowGestureGuide(context));
        String strValueOf15 = String.valueOf(companion.getLongPressHomeWakeAssistEnable(context));
        String strValueOf16 = String.valueOf(companion.getNavButtonsPosition(context));
        String strValueOf17 = String.valueOf(companion.getNavButtonsSwitchDirect(context));
        map.put(NAV_STATE, strValueOf);
        map.put(SWIPE_UP_GESTURE_KEYS_MODE, strValueOf3);
        map.put(VIRTUAL_KEY_COMBINATION_TYPE, strValueOf2);
        map.put("hide_gesture_bar_enable", strValueOf4);
        map.put(SWIPE_UP_GESTURE_MISTOUCH_PREVENTION_ENABLE, strValueOf5);
        map.put(VIRTUAL_KEY_COMBINATION_TYPE, strValueOf2);
        map.put(SWIPE_SIDE_GESTURE_MISTOUCH_PREVENTION_TYPE, strValueOf7);
        map.put(SWIPE_SIDE_GESTURE_MISTOUCH_PREVENTION_ENABLE, strValueOf6);
        map.put(SWIPE_SIDE_GESTURE_HIDE_BAR_ENABLE, strValueOf8);
        map.put("oplus_gesture_handle_cui_enable", str);
        map.put("oplus_home_button_cui_enable", str2);
        map.put("oplus_home_button_wake_up_ocr_enable", strValueOf11);
        map.put("oplus_home_handle_wake_up_ocr_enable", strValueOf12);
        map.put("gesture_side_back_vibrate_enable", strValueOf13);
        map.put("need_show_learn_gesture_guide", strValueOf14);
        map.put("assist_long_press_home_enabled", strValueOf15);
        map.put("navigation_buttons_position", strValueOf16);
        map.put("navigation_buttons_switch_direct", strValueOf17);
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x01c2  */
    @Override // com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onRestore(android.content.Context r24, java.util.HashMap<java.lang.String, java.lang.String> r25) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.navigationbar.gesture.proxy.NavBarBackupRestoreProxy.onRestore(android.content.Context, java.util.HashMap):void");
    }
}
