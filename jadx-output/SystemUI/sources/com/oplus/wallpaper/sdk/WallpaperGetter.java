package com.oplus.wallpaper.sdk;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Environment;
import android.os.OplusBaseEnvironment;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Xml;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.oplus.content.OplusFeatureConfigManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class WallpaperGetter {
    private static final String BASE_PRODUCT_DEFAULT_DIR = "/decouping_wallpaper/default/";
    private static final String BASE_WALLPAPER_DEFAULT_DIR = "/decouping_wallpaper/";
    private static final String CUSTOM_LOCK_WALLPAPER_NAME = "default_wallpaper_lock";
    private static final int CUSTOM_THEME_FLAG = 256;
    private static final String CUSTOM_WALLPAPER_NAME = "default_wallpaper";
    private static final String DEFAULT_LOCK_WALLPAPER_NAME = "default_wallpaper_lock";
    private static final int DEFAULT_WALLPAPER_FILE_NAME_LENGTH = 2;
    private static final String DEFAULT_WALLPAPER_NAME = "default_wallpaper";
    private static final String METHOD_GET_COTA_DIR_R = "getOplusCotaDirectory";
    private static final String METHOD_GET_CUSTOM_DIR_R = "getOplusCustomDirectory";
    private static final String METHOD_GET_PRODUCT_DIR_R = "getOplusProductDirectory";
    private static final String METHOD_GET_VERSION_DIR_R = "getOplusVersionDirectory";
    private static final String OPERATOR = "operator";
    private static final String PHONE_COLOR_MAPS_DYNAMIC_FILE_NAME = "phone_color_dynamic_default_theme_maps";
    private static final String PHONE_COLOR_MAPS_FILE_NAME = "phone_color_default_theme_maps";
    private static final String PHONE_COLOR_MAPS_FILE_SUFFIX = ".xml";
    private static final String PROP_HW_PHONE_COLOR = "ro.hw.phone.color";
    private static final String SUB_DISPLAY_PREFIX = "sub_display_";
    private static final String TAG = "WS.WallpaperGetter";
    private static final String TAG_DEFAULT_WALLPAPER_COMPONENT = "DefaultWallpaperComponent";
    private static final String TAG_PHONE_COLOR = "PhoneColor";
    private static final String WALLPAPER_CUSTOM_FILE_DIR = "/media/wallpaper/default";
    private static final String WALLPAPER_SUFFIX = ".png";
    private static final String XML_ENCODING = "UTF-8";
    private Context mContext;
    private static final String DEFAULT_LOCK_WALLPAPER_NAME_BELOW_OS_11_2 = Utils.decodeBase64("b3Bwb19kZWZhdWx0X3dhbGxwYXBlcl9sb2Nr");
    private static final String DEFAULT_WALLPAPER_NAME_BELOW_OS_11_2 = Utils.decodeBase64("b3Bwb19kZWZhdWx0X3dhbGxwYXBlcg==");
    private static final String DEFAULT_MULTI_SYS_WALLPAPER_NAME_BELOW_OS_11_2 = Utils.decodeBase64("b3Bwb19kZWZhdWx0X211bHRpX3N5c193YWxscGFwZXI=");
    private static final String TAG_DYNAMIC_WALLPAPER_PACKAGE_NAME_BELOW_OS_11_2 = Utils.decodeBase64("b3Bwb19kZWZhdWx0X2R5bmFtaWNfd2FsbHBhcGVyX3BhY2thZ2VfbmFtZQ==");
    private static final String TAG_DYNAMIC_WALLPAPER_CLASS_NAME_BELOW_OS_11_2 = Utils.decodeBase64("b3Bwb19kZWZhdWx0X2R5bmFtaWNfd2FsbHBhcGVyX2NsYXNzX25hbWU=");
    private static final String PRODUCT_DIR = getProductDirectory().getAbsolutePath();
    private static final String CUSTOM_DIR = getCustomDirectory().getAbsolutePath();
    private static final String COTA_DIR = getCotaDirectory().getAbsolutePath();
    private static final String CARRIER_DIR = OplusBaseEnvironment.getMyOperatorDirectory().getAbsolutePath();
    private static final String BIGBALL_DIR = Utils.getBigBallDirectoryPath();
    private static WallpaperGetter sWallpaperGetter = null;
    private static Map<String, String> sDefaultFileNameCache = new ArrayMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum WallpaperDisplayType {
        MAIN_DISPLAY,
        SUB_DISPLAY,
        INVALID_DISPLAY
    }

    private WallpaperGetter(Context context) {
        this.mContext = null;
        this.mContext = context.getApplicationContext();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0172 -> B:91:0x018d). Please report as a decompilation issue!!! */
    private String[] findPhoneColorDefaultDynamicWallpaper(String str) throws Throwable {
        Throwable th;
        File file;
        if (TextUtils.isEmpty(str)) {
            Log.d(TAG, "findPhoneColorDefaultDynamicWallpaper: The phoneColorName is empty!");
        }
        int i = 2;
        String[] strArr = new String[2];
        FileInputStream fileInputStream = null;
        try {
            try {
                try {
                    if (Utils.isAboveOS113()) {
                        file = new File(getDefaultWallpaperPath().getAbsolutePath() + "/decouping_wallpaper/default/phone_color_default_theme_maps.xml");
                    } else {
                        file = new File(getDefaultWallpaperPath().getAbsolutePath() + "/decouping_wallpaper/default/phone_color_dynamic_default_theme_maps.xml");
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("findPhoneColorDefaultDynamicWallpaper: Closing inputStream. e = ", TAG, e2);
        }
        if (!file.exists()) {
            Log.e(TAG, "findPhoneColorDefaultDynamicWallpaper: The phone color map file is not exists!");
            return null;
        }
        LogUtils.debugI(TAG, "findPhoneColorDefaultDynamicWallpaper: phoneColorMapFile = " + file + ", phoneColorName = " + str);
        FileInputStream fileInputStream2 = new FileInputStream(file);
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(fileInputStream2, XML_ENCODING);
                int eventType = xmlPullParserNewPullParser.getEventType();
                String str2 = null;
                boolean z = false;
                while (eventType != 1) {
                    if (eventType == i) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (TAG_PHONE_COLOR.equals(name)) {
                            String str3 = new String(xmlPullParserNewPullParser.getAttributeValue(0));
                            if (str.equals(str3)) {
                                str2 = str3;
                            } else {
                                strArr[0] = null;
                                strArr[1] = null;
                                str2 = null;
                            }
                            z = true;
                        } else if (TAG_DEFAULT_WALLPAPER_COMPONENT.equals(name)) {
                            if (str2 != null || !z) {
                                String strNextText = xmlPullParserNewPullParser.nextText();
                                if (!TextUtils.isEmpty(strNextText)) {
                                    try {
                                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(strNextText);
                                        if (componentNameUnflattenFromString == null) {
                                            throw new IllegalStateException("Fail to inflate component str: " + strNextText);
                                        }
                                        strArr[0] = componentNameUnflattenFromString.getPackageName();
                                        strArr[1] = componentNameUnflattenFromString.getClassName();
                                    } catch (Exception e3) {
                                        Log.e(TAG, "findPhoneColorDefaultDynamicWallpaper: e = " + e3);
                                    }
                                }
                            }
                        } else if (str2 != null) {
                            if (TAG_DYNAMIC_WALLPAPER_PACKAGE_NAME_BELOW_OS_11_2.equals(name)) {
                                strArr[0] = xmlPullParserNewPullParser.nextText();
                            } else if (TAG_DYNAMIC_WALLPAPER_CLASS_NAME_BELOW_OS_11_2.equals(name)) {
                                strArr[1] = xmlPullParserNewPullParser.nextText();
                            }
                        }
                    } else if (eventType == 3) {
                        if (TAG_PHONE_COLOR.equals(xmlPullParserNewPullParser.getName())) {
                            z = false;
                        }
                    }
                    if (!TextUtils.isEmpty(strArr[0]) && !TextUtils.isEmpty(strArr[1])) {
                        break;
                    }
                    eventType = xmlPullParserNewPullParser.next();
                    i = 2;
                }
                fileInputStream2.close();
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = fileInputStream2;
                if (fileInputStream == null) {
                    throw th;
                }
                try {
                    fileInputStream.close();
                    throw th;
                } catch (Exception e4) {
                    PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("findPhoneColorDefaultDynamicWallpaper: Closing inputStream. e = ", TAG, e4);
                    throw th;
                }
            }
        } catch (Exception e5) {
            e = e5;
            fileInputStream = fileInputStream2;
            Log.e(TAG, "findPhoneColorDefaultDynamicWallpaper: e = " + e);
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            Log.i(TAG, "findPhoneColorDefaultDynamicWallpaper: defaultTheme = " + strArr[1]);
            return strArr;
        }
        Log.i(TAG, "findPhoneColorDefaultDynamicWallpaper: defaultTheme = " + strArr[1]);
        return strArr;
    }

    private String getCarrierOrBigballFileName(Context context, int i, String str) {
        if (!Utils.isAboveOS121()) {
            return null;
        }
        Fragment$5$$ExternalSyntheticOutline0.m("pathDir = ", str, TAG);
        String strM = i == 2 ? Bundler$$ExternalSyntheticOutline0.m(str, "/decouping_wallpaper/default/default_wallpaper_lock.png") : Bundler$$ExternalSyntheticOutline0.m(str, "/decouping_wallpaper/default/default_wallpaper.png");
        File file = new File(strM);
        Log.d(TAG, "getCarrierOrBigballFileName fileName = ".concat(strM));
        if (file.exists()) {
            return strM;
        }
        Log.d(TAG, "getCarrierOrBigballFileName not exist ");
        return null;
    }

    private Drawable getComponentDrawable(Context context, String str, String str2) {
        WallpaperInfo wallpaperInfo;
        String packageName;
        String serviceName;
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.service.wallpaper.WallpaperService");
        intent.setPackage(str);
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 128);
        int size = listQueryIntentServices == null ? 0 : listQueryIntentServices.size();
        for (int i = 0; i < size; i++) {
            ResolveInfo resolveInfo = listQueryIntentServices.get(i);
            ServiceInfo serviceInfo = resolveInfo.serviceInfo;
            try {
                wallpaperInfo = new WallpaperInfo(context, resolveInfo);
                packageName = wallpaperInfo.getPackageName();
                serviceName = wallpaperInfo.getServiceName();
                LogUtils.debugI(TAG, "getComponentDrawable: infoPackageName = " + packageName + " , infoClassName = " + serviceName);
            } catch (IOException e) {
                Log.w(TAG, "findLiveWallpapers Skipping wallpaper " + serviceInfo, e);
            } catch (XmlPullParserException e2) {
                Log.w(TAG, "findLiveWallpapers Skipping wallpaper " + serviceInfo, e2);
            }
            if (str.equals(packageName) && str2.equals(serviceName)) {
                return wallpaperInfo.loadThumbnail(packageManager);
            }
        }
        return null;
    }

    private static File getCotaDirectory() {
        return invokeEnvironmentGetMethod(METHOD_GET_COTA_DIR_R);
    }

    private static String getCotaFileName(Context context, int i) {
        File file = new File(DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), COTA_DIR, WALLPAPER_CUSTOM_FILE_DIR));
        if (i == 2) {
            File file2 = new File(file, "default_wallpaper_lock.png");
            if (file2.exists()) {
                Log.d(TAG, "getCotaFileName cotaWallpaperLock exist");
                return file2.getAbsolutePath();
            }
            Log.d(TAG, "getCotaFileName cotaWallpaperLock not exist");
            return null;
        }
        File file3 = new File(file, "default_wallpaper.png");
        if (file3.exists()) {
            Log.d(TAG, "getCotaFileName cotaWallpaperSystem exist");
            return file3.getAbsolutePath();
        }
        Log.d(TAG, "getCotaFileName cotaWallpaperSystem not exist ");
        return null;
    }

    private static File getCustomDirectory() {
        return invokeEnvironmentGetMethod(METHOD_GET_CUSTOM_DIR_R);
    }

    private static String getCustomFileName(Context context, int i) {
        File file = new File(DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), CUSTOM_DIR, WALLPAPER_CUSTOM_FILE_DIR));
        if (i == 2) {
            File file2 = new File(file, "default_wallpaper_lock.png");
            if (file2.exists()) {
                Log.d(TAG, "getCustomFileName customWallpaperLock exist");
                return file2.getAbsolutePath();
            }
            Log.d(TAG, "getCustomFileName customWallpaperLock not exist");
            return null;
        }
        File file3 = new File(file, "default_wallpaper.png");
        if (file3.exists()) {
            Log.d(TAG, "getCustomFileName customWallpaperSystem exist");
            return file3.getAbsolutePath();
        }
        Log.d(TAG, "getCustomFileName customWallpaperSystem not exist ");
        return null;
    }

    private Drawable getDefaultDyWallpaperByComponentName(Context context, int i) throws Throwable {
        if (context == null) {
            LogUtils.debugE(TAG, "getDefaultDyWallpaperByComponentName: context is null ");
            return null;
        }
        if (Utils.isMultiSystem(context)) {
            Log.i(TAG, "getDefaultDyWallpaperByComponentName: isMultiSystemUserId " + context.getUserId());
            return null;
        }
        String[] dynamicColorComponentName = new String[2];
        if (Utils.isAboveOS113()) {
            ComponentName defaultWallpaperComponent = getDefaultWallpaperComponent(context);
            if (defaultWallpaperComponent != null) {
                dynamicColorComponentName[0] = defaultWallpaperComponent.getPackageName();
                dynamicColorComponentName[1] = defaultWallpaperComponent.getClassName();
            }
        } else {
            dynamicColorComponentName[0] = sDefaultFileNameCache.get(TAG_DYNAMIC_WALLPAPER_PACKAGE_NAME_BELOW_OS_11_2);
            dynamicColorComponentName[1] = sDefaultFileNameCache.get(TAG_DYNAMIC_WALLPAPER_CLASS_NAME_BELOW_OS_11_2);
            if (TextUtils.isEmpty(dynamicColorComponentName[0]) || TextUtils.isEmpty(dynamicColorComponentName[1])) {
                dynamicColorComponentName = getDynamicColorComponentName(context);
            }
        }
        if (dynamicColorComponentName != null && !TextUtils.isEmpty(dynamicColorComponentName[0]) && !TextUtils.isEmpty(dynamicColorComponentName[1])) {
            try {
                return getComponentDrawable(context, dynamicColorComponentName[0], dynamicColorComponentName[1]);
            } catch (Exception e) {
                LogUtils.debugE(TAG, "getDefaultDyWallpaperByComponentName: Exception e =  " + e);
            }
        }
        return null;
    }

    private Drawable getDefaultWallpaper(Context context, int i) {
        Drawable noColorDefaultWallpaper;
        if (context == null) {
            Log.e(TAG, "getDefaultWallpaper: context is null ");
            return null;
        }
        if (isCurrentCustomTheme(context) && (noColorDefaultWallpaper = getNoColorDefaultWallpaper(context, i)) != null) {
            return noColorDefaultWallpaper;
        }
        if (WallpaperManager.getInstance(context) != null) {
            return WallpaperManager.getInstance(context).getBuiltInDrawable(i);
        }
        Log.e(TAG, "getDefaultWallpaper: WallpaperManager.getInstance is null ");
        return null;
    }

    private File getDefaultWallpaperPath() {
        File versionDirectory = getVersionDirectory();
        StringBuilder sb = new StringBuilder();
        sb.append(versionDirectory.getAbsolutePath());
        sb.append(BASE_WALLPAPER_DEFAULT_DIR);
        return !new File(sb.toString()).exists() ? getProductDirectory() : versionDirectory;
    }

    private String[] getDynamicColorComponentName(Context context) throws Throwable {
        String[] strArrFindPhoneColorDefaultDynamicWallpaper = findPhoneColorDefaultDynamicWallpaper(Utils.getSystemPropties(PROP_HW_PHONE_COLOR));
        if (strArrFindPhoneColorDefaultDynamicWallpaper == null || TextUtils.isEmpty(strArrFindPhoneColorDefaultDynamicWallpaper[0]) || TextUtils.isEmpty(strArrFindPhoneColorDefaultDynamicWallpaper[1])) {
            LogUtils.debugI(TAG, "DynamicWallpaper not exist");
            return null;
        }
        String str = strArrFindPhoneColorDefaultDynamicWallpaper[0];
        String str2 = strArrFindPhoneColorDefaultDynamicWallpaper[1];
        setDefaultFileNameCache(TAG_DYNAMIC_WALLPAPER_PACKAGE_NAME_BELOW_OS_11_2, str);
        setDefaultFileNameCache(TAG_DYNAMIC_WALLPAPER_CLASS_NAME_BELOW_OS_11_2, str2);
        return strArrFindPhoneColorDefaultDynamicWallpaper;
    }

    public static WallpaperGetter getInstance(Context context) {
        if (sWallpaperGetter == null) {
            sWallpaperGetter = new WallpaperGetter(context);
        }
        return sWallpaperGetter;
    }

    private static Drawable getNoColorDefaultWallpaper(Context context, int i) {
        File file;
        Bitmap bitmapDecodeFile;
        if (context == null) {
            Log.e(TAG, "getNoColorDefaultWallpaper: context is null");
            return null;
        }
        if (i == 1 && Utils.isMultiSystem(context)) {
            Log.i(TAG, "getNoColorDefaultWallpaper: isMultiSystemUserId " + context.getUserId());
            file = new File(getProductDirectory().getAbsolutePath() + "/decouping_wallpaper/default/default_multi_sys_wallpaper.png");
            if (!file.exists()) {
                StringBuilder sb = new StringBuilder();
                sb.append(getProductDirectory().getAbsolutePath());
                sb.append(BASE_PRODUCT_DEFAULT_DIR);
                file = new File(DebugInfo$$ExternalSyntheticOutline0.m(sb, DEFAULT_MULTI_SYS_WALLPAPER_NAME_BELOW_OS_11_2, WALLPAPER_SUFFIX));
            }
        } else {
            file = null;
        }
        if (file == null || !file.exists()) {
            file = new File(getWallpaperFileName(getProductDirectory().getAbsolutePath() + BASE_PRODUCT_DEFAULT_DIR, i == 2 ? "default_wallpaper_lock" : WallpaperSetter.WALLPAPER_DEFAULT));
        }
        if (!file.exists()) {
            String strM = DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), DEFAULT_WALLPAPER_NAME_BELOW_OS_11_2, WALLPAPER_SUFFIX);
            if (i == 2) {
                strM = DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), DEFAULT_LOCK_WALLPAPER_NAME_BELOW_OS_11_2, WALLPAPER_SUFFIX);
            }
            file = new File(getProductDirectory().getAbsolutePath() + BASE_PRODUCT_DEFAULT_DIR + strM);
        }
        if (file.exists()) {
            try {
                bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
            } catch (Exception e) {
                PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("getNoColorDefaultWallpaper: e = ", TAG, e);
                bitmapDecodeFile = null;
            }
            if (bitmapDecodeFile != null) {
                return new BitmapDrawable(context.getResources(), bitmapDecodeFile);
            }
        } else {
            Log.w(TAG, "getNoColorDefaultWallpaper: defaultWallpaperFile is not exist");
        }
        return null;
    }

    private static String getOperatorFileName(Context context, int i) {
        String strM;
        String str = SystemProperties.get("ro.vendor.oplus.operator");
        if (TextUtils.isEmpty(str)) {
            if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.wallpaper_carrier_tim")) {
                str = "tim";
            } else if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.wallpaper_carrier_claro")) {
                str = "claro";
            } else if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.wallpaper_carrier_telcel")) {
                str = "telcel";
            }
            Fragment$5$$ExternalSyntheticOutline0.m("sysOperatorName is ", str, TAG);
        }
        if (TextUtils.isEmpty(str)) {
            Fragment$5$$ExternalSyntheticOutline0.m("getOperatorFileName valid operator  ", str, TAG);
            return null;
        }
        String lowerCase = str.trim().toLowerCase();
        if (i == 2) {
            String str2 = Utils.isAboveOS113() ? "default_wallpaper_lock" : DEFAULT_LOCK_WALLPAPER_NAME_BELOW_OS_11_2;
            StringBuilder sb = new StringBuilder();
            ConstraintWidget$$ExternalSyntheticOutline0.m(sb, PRODUCT_DIR, BASE_PRODUCT_DEFAULT_DIR, str2, "_operator_");
            strM = DebugInfo$$ExternalSyntheticOutline0.m(sb, lowerCase, WALLPAPER_SUFFIX);
        } else {
            String str3 = Utils.isAboveOS113() ? WallpaperSetter.WALLPAPER_DEFAULT : DEFAULT_WALLPAPER_NAME_BELOW_OS_11_2;
            StringBuilder sb2 = new StringBuilder();
            ConstraintWidget$$ExternalSyntheticOutline0.m(sb2, PRODUCT_DIR, BASE_PRODUCT_DEFAULT_DIR, str3, "_operator_");
            strM = DebugInfo$$ExternalSyntheticOutline0.m(sb2, lowerCase, WALLPAPER_SUFFIX);
        }
        File file = new File(strM);
        Log.d(TAG, "getOperatorFileName operator fileName = ".concat(strM));
        if (file.exists()) {
            return strM;
        }
        Log.d(TAG, "getOperatorFileName operator not exist ");
        return null;
    }

    private static File getProductDirectory() {
        return invokeEnvironmentGetMethod(METHOD_GET_PRODUCT_DIR_R);
    }

    private static File getVersionDirectory() {
        return invokeEnvironmentGetMethod(METHOD_GET_VERSION_DIR_R);
    }

    private static String getWallpaperFileName(String str, String str2) {
        File[] fileArrListFiles;
        String name;
        String[] strArrSplit;
        String strM = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str, str2, WALLPAPER_SUFFIX);
        if (new File(strM).exists()) {
            Log.d(TAG, "getWallpaperFileName, png wallpaper has exists");
            return strM;
        }
        File file = new File(str);
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (!file2.isDirectory() && (strArrSplit = (name = file2.getName()).split("\\.")) != null && strArrSplit.length == 2 && str2.equals(strArrSplit[0])) {
                    Log.d(TAG, "getWallpaperFileName: " + str + name);
                    return str + name;
                }
            }
        }
        return strM;
    }

    private static File invokeEnvironmentGetMethod(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class[] clsArr = new Class[0];
            Method method = Environment.class.getMethod(str, null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            if (objInvoke instanceof File) {
                return (File) objInvoke;
            }
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("invokeEnvironmentGetMethod: e = ", TAG, e);
        }
        return null;
    }

    private static boolean isAboveR() {
        return true;
    }

    private static boolean isCurrentCustomTheme(Context context) {
        String str;
        if (context == null || context.getUserId() <= 0) {
            str = "persist.sys.themeflag";
        } else {
            str = "persist.sys.themeflag." + context.getUserId();
        }
        long j = SystemProperties.getLong(str, 0L);
        Log.i(TAG, "isCurrentCustomTheme. themeFlag = " + j);
        return (j & 256) != 0;
    }

    private synchronized void setDefaultFileNameCache(String str, String str2) {
        sDefaultFileNameCache.put(str, str2);
    }

    public Drawable getBuiltInDrawable(int i) {
        try {
            String cotaFileName = getCotaFileName(this.mContext, i);
            if (cotaFileName != null) {
                Log.d(TAG, "getDefaultDyWallpaperComponentName: cota wallpaper " + cotaFileName + " exists, ignore DyWallpaper");
                return getDefaultWallpaper(this.mContext, i);
            }
            String carrierOrBigballFileName = getCarrierOrBigballFileName(this.mContext, i, CARRIER_DIR);
            if (carrierOrBigballFileName != null) {
                Log.d(TAG, "getDefaultDyWallpaperComponentName: carrier wallpaper " + carrierOrBigballFileName + " exists, ignore DyWallpaper");
                return getDefaultWallpaper(this.mContext, i);
            }
            String carrierOrBigballFileName2 = getCarrierOrBigballFileName(this.mContext, i, BIGBALL_DIR);
            if (carrierOrBigballFileName2 != null) {
                Log.d(TAG, "getDefaultDyWallpaperComponentName: bigball wallpaper " + carrierOrBigballFileName2 + " exists, ignore DyWallpaper");
                return getDefaultWallpaper(this.mContext, i);
            }
            String operatorFileName = getOperatorFileName(this.mContext, i);
            if (operatorFileName == null) {
                Drawable defaultDyWallpaperByComponentName = getDefaultDyWallpaperByComponentName(this.mContext, i);
                return defaultDyWallpaperByComponentName == null ? getDefaultWallpaper(this.mContext, i) : defaultDyWallpaperByComponentName;
            }
            Log.d(TAG, "getDefaultDyWallpaperComponentName: operator wallpaper " + operatorFileName + " exists, ignore DyWallpaper");
            return getDefaultWallpaper(this.mContext, i);
        } catch (Throwable th) {
            Log.e(TAG, "getDefaultDyWallpaperByComponentName: error " + th);
            return null;
        }
    }

    public ComponentName getDefaultWallpaperComponent(Context context) throws Throwable {
        try {
            Class<?> cls = Class.forName("android.app.OplusWallpaperManagerHelper");
            Method declaredMethod = cls.getDeclaredMethod("getDefaultWallpaperComponent", Context.class);
            if (declaredMethod != null) {
                return (ComponentName) declaredMethod.invoke(cls, context);
            }
            return null;
        } catch (Exception e) {
            LogUtils.debugE(TAG, "getDefaultWallpaperComponent failed. error = " + e.getMessage());
            try {
                String[] dynamicColorComponentName = getDynamicColorComponentName(context);
                if (dynamicColorComponentName == null || TextUtils.isEmpty(dynamicColorComponentName[0]) || TextUtils.isEmpty(dynamicColorComponentName[1])) {
                    return null;
                }
                return new ComponentName(dynamicColorComponentName[0], dynamicColorComponentName[1]);
            } catch (Exception e2) {
                PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("getDefaultWallpaperComponent: e = ", TAG, e2);
                return null;
            }
        }
    }

    public String getPairedWallpaperFile(String str) {
        String strM;
        File file = new File(str);
        if (!file.exists() || file.isDirectory()) {
            LogUtils.debugE(TAG, "getPairedWallpaperFile failed, wallpaperFile: " + str + " is illegal");
            return null;
        }
        String name = file.getName();
        String parent = file.getParent();
        if (parent == null) {
            parent = "";
        }
        if (name.startsWith(SUB_DISPLAY_PREFIX)) {
            StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(parent);
            sbM.append(File.separator);
            sbM.append(name.substring(12));
            strM = sbM.toString();
        } else {
            strM = Fragment$5$$ExternalSyntheticOutline0.m(File.separator, SUB_DISPLAY_PREFIX, name, ChangeList$$ExternalSyntheticOutline0.m(parent));
        }
        if (new File(strM).exists()) {
            LogUtils.debugD(TAG, "getPairedWallpaperFile succeed, wallpaperFile: " + str + " pairedWallpaperFile: " + strM);
            return strM;
        }
        LogUtils.debugE(TAG, "getPairedWallpaperFile failed, wallpaperFile: " + str + " pairedWallpaperFile: " + strM);
        return null;
    }

    public List<String> getSubDisplayWallpaperFiles(boolean z) {
        List<String> wallpaperFiles = getWallpaperFiles();
        if (wallpaperFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < wallpaperFiles.size(); i++) {
            String str = wallpaperFiles.get(i);
            if (str != null) {
                String pairedWallpaperFile = getPairedWallpaperFile(str);
                if (pairedWallpaperFile != null && !pairedWallpaperFile.isEmpty()) {
                    arrayList.add(pairedWallpaperFile);
                } else if (z) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public WallpaperDisplayType getWallpaperDisplayType(String str) {
        File file = new File(str);
        return (!file.exists() || file.isDirectory()) ? WallpaperDisplayType.INVALID_DISPLAY : file.getName().startsWith(SUB_DISPLAY_PREFIX) ? WallpaperDisplayType.SUB_DISPLAY : WallpaperDisplayType.MAIN_DISPLAY;
    }

    public List<String> getWallpaperFiles() {
        try {
            HashMap<String, List<String>> wallpaperResource = WallpaperFileUtils.getWallpaperResource(this.mContext, 0, 0);
            if (wallpaperResource == null) {
                LogUtils.debugW(TAG, "getWallpaperFiles. wallpaperResource null");
                return null;
            }
            List<String> list = wallpaperResource.get("key_wallpaper_file_path");
            LogUtils.debugI(TAG, "getWallpaperFiles. wallpaperFiles = " + list);
            return list;
        } catch (Exception e) {
            LogUtils.debugE(TAG, "getWallpaperFiles: e = " + e);
            return null;
        }
    }

    public int getWallpaperVersion() {
        try {
            HashMap<String, List<String>> wallpaperResource = WallpaperFileUtils.getWallpaperResource(this.mContext, 0, 0);
            if (wallpaperResource == null) {
                LogUtils.debugW(TAG, "getWallpaperVersion. wallpaperResource null");
                return -1;
            }
            List<String> list = wallpaperResource.get("version_code");
            int i = (list == null || list.isEmpty()) ? -1 : Integer.parseInt(list.get(0));
            LogUtils.debugI(TAG, "getWallpaperVersion. wallpaperVersion = " + i);
            return i;
        } catch (Exception e) {
            LogUtils.debugE(TAG, "getWallpaperVersion: e = " + e);
            return -1;
        }
    }

    public boolean hasPairedWallpaper(String str) {
        return getPairedWallpaperFile(str) != null;
    }

    public boolean isDefaultLiveWallpaper() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Class<?> cls = Class.forName("android.app.OplusWallpaperManagerHelper");
            Method declaredMethod = cls.getDeclaredMethod("getDefaultWallpaperComponent", Context.class);
            if (declaredMethod != null) {
                if (declaredMethod.invoke(cls, this.mContext) != null) {
                    return true;
                }
            }
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("isDefaultLiveWallpaper. e = ", TAG, e);
        }
        return getDefaultDyWallpaperByComponentName(this.mContext, 1) != null;
    }

    public Drawable getBuiltInDrawable() {
        return getBuiltInDrawable(1);
    }
}
