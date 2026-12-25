package com.oplus.keyguard.settings;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.keyguard.OplusCommonSensorEx;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.wallet.controller.QuickAccessWalletController;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.systemui.keyguard.data.personalise.observer.LunarSwitchObserver;
import com.oplus.systemui.qs.tiles.CalculatorTile;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class KeyguardSettingUtil {
    public static final Companion Companion = new Companion();
    public static final String SETTING_AFFORDANCE_LEFT = "systemui_affordance_left";
    public static final String SETTING_AFFORDANCE_RIGHT = "systemui_affordance_right";
    public static final String SETTING_KEY_QR_SCANNER_STATE = "systemui_affordance_qr_scanner_state";
    public static final String TAG = "KeyguardSettingUtil";
    public static final String TYPE_ALIPAY_BIZSHORTCUT = "15";
    public static final String TYPE_ALIPAY_CAR = "16";
    public static final String TYPE_ASSISTANT = "2";
    public static final String TYPE_CALCULATOR = "12";
    public static final String TYPE_CAMERA = "1";
    public static final String TYPE_DAIL = "9";
    public static final String TYPE_FLASHLIGHT = "6";
    public static final String TYPE_HOMECONTROL = "5";
    public static final String TYPE_INVALID = "-1";
    public static final String TYPE_NONE = "0";
    public static final String TYPE_PAY = "3";
    public static final String TYPE_PICTORIAL = "4";
    public static final String TYPE_SCANNER = "8";
    public static final String TYPE_SNAPCHAT = "7";
    public static final String TYPE_TIMER = "10";
    public static final String TYPE_UNSUPPORTED = "-1";
    public static final String TYPE_VOICE_RECORDER = "11";
    public static final String TYPE_WECHAT_BIZSHORTCUT = "13";
    public static final String TYPE_WECHAT_CAR = "14";
    private static ControlsComponent mControlsComponent;
    private static QuickAccessWalletController mQuickAccessWalletController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public final String affordanceIdToSettingsType(String str) {
            switch (str.hashCode()) {
                case -1994136481:
                    return !str.equals("alipay_car") ? "-1" : "16";
                case -1367751899:
                    return !str.equals("camera") ? "-1" : "1";
                case -1183073498:
                    return !str.equals("flashlight") ? "-1" : "6";
                case -1164401753:
                    return !str.equals("pictorial") ? "-1" : "4";
                case -1138529534:
                    return !str.equals(CalculatorTile.TILE_SPEC) ? "-1" : "12";
                case -795192327:
                    return !str.equals("wallet") ? "-1" : "3";
                case -98773780:
                    return !str.equals("alipay_bizshorcut") ? "-1" : KeyguardSettingUtil.TYPE_ALIPAY_BIZSHORTCUT;
                case 3075680:
                    return !str.equals("dail") ? "-1" : "9";
                case 3208415:
                    return !str.equals(BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN) ? "-1" : "5";
                case 3387192:
                    return !str.equals(PersonalityData.NONE_LIVE_CLOCK) ? "-1" : "0";
                case 110364485:
                    return !str.equals("timer") ? "-1" : "10";
                case 154086398:
                    return !str.equals("voice_record") ? "-1" : "11";
                case 284397090:
                    return !str.equals("snapchat") ? "-1" : "7";
                case 876619530:
                    return !str.equals("qr_code_scanner") ? "-1" : "8";
                case 949221056:
                    return !str.equals("wechat_bizshortcut") ? "-1" : "13";
                case 1429828318:
                    return !str.equals("assistant") ? "-1" : "2";
                case 1658140475:
                    return !str.equals("wechat_car") ? "-1" : "14";
                default:
                    return "-1";
            }
        }

        public final ControlsComponent getControlsComponent() {
            return getMControlsComponent();
        }

        public final boolean getLunarCalendarSettings(Context context) {
            return TextUtils.equals("true", Settings.System.getString(context.getContentResolver(), LunarSwitchObserver.KEY_IS_SHOW_LUNAR_CALENDAR));
        }

        public final ControlsComponent getMControlsComponent() {
            return KeyguardSettingUtil.mControlsComponent;
        }

        public final QuickAccessWalletController getMQuickAccessWalletController() {
            return KeyguardSettingUtil.mQuickAccessWalletController;
        }

        public final boolean getPreventModeSettings(Context context) {
            ContentResolver contentResolver;
            String string = context == null ? "false" : Settings.System.getString(context.getContentResolver(), "key_is_open_prevent_mode");
            KgdLogUtil.i(KeyguardSettingUtil.TAG, "getPreventModeSettings key_is_open_prevent_mode value: " + string + "; uid: " + ((context == null || (contentResolver = context.getContentResolver()) == null) ? null : Integer.valueOf(contentResolver.getUserId())));
            if (string == null) {
                return true;
            }
            return TextUtils.equals("true", string);
        }

        public final boolean getPreventModeSettingsForUser(Context context) {
            String stringForUser = context == null ? "false" : Settings.System.getStringForUser(context.getContentResolver(), "key_is_open_prevent_mode", KeyguardUpdateMonitor.getCurrentUser());
            KeyguardFeatureOption.INSTANCE.getClass();
            boolean z = !KeyguardFeatureOption.isPreventModeDefaultOff;
            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor.getCurrentUser(), KeyguardSettingUtil.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("getPreventModeSettingsForUser key_is_open_prevent_mode value: ", stringForUser, ", defaultValue: ", z, ", uid: "));
            return stringForUser == null ? z : TextUtils.equals("true", stringForUser);
        }

        public final boolean getQrScannerAvailable(Context context) {
            return context != null && Settings.Global.getInt(context.getContentResolver(), KeyguardSettingUtil.SETTING_KEY_QR_SCANNER_STATE, 1) == 1;
        }

        public final QuickAccessWalletController getQuickAccessWalletController() {
            return getMQuickAccessWalletController();
        }

        public final boolean getShowMediaOnLockScreenSettings(Context context) {
            return Settings.Secure.getIntForUser(context.getContentResolver(), "media_controls_lock_screen", 1, -2) != 0;
        }

        public final boolean isCanShowPreventMode(Context context) {
            Object systemService = context.getSystemService("sensor");
            Sensor pocketTypeSensor = null;
            SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
            if (sensorManager != null) {
                FeatureOption.INSTANCE.getClass();
                pocketTypeSensor = FeatureOption.isTablet() ? ((OplusCommonSensorEx) DependencyEx.sDependency.getDependency(OplusCommonSensorEx.class)).getPocketTypeSensor() : sensorManager.getDefaultSensor(8);
            }
            if (pocketTypeSensor != null) {
                return true;
            }
            KgdLogUtil.i(KeyguardSettingUtil.TAG, "phone don't have proximity sensor");
            return false;
        }

        public final boolean isEnablePictorial(Context context, String str) {
            int applicationEnabledSetting;
            try {
                boolean z = isPackageInstalled(context, str) && ((applicationEnabledSetting = context.getPackageManager().getApplicationEnabledSetting(str)) == 1 || applicationEnabledSetting == 0);
                if (isPackageInstalled(context, str)) {
                    if (!(context == null ? false : OplusFeatureConfigManager.getInstance().hasFeature("oplus.keyguard.disable.pictorial"))) {
                        if (!KeyguardCustomizeManager.Companion.getInstance().needDisablePictorial() && z) {
                            return true;
                        }
                    }
                }
            } catch (Exception unused) {
            }
            return false;
        }

        public final boolean isPackageInstalled(Context context, String str) throws PackageManager.NameNotFoundException {
            PackageInfo packageInfo;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            return packageInfo != null;
        }

        public final void setControlsComponent(ControlsComponent controlsComponent) {
            setMControlsComponent(controlsComponent);
        }

        public final void setLunarCalendarSettings(Context context, String str) {
            Settings.System.putString(context.getContentResolver(), LunarSwitchObserver.KEY_IS_SHOW_LUNAR_CALENDAR, str);
        }

        public final void setMControlsComponent(ControlsComponent controlsComponent) {
            KeyguardSettingUtil.mControlsComponent = controlsComponent;
        }

        public final void setMQuickAccessWalletController(QuickAccessWalletController quickAccessWalletController) {
            KeyguardSettingUtil.mQuickAccessWalletController = quickAccessWalletController;
        }

        public final void setPreventModeSettings(Context context, String str) {
            Settings.System.putString(context.getContentResolver(), "key_is_open_prevent_mode", str);
        }

        public final void setQrScannerAvailable(Context context, boolean z) {
            if (context != null) {
                Settings.Global.putInt(context.getContentResolver(), KeyguardSettingUtil.SETTING_KEY_QR_SCANNER_STATE, z ? 1 : 0);
            }
        }

        public final void setQuickAccessWalletController(QuickAccessWalletController quickAccessWalletController) {
            setMQuickAccessWalletController(quickAccessWalletController);
        }

        public final void setShowMediaOnLockScreenSettings(Context context, boolean z) {
            Settings.Secure.putIntForUser(context.getContentResolver(), "media_controls_lock_screen", z ? 1 : 0, -2);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
         */
        public final String settingsTypeToAffordanceId(String str) {
            int iHashCode = str.hashCode();
            switch (iHashCode) {
                case 48:
                    return !str.equals("0") ? "unsupported" : PersonalityData.NONE_LIVE_CLOCK;
                case 49:
                    return !str.equals("1") ? "unsupported" : "camera";
                case 50:
                    return !str.equals("2") ? "unsupported" : "assistant";
                case 51:
                    return !str.equals("3") ? "unsupported" : "wallet";
                case 52:
                    return !str.equals("4") ? "unsupported" : "pictorial";
                case 53:
                    return !str.equals("5") ? "unsupported" : BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN;
                case 54:
                    return !str.equals("6") ? "unsupported" : "flashlight";
                case 55:
                    return !str.equals("7") ? "unsupported" : "snapchat";
                case 56:
                    return !str.equals("8") ? "unsupported" : "qr_code_scanner";
                case 57:
                    return !str.equals("9") ? "unsupported" : "dail";
                default:
                    switch (iHashCode) {
                        case 1567:
                            return !str.equals("10") ? "unsupported" : "timer";
                        case 1568:
                            return !str.equals("11") ? "unsupported" : "voice_record";
                        case 1569:
                            return !str.equals("12") ? "unsupported" : CalculatorTile.TILE_SPEC;
                        case 1570:
                            return !str.equals("13") ? "unsupported" : "wechat_bizshortcut";
                        case 1571:
                            return !str.equals("14") ? "unsupported" : "wechat_car";
                        case 1572:
                            return !str.equals(KeyguardSettingUtil.TYPE_ALIPAY_BIZSHORTCUT) ? "unsupported" : "alipay_bizshorcut";
                        case 1573:
                            return !str.equals("16") ? "unsupported" : "alipay_car";
                        default:
                            return "unsupported";
                    }
            }
        }
    }

    public static final String affordanceIdToSettingsType(String str) {
        return Companion.affordanceIdToSettingsType(str);
    }

    public static final ControlsComponent getControlsComponent() {
        return Companion.getControlsComponent();
    }

    public static final boolean getLunarCalendarSettings(Context context) {
        return Companion.getLunarCalendarSettings(context);
    }

    public static final boolean getPreventModeSettings(Context context) {
        return Companion.getPreventModeSettings(context);
    }

    public static final boolean getPreventModeSettingsForUser(Context context) {
        return Companion.getPreventModeSettingsForUser(context);
    }

    public static final QuickAccessWalletController getQuickAccessWalletController() {
        return Companion.getQuickAccessWalletController();
    }

    public static final boolean getShowMediaOnLockScreenSettings(Context context) {
        return Companion.getShowMediaOnLockScreenSettings(context);
    }

    public static final boolean isCanShowPreventMode(Context context) {
        return Companion.isCanShowPreventMode(context);
    }

    public static final boolean isEnablePictorial(Context context, String str) {
        return Companion.isEnablePictorial(context, str);
    }

    public static final boolean isPackageInstalled(Context context, String str) {
        return Companion.isPackageInstalled(context, str);
    }

    public static final void setControlsComponent(ControlsComponent controlsComponent) {
        Companion.setControlsComponent(controlsComponent);
    }

    public static final void setLunarCalendarSettings(Context context, String str) {
        Companion.setLunarCalendarSettings(context, str);
    }

    public static final void setPreventModeSettings(Context context, String str) {
        Companion.setPreventModeSettings(context, str);
    }

    public static final void setQuickAccessWalletController(QuickAccessWalletController quickAccessWalletController) {
        Companion.setQuickAccessWalletController(quickAccessWalletController);
    }

    public static final void setShowMediaOnLockScreenSettings(Context context, boolean z) {
        Companion.setShowMediaOnLockScreenSettings(context, z);
    }

    public static final String settingsTypeToAffordanceId(String str) {
        return Companion.settingsTypeToAffordanceId(str);
    }
}
