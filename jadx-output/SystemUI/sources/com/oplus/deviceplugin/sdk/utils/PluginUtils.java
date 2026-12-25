package com.oplus.deviceplugin.sdk.utils;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.OplusWindowManager;
import android.view.View;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.log.table.TableChange;
import com.coui.appcompat.animation.touchanimation.COUIViewTouchAnimator;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.deviceplugin.sdk.constants.a;
import com.oplus.deviceplugin.sdk.entity.BaseResponse;
import com.oplus.deviceplugin.sdk.entity.CustomConfig;
import com.oplus.deviceplugin.sdk.entity.SmoothRoundCorner;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepRestoreTileConfig;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplus.wrapper.app.StatusBarManager;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PluginUtils {
    private static final String META_SUPPORT_MYDEVICES_PRESS_SCALE = "support_mydevices_press_scale";
    private static final String STATUS_BAR_SERVICE = "statusbar";
    private static final String TAG = "PluginUtils";
    private static Boolean supportMyDevicesPressScaleCache;
    public static final PluginUtils INSTANCE = new PluginUtils();
    private static final Lazy isTablet$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.deviceplugin.sdk.utils.PluginUtils.isTablet.2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(PluginUtils.hasFeature(FantasyWindowDBConstants.FEATURE_TABLET));
        }
    });
    private static final Lazy isMediumFold$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.deviceplugin.sdk.utils.PluginUtils.isMediumFold.2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(PluginUtils.hasFeature("oplus.hardware.type.fold") && !PluginUtils.hasFeature("oplus.software.fold_remap_display_disabled"));
        }
    });
    private static final Lazy isSmallPhone$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.deviceplugin.sdk.utils.PluginUtils$isSmallPhone$2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            PluginUtils.INSTANCE.getClass();
            return Boolean.valueOf((PluginUtils.isTablet() || PluginUtils.isMediumFold()) ? false : true);
        }
    });
    private static final Lazy ivyModels$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.deviceplugin.sdk.utils.PluginUtils$ivyModels$2
        @Override // kotlin.jvm.functions.Function0
        public final ArrayList<String> invoke() {
            return CollectionsKt__CollectionsKt.arrayListOf("OPD2515", "OPD2517", "OPD2518");
        }
    });

    public static final Bundle buildDefaultBundle(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("plugin_version", i);
        bundle.putString("host", "4");
        return bundle;
    }

    public static final <T> Bundle buildIpcResBundle(int i, String str, T t) {
        BaseResponse baseResponse = new BaseResponse(i, str, t);
        Bundle bundle = new Bundle();
        String json = toJson(baseResponse);
        if (json == null) {
            json = "";
        }
        bundle.putString("ipcResponse", json);
        return bundle;
    }

    @SuppressLint({"WrongConstant"})
    public static final void collapsePanels(Context context) {
        PluginLog.INSTANCE.i(TAG, "collapsePanels");
        if (Intrinsics.areEqual(context.getPackageName(), "com.android.systemui")) {
            try {
                new StatusBarManager((android.app.StatusBarManager) context.getSystemService("statusbar")).collapsePanels();
            } catch (Exception e) {
                PluginLog.INSTANCE.e(TAG, "collapsePanels error: " + e);
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    public static final Context createCurrentUserContext(Context context) {
        int currentUser;
        if (!Intrinsics.areEqual(context.getPackageName(), "com.android.systemui") || context.getUserId() == (currentUser = ActivityManager.getCurrentUser())) {
            return context;
        }
        Context contextCreatePackageContextAsUser = context.createPackageContextAsUser(context.getPackageName(), 0, UserHandle.of(currentUser));
        PluginLog.INSTANCE.i(TAG, "userContext:" + contextCreatePackageContextAsUser + "; userId:" + contextCreatePackageContextAsUser.getUserId());
        return contextCreatePackageContextAsUser;
    }

    public static final SmoothRoundCorner getClassicSmoothCorner(Resources resources, int i, boolean z) {
        Uri uri = a.a;
        return new SmoothRoundCorner(resources.getDimension((z ? a.b : a.c).get(i, z ? R.dimen.classic_qs_blur_tile_corner_radius_circle : R.dimen.classic_qs_hl_tile_corner_radius_circle)), ((Number) a.d.get(i, Float.valueOf(3.0f))).floatValue());
    }

    public static final CustomConfig getCustomConfig(Resources resources, Configuration configuration) {
        return new CustomConfig(configuration.uiMode & 48, configuration.densityDpi, CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(Locale.getDefault().getLanguage(), "_", Locale.getDefault().getCountry()), resources.getBoolean(R.bool.status_bar_qs_icon_bg_drawable_global_theme));
    }

    private final ArrayList<String> getIvyModels() {
        return (ArrayList) ivyModels$delegate.getValue();
    }

    public static final int getProgressColor(Context context, int i, boolean z) {
        return context.getColor((i > 20 || z) ? R.color.separate_battery_charging : R.color.separate_battery_progress_warning);
    }

    public static final int getSeparateNotificationQsMode(Context context) {
        return "true".equals(safeGetSettingSystemStringForUser(context, "separate_noti_and_qs_enable")) ? 1 : 0;
    }

    public static final SmoothRoundCorner getSeparateSmoothCorner(Resources resources, int i) throws Resources.NotFoundException {
        SparseIntArray sparseIntArray;
        int i2;
        SparseArray sparseArray;
        float f;
        Uri uri = a.a;
        SystemPropertiesUtils systemPropertiesUtils = SystemPropertiesUtils.INSTANCE;
        if (!systemPropertiesUtils.isBrandOnePlus() || systemPropertiesUtils.isRegionDomestic()) {
            sparseIntArray = a.e;
            i2 = R.dimen.separate_card_corner_radius_circle;
        } else {
            sparseIntArray = a.g;
            i2 = R.dimen.oos_separate_card_corner_radius_semicircle;
        }
        float dimension = resources.getDimension(sparseIntArray.get(i, i2));
        if (!systemPropertiesUtils.isBrandOnePlus() || systemPropertiesUtils.isRegionDomestic()) {
            sparseArray = a.f;
            f = 1.0f;
        } else {
            sparseArray = a.h;
            f = 0.0f;
        }
        Object obj = sparseArray.get(i, Float.valueOf(f));
        obj.getClass();
        return new SmoothRoundCorner(dimension, ((Number) obj).floatValue());
    }

    public static final boolean hasFeature(String str) {
        boolean zHasFeature;
        try {
            zHasFeature = OplusFeatureConfigManager.getInstance().hasFeature(str);
        } catch (Exception e) {
            PluginLog.INSTANCE.e(TAG, "hasFeature " + str + " error: " + e);
            zHasFeature = false;
        }
        PluginLog.INSTANCE.d(TAG, str + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + zHasFeature);
        return zHasFeature;
    }

    public static final void initPressFeedback(Context context, View view, float f) {
        if (!isSupportMyDevicesPressScale(context)) {
            initPressFeedback(0, view, view);
            return;
        }
        COUIViewTouchAnimator cOUIViewTouchAnimator = new COUIViewTouchAnimator(context, view);
        cOUIViewTouchAnimator.setPressScaleEnable(true);
        cOUIViewTouchAnimator.setUseEnlargePressSpring(true);
        cOUIViewTouchAnimator.setEnlargeScale(f);
    }

    public static final boolean isAlreadyAutoOpenDevicePanel(Context context) {
        int iSafeGetSettingsSecureIntForUser = safeGetSettingsSecureIntForUser(context, "qs_device_space_first_open", 0);
        PluginLog.INSTANCE.i(TAG, "isAlreadyAutoOpenDevicePanel: " + iSafeGetSettingsSecureIntForUser);
        return iSafeGetSettingsSecureIntForUser == 1;
    }

    public static final boolean isKeyguardLocked(Context context) {
        try {
            return ((KeyguardManager) context.getSystemService(SeparateQSStatisicUtil.VALUE_KEYGUARD)).isKeyguardLocked();
        } catch (Exception e) {
            PluginLog.INSTANCE.e(TAG, "isKeyguardLocked error: " + e.getMessage());
            return false;
        }
    }

    public static final boolean isMaterialBlurEnable(Context context) {
        int iSafeGetSettingSystemIntForUser = safeGetSettingSystemIntForUser(context, "system_material_blur_enable");
        PluginLog.INSTANCE.d(TAG, "isMaterialBlurEnable: " + iSafeGetSettingSystemIntForUser);
        return iSafeGetSettingSystemIntForUser == 1;
    }

    public static boolean isMediumFold() {
        return ((Boolean) isMediumFold$delegate.getValue()).booleanValue();
    }

    public static final boolean isNewDiscoverActionValid(Context context) {
        boolean z = new Intent("com.oplus.linker.action.NEW_SHOW_DEVICE_DISCOVERY").resolveActivity(context.getPackageManager()) != null;
        PluginLog.INSTANCE.i(TAG, "isNewDiscoverActionValid " + z);
        return z;
    }

    public static final boolean isSelectDeviceTypeActionValid(Context context) {
        boolean z = new Intent("com.oplus.mydevices.ACTION_SELECT_DEVICE_TYPE_ACTIVITY").resolveActivity(context.getPackageManager()) != null;
        PluginLog.INSTANCE.i(TAG, "isSelectDeviceTypeActionValid " + z);
        return z;
    }

    public static final boolean isSeparateNotificationQsMode(Context context) {
        String strSafeGetSettingSystemStringForUser = safeGetSettingSystemStringForUser(context, "separate_noti_and_qs_enable");
        PluginLog.INSTANCE.i(TAG, "isSeparateNotificationQsMode: " + strSafeGetSettingSystemStringForUser);
        return Intrinsics.areEqual(strSafeGetSettingSystemStringForUser, "true");
    }

    public static final boolean isSmallPhoneDevice() {
        INSTANCE.getClass();
        return ((Boolean) isSmallPhone$delegate.getValue()).booleanValue();
    }

    public static final boolean isSubscribedClassicDevicePanel(Context context) {
        String strSafeGetSettingSecureStringForUser = safeGetSettingSecureStringForUser(context, "qs_device_space");
        PluginLog.INSTANCE.i(TAG, "isSubscribedClassicDevicePanel: " + strSafeGetSettingSecureStringForUser);
        return Intrinsics.areEqual(strSafeGetSettingSecureStringForUser, "true") || strSafeGetSettingSecureStringForUser.length() == 0;
    }

    public static final boolean isSubscribedSeparateDevicePanel(Context context) {
        String strSafeGetSettingSecureStringForUser = safeGetSettingSecureStringForUser(context, SepRestoreTileConfig.SHOW_SEPARATE_DEVICE_ROOM_KEY);
        PluginLog.INSTANCE.i(TAG, "isSubscribedSeparateDevicePanel: " + strSafeGetSettingSecureStringForUser);
        return Intrinsics.areEqual(strSafeGetSettingSecureStringForUser, "true");
    }

    public static final boolean isSupportMyDevicesPressScale(Context context) {
        Boolean bool = supportMyDevicesPressScaleCache;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = false;
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo("com.android.systemui", 128).metaData;
            if (bundle != null) {
                z = bundle.getBoolean(META_SUPPORT_MYDEVICES_PRESS_SCALE, false);
            }
        } catch (Exception e) {
            PluginLog.INSTANCE.e(TAG, "isSupportMyDevicesPressScale error=" + e.getMessage());
        }
        supportMyDevicesPressScaleCache = Boolean.valueOf(z);
        PluginLog.INSTANCE.i(TAG, "isSupportMyDevicesPressScale=" + z);
        return z;
    }

    public static boolean isTablet() {
        return ((Boolean) isTablet$delegate.getValue()).booleanValue();
    }

    public static final String maskName(String str) {
        if (StringsKt__StringsKt.isBlank(str)) {
            return str;
        }
        try {
            int length = str.length();
            if (1 > length || length >= 3) {
                return ((3 > length || length >= 5) ? (5 > length || length >= 8) ? new Regex("(?<=.{2}).*(?=.{4})") : new Regex("(?<=.{2}).*(?=.{2})") : new Regex("(?<=.).*(?=.)")).replace(str, "*");
            }
            return TableChange.IS_INITIAL_PREFIX;
        } catch (Exception unused) {
            return str;
        }
    }

    public static final String safeGetSettingSecureStringForUser(Context context, String str) {
        Object objM10817constructorimpl;
        try {
            String stringForUser = Settings.Secure.getStringForUser(context.getContentResolver(), str, context.getUserId());
            if (stringForUser == null) {
                stringForUser = "";
            }
            objM10817constructorimpl = Result.m10817constructorimpl(stringForUser);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            PluginLog.INSTANCE.e(TAG, CursorUtil$$ExternalSyntheticOutline0.m("get settings secure key:", str, " error: ", thM10818exceptionOrNullimpl.getMessage()));
        }
        return (String) (objM10817constructorimpl instanceof Result.Failure ? "" : objM10817constructorimpl);
    }

    public static final int safeGetSettingSystemIntForUser(Context context, String str) {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(Integer.valueOf(Settings.System.getIntForUser(context.getContentResolver(), str, context.getUserId())));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            PluginLog.INSTANCE.e(TAG, CursorUtil$$ExternalSyntheticOutline0.m("get settings system key:", str, " error: ", thM10818exceptionOrNullimpl.getMessage()));
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = 0;
        }
        return ((Number) objM10817constructorimpl).intValue();
    }

    public static final String safeGetSettingSystemStringForUser(Context context, String str) {
        Object objM10817constructorimpl;
        try {
            String stringForUser = Settings.System.getStringForUser(context.getContentResolver(), str, context.getUserId());
            if (stringForUser == null) {
                stringForUser = "";
            }
            objM10817constructorimpl = Result.m10817constructorimpl(stringForUser);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            PluginLog.INSTANCE.e(TAG, CursorUtil$$ExternalSyntheticOutline0.m("get settings system key:", str, " error: ", thM10818exceptionOrNullimpl.getMessage()));
        }
        return (String) (objM10817constructorimpl instanceof Result.Failure ? "" : objM10817constructorimpl);
    }

    public static final int safeGetSettingsSecureIntForUser(Context context, String str, int i) {
        try {
            return Settings.Secure.getIntForUser(context.getContentResolver(), str, i, context.getUserId());
        } catch (Exception e) {
            PluginLog.INSTANCE.e(TAG, CursorUtil$$ExternalSyntheticOutline0.m("get settings secure key:", str, " error: ", e.getMessage()));
            return i;
        }
    }

    public static final int safeGetSettingsSystemIntForUser(Context context, String str, int i) {
        try {
            return Settings.System.getIntForUser(context.getContentResolver(), str, i, context.getUserId());
        } catch (Exception e) {
            PluginLog.INSTANCE.e(TAG, CursorUtil$$ExternalSyntheticOutline0.m("get settings system key:", str, " error: ", e.getMessage()));
            return i;
        }
    }

    public static final void safePutSettingsSecureIntForUser(Context context, String str, int i) {
        try {
            Settings.Secure.putIntForUser(context.getContentResolver(), str, i, context.getUserId());
        } catch (Exception e) {
            PluginLog.INSTANCE.e(TAG, CursorUtil$$ExternalSyntheticOutline0.m("put settings secure key:", str, " error: ", e.getMessage()));
        }
    }

    public static final void safePutSettingsSecureStringForUser(Context context, String str, String str2) {
        try {
            Settings.Secure.putStringForUser(context.getContentResolver(), str, str2, context.getUserId());
        } catch (Exception e) {
            PluginLog.INSTANCE.e(TAG, CursorUtil$$ExternalSyntheticOutline0.m("put settings secure key:", str, " error: ", e.getMessage()));
        }
    }

    @SuppressLint({"MissingPermission"})
    public static final boolean startActivitySafe(Context context, Intent intent) {
        try {
            if (Intrinsics.areEqual(context.getPackageName(), "com.android.systemui")) {
                context.startActivityAsUser(intent, UserHandle.CURRENT);
                return true;
            }
            context.startActivity(intent);
            return true;
        } catch (Exception e) {
            PluginLog.INSTANCE.e(TAG, "startActivitySafe failed -> " + e);
            return false;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static final boolean startActivitySafeDelay(Context context, Intent intent, long j) {
        try {
            Handler handler = new Handler(Looper.getMainLooper());
            PluginUtils$$ExternalSyntheticLambda1 pluginUtils$$ExternalSyntheticLambda1 = new PluginUtils$$ExternalSyntheticLambda1();
            pluginUtils$$ExternalSyntheticLambda1.f$0 = context;
            pluginUtils$$ExternalSyntheticLambda1.f$1 = intent;
            VarHandle.storeStoreFence();
            handler.postDelayed(pluginUtils$$ExternalSyntheticLambda1, j);
            return true;
        } catch (Exception e) {
            PluginLog.INSTANCE.e(TAG, "startActivitySafe failed -> " + e);
            return false;
        }
    }

    public static final <T> String toJson(T t) {
        if (t == null) {
            return null;
        }
        try {
            return new Gson().toJson(t);
        } catch (JsonIOException e) {
            PluginLog.INSTANCE.d(TAG, "to json error! " + e.getMessage());
            return null;
        } catch (Exception e2) {
            PluginLog.INSTANCE.e(TAG, "toJson failed -> " + e2);
            return null;
        }
    }

    public static final void unlockSecurityOrCollapsePanels(Context context) {
        if (!((KeyguardManager) context.getSystemService(SeparateQSStatisicUtil.VALUE_KEYGUARD)).isKeyguardLocked()) {
            collapsePanels(context);
            return;
        }
        PluginLog.INSTANCE.i(TAG, "unlockSecurity");
        try {
            new OplusWindowManager().requestKeyguard("unlockOrShowSecurity");
        } catch (Exception e) {
            PluginLog.INSTANCE.e(TAG, "unlockSecurity error:" + e.getMessage());
        }
    }

    public static final boolean unlockSecurityOrCollapsePanelsBeforeStartActivity(Context context, Intent intent) {
        unlockSecurityOrCollapsePanels(context);
        return (isMaterialBlurEnable(context) && PlatformUtils.isHeightGaussianLevel()) ? startActivitySafeDelay(context, intent, 300L) : startActivitySafe(context, intent);
    }

    /* renamed from: getIvyModels, reason: collision with other method in class */
    public static final List<String> m9947getIvyModels() {
        return INSTANCE.getIvyModels();
    }

    public static final void initPressFeedback(Context context, View view) {
        initPressFeedback(context, view, 1.1f);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public static final void initPressFeedback(int i, View view, View view2) {
        COUIPressFeedbackHelper cOUIPressFeedbackHelper = new COUIPressFeedbackHelper(view, 0);
        PluginUtils$$ExternalSyntheticLambda0 pluginUtils$$ExternalSyntheticLambda0 = new PluginUtils$$ExternalSyntheticLambda0();
        pluginUtils$$ExternalSyntheticLambda0.f$0 = cOUIPressFeedbackHelper;
        VarHandle.storeStoreFence();
        view2.setOnTouchListener(pluginUtils$$ExternalSyntheticLambda0);
    }
}
