package com.oplusos.systemui.qs.util;

import android.content.Context;
import android.os.Looper;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.personality.PersonalityManagerEx;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.google.gson.Gson;
import com.oplus.compatui.OplusCompatDcsUtils$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.smartlock.OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OnePlusQsColorUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QsStatisticUtil {
    private static final String APP_ID = "20082";
    private static final String AREA_AFTER = "area_after";
    private static final String AREA_BEFORE = "area_before";
    private static final String BRIGHTNESS_AUTO = "brightness_auto";
    private static final String BRIGHTNESS_AUTO_STATUS = "brightness_auto_status";
    private static final String BRIGHTNESS_AUTO_TYPE = "brightness_auto_type";
    private static final String BRIGHTNESS_CHANGE = "brightness_change";
    private static final String BRIGHTNESS_CHANGE_PAGE = "page";
    private static final String BRIGHTNESS_CHANGE_START_VALUE = "brightness_change_start_value";
    private static final String BRIGHTNESS_CHANGE_STOP_VALUE = "brightness_change_stop_value";
    private static final String BRIGHTNESS_CHANGE_SUN_STATUS = "sun_status";
    private static final String BRIGHTNESS_CHANGE_TYPE = "brightness_change_type";
    public static final String DEFAULT_KEY = "-1";
    private static final String DROP_CONTROL_CENTER_TYPE = "drop_control_center_type";
    private static final String EDIT_TITLE = "edit_title";
    private static final String EDIT_TITLE_TYPE = "edit_title_type";
    public static final String EVENT_ADD_NEW_USER = "add_new_user";
    public static final String EVENT_CHANGE_FLASHLIGHT_LEVEL = "change_flashlight_level";
    public static final String EVENT_CREATE_GUEST_USER = "create_guest_user";
    private static final String EVENT_CURRENT_QS_MODE = "current_qs_mode";
    private static final String EVENT_CURRENT_QS_MODE_TYPE = "current_qs_mode_type";
    public static final String EVENT_ENTER_FLASHLIGHT_SECONDARY_DIALOG = "enter_flashlight_second_dialog";
    public static final String EVENT_ENTER_FLASHLIGHT_SECONDARY_DIALOG_BY_LONG_PRESS = "enter_flashlight_secondary_dialog_by_long_press";
    private static final String EVENT_FIRST_DROP_CONTROL_CENTER_COUNT = "first_drop_control_center_count";
    private static final String EVENT_FIRST_DROP_CONTROL_CENTER_HORIZONTAL_COUNT = "first_drop_control_center_horizontal_count";
    private static final String EVENT_FIRST_DROP_CONTROL_CENTER_UNLOCK_COUNT = "first_drop_control_center_unlock_count";
    private static final String EVENT_FIRST_DROP_CONTROL_CENTER_VERTICAL_COUNT = "first_drop_control_center_vertical_count";
    private static final String EVENT_FLASHLIGHT_DAILY_USAGE = "flashlight_daily_usage";
    private static final String EVENT_FLASHLIGHT_USAGE = "flashlight_usage";
    private static final String EVENT_KEY_PERSONALITY_SHAPE_TYPE = "personality_shape_type";
    private static final String EVENT_QS_COLORFUL_CONFIG_ENABLE = "color1";
    private static final String EVENT_QS_COLORFUL_CONFIG_FOLLOW_SYS = "color2";
    private static final String EVENT_QS_DEVICE = "device";
    private static final String EVENT_QS_KEYGUARD = "keyguard";
    private static final String EVENT_QS_MELD_MODE = "qs_meld_mode";
    private static final String EVENT_QS_SEPARATE_MODE = "qs_separate_mode";
    private static final String EVENT_QS_TILES_COUNT = "state_count";
    private static final String EVENT_QS_TILES_DOTS_COUNT = "dots_count";
    private static final String EVENT_QS_TILES_SPEC = "spec";
    private static final String EVENT_QS_TILE_NAME = "tileName";
    public static final String EVENT_REMOVE_GUEST_USER = "remove_guest_user";
    private static final String EVENT_SECOND_DROP_CONTROL_CENTER_COUNT = "second_drop_control_center_count";
    private static final String EVENT_SECOND_DROP_CONTROL_CENTER_HORIZONTAL_COUNT = "second_drop_control_center_horizontal_count";
    private static final String EVENT_SECOND_DROP_CONTROL_CENTER_LOCK_SCREEN_COUNT = "second_drop_control_center_lock_screen_count";
    private static final String EVENT_SECOND_DROP_CONTROL_CENTER_UNLOCK_COUNT = "second_drop_control_center_unlock_count";
    private static final String EVENT_SECOND_DROP_CONTROL_CENTER_VERTICAL_COUNT = "second_drop_control_center_vertical_count";
    private static final String EVENT_SWITCH_PERSONALITY_SHAPE = "switch_personality_shape";
    public static final String EVENT_SWITCH_TO_GUEST_TYPE = "switch_to_guest_type";
    public static final String EVENT_SWITCH_TO_USER = "switch_to_user";
    public static final String EVENT_SWITCH_USER = "switch_user";
    private static final String HORIZONTAL = "1";
    private static final String KEYGUARD = "keyguard";
    private static final String KEY_CLICK = "qs_media_panel_click";
    private static final String LOCK_SCREEN = "1";
    private static final String LOG_TAG = "20082";
    public static final String MEDIA_CHANGE = "12";
    public static final String MEDIA_DIALOG_OUTPUT_SWITCH_BTN = "7";
    public static final String MEDIA_OUTPUT_SWITCH_BTN = "6";
    public static final String MEDIA_PANEL_ACTION_NEXT = "5";
    public static final String MEDIA_PANEL_ACTION_PRE = "3";
    public static final String MEDIA_PANEL_ACTION_TOGGLE = "4";
    public static final String MEDIA_PANEL_CLICK = "1";
    public static final String MEDIA_PANEL_DETAIL_DIALOG_ACTION_CANCEL = "14";
    private static final String MEDIA_PANEL_EVENT_ID = "qs_media_panel_type";
    public static final String MEDIA_PANEL_LONG_CLICK = "2";
    public static final String MEDIA_PANEL_LONG_DIALOG_ACTION_ACTION_ = "11";
    public static final String MEDIA_PANEL_LONG_DIALOG_ACTION_JMP_TO_APP = "13";
    public static final String MEDIA_PANEL_LONG_DIALOG_ACTION_NEXT = "10";
    public static final String MEDIA_PANEL_LONG_DIALOG_ACTION_PRE = "8";
    public static final String MEDIA_PANEL_LONG_DIALOG_ACTION_TOGGLE = "9";
    private static final String MODE = "mode";
    private static final String NOTIFICATION_APP_ID = "20085";
    private static final String NOTIFICATION_LOG_TAG = "20085";
    private static final String ORITATION = "oritation";
    private static final String PERSONALIZED_EDIT_STATISTICS_TYPE = "personalized_edit_statistics_type";
    private static final String QSMODE = "0";
    private static final String QS_FLASHLIGHT_EVENT_ID = "qs_flashlight_second_dialog_event";
    private static final String QS_PRIVACY_ICON_EVENT = "qs_privacy_icon_event";
    private static final String QS_PRIVACY_ICON_TARGET = "qs_privacy_icon_click";
    private static final String QS_PRIVACY_ICON_TYPE = "qs_privacy_icon_type";
    private static final String QS_PRIVACY_PERMISSIONS_COUNT = "qs_privacy_permissions_count";
    private static final String QS_TILE_COLORFUL_KEY = "qs_tile_colorful_config";
    private static final String SEPARATEQSMODE = "1";
    private static final String SEPARATE_NOTI_AND_QS_ENABLE = "separate_noti_and_qs_enable";
    private static final String SEPARATE_QS_ENABLE = "separate_qs_enabled";
    private static final String SHORTCUTS_EVENT_ID = "shortcuts_center_new";
    private static final String SHORTCUTS_KEY_ACTIVATE = "shortcuts_activate";
    private static final String SHORTCUTS_KEY_STATUS = "shortcuts_switch_status";
    private static final String SHOW_DEVICE_ROOM_KEY = "qs_device_space";
    private static final String SHOW_QS_CENTER_IN_KEYGUARD_KEY = "oplus_customize_status_bar_enable_when_lock";
    private static final String SHOW_QS_TILE_NAME_KEY = "qs_show_tile_name";
    private static final String SIZE_AFTER = "size_after";
    private static final String SIZE_BEFORE = "size_before";
    private static final String TAG = "QsStatisticUtil";
    private static final String TYPE = "type";
    public static final String TYPE_SWITCH_AS_BEFORE = "1";
    public static final String TYPE_SWITCH_OVERLOAD = "0";
    public static final String TYPE_USER_GUEST = "2";
    public static final String TYPE_USER_NEW = "3";
    public static final String TYPE_USER_SYSTEM = "1";
    private static final String UNLOCK_SCREEN = "0";
    private static final String VERTICAL = "2";
    public static boolean qsEnabled;
    public static boolean vpnEnable;
    public static final QsStatisticUtil INSTANCE = new QsStatisticUtil();
    private static EditTitleData editTitleData = new EditTitleData("", "", "", "", "", 0, 0);
    private static TileInfoData tileInfoData = new TileInfoData("", 0, "", 0, 0);
    private static AtomicBoolean mLastExpand = new AtomicBoolean(false);
    private static AtomicBoolean mLastExpandsQs = new AtomicBoolean(false);
    private static final AtomicInteger mFirstDropControlCenterCount = new AtomicInteger(0);
    private static final AtomicInteger mFirstDropControlCenterVerticalCount = new AtomicInteger(0);
    private static final AtomicInteger mFirstDropControlCenterHorizontalCount = new AtomicInteger(0);
    private static final AtomicInteger mFirstDropControlCenterUnlockCount = new AtomicInteger(0);
    private static final AtomicInteger mSecondDropControlCenterCount = new AtomicInteger(0);
    private static final AtomicInteger mSecondDropControlCenterVerticalCount = new AtomicInteger(0);
    private static final AtomicInteger mSecondDropControlCenterHorizontalCount = new AtomicInteger(0);
    private static final AtomicInteger mSecondDropControlCenterLockScreenCount = new AtomicInteger(0);
    private static final AtomicInteger mSecondDropControlCenterUnlockCount = new AtomicInteger(0);
    private static final Map<Integer, String> shapeTypeName = MapsKt__MapsKt.mapOf(TuplesKt.to(0, "square"), TuplesKt.to(1, "round_rectangle"), TuplesKt.to(2, "circle"), TuplesKt.to(3, "polygon"), TuplesKt.to(4, "semicircle"), TuplesKt.to(5, "flower"));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.qs.util.QsStatisticUtil$collectLockedQsSecondaryExpandEvent$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    QsStatisticUtil.collectQsExpandTypeEvent(3, this.$context);
                    break;
                case 1:
                    QsStatisticUtil.collectQsExpandTypeEvent(1, this.$context);
                    break;
                default:
                    QsStatisticUtil.collectQsExpandTypeEvent(2, this.$context);
                    break;
            }
        }
    }

    public static final void addCommonEventParams(Context context, Map map) {
        map.put(ORITATION, context.getResources().getConfiguration().orientation == 2 ? "horizontal" : "vertical");
        map.put(SeparateQSStatisicUtil.VALUE_KEYGUARD, ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing ? "lock_screen" : "unlock");
    }

    public static final void collectBrightnessAutoTypeEvent(Context context, String str, String str2, boolean z) {
        HashMap mapM = OplusCompatDcsUtils$$ExternalSyntheticOutline0.m(BRIGHTNESS_AUTO, str, BRIGHTNESS_AUTO_STATUS, str2);
        mapM.put(SEPARATE_QS_ENABLE, String.valueOf(z));
        addCommonEventParams(context, mapM);
        OplusTrackProxyUtil.onCommon(context, "20082", "20082", BRIGHTNESS_AUTO_TYPE, mapM);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("collectBrightnessAutoTypeEvent target ", str, " status ", str2, "QsStatisticUtil-->"));
        }
    }

    public static final void collectBrightnessChangeTypeEvent(Context context, String str, String str2, String str3, boolean z, int i, int i2) {
        HashMap mapM = OplusCompatDcsUtils$$ExternalSyntheticOutline0.m(BRIGHTNESS_CHANGE, str, BRIGHTNESS_CHANGE_START_VALUE, str2);
        mapM.put(BRIGHTNESS_CHANGE_STOP_VALUE, str3);
        mapM.put(SEPARATE_QS_ENABLE, String.valueOf(z));
        mapM.put(BRIGHTNESS_CHANGE_PAGE, String.valueOf(i));
        mapM.put(BRIGHTNESS_CHANGE_SUN_STATUS, String.valueOf(i2));
        addCommonEventParams(context, mapM);
        OplusTrackProxyUtil.onCommon(context, "20082", "20082", BRIGHTNESS_CHANGE_TYPE, mapM);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("collectBrightnessChangeTypeEvent target ", str, " start ", str2, " stop ");
            ConstraintWidget$$ExternalSyntheticOutline0.m(i, str3, " page ", " sun_status ", sbM);
            MobileInputLogger$$ExternalSyntheticOutline0.m(i2, "QsStatisticUtil-->", "SystemUi--QuickSettings", sbM);
        }
    }

    public static final void collectCollapsedQsPrimaryExpandEvent(boolean z, Context context) {
        if (mLastExpand.compareAndSet(!z, z) && z) {
            int i = 1;
            if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                collectQsExpandTypeEvent(1, context);
                return;
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
            anonymousClass1.$context = context;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnWorkThread(anonymousClass1);
        }
    }

    public static final void collectCollapsedQsSecondaryExpandEvent(boolean z, Context context) {
        if (z) {
            return;
        }
        int i = 2;
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            collectQsExpandTypeEvent(2, context);
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(anonymousClass1);
    }

    public static final void collectEditTitleTypeEvent(Context context, String str) {
        if (Intrinsics.areEqual(str, "edit_tile_drag") && Intrinsics.areEqual(editTitleData.getAreaBefore(), editTitleData.getAreaAfter()) && editTitleData.getPositionAfter() == editTitleData.getPositionBefore()) {
            editTitleData.resetData();
            return;
        }
        HashMap mapM = OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0.m(EDIT_TITLE, str);
        if (context.getResources().getConfiguration().orientation == 2) {
            mapM.put(ORITATION, "horizontal");
        } else {
            mapM.put(ORITATION, "vertical");
        }
        if (((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing) {
            mapM.put(SeparateQSStatisicUtil.VALUE_KEYGUARD, "lock_screen");
        } else {
            mapM.put(SeparateQSStatisicUtil.VALUE_KEYGUARD, "unlock");
        }
        mapM.put("mode", "0");
        mapM.put("type", editTitleData.getType());
        mapM.put(AREA_BEFORE, editTitleData.getAreaBefore());
        mapM.put(AREA_AFTER, editTitleData.getAreaAfter());
        mapM.put(SIZE_BEFORE, editTitleData.getSizeBefore());
        mapM.put(SIZE_AFTER, editTitleData.getSizeAfter());
        OplusTrackProxyUtil.onCommon(context, "20082", "20082", EDIT_TITLE_TYPE, mapM);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "QsStatisticUtil-->".concat("collectEditTitleTypeEvent target  " + str + "   eventMap:" + mapM));
        }
        editTitleData.resetData();
    }

    public static final void collectFlashlightUsageEvent(Context context, List<? extends List<FlashlightLevelEvent>> list) {
        HashMap mapM = OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0.m(EVENT_FLASHLIGHT_DAILY_USAGE, new Gson().toJson(list));
        OplusTrackProxyUtil.onCommon(context, "20082", "20082", EVENT_FLASHLIGHT_USAGE, mapM);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "QsStatisticUtil-->".concat("uploadFlashlightUsage eventMap:" + mapM));
        }
    }

    public static final void collectLockedQsSecondaryExpandEvent(boolean z, Context context) {
        if (mLastExpandsQs.compareAndSet(!z, z) && z) {
            if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                collectQsExpandTypeEvent(3, context);
                return;
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.$context = context;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnWorkThread(anonymousClass1);
        }
    }

    public static final void collectMediaPanelActionClick(Context context, String str) {
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                HashMap mapM = OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0.m(KEY_CLICK, str);
                boolean z = context.getResources().getConfiguration().orientation == 2;
                if (OnePlusQsColorUtil.INSTANCE.getEnableSeparateNotificationAndQS()) {
                    mapM.put("mode", "1");
                } else {
                    mapM.put("mode", "0");
                }
                if (z) {
                    mapM.put(ORITATION, "horizontal");
                } else {
                    mapM.put(ORITATION, "vertical");
                }
                if (((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing) {
                    mapM.put(SeparateQSStatisicUtil.VALUE_KEYGUARD, "lock_screen");
                } else {
                    mapM.put(SeparateQSStatisicUtil.VALUE_KEYGUARD, "unlock");
                }
                OplusTrackProxyUtil.onCommon(context, "20082", "20082", MEDIA_PANEL_EVENT_ID, mapM);
            }
            LogUtil.i$default(LogUtil.TAG_QS, TAG, FileProvider$$ExternalSyntheticOutline0.m("collectMediaPanelActionClick  target ", str), null, 8);
        }
    }

    public static final void collectQsExpandTypeEvent(int i, Context context) {
        if (i == 1) {
            boolean z = ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing;
            boolean z2 = DeviceUtil.isLandscape(context) && !DeviceUtil.shouldUseLargeFoldConfig(context.getResources());
            if (z || z2) {
                return;
            }
        }
        if (i == 2 && ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing) {
            return;
        }
        if (i != 3 || ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing) {
            if (i == 1) {
                mFirstDropControlCenterCount.incrementAndGet();
            } else if (i == 2 || i == 3) {
                mSecondDropControlCenterCount.incrementAndGet();
            }
            boolean z3 = context.getResources().getConfiguration().orientation == 2;
            boolean z4 = ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing;
            if (i == 1) {
                if (z3) {
                    mFirstDropControlCenterHorizontalCount.incrementAndGet();
                } else {
                    mFirstDropControlCenterVerticalCount.incrementAndGet();
                }
                mFirstDropControlCenterUnlockCount.incrementAndGet();
            } else if (i == 2) {
                if (z3) {
                    mSecondDropControlCenterHorizontalCount.incrementAndGet();
                } else {
                    mSecondDropControlCenterVerticalCount.incrementAndGet();
                }
                mSecondDropControlCenterUnlockCount.incrementAndGet();
            } else if (i == 3) {
                if (z3) {
                    mSecondDropControlCenterHorizontalCount.incrementAndGet();
                } else {
                    mSecondDropControlCenterVerticalCount.incrementAndGet();
                }
                mSecondDropControlCenterLockScreenCount.incrementAndGet();
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("QsStatisticUtil-->", "SystemUi--QuickSettings", KeyguardLogger$$ExternalSyntheticOutline0.m("dropType ", i, " isLand ", " keyguardShowing ", z3), z4);
            }
        }
    }

    public static final void collectQsFlashlightSecondDialogEvent(Context context, String str) {
        HashMap map = new HashMap();
        if (Intrinsics.areEqual(str, EVENT_ENTER_FLASHLIGHT_SECONDARY_DIALOG)) {
            map.put(EVENT_ENTER_FLASHLIGHT_SECONDARY_DIALOG, "enter_flashlight_secondary_dialog");
        }
        if (Intrinsics.areEqual(str, EVENT_ENTER_FLASHLIGHT_SECONDARY_DIALOG_BY_LONG_PRESS)) {
            map.put(EVENT_ENTER_FLASHLIGHT_SECONDARY_DIALOG_BY_LONG_PRESS, EVENT_ENTER_FLASHLIGHT_SECONDARY_DIALOG_BY_LONG_PRESS);
        }
        if (Intrinsics.areEqual(str, EVENT_CHANGE_FLASHLIGHT_LEVEL)) {
            map.put(EVENT_CHANGE_FLASHLIGHT_LEVEL, EVENT_CHANGE_FLASHLIGHT_LEVEL);
        }
        OplusTrackProxyUtil.onCommon(context, "20082", "20082", QS_FLASHLIGHT_EVENT_ID, map);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("collectQsFlashlightSecondDialogEvent event ", str, "QsStatisticUtil-->", "SystemUi--QuickSettings");
        }
    }

    public static final void collectQsRivacyIconEvent(Context context, String str, int i, boolean z) {
        HashMap mapM = OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0.m(QS_PRIVACY_ICON_EVENT, str);
        if (context.getResources().getConfiguration().orientation == 2) {
            mapM.put(ORITATION, "horizontal");
        } else {
            mapM.put(ORITATION, "vertical");
        }
        if (((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing) {
            mapM.put(SeparateQSStatisicUtil.VALUE_KEYGUARD, "lock_screen");
        } else {
            mapM.put(SeparateQSStatisicUtil.VALUE_KEYGUARD, "unlock");
        }
        if (vpnEnable) {
            mapM.put(QS_PRIVACY_PERMISSIONS_COUNT, String.valueOf(i + 1));
        } else {
            mapM.put(QS_PRIVACY_PERMISSIONS_COUNT, String.valueOf(i));
        }
        mapM.put(SEPARATE_QS_ENABLE, String.valueOf(qsEnabled));
        OplusTrackProxyUtil.onCommon(context, "20082", "20082", QS_PRIVACY_ICON_TYPE, mapM);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("QsStatisticUtil-->", "SystemUi--QuickSettings", ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "collectQsRivacyIconEvent target ", str, " privacyPermissionCount ", " vpnEnable "), vpnEnable);
        }
    }

    public static final void collectSeparateQSCenterEvent(Context context, String str, int i, String str2, boolean z) {
        if (Intrinsics.areEqual(str, QS_PRIVACY_ICON_TARGET)) {
            collectQsRivacyIconEvent(context, str, i, z);
        } else {
            collectShortcutsCenterEvent(context, str, str2, z);
        }
    }

    public static final void collectSettingsClickEvent(Context context) {
        collectShortcutsCenterEvent$default(context, "qs_setting_click", null, 12);
    }

    public static final void collectShortcutsCenterEvent(Context context, String str, String str2, boolean z) {
        HashMap mapM = OplusCompatDcsUtils$$ExternalSyntheticOutline0.m(SHORTCUTS_KEY_ACTIVATE, str, SHORTCUTS_KEY_STATUS, str2);
        mapM.put(SEPARATE_QS_ENABLE, String.valueOf(qsEnabled));
        addCommonEventParams(context, mapM);
        OplusTrackProxyUtil.onCommon(context, "20082", "20082", SHORTCUTS_EVENT_ID, mapM);
        boolean z2 = ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mKeyguardShowing;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "QsStatisticUtil-->".concat("collectShortcutsCenterEvent eventMap " + mapM + " keyguardShowing " + z2));
        }
    }

    public static /* synthetic */ void collectShortcutsCenterEvent$default(Context context, String str, String str2, int i) {
        if ((i & 4) != 0) {
            str2 = "-1";
        }
        collectShortcutsCenterEvent(context, str, str2, false);
    }

    public static final void collectSwitchPersonality(Context context, int i) {
        HashMap map = new HashMap();
        map.put(EVENT_KEY_PERSONALITY_SHAPE_TYPE, String.valueOf(i));
        OplusTrackProxyUtil.onCommon(context, "20082", "20082", EVENT_SWITCH_PERSONALITY_SHAPE, map);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "collectSwitchPersonality  shapeType ", "QsStatisticUtil-->", "SystemUi--QuickSettings");
        }
    }

    public static final void collectSwitchUserTimesEvent(Context context, String str) {
        OplusTrackProxyUtil.onCommon(context, "20082", "20082", str, (Map<String, String>) null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("collectSwitchUserTimesEvent  target ", str, "QsStatisticUtil-->", "SystemUi--QuickSettings");
        }
    }

    public static final void collectSwitchUserTypeEvent(Context context, String str, String str2) {
        OplusTrackProxyUtil.onCommon(context, "20082", "20082", EVENT_SWITCH_USER, OplusCompatDcsUtils$$ExternalSyntheticOutline0.m(EVENT_SWITCH_TO_USER, str, EVENT_SWITCH_TO_GUEST_TYPE, str2));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("collectSwitchUserTypeEvent  userType ", str2, "QsStatisticUtil-->", "SystemUi--QuickSettings");
        }
    }

    public static final void collectZenModeEvent(Context context, String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put(str2, str3);
        OplusTrackProxyUtil.onCommon(context, "20082", str, map);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("collectZenModeEvent  value ", str3, "QsStatisticUtil-->", "SystemUi--QuickSettings");
        }
    }

    public static final EditTitleData getEditTitleData() {
        return editTitleData;
    }

    public static final TileInfoData getTileInfoData() {
        return tileInfoData;
    }

    public static final void uploadCurrentQsMode(Context context) {
        HashMap map = new HashMap();
        String stringForUser = Settings.System.getStringForUser(context.getContentResolver(), SEPARATE_NOTI_AND_QS_ENABLE, context.getUserId());
        boolean z = 1 == Settings.System.getIntForUser(context.getContentResolver(), SHOW_QS_CENTER_IN_KEYGUARD_KEY, 1, context.getUserId());
        OplusQuickSettingsEx oplusQuickSettingsEx = (OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class);
        PersonalityManagerEx personalityManagerEx = oplusQuickSettingsEx != null ? oplusQuickSettingsEx.getPersonalityManagerEx() : null;
        String str = shapeTypeName.get(personalityManagerEx != null ? Integer.valueOf(personalityManagerEx.getLastShapeType()) : null);
        if (str == null) {
            str = "";
        }
        if ("true".equals(stringForUser)) {
            String strConcat = z ? "qs_separate_mode:keyguard" : EVENT_QS_SEPARATE_MODE;
            if (1 == Settings.Secure.getIntForUser(context.getContentResolver(), SHOW_QS_TILE_NAME_KEY, 1, context.getUserId())) {
                strConcat = strConcat.concat(":tileName");
            }
            map.put(EVENT_CURRENT_QS_MODE_TYPE, strConcat.concat(Settings.Secure.getIntForUser(context.getContentResolver(), QS_TILE_COLORFUL_KEY, 0, context.getUserId()) == 0 ? ":color1" : ":color2"));
        } else {
            String strConcat2 = z ? "qs_meld_mode:keyguard" : EVENT_QS_MELD_MODE;
            if ("true".equals(Settings.Secure.getStringForUser(context.getContentResolver(), SHOW_DEVICE_ROOM_KEY, context.getUserId()))) {
                strConcat2 = strConcat2.concat(":device");
            }
            map.put(EVENT_CURRENT_QS_MODE_TYPE, strConcat2 + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + str);
        }
        OplusTrackProxyUtil.onCommon(context, "20085", "20085", EVENT_CURRENT_QS_MODE, map);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "uploadCurrentQsMode eventMap:" + map, null, 8);
    }

    public static final void uploadQsExpandEvent(Context context) {
        HashMap map = new HashMap();
        LockScreenStatisticUtil$$ExternalSyntheticOutline0.m(mFirstDropControlCenterCount, 0, map, EVENT_FIRST_DROP_CONTROL_CENTER_COUNT);
        LockScreenStatisticUtil$$ExternalSyntheticOutline0.m(mFirstDropControlCenterVerticalCount, 0, map, EVENT_FIRST_DROP_CONTROL_CENTER_VERTICAL_COUNT);
        LockScreenStatisticUtil$$ExternalSyntheticOutline0.m(mFirstDropControlCenterHorizontalCount, 0, map, EVENT_FIRST_DROP_CONTROL_CENTER_HORIZONTAL_COUNT);
        LockScreenStatisticUtil$$ExternalSyntheticOutline0.m(mFirstDropControlCenterUnlockCount, 0, map, EVENT_FIRST_DROP_CONTROL_CENTER_UNLOCK_COUNT);
        LockScreenStatisticUtil$$ExternalSyntheticOutline0.m(mSecondDropControlCenterCount, 0, map, EVENT_SECOND_DROP_CONTROL_CENTER_COUNT);
        LockScreenStatisticUtil$$ExternalSyntheticOutline0.m(mSecondDropControlCenterVerticalCount, 0, map, EVENT_SECOND_DROP_CONTROL_CENTER_VERTICAL_COUNT);
        LockScreenStatisticUtil$$ExternalSyntheticOutline0.m(mSecondDropControlCenterHorizontalCount, 0, map, EVENT_SECOND_DROP_CONTROL_CENTER_HORIZONTAL_COUNT);
        LockScreenStatisticUtil$$ExternalSyntheticOutline0.m(mSecondDropControlCenterLockScreenCount, 0, map, EVENT_SECOND_DROP_CONTROL_CENTER_LOCK_SCREEN_COUNT);
        LockScreenStatisticUtil$$ExternalSyntheticOutline0.m(mSecondDropControlCenterUnlockCount, 0, map, EVENT_SECOND_DROP_CONTROL_CENTER_UNLOCK_COUNT);
        OplusTrackProxyUtil.onCommon(context, "20082", "20082", DROP_CONTROL_CENTER_TYPE, map);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "QsStatisticUtil-->uploadDropControlCenterTypeEvent");
        }
    }

    public static final void uploadQsPersonalizedEditStatisticsEvent(Context context) {
        HashMap map = new HashMap();
        if (context.getResources().getConfiguration().orientation == 2) {
            map.put(ORITATION, "1");
        } else {
            map.put(ORITATION, "2");
        }
        map.put("mode", "0");
        map.put(EVENT_QS_TILES_COUNT, tileInfoData.getQsTilesCount());
        map.put(EVENT_QS_TILES_DOTS_COUNT, String.valueOf(tileInfoData.getQsTilesDotsCount()));
        map.put(EVENT_QS_TILES_SPEC, tileInfoData.getQsTilesSpec());
        OplusTrackProxyUtil.onCommon(context, "20082", "20082", PERSONALIZED_EDIT_STATISTICS_TYPE, map);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "QsStatisticUtil-->".concat("uploadQsPersonalizedEditStatisticsEvent eventMap:" + map));
        }
    }

    public static final void collectSeparateQSCenterEvent(Context context, String str, int i) {
        collectSeparateQSCenterEvent(context, str, i, "-1", false);
    }

    public static final void collectSeparateQSCenterEvent(Context context, String str, int i, String str2) {
        collectSeparateQSCenterEvent(context, str, i, str2, false);
    }

    public static final void collectShortcutsCenterEvent(Context context, String str, String str2) {
        collectShortcutsCenterEvent$default(context, str, str2, 8);
    }

    public static final void collectShortcutsCenterEvent(Context context, String str) {
        collectShortcutsCenterEvent$default(context, str, null, 12);
    }

    public static final void collectQsRivacyIconEvent(Context context, String str, int i) {
        collectQsRivacyIconEvent(context, str, i, false);
    }
}
