package com.oplus.systemui.keyguard.wallpaper.uiengine;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Typeface;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplus.keyguard.settings.proxy.KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.pluginer.ForeignPackage;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardPluginManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardPluginManager";
    private static final String UIENGINE_CTRL_CLASS = "com.oplus.uiengine.ctrl.EngineKeyguardCtrl";
    private static final String UIENGINE_PACKAGE = "com.oplus.uiengine";
    private String mCompatEnginePkg;
    private final Context mContext;
    private ForeignPackage mForeignPackage;
    private Class<?> mKeyguardCtrlClass;
    public long mKeyguardResLastModifiedTime;
    private String mKeyguardResLastPath;
    public int mLastPackageVersionCode;
    private PackageManager mPackageManager;
    private KeyguardUpdateMonitorCallback mPlugInCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public KeyguardPluginManager(Context context) {
        this.mContext = context;
        this.mPackageManager = context.getPackageManager();
        this.mCompatEnginePkg = context.getResources().getString(R.string.engine_compat_package);
    }

    public final void clearKeyguardPlugIn() {
        if (this.mPlugInCallback != null) {
            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).removeCallback(this.mPlugInCallback);
            this.mPlugInCallback = null;
        }
    }

    public final String getKeyguardCompatible(String str) {
        List<ResolveInfo> listQueryIntentServicesAsUser;
        if (str == null || str.length() == 0 || (listQueryIntentServicesAsUser = this.mPackageManager.queryIntentServicesAsUser(new Intent(KeyguardUtils.DOUBLE_LAYER_KEYGUARD_ACTION), 512, KeyguardUpdateMonitor.getCurrentUser())) == null) {
            return null;
        }
        for (ResolveInfo resolveInfo : listQueryIntentServicesAsUser) {
            if ((resolveInfo != null ? resolveInfo.serviceInfo : null) != null) {
                String str2 = resolveInfo.serviceInfo.packageName;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("isKeyguardCompatible pkg=", str, " tempPkg=", str2, "KeyguardPluginManager-->"));
                }
                if (!TextUtils.isEmpty(str2) && !Intrinsics.areEqual(str2, "com.android.systemui")) {
                    Locale locale = Locale.ROOT;
                    String lowerCase = str.toLowerCase(locale);
                    str2.getClass();
                    if (Intrinsics.areEqual(lowerCase, str2.toLowerCase(locale))) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("isKeyguardCompatible current keyguard:", str, " is compatible to new keyguard architecture", "KeyguardPluginManager-->", "SystemUi--Keyguard");
                        }
                        return str;
                    }
                    if (str.equals(this.mCompatEnginePkg) && str2.equals("com.oplus.uiengine")) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "KeyguardPluginManager-->isKeyguardCompatible compat uiengine.");
                        }
                        Settings.System.putStringForUser(this.mContext.getContentResolver(), KeyguardUtils.OPLUS_CUSTOMIZE_UNLOCK_CHANGE_PKG, "com.oplus.uiengine", KeyguardUpdateMonitor.getCurrentUser());
                        Settings.System.putStringForUser(this.mContext.getContentResolver(), KeyguardUtils.OPLUS_CUSTOMIZE_UNLOCK_CHANGE_CLASS, "com.oplus.uiengine.ctrl.EngineKeyguardCtrl", KeyguardUpdateMonitor.getCurrentUser());
                        return str2;
                    }
                }
            }
        }
        return null;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final Typeface getTypefaceFromAsset(String str) {
        ForeignPackage foreignPackage = this.mForeignPackage;
        if (foreignPackage == null) {
            KgdLogUtil.w(TAG, "error, getTypefaceFromAsset, mForeignPackage = null");
            return null;
        }
        foreignPackage.getClass();
        foreignPackage.getClass();
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("ForeignPackage", "getTypefaceFromAsset, path =" + str);
        }
        if (foreignPackage.mTypefaces == null) {
            foreignPackage.mTypefaces = new HashMap();
        }
        Typeface typeface = (Typeface) foreignPackage.mTypefaces.get(str);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(foreignPackage.mForeignCtx.getAssets(), str);
        foreignPackage.mTypefaces.put(str, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    public final boolean isKeyguardResModified() {
        String keyguardLockResPath = KeyguardUtils.Companion.getKeyguardLockResPath(this.mContext);
        if (keyguardLockResPath == null) {
            return false;
        }
        return (new File(keyguardLockResPath).lastModified() == this.mKeyguardResLastModifiedTime && Intrinsics.areEqual(this.mKeyguardResLastPath, keyguardLockResPath)) ? false : true;
    }

    public final boolean isKeyguardVersionUpdated() {
        int packageVersionCode = AppInfoUtil.getPackageVersionCode(this.mContext);
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m("isKeyguardVersionUpdated, currentVersion=", packageVersionCode, this.mLastPackageVersionCode, ", lastVersion=", TAG);
        return packageVersionCode != -1 && packageVersionCode > this.mLastPackageVersionCode;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.keyguard.base.OplusKeyguardCtrl loadKeyguard(com.oplus.systemui.keyguard.wallpaper.uiengine.KeyguardEngineContainerController r10) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.uiengine.KeyguardPluginManager.loadKeyguard(com.oplus.systemui.keyguard.wallpaper.uiengine.KeyguardEngineContainerController):com.android.keyguard.base.OplusKeyguardCtrl");
    }

    public final boolean maybeReloadNormalKeyguard(boolean z) {
        String stringForUser = Settings.System.getStringForUser(this.mContext.getContentResolver(), KeyguardUtils.OPLUS_CUSTOMIZE_UNLOCK_CHANGE_PKG, KeyguardUpdateMonitor.getCurrentUser());
        if (stringForUser == null) {
            stringForUser = "com.android.systemui";
        }
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        boolean zIsCustomLockStyle = companion.isCustomLockStyle(this.mContext);
        Context context = this.mContext;
        if (zIsCustomLockStyle) {
            String stringForUser2 = Settings.System.getStringForUser(context.getContentResolver(), KeyguardUtils.OPLUS_CUSTOMIZE_CHANAGE_KEYGUARD, KeyguardUpdateMonitor.getCurrentUser());
            String stringForUser3 = Settings.System.getStringForUser(this.mContext.getContentResolver(), KeyguardUtils.OPLUS_HAS_DEFAULT_CUSTOMIZE_UNLOCK_PKG, KeyguardUpdateMonitor.getCurrentUser());
            boolean z2 = (TextUtils.isEmpty(stringForUser) || "com.android.systemui".equals(stringForUser)) && TextUtils.isEmpty(stringForUser2) && TextUtils.isEmpty(stringForUser3);
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("maybeReloadNormalKeyguard, packageName:", stringForUser, ", changeKeyguard:", stringForUser2, ", hasCustomizeUnlockPkg:");
            sbM.append(stringForUser3);
            sbM.append(", isFirstReloadCustomKeyguard:");
            sbM.append(z2);
            KgdLogUtil.i(TAG, sbM.toString());
            if (z2) {
                KgdLogUtil.i(TAG, "maybeReloadNormalKeyguard, custom theme change pkg, ".concat(stringForUser));
                companion.getKeyguardUtils(this.mContext).recoverToCustomKeyguardSettings(this.mContext, "com.oplus.uiengine", "com.oplus.uiengine.ctrl.EngineKeyguardCtrl");
                Settings.System.putStringForUser(this.mContext.getContentResolver(), KeyguardUtils.OPLUS_CUSTOMIZE_CHANAGE_KEYGUARD, "true", KeyguardUpdateMonitor.getCurrentUser());
                stringForUser = "com.oplus.uiengine";
            }
        } else if (companion.isThirdThemeWithSmoothTransition(context)) {
            stringForUser = "com.android.systemui";
        } else if ("com.oplus.uiengine".equals(getKeyguardCompatible(stringForUser))) {
            stringForUser = "com.oplus.uiengine";
        }
        if (TextUtils.isEmpty(stringForUser)) {
            KgdLogUtil.w(TAG, "maybeReloadNormalKeyguard, read setting fail, recoverToDefaultKeyguardSettings");
            companion.getKeyguardUtils(this.mContext).recoverToDefaultKeyguardSettings(this.mContext);
            return !z;
        }
        ForeignPackage foreignPackage = this.mForeignPackage;
        if (foreignPackage == null) {
            if (stringForUser.equals("com.android.systemui")) {
                KgdLogUtil.i(TAG, "maybeReloadNormalKeyguard, uses default LockScreen");
                return false;
            }
            KgdLogUtil.i(TAG, "maybeReloadNormalKeyguard, packageName=".concat(stringForUser));
            return true;
        }
        if (stringForUser.equals(foreignPackage.getPackagename()) || companion.isCustomLockStyle(this.mContext)) {
            if (isKeyguardResModified()) {
                KgdLogUtil.w(TAG, "maybeReloadNormalKeyguard, theme resources has modified : ".concat(stringForUser));
                return true;
            }
            KgdLogUtil.i(TAG, "maybeReloadNormalKeyguard, not change : ".concat(stringForUser));
            return false;
        }
        ForeignPackage foreignPackage2 = this.mForeignPackage;
        foreignPackage2.getClass();
        KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m("maybeReloadNormalKeyguard, UI-Engine change, from ", stringForUser, " to ", foreignPackage2.getPackagename(), TAG);
        ForeignPackage foreignPackage3 = this.mForeignPackage;
        foreignPackage3.getClass();
        HashMap map = foreignPackage3.mTypefaces;
        if (map != null) {
            map.clear();
            foreignPackage3.mTypefaces = null;
        }
        this.mForeignPackage = null;
        return true;
    }
}
