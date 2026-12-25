package com.oplus.keyguard.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import com.oplus.framework.flags.Flags;
import com.oplus.keyguard.CommonConstants;
import com.oplus.keyguard.compat.content.CompatContext;
import com.oplus.keyguard.compat.content.pm.CompatPackageManager;
import com.oplus.keyguard.compat.os.CompatSystemProperties;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FeatureOption {
    private static final String APP_FEATURE_KEYGUARD_STYLE_SWITCH = "com.oplus.wallpapers.keyguard_style_switch";
    private static final String FEATURE_ATTR_MODULE_PKG_NAME = "module_package_name";
    private static final String FEATURE_ATTR_NAME = "name";
    private static final String FEATURE_ATTR_PKG_DEPENDENT_NAME = "package_dependent";
    private static final String FEATURE_COMPACT_WINDOW_MODE = "oplus.software.windowmode.compact";
    private static final String FEATURE_FOLD = "oplus.hardware.type.fold";
    private static final String FEATURE_FOLD_REMAP_DISPLAY_DISABLED = "oplus.software.fold_remap_display_disabled";
    private static final String FEATURE_META_DATA_NAME = "oplus.keyguard.oplus_keyguard_style";
    private static final String FEATURE_REVISE_SQUARE_DISPLAY_ORIENTATION = "oplus.software.revise_square_display_orientation";
    private static final String FEATURE_SUPPORT_STYLE_WIDGET = "com.android.systemui.support_keyguard_widget";
    private static final String FEATURE_TABLET = "oplus.hardware.type.tablet";
    private static final String FEATURE_TAG = "Feature";
    public static final String FOLD_CONFIG_KEY = "config_lidControlsDisplayFold";
    private static final String OPLUS_SYSTEM_FOLDING_MODE = "oplus_system_folding_mode";
    private static final String PKG_SPLIT_REGEX = ",";
    private static final String TAG = "FeatureOption";
    private static volatile Boolean cachedSupportStyleWidget;
    private static PackageManager packageManager;
    public static final FeatureOption INSTANCE = new FeatureOption();
    private static final Lazy MACHINE_ANIMATION_LEVEL$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.keyguard.util.FeatureOption$MACHINE_ANIMATION_LEVEL$2
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i = CompatSystemProperties.getInt("persist.sys.oplus.classic_anim_level", -1);
            if (i == -1) {
                i = CompatSystemProperties.getInt("persist.sys.oplus.anim_level", -1);
            }
            return Integer.valueOf(i);
        }
    });
    private static final Lazy isLowPerformanceMachine$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.keyguard.util.FeatureOption.isLowPerformanceMachine.2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(FeatureOption.getMACHINE_ANIMATION_LEVEL() >= 4);
        }
    });
    private static final Lazy isMiddleOrHighPerformanceMachine$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.keyguard.util.FeatureOption$isMiddleOrHighPerformanceMachine$2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            int machine_animation_level = FeatureOption.getMACHINE_ANIMATION_LEVEL();
            boolean z = false;
            if (1 <= machine_animation_level && machine_animation_level < 3) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
    private static final Lazy isPadDevices$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.keyguard.util.FeatureOption$isPadDevices$2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return FeatureOption$isCompactWindowMode$2$$ExternalSyntheticOutline0.m(FantasyWindowDBConstants.FEATURE_TABLET);
        }
    });
    private static final Lazy isFoldDevice$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.keyguard.util.FeatureOption.isFoldDevice.2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(OplusFeatureConfigManager.getInstance().hasFeature(FeatureOption.FEATURE_FOLD) || OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.revise_square_display_orientation"));
        }
    });
    private static final Lazy isFoldRemapDisabled$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.keyguard.util.FeatureOption$isFoldRemapDisabled$2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return FeatureOption$isCompactWindowMode$2$$ExternalSyntheticOutline0.m("oplus.software.fold_remap_display_disabled");
        }
    });
    private static final Lazy isLargeScreenFolding$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.keyguard.util.FeatureOption$isLargeScreenFolding$2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            FeatureOption featureOption = FeatureOption.INSTANCE;
            featureOption.getClass();
            return Boolean.valueOf(FeatureOption.isFoldDevice() && !FeatureOption.access$isFoldRemapDisabled(featureOption));
        }
    });
    private static final Lazy isCompactWindowMode$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.keyguard.util.FeatureOption$isCompactWindowMode$2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return FeatureOption$isCompactWindowMode$2$$ExternalSyntheticOutline0.m(FantasyWindowDBConstants.FEATURE_COMPACT_WINDOW);
        }
    });
    private static final Lazy IS_VERSION_SOFTWARECONFIDENTIAL$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.keyguard.util.FeatureOption$IS_VERSION_SOFTWARECONFIDENTIAL$2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(Flags.coloros1600ConfidentialOdc());
        }
    });
    private static final Lazy IS_IN_WIDGET_DEBUG_MODE$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.keyguard.util.FeatureOption$IS_IN_WIDGET_DEBUG_MODE$2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(CompatSystemProperties.getBoolean("open_style_widget", false));
        }
    });
    private static final Lazy IS_EXP_REGION$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.keyguard.util.FeatureOption$IS_EXP_REGION$2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(!Intrinsics.areEqual(CompatSystemProperties.get("ro.oplus.image.system_ext.area", "domestic"), "domestic"));
        }
    });
    private static final Lazy IS_ONEPLUS$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.keyguard.util.FeatureOption$IS_ONEPLUS$2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(Intrinsics.areEqual(CompatSystemProperties.get("ro.oplus.image.system_ext.brand", "oppo"), "oneplus"));
        }
    });
    private static final Lazy IS_LIGHT_BASE$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.keyguard.util.FeatureOption$IS_LIGHT_BASE$2
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(Intrinsics.areEqual(CompatSystemProperties.get("ro.oplus.os_type", ""), "light_base") || Intrinsics.areEqual(CompatSystemProperties.get("debug.ro.oplus.os_type", ""), "light_base"));
        }
    });

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FeatureAttr {
        private final Set<String> modulePackageNames;
        private final Set<String> packageDependents;

        public FeatureAttr(Set<String> set, Set<String> set2) {
            this.modulePackageNames = set;
            this.packageDependents = set2;
        }

        public final Set<String> component1() {
            return this.modulePackageNames;
        }

        public final Set<String> component2() {
            return this.packageDependents;
        }

        public final FeatureAttr copy(Set<String> set, Set<String> set2) {
            return new FeatureAttr(set, set2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FeatureAttr)) {
                return false;
            }
            FeatureAttr featureAttr = (FeatureAttr) obj;
            return Intrinsics.areEqual(this.modulePackageNames, featureAttr.modulePackageNames) && Intrinsics.areEqual(this.packageDependents, featureAttr.packageDependents);
        }

        public final Set<String> getModulePackageNames() {
            return this.modulePackageNames;
        }

        public final Set<String> getPackageDependents() {
            return this.packageDependents;
        }

        public final int hashCode() {
            return this.packageDependents.hashCode() + (this.modulePackageNames.hashCode() * 31);
        }

        public String toString() {
            return "FeatureAttr(modulePackageNames=" + this.modulePackageNames + ", packageDependents=" + this.packageDependents + ")";
        }
    }

    public static final boolean access$isFoldRemapDisabled(FeatureOption featureOption) {
        featureOption.getClass();
        return ((Boolean) isFoldRemapDisabled$delegate.getValue()).booleanValue();
    }

    public static final boolean getIS_IN_WIDGET_DEBUG_MODE() {
        return ((Boolean) IS_IN_WIDGET_DEBUG_MODE$delegate.getValue()).booleanValue();
    }

    public static /* synthetic */ void getIS_IN_WIDGET_DEBUG_MODE$annotations() {
    }

    public static final boolean getIS_VERSION_SOFTWARECONFIDENTIAL() {
        return ((Boolean) IS_VERSION_SOFTWARECONFIDENTIAL$delegate.getValue()).booleanValue();
    }

    public static /* synthetic */ void getIS_VERSION_SOFTWARECONFIDENTIAL$annotations() {
    }

    public static final int getMACHINE_ANIMATION_LEVEL() {
        return ((Number) MACHINE_ANIMATION_LEVEL$delegate.getValue()).intValue();
    }

    public static /* synthetic */ void getMACHINE_ANIMATION_LEVEL$annotations() {
    }

    public static final boolean is17KeyguardStyleSwitch(Context context) {
        return AppFeatureProviderUtils.getBoolean(context.getContentResolver(), APP_FEATURE_KEYGUARD_STYLE_SWITCH, false);
    }

    public static final boolean is17NewClockDisable(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "17_new_clock_disable", 0) == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012b A[Catch: all -> 0x00d8, TRY_LEAVE, TryCatch #0 {all -> 0x00d8, blocks: (B:46:0x00ad, B:48:0x00b3, B:70:0x00fe, B:55:0x00c9, B:58:0x00d3, B:61:0x00de, B:64:0x00e8, B:65:0x00ed, B:68:0x00f7, B:71:0x0106, B:74:0x010d, B:76:0x011a, B:82:0x012b, B:80:0x0125), top: B:139:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isFeatureEnable(android.content.Context r17, android.content.pm.ApplicationInfo r18, java.lang.String r19, java.lang.String r20, java.util.Set<java.lang.String> r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.util.FeatureOption.isFeatureEnable(android.content.Context, android.content.pm.ApplicationInfo, java.lang.String, java.lang.String, java.util.Set):boolean");
    }

    public static /* synthetic */ boolean isFeatureEnable$default(Context context, String str, String str2) {
        return isFeatureEnable(context, str, str2, new LinkedHashSet());
    }

    public static boolean isFoldDevice() {
        return ((Boolean) isFoldDevice$delegate.getValue()).booleanValue();
    }

    public static final boolean isLowPerformanceMachine() {
        return ((Boolean) isLowPerformanceMachine$delegate.getValue()).booleanValue();
    }

    public static final boolean isPersonalityClocksEnable(Context context) {
        Object objM10817constructorimpl;
        try {
            PackageManager packageManager2 = packageManager;
            if (packageManager2 == null) {
                packageManager2 = context.getPackageManager();
                if (packageManager2 != null) {
                    packageManager = packageManager2;
                } else {
                    packageManager2 = null;
                }
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf((packageManager2 != null ? packageManager2.getPackageInfo(CommonConstants.PERSONALITY_CLOCKS_PKG_NAME, 0) : null) != null));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Log.e(TAG, "isPersonalityClocksEnable: Failure!", thM10818exceptionOrNullimpl);
        }
        Boolean bool = Boolean.FALSE;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bool;
        }
        return ((Boolean) objM10817constructorimpl).booleanValue();
    }

    public static final boolean isSupportBigClock(Context context) {
        return AppFeatureProviderUtils.getBoolean(context.getContentResolver(), "com.oplus.wallpapers.big_clock_theme", true);
    }

    public static final boolean isSupportDualClock(Context context, String str) {
        return isFeatureEnable$default(context, str, "oplus_keyguard_style_dual_clock");
    }

    public static final boolean isSupportForegroundDrawable(Context context, String str) {
        return isFeatureEnable$default(context, str, "oplus_keyguard_style_foreground_drawable");
    }

    public static final boolean isSupportHdrEffect(Context context, String str) {
        return isFeatureEnable$default(context, str, "oplus_keyguard_style_hdr_effect");
    }

    public static final boolean isSupportKeyguardPictorial(Context context, String str) {
        return isFeatureEnable$default(context, str, "oplus_keyguard_style_keyguard_pictorial");
    }

    public static final boolean isSupportStyleWidget(Context context) {
        boolean zBooleanValue;
        Boolean bool = cachedSupportStyleWidget;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (INSTANCE) {
            try {
                Boolean bool2 = cachedSupportStyleWidget;
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                } else {
                    zBooleanValue = AppFeatureProviderUtils.getBoolean(context.getContentResolver(), FEATURE_SUPPORT_STYLE_WIDGET, true);
                    cachedSupportStyleWidget = Boolean.valueOf(zBooleanValue);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public static final boolean isTextClockDisable(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "text_clock_disable", 0) == 1;
    }

    public static final boolean isTextClockDragDebugEnable(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "text_clock_drag_debug_enable", 0) == 1;
    }

    public static final boolean isTextClockDragDebugOverlayEnable(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "text_clock_drag_debug_overlay_enable", 0) == 1;
    }

    public final boolean getIS_EXP_REGION() {
        return ((Boolean) IS_EXP_REGION$delegate.getValue()).booleanValue();
    }

    public final boolean getIS_LIGHT_BASE() {
        return ((Boolean) IS_LIGHT_BASE$delegate.getValue()).booleanValue();
    }

    public final boolean getIS_ONEPLUS() {
        return ((Boolean) IS_ONEPLUS$delegate.getValue()).booleanValue();
    }

    public final boolean isFoldingModeOpen(Context context) {
        return 1 == Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", 0);
    }

    public static final boolean isSupportBigClock(Context context, String str) {
        return isFeatureEnable$default(context, str, "oplus_keyguard_style_big_clock");
    }

    public static final boolean isFeatureEnable(Context context, String str) {
        Object objM10817constructorimpl;
        List<PackageInfo> installedPackages;
        try {
            PackageManager packageManager2 = packageManager;
            Unit unit = null;
            if (packageManager2 == null) {
                packageManager2 = context.getPackageManager();
                if (packageManager2 != null) {
                    packageManager = packageManager2;
                } else {
                    packageManager2 = null;
                }
            }
            if (packageManager2 != null && (installedPackages = packageManager2.getInstalledPackages(128)) != null) {
                for (PackageInfo packageInfo : installedPackages) {
                    ApplicationInfo applicationInfo = packageInfo != null ? packageInfo.applicationInfo : null;
                    if (isFeatureEnable(context, applicationInfo, str, applicationInfo != null ? applicationInfo.packageName : null, new LinkedHashSet())) {
                        return true;
                    }
                }
                unit = Unit.INSTANCE;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(unit);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl == null) {
            return false;
        }
        Log.e(TAG, "isFeatureEnable: Get installed packages exception", thM10818exceptionOrNullimpl);
        return false;
    }

    public static final boolean isFeatureEnable(Context context, String str, String str2, Set<String> set) {
        Object objM10817constructorimpl;
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "isFeatureEnable: packageName is empty, ignore.");
            return false;
        }
        if (KeyguardStyleUtils.is17NewClock(str) && is17NewClockDisable(context)) {
            Log.w(TAG, "isFeatureEnable: 17 new clock not yet enabled, ignore.");
            return false;
        }
        String str3 = KeyguardStyleUtils.isStyleClockPlugin(str) ? CommonConstants.PERSONALITY_CLOCKS_PKG_NAME : str;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(CompatPackageManager.getApplicationInfoAsUser(context, String.valueOf(str3), 128, CompatContext.getUserId(context)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Log.e(TAG, "isFeatureEnable: Failed get application info for " + ((Object) str3), thM10818exceptionOrNullimpl);
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        return isFeatureEnable(context, (ApplicationInfo) objM10817constructorimpl, str2, str, set);
    }
}
