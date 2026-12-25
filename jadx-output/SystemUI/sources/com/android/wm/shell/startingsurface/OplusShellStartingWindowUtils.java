package com.android.wm.shell.startingsurface;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.OplusBaseConfiguration;
import android.graphics.Color;
import android.os.IBinder;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Slog;
import android.window.OplusStartingWindowExtendedInfo;
import android.window.StartingWindowInfo;
import com.android.internal.graphics.ColorUtils;
import com.google.android.collect.Sets;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickapp.SnapchatApp;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import com.oplus.systemui.keyguard.data.quickaffordance.OplusPhoneQuickAffordanceConfig;
import com.oplus.transition.ShellContinuousTransitionUtils;
import com.oplus.util.OplusTypeCastingHelper;
import java.lang.reflect.Field;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusShellStartingWindowUtils {
    public static final int ANIMATION_LEVEL_HIGH = 1;
    public static final int ANIMATION_LEVEL_LIGHT_HIGH = 3;
    public static final int ANIMATION_LEVEL_LIGHT_MID = 4;
    public static final int ANIMATION_LEVEL_MID = 2;
    public static final int ANIMATION_LEVEL_UNSET = 0;
    private static final float COLOR_SALT = 50.0f;
    public static final boolean DEBUG_ADAPTIVE_SMOOTH_ANIM_PROP;
    public static final boolean DEBUG_LIGHT_OS_SMOOTH_ANIM_PROP;
    private static final boolean DEBUG_PANIC;
    public static final boolean ENABLE_ADAPTIVE_SMOOTH_ANIM_TRANSITION;
    public static final boolean ENABLE_LIGHT_OS_SMOOTH_ANIM_TRANSITION;
    public static final boolean HIGH_PERFORMANCE_ANIM_LEVEL;
    public static final boolean LIGHT_OS_ANIM_LEVEL;
    public static final boolean LIGHT_OS_ANIM_LEVEL_MID;
    public static final String OPLUS_ANIMATION_LEVEL_PROP = "persist.sys.oplus.anim_level";
    private static final Set<String> PRIV_APPS;
    private static final boolean PROTO_LOG_ABNORMAL = true;
    private static final Set<String> SYSTEM_APPS;
    public static final int S_ANIMATION_LEVEL;
    private static final String TAG = "OplusShellStartingWindowManager";
    private static final ConcurrentHashMap<String, Field> sFieldCache = new ConcurrentHashMap<>();
    public static final boolean DISABLE_OPLUS_STARTING_WINDOW = SystemProperties.getBoolean("persist.debug.shell_starting_window.disable_oplus", false);

    static {
        int i = SystemProperties.getInt("persist.sys.oplus.anim_level", 0);
        S_ANIMATION_LEVEL = i;
        boolean z = SystemProperties.getBoolean("persist.wm.debug.light_os_smooth_anim", false);
        DEBUG_ADAPTIVE_SMOOTH_ANIM_PROP = z;
        boolean z2 = z || OplusFeatureConfigManager.getInstance().hasFeature(ShellContinuousTransitionUtils.OPLUS_FEATURE_ADAPTIVE_SMOOTH_ANIM);
        ENABLE_ADAPTIVE_SMOOTH_ANIM_TRANSITION = z2;
        HIGH_PERFORMANCE_ANIM_LEVEL = z2 && (i == 1 || i == 2);
        LIGHT_OS_ANIM_LEVEL = z2 && (i == 3 || i == 4);
        LIGHT_OS_ANIM_LEVEL_MID = z2 && i == 4;
        boolean z3 = SystemProperties.getBoolean("persist.wm.debug.light_os_smooth_anim", false);
        DEBUG_LIGHT_OS_SMOOTH_ANIM_PROP = z3;
        ENABLE_LIGHT_OS_SMOOTH_ANIM_TRANSITION = z3 || OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.light_os_smooth_anim");
        DEBUG_PANIC = SystemProperties.getBoolean("persist.sys.assert.panic", false) || SystemProperties.getBoolean("persist.sys.alwayson.enable", false);
        SYSTEM_APPS = Sets.newHashSet(new String[]{"com.android.launcher", "com.android.systemui", "com.android.incallui", FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS, "com.android.settings.intelligence", "com.android.browser", OplusKeyguardSimInputViewController.PHONE_PKGNAME, OplusWallpaperAnimControllerImpl.LIVEPICKER_PKG_NAME, "com.android.calculator2", "com.android.calendar", OplusPhoneQuickAffordanceConfig.PKG_PHONE, "com.android.mms", "com.android.stk", "com.android.packageinstaller", "com.android.permissioncontroller", "com.finshell.wallet", "com.redteamobile.roaming", "com.android.nfc", "com.market.heydemo", "com.android.fmradio", "com.nearme.gamecenter"});
        PRIV_APPS = Sets.newHashSet(new String[]{"com.amazon.mShop.android.shopping", "com.minsvyaz.applist", "com.jakarta.baca.lite", "com.epi", "com.bstar.intl", "com.booking", "com.byjus.thelearningapp", "com.eterno", "com.facebook.katana", "com.flipkart.android", "world.social.group.video.share", "com.eterno.shortvideos", "com.msd.JTClient", "com.kwai.kuaishou.video.live", "com.kwai.video", "com.lazada.android", "com.linkedin.android", "com.igg.android.lordsmobile", "in.mohalla.video", "com.phonepe.app", "com.cardfeed.video_public", "in.mohalla.sharechat", "com.shopee.id", "com.shopee.my", "com.shopee.ph", "com.shopee.sg", "com.shopee.th", "com.shopee.vn", "com.kwai.bulldog", SnapchatApp.PACKAGE_NAME_SNAPCHAT, "com.spotify.music", "com.ss.android.ugc.trill", "com.zhiliaoapp.musically", "com.truecaller", "com.twitter.android", "com.xb.topnews", "ru.yandex.searchplugin", "com.yandex.browser", "com.zing.zalo", "com.zing.mp3", "in.amazon.mShop.android.shopping", "com.netflix.mediaclient"});
    }

    public static void enableShellProtoLog(String... strArr) {
    }

    public static void formatLogD(String str, Object... objArr) {
        if (str == null) {
            return;
        }
        try {
            Slog.d(TAG, String.format(str, objArr));
        } catch (Exception e) {
            Slog.w(TAG, "format error.", e);
        }
    }

    public static void formatLogDIfNeeded(String str, Object... objArr) {
        if (DEBUG_PANIC) {
            formatLogD(str, objArr);
        }
    }

    public static IBinder getAppToken(StartingWindowInfo startingWindowInfo) {
        OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo = (OplusStartingWindowExtendedInfo) typeCasting(OplusStartingWindowExtendedInfo.class, startingWindowInfo.mExt.getExtendedInfo());
        if (oplusStartingWindowExtendedInfo != null) {
            return oplusStartingWindowExtendedInfo.getAppToken();
        }
        return null;
    }

    public static <T> T getSuperField(Object obj, String str, String str2) throws NoSuchFieldException {
        if (obj == null || str == null || str2 == null) {
            logD("getSuperField: invalid params");
            return null;
        }
        try {
            String str3 = str2 + "#" + str;
            ConcurrentHashMap<String, Field> concurrentHashMap = sFieldCache;
            Field declaredField = concurrentHashMap.get(str3);
            if (declaredField == null) {
                declaredField = Class.forName(str2).getDeclaredField(str);
                declaredField.setAccessible(true);
                concurrentHashMap.put(str3, declaredField);
            }
            return (T) declaredField.get(obj);
        } catch (Exception e) {
            logD("getSuperField: failed " + e);
            e.printStackTrace();
            return null;
        }
    }

    public static boolean isForceNightMode(StartingWindowInfo startingWindowInfo) {
        OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo;
        if (startingWindowInfo == null || (oplusStartingWindowExtendedInfo = (OplusStartingWindowExtendedInfo) typeCasting(OplusStartingWindowExtendedInfo.class, startingWindowInfo.mExt.getExtendedInfo())) == null) {
            return false;
        }
        return oplusStartingWindowExtendedInfo.isForceNightMode();
    }

    public static boolean isNightMode(StartingWindowInfo startingWindowInfo) {
        if (startingWindowInfo == null) {
            return false;
        }
        boolean zIsNightModeActive = startingWindowInfo.taskInfo.getConfiguration().isNightModeActive();
        OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo = (OplusStartingWindowExtendedInfo) typeCasting(OplusStartingWindowExtendedInfo.class, startingWindowInfo.mExt.getExtendedInfo());
        return oplusStartingWindowExtendedInfo == null ? zIsNightModeActive : zIsNightModeActive ? (oplusStartingWindowExtendedInfo.isForceLightMode() || oplusStartingWindowExtendedInfo.isNotSupportNightMode()) ? false : true : oplusStartingWindowExtendedInfo.isForceNightMode();
    }

    public static boolean isNotSupportNightMode(StartingWindowInfo startingWindowInfo) {
        OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo;
        if (startingWindowInfo == null || (oplusStartingWindowExtendedInfo = (OplusStartingWindowExtendedInfo) typeCasting(OplusStartingWindowExtendedInfo.class, startingWindowInfo.mExt.getExtendedInfo())) == null) {
            return false;
        }
        return oplusStartingWindowExtendedInfo.isNotSupportNightMode();
    }

    private static boolean isPresetApp(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return SYSTEM_APPS.contains(str) || PRIV_APPS.contains(str);
    }

    public static void logD(String str) {
        Slog.d(TAG, str);
    }

    public static void logDIfNeeded(String str) {
        if (DEBUG_PANIC) {
            logD(str);
        }
    }

    public static int makeColorBackground(int i, float f) {
        double[] dArr = new double[3];
        ColorUtils.colorToLAB(i, dArr);
        double d = dArr[0];
        double d2 = 100.0d - d;
        if (d2 >= d) {
            return i;
        }
        if (f != -1.0f) {
            d2 = ((d2 / 50.0d) * (50.0f - f)) + f;
        }
        double d3 = d2;
        dArr[0] = d3;
        int iLABToColor = ColorUtils.LABToColor(d3, dArr[1], dArr[2]);
        return Color.argb(Color.alpha(i), Color.red(iLABToColor), Color.green(iLABToColor), Color.blue(iLABToColor));
    }

    public static int makeDark(Context context, int i) {
        OplusBaseConfiguration oplusBaseConfiguration = (OplusBaseConfiguration) OplusTypeCastingHelper.typeCasting(OplusBaseConfiguration.class, context.getResources().getConfiguration());
        return makeColorBackground(i, oplusBaseConfiguration != null ? oplusBaseConfiguration.getOplusExtraConfiguration().mDarkModeBackgroundMaxL : 0.0f);
    }

    public static boolean needKeepStyleWithLauncherIcon(ActivityInfo activityInfo, boolean z, boolean z2, boolean z3) {
        String str = activityInfo.applicationInfo.packageName;
        if (DEBUG_PANIC) {
            Slog.d(TAG, "needKeepStyleWithLauncherIcon " + str + ", isForceBigIcon = " + z3);
        }
        return !z2 && z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T typeCasting(Class<T> cls, Object obj) {
        if (cls.isInstance(obj)) {
            return obj;
        }
        return null;
    }

    public static void logD(String str, Throwable th) {
        Slog.d(TAG, str, th);
    }
}
