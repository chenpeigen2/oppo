package com.oplus.base.ocrscanner.oseesdk.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.SystemProperties;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.oplus.compat.utils.util.VersionUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PkgUtils {
    private static final String FEATURE_SYSTEM = "ro.oplus.image.my_stock.type";
    private static final String PACKAGE_NAME = "com.coloros.ocrscanner";
    private static final String STOCK_EXPORT = "export";
    private static final String STOCK_HIGH_LIGHT = "Light-H";
    private static final String STOCK_LIGHT = "Light";
    private static final String TAG = "PkgUtils";
    private static Boolean isPkgExport;
    private static Boolean isPkgHighLight;
    private static Boolean isPkgLight;
    public static final PkgUtils INSTANCE = new PkgUtils();
    private static final Lazy myStockType$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.base.ocrscanner.oseesdk.utils.PkgUtils$myStockType$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return PkgUtils.getFullMyStockType();
        }
    });

    private PkgUtils() {
    }

    public static final String confoundPkgName(String str) {
        return StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) ".", false) ? StringsKt__StringsJVMKt.replace(new Regex("\\w+.").replaceFirst(str, ""), ".", "_", false) : str;
    }

    public static final String getAPPVersion(Context context) {
        Object objM10817constructorimpl;
        int i = 0;
        try {
            i = context.getPackageManager().getPackageInfo("com.coloros.ocrscanner", 0).versionCode;
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogHelper.e$default(LogHelper.INSTANCE, TAG, FileProvider$$ExternalSyntheticOutline0.m("getAPPVersion e = ", thM10818exceptionOrNullimpl.getMessage()), null, 4, null);
        }
        return String.valueOf(i);
    }

    public static final String getAPPVersionName(Context context) {
        Object objM10817constructorimpl;
        String str = "";
        try {
            String str2 = context.getPackageManager().getPackageInfo("com.coloros.ocrscanner", 0).versionName;
            if (str2 != null) {
                str = str2;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null ? "unknown" : str;
    }

    public static final String getFullMyStockType() {
        int i = VersionUtils.$r8$clinit;
        String str = SystemProperties.get(FEATURE_SYSTEM);
        LogHelper.INSTANCE.d(TAG, "myStockType feature=" + str, "myStockType");
        str.getClass();
        return str;
    }

    private final String getMyStockType() {
        return (String) myStockType$delegate.getValue();
    }

    public static final boolean isAppInstalled(Context context, String str) throws PackageManager.NameNotFoundException {
        LogHelper logHelper = LogHelper.INSTANCE;
        LogHelper.i$default(logHelper, TAG, "isAppInstalled", null, 4, null);
        PackageManager packageManager = context != null ? context.getPackageManager() : null;
        if (packageManager == null) {
            return false;
        }
        try {
            if (packageManager.getPackageInfo(str, 0) == null) {
                return false;
            }
            logHelper.i(TAG, "has Installed", "isAppInstalled");
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            LogHelper.INSTANCE.i(TAG, "has not Installed", "isAppInstalled");
            return false;
        }
    }

    public static final boolean isExport() {
        Boolean bool = isPkgExport;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zContains = StringsKt__StringsKt.contains((CharSequence) INSTANCE.getMyStockType(), (CharSequence) STOCK_EXPORT, false);
        isPkgExport = Boolean.valueOf(zContains);
        LogHelper.INSTANCE.i(TAG, "isExport=" + zContains, "isExport");
        return zContains;
    }

    public static final boolean isHighLight() {
        Boolean bool = isPkgHighLight;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zContains = StringsKt__StringsKt.contains((CharSequence) INSTANCE.getMyStockType(), (CharSequence) STOCK_HIGH_LIGHT, false);
        isPkgHighLight = Boolean.valueOf(zContains);
        LogHelper.INSTANCE.i(TAG, "isHightLight=" + zContains, "isHighLight");
        return zContains;
    }

    public static final boolean isLight() {
        Boolean bool = isPkgLight;
        if (bool != null) {
            return bool.booleanValue();
        }
        PkgUtils pkgUtils = INSTANCE;
        boolean z = false;
        if (StringsKt__StringsKt.contains((CharSequence) pkgUtils.getMyStockType(), (CharSequence) STOCK_LIGHT, false) && !StringsKt__StringsKt.contains((CharSequence) pkgUtils.getMyStockType(), (CharSequence) STOCK_HIGH_LIGHT, false)) {
            z = true;
        }
        isPkgLight = Boolean.valueOf(z);
        LogHelper.INSTANCE.i(TAG, "isLight=" + z, "isLight");
        return z;
    }

    public static final boolean isScannerFullInstalled(Context context) throws PackageManager.NameNotFoundException {
        LogHelper logHelper = LogHelper.INSTANCE;
        LogHelper.i$default(logHelper, TAG, "isScannerFullInstalled", null, 4, null);
        PackageManager packageManager = context != null ? context.getPackageManager() : null;
        if (packageManager == null) {
            return false;
        }
        try {
            if (packageManager.getPackageInfo("com.coloros.ocrscanner", 0) == null) {
                return false;
            }
            logHelper.i(TAG, "has Installed", "isScannerFullInstalled");
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            LogHelper.INSTANCE.i(TAG, "has not Installed", "isScannerFullInstalled");
            return false;
        }
    }
}
