package com.oplus.keyguard.utils;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.WallpaperColors;
import android.app.WallpaperManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfigurationAddon;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.OplusBaseEnvironment;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.os.Vibrator;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.IWindowManager;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.remotecallback.CallbackHandlerRegistry$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.settings.UserTracker;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.keyguard.settings.proxy.KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0;
import com.oplus.onehanded.OneHandedConstant;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.systemui.keyguard.data.personalise.observer.KeyguardClockThemeTypeObserver;
import com.oplus.systemui.keyguard.lockdead.LockDeadUtil;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.notification.utlils.NotificationColorUtil;
import com.oplus.systemui.utils.Util;
import com.oplus.util.OplusDarkModeUtil;
import com.oplus.zoom.common.ZoomParameterHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.ChargingFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import com.oplusos.systemui.util.OpUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.text.DateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardUtils {
    public static final int ANIM_LEVEL;
    public static final String CATEGORY_FINGERPRINT_ANIM = "category.systemui.fingerprint.anim";
    public static final String CATEGORY_FINGERPRINT_ANIM_ICON = "category.systemui.fingerprint.anim.icon";
    public static final String CATEGORY_FINGERPRINT_ANIM_PRESS = "category.systemui.fingerprint.anim.press";
    public static final int CLASSIC_ANIM_LEVEL;
    public static final boolean CLASSIC_ANIM_LEVEL_IS_VALID;
    private static final String CLOCK_SYMBOL_COLON = ":";
    private static final String CLOCK_SYMBOL_DOT = ".";
    private static final String CUSTOM_LOCKSCREEN = "lockscreen";
    private static final String CUSTOM_LOCKSTYLE = "lockstyle";
    private static final String CUSTOM_THEME_PATH_SETTING = "custom_theme_path_setting";
    public static final String DAIL_INTENT = "intent:#Intent;action=android.intent.action.MAIN;category=android.intent.category.LAUNCHER;component=com.android.contacts/.DialtactsActivityAlias;end";
    private static final String DEFAULT_OPLUS_UNLOCK_CLASS = "com.android.systemui.keyguard.KeyguardService";
    public static final String DEFAULT_OPLUS_UNLOCK_PKG = "com.android.systemui";
    public static final String DEFAULT_OPLUS_UNLOCK_PKG_KEYGUARD = "com.android.keyguard";
    public static final String DEFAULT_THEME_APPLY_BY_USER = "true";
    public static final String DEFAULT_UNLOCK_TYPE = "Default";
    private static final String DISPLAY_PANEL_SERVICE_NAME = "vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature/default";
    public static final String DOUBLE_LAYER_KEYGUARD_ACTION = "oplus.intent.action.keyguard";
    private static final String ENGINNER_MODE_PKG = "com.oplus.engineermode";
    public static final String FINGERPRINT_NAME = "fingerprint_name";
    public static final String FONT_VARIATION_CLOCK_HOUR_WGHT_VALUE = "'wght' 500";
    public static final String FONT_VARIATION_CLOCK_NUMBER_DEFAULT_VALUE = "'wght' 300";
    public static final String FONT_VARIATION_DEFAULT_VALUE = "'wght' 550";
    public static final String FONT_VARIATION_NUMBER_DEFAULT_VALUE = "'wght' 550";
    public static final String FONT_VARIATION_WEIGHT = "'wght' ";
    private static final String HEX_STRING = "0123456789ABCDEF";
    private static final String KEYGUARD_COMMON_SP_NAME = "keyguard_common_sp";
    private static final String KEY_HAS_SHOWED_SHIFT_PROMPT = "key_has_showed_shift_prompt";
    public static final String KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE = "optical_fp_anim_style";
    public static final String KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_ICON = "optical_fp_anim_style_icon";
    public static final String KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_PRESS = "optical_fp_anim_style_press";
    public static final String KEY_SIMPLE_MODE_ENABLE = "simple_mode_enabled";
    private static final HashMap<String, String> MAP_FINGERPRINT_ANIM_KEY_TO_CATEGORY;
    public static final String MESSAGE_INTENT = "intent:#Intent;action=android.intent.action.MAIN;category=android.intent.category.LAUNCHER;component=com.android.mms/.ui.ConversationList;end";
    private static final String NUMBER_ONE = "1";
    public static final String OPLUS_CUSTOMIZE_CHANAGE_KEYGUARD = "oplus_customize_change_keyguard";
    public static final String OPLUS_CUSTOMIZE_UNLOCK_CHANGE_CLASS = "oplus_customize_unlock_change_class";
    public static final String OPLUS_CUSTOMIZE_UNLOCK_CHANGE_PKG = "oplus_customize_unlock_change_pkg";
    public static final String OPLUS_HAS_DEFAULT_CUSTOMIZE_UNLOCK_PKG = "oplus_has_default_unlock_change_pkg";
    public static final String OPLUS_UIENGINE_UNLOCK_CHANGE_CLASS = "com.oplus.uiengine.ctrl.EngineKeyguardCtrl";
    public static final String OPLUS_UIENGINE_UNLOCK_CHANGE_PKG = "com.oplus.uiengine";
    public static final String OVERLAY_FINGER_RES_HALO_PKG = "com.android.systemui.overlay.fingerprint.anim.halo";
    public static final String OVERLAY_FINGER_RES_HALO_STYLE_NAME = "anim_199";
    public static final String OVERLAY_FINGER_RES_HY_PKG = "com.android.systemui.overlay.fingerprint.anim.huanying";
    public static final String OVERLAY_FINGER_RES_HY_STYLE_NAME = "anim_hy";
    public static final String OVERLAY_FINGER_RES_NONE_PKG_NAME = "com.android.systemui.overlay.fingerprint.anim.none";
    public static final int PERSIST_SYS_OPLUS_ANIM_LEVEL;
    public static final String PERSIST_VERSION_CONFIDENTIAL = "persist.version.confidential";
    public static final String RED_HORIZONTAL_CLOCK_DEFAULT_WGHT_VALUE = "'wght' 400";
    public static final String SETTINGS_SECRET_VERSION = "com.android.settings.secret_version";
    public static final String SETTING_DARK_MODE_ANIM_PLAYING = "dark_mode_change_loading";
    public static final String SETTING_KEYGUARD_MODE = "oplus_customize_keyguard_current_mode";
    public static final String SETTING_KEYGUARD_PICTORIAL_URI = "oplus_customize_keyguard_current_pictorial_uri";
    private static final HashSet<String> SET_FINGERPRINT_ANIM_KEY_NEW;
    private static final HashSet<String> SET_FINGERPRINT_ANIM_KEY_WITH_ICON;
    private static final String SYSTEM_CRYPTO_TYPE = "ro.crypto.type";
    private static final String SYSTEM_CRYPTO_TYPE_DEFAULT = "block";
    private static final String SYSTEM_CRYPTO_TYPE_FILE = "file";
    private static final String TAG = "KeyguardUtils";
    private static final String THIRD_KEYGUARD_RES_PATH = "data/theme/";
    private static final String THIRD_KEYGUARD_RES_PATH_FILE = "lock";
    public static final String UNLOCK_BY_FA = "Face";
    public static final String UNLOCK_BY_FP = "Fingerprint";
    public static final String UNLOCK_BY_PW = "PassWord";
    public static final int UPGRADE_ANIM_LEVEL;
    public static final String USER_APPLY_DEFAULT_THEME_KEY = "key_user_apply_default_theme";
    public static int fingerprintSensorId;
    private static volatile KeyguardUtils keyguardUtils;
    private static AtomicBoolean pictorialUriCleared;
    public static int realScreenHeight;
    public static int realScreenWidth;
    private static String sCryptoType;
    private static ConcurrentHashMap<String, String> sEnableFingerprintAnimPkg;
    private static String sFbeModeState;
    public static int sInitialDisplayDensity;
    private static final LinearmotorVibrator sLinearmotorVibrator = null;
    private static Method sMethodLogP;
    private static String sSecureState;
    public static volatile boolean screenWhListenersRegistered;
    private static final Lazy userTracker$delegate;
    private final Context context;
    public boolean isClockGlobalThemeEnable;
    public volatile boolean isFpGlobalThemeEnable;
    public boolean isOplusKeyguardLoad;
    public volatile boolean isUseReverseColor;
    private final Vibrator mVibrator;
    public static final Companion Companion = new Companion();
    private static final String CUSTOM_THEME_PATH = Bundler$$ExternalSyntheticOutline0.m(OplusBaseEnvironment.getMyCompanyDirectory().getAbsolutePath(), "/media/theme/");
    private String clockColonSymbol = ":";
    private String mUnlockType = "Default";
    public volatile boolean mAllowCollect = true;

    static {
        int i = SystemProperties.getInt("persist.sys.oplus.classic_anim_level", -1);
        CLASSIC_ANIM_LEVEL = i;
        int i2 = SystemProperties.getInt("persist.sys.oplus.anim_level", -1);
        PERSIST_SYS_OPLUS_ANIM_LEVEL = i2;
        boolean z = i != -1;
        CLASSIC_ANIM_LEVEL_IS_VALID = z;
        if (!z) {
            i = i2;
        }
        ANIM_LEVEL = i;
        UPGRADE_ANIM_LEVEL = SystemProperties.getInt("persist.sys.oplus.upgrade_anim_level", -1);
        MAP_FINGERPRINT_ANIM_KEY_TO_CATEGORY = MapsKt__MapsKt.hashMapOf(TuplesKt.to(KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE, CATEGORY_FINGERPRINT_ANIM), TuplesKt.to(KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_ICON, CATEGORY_FINGERPRINT_ANIM_ICON), TuplesKt.to(KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_PRESS, CATEGORY_FINGERPRINT_ANIM_PRESS));
        SET_FINGERPRINT_ANIM_KEY_WITH_ICON = SetsKt__SetsKt.hashSetOf(KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE, KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_ICON);
        SET_FINGERPRINT_ANIM_KEY_NEW = SetsKt__SetsKt.hashSetOf(KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_PRESS, KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_ICON);
        pictorialUriCleared = new AtomicBoolean(false);
        sEnableFingerprintAnimPkg = new ConcurrentHashMap<>();
        userTracker$delegate = LazyKt__LazyJVMKt.lazy(new KeyguardUtils$$ExternalSyntheticLambda0());
    }

    public KeyguardUtils(Context context) throws Resources.NotFoundException {
        this.context = context;
        Companion.updateScreenWH(context);
        FeatureOption.INSTANCE.getClass();
        if ((FeatureOption.isFoldDevice() || FeatureOption.isTablet()) && !screenWhListenersRegistered) {
            synchronized (KeyguardUtils.class) {
                try {
                    if (!screenWhListenersRegistered) {
                        screenWhListenersRegistered = true;
                        Context applicationContext = context.getApplicationContext();
                        if (FeatureOption.isFoldDevice()) {
                            DeviceStateController deviceStateController = DeviceStateController.getInstance();
                            KeyguardUtils$Companion$ensureScreenWhListenersRegistered$1$1 keyguardUtils$Companion$ensureScreenWhListenersRegistered$1$1 = new KeyguardUtils$Companion$ensureScreenWhListenersRegistered$1$1();
                            keyguardUtils$Companion$ensureScreenWhListenersRegistered$1$1.$appContext = applicationContext;
                            VarHandle.storeStoreFence();
                            deviceStateController.addCallback(keyguardUtils$Companion$ensureScreenWhListenersRegistered$1$1);
                        }
                        DisplayManager displayManager = (DisplayManager) applicationContext.getSystemService(DisplayManager.class);
                        if (displayManager != null) {
                            KeyguardUtils$Companion$ensureScreenWhListenersRegistered$1$2 keyguardUtils$Companion$ensureScreenWhListenersRegistered$1$2 = new KeyguardUtils$Companion$ensureScreenWhListenersRegistered$1$2();
                            keyguardUtils$Companion$ensureScreenWhListenersRegistered$1$2.$appContext = applicationContext;
                            VarHandle.storeStoreFence();
                            displayManager.registerDisplayListener(keyguardUtils$Companion$ensureScreenWhListenersRegistered$1$2, new Handler(Looper.getMainLooper()));
                        }
                        KgdLogUtil.i(TAG, "ensureScreenWhListenersRegistered: fold=" + FeatureOption.isFoldDevice() + " tablet=" + FeatureOption.isTablet() + " DeviceState=" + FeatureOption.isFoldDevice() + " DisplayChanged=true");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        context.getResources().getBoolean(R.bool.keyguard_icon_should_tint);
        this.isClockGlobalThemeEnable = context.getResources().getBoolean(R.bool.keyguard_clock_global_theme_enable);
        this.isFpGlobalThemeEnable = context.getResources().getBoolean(R.bool.keyguard_fp_global_theme_enable);
    }

    public static final int byteArrayToInt(byte[] bArr) {
        return Companion.byteArrayToInt(bArr);
    }

    public static final String byteToHex(byte[] bArr) {
        return Companion.byteToHex(bArr);
    }

    public static final int getInitialDisplayDensity() {
        return Companion.getInitialDisplayDensity();
    }

    public static final String getKeyguardLockResPath(Context context) {
        return Companion.getKeyguardLockResPath(context);
    }

    public static final int getLockIconColorInShadeLock(Context context, int i) {
        return Companion.getLockIconColorInShadeLock(context, i);
    }

    public static final byte[] getUTF8Bytes(String str) {
        return Companion.getUTF8Bytes(str);
    }

    public static final boolean hasPackage(Context context, String str) {
        return Companion.hasPackage(context, str);
    }

    public static final byte[] intToByteArray(int i) {
        return Companion.intToByteArray(i);
    }

    public static final boolean isArrayEmpty(byte[] bArr) {
        return Companion.isArrayEmpty(bArr);
    }

    public static final boolean isDefaultKeyguardInSettings(Context context) {
        return Companion.isDefaultKeyguardInSettings(context);
    }

    public static final boolean isDefaultThemeByUserSet(Context context) {
        return Companion.isDefaultThemeByUserSet(context);
    }

    public static final boolean isSimpleMode(Context context) {
        return Companion.isSimpleMode(context);
    }

    public static final void setInitialDisplayDensity(int i) {
        Companion.setInitialDisplayDensity(i);
    }

    public static final void updateScreenWH(Context context) {
        Companion.updateScreenWH(context);
    }

    public final String getClockColonSymbol() {
        return this.clockColonSymbol;
    }

    public final int[] getDefaultScreenSize() {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isFoldDevice()) {
            KeyguardUtils keyguardUtils2 = Companion.getKeyguardUtils(this.context);
            keyguardUtils2.getClass();
            return keyguardUtils2.getScreenSize();
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display display = ((DisplayManager) this.context.getSystemService("display")).getDisplay(0);
        if (display != null) {
            display.getRealMetrics(displayMetrics);
        }
        return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
    }

    @SuppressLint({"NewApi"})
    public final int[] getRealScreenSize() {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isFoldDevice()) {
            KeyguardUtils keyguardUtils2 = Companion.getKeyguardUtils(this.context);
            keyguardUtils2.getClass();
            return keyguardUtils2.getScreenSize();
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.context.getDisplay().getRealMetrics(displayMetrics);
        return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
    }

    public final int[] getScreenSize() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) this.context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getRealMetrics(displayMetrics);
        }
        return new int[]{Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels), Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels)};
    }

    public final void recoverToCustomKeyguardSettings(Context context) {
        Settings.System.putStringForUser(context.getContentResolver(), OPLUS_CUSTOMIZE_UNLOCK_CHANGE_PKG, OPLUS_UIENGINE_UNLOCK_CHANGE_PKG, KeyguardUpdateMonitor.getCurrentUser());
        Settings.System.putStringForUser(context.getContentResolver(), OPLUS_CUSTOMIZE_UNLOCK_CHANGE_CLASS, OPLUS_UIENGINE_UNLOCK_CHANGE_CLASS, KeyguardUpdateMonitor.getCurrentUser());
        KeyguardClockThemeTypeObserver.Companion.saveClockThemeType(context, 1, KeyguardUpdateMonitor.getCurrentUser());
    }

    public final void recoverToDefaultKeyguardSettings(Context context) {
        if (!isDefaultKeyguardInSettings(context)) {
            ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).enablePictorialSwitch();
        }
        Settings.System.putStringForUser(context.getContentResolver(), OPLUS_CUSTOMIZE_UNLOCK_CHANGE_PKG, "com.android.systemui", KeyguardUpdateMonitor.getCurrentUser());
        Settings.System.putStringForUser(context.getContentResolver(), OPLUS_CUSTOMIZE_UNLOCK_CHANGE_CLASS, DEFAULT_OPLUS_UNLOCK_CLASS, KeyguardUpdateMonitor.getCurrentUser());
        KeyguardClockThemeTypeObserver.Companion.saveClockThemeType(context, 0, KeyguardUpdateMonitor.getCurrentUser());
    }

    public final void setOplusKeyguardLoad(boolean z) {
        this.isOplusKeyguardLoad = z;
    }

    public final void setStartTime(String str) {
        if (this.mAllowCollect) {
            System.currentTimeMillis();
            this.mUnlockType = str;
            this.mAllowCollect = false;
        }
    }

    public final void updateClockColonSymbol() {
        String str = ":";
        try {
            String str2 = DateFormat.getTimeInstance(3, Locale.getDefault()).format(Calendar.getInstance().getTime());
            if (!TextUtils.isEmpty(str2)) {
                if (!StringsKt__StringsKt.contains((CharSequence) str2, (CharSequence) ":", false)) {
                    str = CLOCK_SYMBOL_DOT;
                }
            }
        } catch (IllegalArgumentException e) {
            Log.e(TAG, "initDateFormat, fullTime dateFormat occurs an exception, set symbol = :, exception = ", e);
        } catch (Exception e2) {
            Log.e(TAG, "initDateFormat, fullTime dateFormat occurs an exception, set symbol = :, exception = ", e2);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("updateClockColonSymbol: mClockSymbol=", this.clockColonSymbol, " ; updateClockSymbolStr= ", str, "KeyguardUtils-->"));
        }
        if (TextUtils.equals(this.clockColonSymbol, str)) {
            return;
        }
        this.clockColonSymbol = str;
    }

    public final void updateGlobalThemeFeature() throws Resources.NotFoundException {
        this.isClockGlobalThemeEnable = this.context.getResources().getBoolean(R.bool.keyguard_clock_global_theme_enable);
        this.isFpGlobalThemeEnable = this.context.getResources().getBoolean(R.bool.keyguard_fp_global_theme_enable);
        this.context.getResources().getBoolean(R.bool.keyguard_icon_should_tint);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static void closeStreamSafely(Closeable closeable) throws IOException {
            if (closeable == null) {
                return;
            }
            try {
                closeable.close();
            } catch (Exception e) {
                LogUtil.e(LogUtil.TAG_COMMON, KeyguardUtils.TAG, "close stream error=" + e.getMessage(), e);
            }
        }

        public static int getInitialDisplayDensity(boolean z) throws NumberFormatException {
            int i;
            int i2;
            try {
                int i3 = Integer.parseInt(SystemProperties.get("persist.sys.display.density", "0"));
                if (!z && i3 == 0 && (i2 = KeyguardUtils.sInitialDisplayDensity) > 0) {
                    return i2;
                }
                FeatureOption.INSTANCE.getClass();
                if (FeatureOption.isFoldDevice() && i3 == 0 && (i = KeyguardUtils.sInitialDisplayDensity) > 0) {
                    KgdLogUtil.i(KeyguardUtils.TAG, "is fold device sInitialDisplayDensity:" + i);
                    return KeyguardUtils.sInitialDisplayDensity;
                }
                if (i3 != 0) {
                    return i3;
                }
                IWindowManager windowManagerService = WindowManagerGlobal.getWindowManagerService();
                int initialDisplayDensity = windowManagerService != null ? windowManagerService.getInitialDisplayDensity(0) : 0;
                KeyguardUtils.sInitialDisplayDensity = initialDisplayDensity;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardUtils-->".concat("fail to read this property, get density form windowManagerService : " + initialDisplayDensity));
                }
                return initialDisplayDensity;
            } catch (Exception e) {
                KgdLogUtil.e(KeyguardUtils.TAG, "fail to getInitialDisplayDensity, e " + e);
                return ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP;
            }
        }

        public static /* synthetic */ void getInitialDisplayDensity$annotations() {
        }

        private final UserTracker getUserTracker() {
            return (UserTracker) KeyguardUtils.userTracker$delegate.getValue();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:118:0x0260  */
        /* JADX WARN: Removed duplicated region for block: B:124:0x02a4  */
        /* JADX WARN: Removed duplicated region for block: B:126:0x02a7  */
        /* JADX WARN: Removed duplicated region for block: B:185:0x03c1  */
        /* JADX WARN: Removed duplicated region for block: B:186:0x03c4  */
        /* JADX WARN: Removed duplicated region for block: B:190:0x03cf  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00e4  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static boolean isBitmapLightByRect(android.graphics.Bitmap r28, android.graphics.Rect r29) {
            /*
                Method dump skipped, instructions count: 997
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.utils.KeyguardUtils.Companion.isBitmapLightByRect(android.graphics.Bitmap, android.graphics.Rect):boolean");
        }

        public static boolean isFloatEqual(float f, float f2) {
            return Math.abs(f - f2) <= 1.0E-6f;
        }

        public static /* synthetic */ Context updateDisplayConfiguration$default(Companion companion, Context context, boolean z, int i) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.updateDisplayConfiguration(context, z, false);
        }

        public final int byteArrayToInt(byte[] bArr) throws Throwable {
            DataInputStream dataInputStream;
            ByteArrayInputStream byteArrayInputStream;
            Exception e;
            ByteArrayInputStream byteArrayInputStream2 = null;
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    dataInputStream = new DataInputStream(byteArrayInputStream);
                    try {
                        try {
                            int i = dataInputStream.readInt();
                            closeStreamSafely(byteArrayInputStream);
                            closeStreamSafely(dataInputStream);
                            return i;
                        } catch (Exception e2) {
                            e = e2;
                            LogUtil.e(LogUtil.TAG_COMMON, KeyguardUtils.TAG, "byteArrayToInt e = " + e.getMessage(), e);
                            closeStreamSafely(byteArrayInputStream);
                            closeStreamSafely(dataInputStream);
                            return -1;
                        }
                    } catch (Throwable th) {
                        th = th;
                        byteArrayInputStream2 = byteArrayInputStream;
                        closeStreamSafely(byteArrayInputStream2);
                        closeStreamSafely(dataInputStream);
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    dataInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    dataInputStream = null;
                    byteArrayInputStream2 = byteArrayInputStream;
                    closeStreamSafely(byteArrayInputStream2);
                    closeStreamSafely(dataInputStream);
                    throw th;
                }
            } catch (Exception e4) {
                byteArrayInputStream = null;
                e = e4;
                dataInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                dataInputStream = null;
                closeStreamSafely(byteArrayInputStream2);
                closeStreamSafely(dataInputStream);
                throw th;
            }
        }

        public final String byteToHex(byte[] bArr) {
            if (bArr == null) {
                return "";
            }
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
            char[] cArr2 = new char[bArr.length * 2];
            int length = bArr.length;
            for (int i = 0; i < length; i++) {
                byte b = bArr[i];
                int i2 = i * 2;
                cArr2[i2] = cArr[(b & FastPairConstants.GO_INTENT_NOT_SET) >>> 4];
                cArr2[i2 + 1] = cArr[b & FastPairConstants.GO_INTENT_MAX];
            }
            return new String(cArr2);
        }

        public final String convertFontVariationToWeight(int i) {
            return ListPopupWindow$$ExternalSyntheticOutline0.m(i, "'wght' ");
        }

        public final int convertPxByResolutionProportion(Context context, float f) {
            int iRound = OpUtils.sOplusScreenResolution != 1440 ? OneHandedConstant.DEFAULT_SCREEN_WIDTH : 1440;
            if (isSimpleMode(context)) {
                iRound = Math.round(iRound * 1.25f);
            }
            return Math.round((f * iRound) / 1080.0f);
        }

        public final Intent createOplusKeyguardIntent(Context context, int i) throws URISyntaxException {
            try {
                if (i == 1) {
                    Intent uri = Intent.parseUri(KeyguardUtils.DAIL_INTENT, 0);
                    uri.setFlags(268435456);
                    return uri;
                }
                if (i == 3) {
                    Intent uri2 = Intent.parseUri(KeyguardUtils.MESSAGE_INTENT, 0);
                    uri2.setFlags(268435456);
                    return uri2;
                }
                if (i != 4) {
                    if (i != 5 || context.getString(R.string.kgd_music_intent_uri).length() == 0) {
                        return null;
                    }
                    Intent uri3 = Intent.parseUri(context.getString(R.string.kgd_music_intent_uri), 0);
                    uri3.setFlags(268435456);
                    return uri3;
                }
                String installedCameraPkgIntentUri = Util.getInstalledCameraPkgIntentUri(context);
                if (installedCameraPkgIntentUri == null) {
                    return null;
                }
                Intent uri4 = Intent.parseUri(installedCameraPkgIntentUri, 0);
                uri4.setFlags(268435456);
                uri4.addFlags(2048);
                return uri4;
            } catch (Exception e) {
                KgdLogUtil.w(KeyguardUtils.TAG, "Exception = " + e.getMessage());
                return null;
            }
        }

        public final int dp2px(Context context, float f) {
            return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
        }

        public final int getANIM_LEVEL() {
            return KeyguardUtils.ANIM_LEVEL;
        }

        public final IDisplayPanelFeature getAidlService() {
            return IDisplayPanelFeature.Stub.asInterface(ServiceManager.getService(KeyguardUtils.DISPLAY_PANEL_SERVICE_NAME));
        }

        public final boolean getBooleanSpValues(Context context, String str, boolean z) {
            return context.getSharedPreferences(KeyguardUtils.KEYGUARD_COMMON_SP_NAME, 0).getBoolean(str, z);
        }

        public final int getCLASSIC_ANIM_LEVEL() {
            return KeyguardUtils.CLASSIC_ANIM_LEVEL;
        }

        public final boolean getCLASSIC_ANIM_LEVEL_IS_VALID() {
            return KeyguardUtils.CLASSIC_ANIM_LEVEL_IS_VALID;
        }

        public final String getCustomLockstylePath(Context context) {
            String stringForUser = Settings.System.getStringForUser(context.getContentResolver(), KeyguardUtils.CUSTOM_THEME_PATH_SETTING, KeyguardUpdateMonitor.getCurrentUser());
            if (TextUtils.isEmpty(stringForUser)) {
                stringForUser = KeyguardUtils.CUSTOM_THEME_PATH;
            }
            File file = new File(Bundler$$ExternalSyntheticOutline0.m(stringForUser, KeyguardUtils.CUSTOM_LOCKSTYLE));
            File file2 = new File(CallbackHandlerRegistry$$ExternalSyntheticOutline0.m(stringForUser, "lockscreen", File.separator, KeyguardUtils.CUSTOM_LOCKSTYLE));
            if (file.exists()) {
                return file.getAbsolutePath();
            }
            if (file2.exists()) {
                return file2.getAbsolutePath();
            }
            return null;
        }

        public final String getEnableFingerprintAnimPkg(String str) {
            return (String) KeyguardUtils.sEnableFingerprintAnimPkg.get(str);
        }

        public final int getFingerprintSensorId() {
            return KeyguardUtils.fingerprintSensorId;
        }

        public final int getIntSpValues(Context context, String str, int i) {
            return context.getSharedPreferences(KeyguardUtils.KEYGUARD_COMMON_SP_NAME, 0).getInt(str, i);
        }

        public final String getKeyguardLockResPath(Context context) {
            return isCustomLockStyle(context) ? getCustomLockstylePath(context) : KeyguardUpdateMonitor.getCurrentUser() == 0 ? "data/theme/lock" : ActionsConstraints$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor.getCurrentUser(), KeyguardUtils.THIRD_KEYGUARD_RES_PATH, "/lock");
        }

        public final KeyguardUtils getKeyguardUtils(Context context) {
            KeyguardUtils keyguardUtils;
            KeyguardUtils keyguardUtils2 = KeyguardUtils.keyguardUtils;
            if (keyguardUtils2 != null) {
                return keyguardUtils2;
            }
            synchronized (KeyguardUtils.class) {
                keyguardUtils = KeyguardUtils.keyguardUtils;
                if (keyguardUtils == null) {
                    keyguardUtils = new KeyguardUtils(context);
                    KeyguardUtils.keyguardUtils = keyguardUtils;
                }
            }
            return keyguardUtils;
        }

        public final int getLockIconColorInShadeLock(Context context, int i) {
            return (!getKeyguardUtils(context).isUseReverseColor || OplusDarkModeUtil.isNightMode(context)) ? i : NotificationColorUtil.getCouiColorPrimaryNeutral(context);
        }

        public final HashMap<String, String> getMAP_FINGERPRINT_ANIM_KEY_TO_CATEGORY() {
            return KeyguardUtils.MAP_FINGERPRINT_ANIM_KEY_TO_CATEGORY;
        }

        public final String getOnScreenFingerprintAnimStyle(Context context, String str) {
            if (context == null) {
                return null;
            }
            return Settings.Secure.getStringForUser(context.getContentResolver(), str, KeyguardUpdateMonitor.getCurrentUser());
        }

        public final int getPERSIST_SYS_OPLUS_ANIM_LEVEL() {
            return KeyguardUtils.PERSIST_SYS_OPLUS_ANIM_LEVEL;
        }

        public final int getRealScreenHeight() {
            return KeyguardUtils.realScreenHeight;
        }

        public final int getRealScreenWidth() {
            return KeyguardUtils.realScreenWidth;
        }

        public final Typeface getRedClockNumFont(Context context) {
            try {
                return new Typeface.Builder(context.getAssets(), "red_font_text_45lt.ttf").setWeight(400).setItalic(false).build();
            } catch (Exception unused) {
                return Typeface.DEFAULT;
            }
        }

        public final Context getRemoteContext(Context context, String str) {
            try {
                return context.createPackageContext(str, 3);
            } catch (PackageManager.NameNotFoundException e) {
                KgdLogUtil.w(KeyguardUtils.TAG, "NameNotFoundException = " + e.getMessage());
                return null;
            }
        }

        public final HashSet<String> getSET_FINGERPRINT_ANIM_KEY_NEW() {
            return KeyguardUtils.SET_FINGERPRINT_ANIM_KEY_NEW;
        }

        public final HashSet<String> getSET_FINGERPRINT_ANIM_KEY_WITH_ICON() {
            return KeyguardUtils.SET_FINGERPRINT_ANIM_KEY_WITH_ICON;
        }

        public final SpannableStringBuilder getSpannedHourString(Context context, String str) {
            if (context == null || TextUtils.isEmpty(str)) {
                return new SpannableStringBuilder("");
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            char[] charArray = str != null ? str.toCharArray() : null;
            if (charArray == null) {
                return new SpannableStringBuilder("");
            }
            int length = charArray.length;
            for (int i = 0; i < length; i++) {
                char c = charArray[i];
                StringBuilder sb = new StringBuilder();
                sb.append(c);
                if ("1".equals(sb.toString())) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(context.getColor(R.color.red_clock_hour_color)), i, i + 1, 34);
                }
            }
            return spannableStringBuilder;
        }

        public final long getThemeChangedFlags(Configuration configuration) {
            return OplusBaseConfigurationAddon.getThemeChangedFlags(configuration);
        }

        public final long getThemeFlags(Context context) {
            Configuration configuration = context.getResources().getConfiguration();
            if (configuration == null) {
                return 0L;
            }
            return getThemeChangedFlags(configuration);
        }

        public final ActivityManager.RunningTaskInfo getTopPackageTaskInfo(Context context) {
            List<ActivityManager.RunningTaskInfo> runningTasks;
            if (context == null || (runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1)) == null || runningTasks.size() == 0) {
                return null;
            }
            return runningTasks.get(0);
        }

        public final int getUPGRADE_ANIM_LEVEL() {
            return KeyguardUtils.UPGRADE_ANIM_LEVEL;
        }

        public final byte[] getUTF8Bytes(String str) throws Throwable {
            DataOutputStream dataOutputStream;
            byte[] bArr;
            if (str == null) {
                return new byte[0];
            }
            try {
                return str.getBytes(Charset.forName("UTF-8"));
            } catch (UnsupportedEncodingException e) {
                KgdLogUtil.e(KeyguardUtils.TAG, "getUTF8Bytes UnsupportedEncodingException ue =", e);
                ByteArrayOutputStream byteArrayOutputStream = null;
                try {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        dataOutputStream = new DataOutputStream(byteArrayOutputStream2);
                        try {
                            dataOutputStream.writeUTF(str);
                            byte[] byteArray = byteArrayOutputStream2.toByteArray();
                            int length = byteArray.length - 2;
                            bArr = new byte[length];
                            System.arraycopy(byteArray, 2, bArr, 0, length);
                            closeStreamSafely(byteArrayOutputStream2);
                        } catch (Exception unused) {
                            byteArrayOutputStream = byteArrayOutputStream2;
                            try {
                                bArr = new byte[0];
                                closeStreamSafely(byteArrayOutputStream);
                                closeStreamSafely(dataOutputStream);
                                return bArr;
                            } catch (Throwable th) {
                                th = th;
                                closeStreamSafely(byteArrayOutputStream);
                                closeStreamSafely(dataOutputStream);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            closeStreamSafely(byteArrayOutputStream);
                            closeStreamSafely(dataOutputStream);
                            throw th;
                        }
                    } catch (Exception unused2) {
                        dataOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        dataOutputStream = null;
                    }
                } catch (Exception unused3) {
                    dataOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    dataOutputStream = null;
                }
                closeStreamSafely(dataOutputStream);
                return bArr;
            }
        }

        public final int getfontVariationNumber(String str) {
            List listEmptyList;
            if (TextUtils.isEmpty(str)) {
                return COUINumericKeyboard.FONT_VARIATION_DEFAULT;
            }
            List<String> listSplit = new Regex(" ").split(str, 0);
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
            return strArr.length == 2 ? Integer.parseInt(strArr[1]) : COUINumericKeyboard.FONT_VARIATION_DEFAULT;
        }

        public final boolean hasPackage(Context context, String str) throws PackageManager.NameNotFoundException {
            if (context == null || str == null || TextUtils.isEmpty(str)) {
                return false;
            }
            try {
                context.getPackageManager().getApplicationInfo(str, 8192);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
                return false;
            }
        }

        public final byte[] intToByteArray(int i) throws Throwable {
            DataOutputStream dataOutputStream;
            ByteArrayOutputStream byteArrayOutputStream;
            ByteArrayOutputStream byteArrayOutputStream2 = null;
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    try {
                        try {
                            dataOutputStream.writeInt(i);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            closeStreamSafely(byteArrayOutputStream);
                            closeStreamSafely(dataOutputStream);
                            return byteArray;
                        } catch (Exception e) {
                            e = e;
                            LogUtil.e(LogUtil.TAG_COMMON, KeyguardUtils.TAG, "intToByteArray e = " + e.getMessage(), e);
                            closeStreamSafely(byteArrayOutputStream);
                            closeStreamSafely(dataOutputStream);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        byteArrayOutputStream2 = byteArrayOutputStream;
                        closeStreamSafely(byteArrayOutputStream2);
                        closeStreamSafely(dataOutputStream);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    dataOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    dataOutputStream = null;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    closeStreamSafely(byteArrayOutputStream2);
                    closeStreamSafely(dataOutputStream);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                byteArrayOutputStream = null;
                dataOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                dataOutputStream = null;
                closeStreamSafely(byteArrayOutputStream2);
                closeStreamSafely(dataOutputStream);
                throw th;
            }
        }

        public final boolean isArrayEmpty(byte[] bArr) {
            return bArr == null || bArr.length == 0;
        }

        public final boolean isChinese(Context context) {
            List listEmptyList;
            String str;
            LocaleList locales = context.getResources().getConfiguration().getLocales();
            if (locales != null) {
                String languageTags = locales.toLanguageTags();
                if (!TextUtils.isEmpty(languageTags)) {
                    List<String> listSplit = new Regex(",").split(languageTags, 0);
                    if (listSplit.isEmpty()) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        str = ((String[]) listEmptyList.toArray(new String[0]))[0];
                        if (str == null) {
                        }
                    } else {
                        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                        while (listIterator.hasPrevious()) {
                            if (listIterator.previous().length() != 0) {
                                listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        str = ((String[]) listEmptyList.toArray(new String[0]))[0];
                        if (str == null && ("zh-CN".equals(str) || StringsKt__StringsJVMKt.startsWith(str, "zh-Hans", false))) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        public final boolean isConfidentialVersion(Context context) {
            return AppFeatureProviderUtils.isFeatureSupport(context.getContentResolver(), AppFeatureProviderUtils.FeatureID.STATIC_COMPONENT, KeyguardUtils.SETTINGS_SECRET_VERSION) || SystemProperties.getBoolean(KeyguardUtils.PERSIST_VERSION_CONFIDENTIAL, false);
        }

        public final boolean isCustomLockStyle(Context context) {
            Configuration configuration = context.getResources().getConfiguration();
            return (configuration == null || (getThemeChangedFlags(configuration) & 256) == 0 || getCustomLockstylePath(context) == null || isThirdThemeWithSmoothTransition(context)) ? false : true;
        }

        public final boolean isDarkModeAnimPlaying(Context context) {
            return Settings.System.getIntForUser(context.getContentResolver(), KeyguardUtils.SETTING_DARK_MODE_ANIM_PLAYING, 0, KeyguardUpdateMonitor.getCurrentUser()) == 1;
        }

        public final boolean isDefaultKeyguardInSettings(Context context) {
            String stringForUser = Settings.System.getStringForUser(context.getContentResolver(), KeyguardUtils.OPLUS_CUSTOMIZE_UNLOCK_CHANGE_PKG, KeyguardUpdateMonitor.getCurrentUser());
            if (TextUtils.isEmpty(stringForUser) || "com.android.systemui".equals(stringForUser)) {
                return true;
            }
            if (!isThirdThemeWithSmoothTransition(context)) {
                isCustomLockStyle(context);
                return false;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardUtils-->isDefaultKeyguardInSettings: using third theme smoothTransition");
            }
            return true;
        }

        public final boolean isDefaultThemeByUserSet(Context context) {
            String stringForUser = Settings.Secure.getStringForUser(context.getContentResolver(), KeyguardUtils.USER_APPLY_DEFAULT_THEME_KEY, KeyguardUpdateMonitor.getCurrentUser());
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("isDefaultThemeByUserSet: ", stringForUser, "KeyguardUtils-->", "SystemUi--Keyguard");
            }
            return "true".equals(stringForUser);
        }

        public final boolean isGlobalThemeApplied(Context context) {
            return context.getResources().getBoolean(R.bool.status_bar_qs_icon_bg_drawable_global_theme);
        }

        public final boolean isLight(Context context) {
            int color = context.getColor(R.color.notification_scrim_bg_mask_color);
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            return fArr[2] >= 0.85f && fArr[1] <= 0.2f;
        }

        public final boolean isLightByColorsForLiveWallpaper(Context context) {
            WallpaperColors wallpaperColors = WallpaperManager.getInstance(context.getApplicationContext()).getWallpaperColors(1);
            if (wallpaperColors == null) {
                KgdLogUtil.w(KeyguardUtils.TAG, "resolveForLiveWallpaper wallpaperColors = null, isLight set default false");
                return false;
            }
            int colorHints = wallpaperColors.getColorHints();
            boolean z = (colorHints & 1) > 0;
            KgdLogUtil.i(KeyguardUtils.TAG, "resolveForLiveWallpaper colorHints: " + colorHints + "; isLight: " + z);
            return z;
        }

        public final boolean isLightWallpaper(Bitmap bitmap) {
            if (bitmap == null || bitmap.isRecycled()) {
                return false;
            }
            return isBitmapLightByRect(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()));
        }

        public final boolean isNumeric(String str) {
            return Pattern.compile("[0-9]*").matcher(str).matches();
        }

        public final boolean isSimpleMode(Context context) {
            UserInfo userInfo;
            try {
                UserTracker userTracker = getUserTracker();
                return Settings.Secure.getIntForUser(context.getContentResolver(), KeyguardUtils.KEY_SIMPLE_MODE_ENABLE, 0, (userTracker == null || (userInfo = userTracker.getUserInfo()) == null) ? 0 : userInfo.id) == 1;
            } catch (Exception e) {
                KgdLogUtil.e(KeyguardUtils.TAG, "isSimpleMode exception: " + e);
                return false;
            }
        }

        public final boolean isSwitchUserDialogShow(Context context) {
            AlertDialog switchDialog = ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getUserSwitcherControllerHelperEx().getSwitchDialog();
            if (switchDialog == null || !switchDialog.isShowing()) {
                return false;
            }
            KgdLogUtil.i(KeyguardUtils.TAG, "SwitchUserDialog is showing");
            switchDialog.setOnDismissListener(KeyguardUtils$Companion$isSwitchUserDialogShow$1.INSTANCE);
            return true;
        }

        public final boolean isSystemFbeMode(Context context) {
            OplusKeyguardVerifyManagerEx oplusKeyguardVerifyManager = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardVerifyManager();
            boolean z = false;
            if (oplusKeyguardVerifyManager.isSystemReboot()) {
                LockDeadUtil.INSTANCE.getClass();
                if (!LockDeadUtil.isLockDeadState && !oplusKeyguardVerifyManager.hasDisableFbeMode()) {
                    if (KeyguardUtils.sCryptoType == null) {
                        KeyguardUtils.sCryptoType = SystemProperties.get(KeyguardUtils.SYSTEM_CRYPTO_TYPE, KeyguardUtils.SYSTEM_CRYPTO_TYPE_DEFAULT);
                    }
                    if (KeyguardUtils.sSecureState == null) {
                        KeyguardUtils.sSecureState = Boolean.toString(new LockPatternUtils(context).isSecure(KeyguardUpdateMonitor.getCurrentUser()));
                    }
                    if (KeyguardUtils.SYSTEM_CRYPTO_TYPE_FILE.equals(KeyguardUtils.sCryptoType) && Intrinsics.areEqual(KeyguardUtils.sSecureState, "true")) {
                        z = true;
                    }
                    if (KeyguardUtils.sFbeModeState != null && Intrinsics.areEqual(KeyguardUtils.sFbeModeState, Boolean.toString(z))) {
                        return z;
                    }
                    KeyguardUtils.sFbeModeState = Boolean.toString(z);
                    OplusChargeAnimController$$ExternalSyntheticOutline0.m(KeyguardUtils.TAG, ExifInterface$$ExternalSyntheticOutline1.m("isSystemFbeMode, CryptoType=", KeyguardUtils.sCryptoType, ", sIsSecure=", KeyguardUtils.sSecureState, ", isFbeMode="), z);
                }
            }
            return z;
        }

        public final boolean isThirdThemeWithSmoothTransition(Context context) {
            OplusLockScreenWallpaperController.Companion.getClass();
            boolean z = OplusLockScreenWallpaperController.isThirdPartyOneshotService;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("isThirdThemeWithSmoothTransition: isThirdPartyOneshot= ", "KeyguardUtils-->", "SystemUi--Keyguard", z);
            }
            return z;
        }

        public final boolean isUiengineKeyguardInSettings(Context context) {
            String stringForUser = Settings.System.getStringForUser(context.getContentResolver(), KeyguardUtils.OPLUS_CUSTOMIZE_UNLOCK_CHANGE_PKG, KeyguardUpdateMonitor.getCurrentUser());
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("isUiengineKeyguardInSettings whichPkg is ", stringForUser, "KeyguardUtils-->", "SystemUi--Keyguard");
            }
            return KeyguardUtils.OPLUS_UIENGINE_UNLOCK_CHANGE_PKG.equals(stringForUser);
        }

        public final void putEnableFingerprintAnimPkg(String str, String str2) {
            KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m("putEnableFingerprintAnimPkg ", str, ", key = ", str2, KeyguardUtils.TAG);
            if (str != null) {
                KeyguardUtils.sEnableFingerprintAnimPkg.put(str2, str);
            } else {
                KeyguardUtils.sEnableFingerprintAnimPkg.remove(str2);
            }
        }

        public final void putOnScreenFingerprintAnimStyle(Context context, String str, String str2) {
            Settings.Secure.putStringForUser(context.getContentResolver(), str, str2, KeyguardUpdateMonitor.getCurrentUser());
        }

        public final void resetDarkModeAnimPlaying(Context context) {
            Settings.System.putIntForUser(context.getContentResolver(), KeyguardUtils.SETTING_DARK_MODE_ANIM_PLAYING, 0, KeyguardUpdateMonitor.getCurrentUser());
        }

        public final void saveKeyguardPictorialUri(Context context, int i, Uri uri) {
            if (context == null) {
                KgdLogUtil.w(KeyguardUtils.TAG, "context is null.return.");
                return;
            }
            try {
                int currentUser = KeyguardUpdateMonitor.getCurrentUser();
                Settings.System.putIntForUser(context.getContentResolver(), KeyguardUtils.SETTING_KEYGUARD_MODE, i, currentUser);
                if (KeyguardUtils.pictorialUriCleared.compareAndSet(false, true)) {
                    try {
                        String stringForUser = Settings.System.getStringForUser(context.getContentResolver(), KeyguardUtils.SETTING_KEYGUARD_PICTORIAL_URI, currentUser);
                        if (stringForUser != null && stringForUser.length() != 0) {
                            Settings.System.putStringForUser(context.getContentResolver(), KeyguardUtils.SETTING_KEYGUARD_PICTORIAL_URI, null, currentUser);
                        }
                    } catch (IllegalStateException e) {
                        KeyguardUtils.pictorialUriCleared.set(false);
                        throw e;
                    }
                }
            } catch (IllegalStateException e2) {
                KgdLogUtil.e(KeyguardUtils.TAG, "put system exception " + e2);
            }
        }

        public final void saveToLocal(Bitmap bitmap, String str) {
            Object objM10817constructorimpl;
            try {
                File file = new File(str);
                file.getParentFile().mkdirs();
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("bitmap save err=", thM10818exceptionOrNullimpl.getMessage(), KeyguardUtils.TAG);
            }
        }

        public final void setBooleanSpValues(Context context, String str, boolean z) {
            context.getSharedPreferences(KeyguardUtils.KEYGUARD_COMMON_SP_NAME, 0).edit().putBoolean(str, z).apply();
        }

        public final void setFingerprintSensorId(int i) {
            KeyguardUtils.fingerprintSensorId = i;
        }

        public final void setInitialDisplayDensity(int i) {
            KeyguardUtils.sInitialDisplayDensity = i;
        }

        public final void setIntSpValues(Context context, String str, int i) {
            context.getSharedPreferences(KeyguardUtils.KEYGUARD_COMMON_SP_NAME, 0).edit().putInt(str, i).apply();
        }

        public final boolean shouldShowWirelessNotification(Context context) {
            ChargingFeatureOption.INSTANCE.getClass();
            return (ChargingFeatureOption.isHideWireLessChargeNotification || getIntSpValues(context, KeyguardUtils.KEY_HAS_SHOWED_SHIFT_PROMPT, -1) == 1) ? false : true;
        }

        public final Context updateDisplayConfiguration(Context context, boolean z, boolean z2) {
            int initialDisplayDensity;
            Resources resources;
            DisplayMetrics displayMetrics;
            if (context == null) {
                KgdLogUtil.w(KeyguardUtils.TAG, "updateDisplayConfiguration the context is null");
                return context;
            }
            if (KeyguardUtils.sInitialDisplayDensity <= 0 || !isSimpleMode(context) || z) {
                initialDisplayDensity = getInitialDisplayDensity();
                KeyguardUtils.sInitialDisplayDensity = initialDisplayDensity;
            } else {
                initialDisplayDensity = (int) (getInitialDisplayDensity() * 1.25f);
                OplusLockIconView$$ExternalSyntheticOutline0.m(initialDisplayDensity, "[SimpleMode] isSimpleMode - update density to ", KeyguardUtils.TAG);
            }
            Configuration configuration = new Configuration();
            configuration.setTo(context.getResources().getConfiguration());
            configuration.densityDpi = initialDisplayDensity;
            Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
            if (contextCreateConfigurationContext != null && (resources = contextCreateConfigurationContext.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                displayMetrics.densityDpi = initialDisplayDensity;
            }
            if (z2) {
                boolean zIsWallpaperBrightColor = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockScreenWallpaperController().isWallpaperBrightColor();
                if (contextCreateConfigurationContext != null) {
                    contextCreateConfigurationContext.setTheme(zIsWallpaperBrightColor ? R.style.Theme_SystemUI_LightWallpaper : R.style.Theme_SystemUI);
                }
            }
            return contextCreateConfigurationContext;
        }

        public final void updateScreenWH(Context context) {
            int i;
            int i2;
            int realScreenWidth = getRealScreenWidth();
            int realScreenHeight = getRealScreenHeight();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display != null) {
                display.getRealMetrics(displayMetrics);
                i2 = displayMetrics.widthPixels;
                i = displayMetrics.heightPixels;
            } else {
                i = 0;
                i2 = 0;
            }
            if (i2 <= 0 || i <= 0) {
                DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                i2 = displayMetrics2.widthPixels;
                i = displayMetrics2.heightPixels;
            }
            if (i2 <= 0 || i <= 0) {
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("updateScreenWH invalid size ", i2, i, SurfaceAnimValueHolder.PROPERTY_X, ", keep ");
                sbM.append(realScreenWidth);
                sbM.append(SurfaceAnimValueHolder.PROPERTY_X);
                sbM.append(realScreenHeight);
                KgdLogUtil.w(KeyguardUtils.TAG, sbM.toString());
                return;
            }
            int iMin = Math.min(i2, i);
            int iMax = Math.max(i2, i);
            KeyguardUtils.realScreenWidth = iMin;
            KeyguardUtils.realScreenHeight = iMax;
            boolean z = (realScreenWidth == iMin && realScreenHeight == iMax) ? false : true;
            StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("updateScreenWH ", realScreenWidth, realScreenHeight, SurfaceAnimValueHolder.PROPERTY_X, " -> ");
            RectList$$ExternalSyntheticOutline0.m(iMin, iMax, SurfaceAnimValueHolder.PROPERTY_X, " changed=", sbM2);
            OplusChargeAnimController$$ExternalSyntheticOutline0.m(KeyguardUtils.TAG, sbM2, z);
        }

        public final void updateWirelessNotificationSp(Context context) {
            setIntSpValues(context, KeyguardUtils.KEY_HAS_SHOWED_SHIFT_PROMPT, 1);
        }

        public final boolean xyIsInView(float f, float f2, View view) {
            return view != null && f > ((float) view.getLeft()) && f < ((float) view.getRight()) && f2 > ((float) view.getTop()) && f2 < ((float) view.getBottom());
        }

        public final boolean isLightWallpaper(Bitmap bitmap, Rect rect) {
            if (bitmap == null || bitmap.isRecycled() || rect == null) {
                return false;
            }
            return isBitmapLightByRect(bitmap, rect);
        }

        public final Context updateDisplayConfiguration(Context context, boolean z) {
            return updateDisplayConfiguration$default(this, context, z, 4);
        }

        public final Context updateDisplayConfiguration(Context context) {
            return updateDisplayConfiguration$default(this, context, false, 6);
        }

        public final int getInitialDisplayDensity() {
            return getInitialDisplayDensity(false);
        }
    }

    public final void recoverToCustomKeyguardSettings(Context context, String str, String str2) {
        Settings.System.putStringForUser(context.getContentResolver(), OPLUS_CUSTOMIZE_UNLOCK_CHANGE_PKG, str, KeyguardUpdateMonitor.getCurrentUser());
        Settings.System.putStringForUser(context.getContentResolver(), OPLUS_CUSTOMIZE_UNLOCK_CHANGE_CLASS, str2, KeyguardUpdateMonitor.getCurrentUser());
    }
}
