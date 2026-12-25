package com.oplus.systemui.keyguard.domain.quickaffordance.util;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.data.quickaffordance.IAffordanceAppData;
import com.oplus.systemui.keyguard.data.quickaffordance.snapchat.SnapchatAppData;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppInfoUtil {
    public static final AppInfoUtil INSTANCE = new AppInfoUtil();
    private static final String META_NAME_SHORTCUT = "com.oplus.systemui.lockscreen_shortcut";
    private static final String TAG = "AppInfoUtil";
    private static final String TARGET_PACKAGE_NAME = "com.google.android.apps.bard";

    public static final String byte2HexFormatted(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length * 2);
        for (int i = 0; i < length; i++) {
            String hexString = Integer.toHexString(bArr[i]);
            if (!TextUtils.isEmpty(hexString)) {
                int length2 = hexString.length();
                if (length2 == 1) {
                    hexString = "0".concat(hexString);
                }
                if (length2 > 2) {
                    hexString = hexString.substring(length2 - 2, length2);
                }
                sb.append(hexString.toUpperCase(Locale.US));
                if (i < length - 1) {
                    sb.append(':');
                }
            }
        }
        return sb.toString();
    }

    public static final String getAffordanceId(String str) {
        String affordanceId;
        IAffordanceAppData appDataByPkgName = getAppDataByPkgName(str);
        return (appDataByPkgName == null || (affordanceId = ((SnapchatAppData) appDataByPkgName).getAffordanceId()) == null) ? "" : affordanceId;
    }

    public static final IAffordanceAppData getAppDataByPkgName(String str) {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isExpRegion()) {
            return null;
        }
        SnapchatAppData snapchatAppData = SnapchatAppData.INSTANCE;
        if (snapchatAppData.isSnapchatPackage(str)) {
            return snapchatAppData;
        }
        return null;
    }

    public static final ApplicationInfo getApplicationInfoFromPkg(Context context, String str) {
        if (!TextUtils.isEmpty(str) && str != null && context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    return packageManager.getApplicationInfo(str, 128);
                }
            } catch (PackageManager.NameNotFoundException e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("The app is not installed: ", e.getMessage(), "AppInfoUtil-->", "SystemUi--Keyguard");
                }
            }
        }
        return null;
    }

    public static final String getLockStartAction(String str) {
        String lockStartAction;
        IAffordanceAppData appDataByPkgName = getAppDataByPkgName(str);
        return (appDataByPkgName == null || (lockStartAction = ((SnapchatAppData) appDataByPkgName).getLockStartAction()) == null) ? "" : lockStartAction;
    }

    public static final String getPackageNameByUid(Context context, int i) {
        PackageManager packageManager;
        String nameForUid;
        return (context == null || (packageManager = context.getPackageManager()) == null || (nameForUid = packageManager.getNameForUid(i)) == null) ? "" : nameForUid;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.content.pm.Signature[] getSignaturesByPkgName(android.content.Context r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "SystemUi--Keyguard"
            java.lang.String r1 = "Keyguard"
            r2 = 0
            if (r4 == 0) goto L4e
            boolean r3 = android.text.TextUtils.isEmpty(r5)
            if (r3 == 0) goto Le
            goto L4e
        Le:
            if (r5 == 0) goto L35
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1d
            if (r4 == 0) goto L35
            r3 = 134217728(0x8000000, float:3.85186E-34)
            android.content.pm.PackageInfo r4 = r4.getPackageInfo(r5, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1d
            goto L36
        L1d:
            r4 = move-exception
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r5 == 0) goto L35
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r1)
            if (r5 == 0) goto L35
            java.lang.String r4 = r4.getMessage()
            java.lang.String r5 = "getSignaturesByPkgName: "
            java.lang.String r1 = "AppInfoUtil-->"
            com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(r5, r4, r1, r0)
        L35:
            r4 = r2
        L36:
            if (r4 == 0) goto L4d
            android.content.pm.SigningInfo r4 = r4.signingInfo
            if (r4 != 0) goto L3d
            goto L4d
        L3d:
            boolean r5 = r4.hasPastSigningCertificates()
            if (r5 == 0) goto L48
            android.content.pm.Signature[] r4 = r4.getSigningCertificateHistory()
            goto L4c
        L48:
            android.content.pm.Signature[] r4 = r4.getApkContentsSigners()
        L4c:
            return r4
        L4d:
            return r2
        L4e:
            boolean r4 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r4 == 0) goto L5f
            boolean r4 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r1)
            if (r4 == 0) goto L5f
            java.lang.String r4 = "AppInfoUtil-->getSignaturesByPkgName: param is invalid"
            android.util.Log.d(r0, r4)
        L5f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.domain.quickaffordance.util.AppInfoUtil.getSignaturesByPkgName(android.content.Context, java.lang.String):android.content.pm.Signature[]");
    }

    public static final String getUnlockStartAction(String str) {
        String unlockStartAction;
        IAffordanceAppData appDataByPkgName = getAppDataByPkgName(str);
        return (appDataByPkgName == null || (unlockStartAction = ((SnapchatAppData) appDataByPkgName).getUnlockStartAction()) == null) ? "" : unlockStartAction;
    }

    public static final boolean isSupportShortCutMetaData(List list) {
        Bundle bundle;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
                boolean z = (activityInfo == null || (bundle = activityInfo.metaData) == null) ? false : bundle.getBoolean(META_NAME_SHORTCUT);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("supportMetaData = ", "AppInfoUtil-->", "SystemUi--Keyguard", z);
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean isSystemApp(Context context) {
        Object objM10817constructorimpl;
        PackageManager packageManager;
        if (context == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "AppInfoUtil-->Context is null");
            }
            return false;
        }
        try {
            packageManager = context.getPackageManager();
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (packageManager == null) {
            throw new IllegalStateException("PackageManager is null");
        }
        objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf((packageManager.getApplicationInfo(TARGET_PACKAGE_NAME, 0).flags & 1) != 0));
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            if (thM10818exceptionOrNullimpl instanceof PackageManager.NameNotFoundException) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "AppInfoUtil-->No Found: TARGET_PACKAGE_NAME");
                }
            } else if (thM10818exceptionOrNullimpl instanceof IllegalStateException) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "AppInfoUtil-->".concat(String.valueOf(thM10818exceptionOrNullimpl.getMessage())));
                }
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("Unexpected error: ", thM10818exceptionOrNullimpl.getMessage(), "AppInfoUtil-->", "SystemUi--Keyguard");
            }
            objM10817constructorimpl = Boolean.FALSE;
        }
        return ((Boolean) objM10817constructorimpl).booleanValue();
    }

    public static final boolean isValidCaller(Context context, String str) throws CertificateException {
        PackageManager packageManager;
        PackageManager packageManager2;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("The pkg need to check is ", str, "AppInfoUtil-->", "SystemUi--Keyguard");
        }
        ApplicationInfo applicationInfoFromPkg = getApplicationInfoFromPkg(context, str);
        if (applicationInfoFromPkg != null) {
            if (applicationInfoFromPkg.isSystemApp()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "AppInfoUtil-->The app is system app");
                    return true;
                }
            } else if (getAppDataByPkgName(str) != null) {
                Signature[] signaturesByPkgName = getSignaturesByPkgName(context, str);
                if (signaturesByPkgName != null) {
                    for (Signature signature : signaturesByPkgName) {
                        String strSignatureToSha256 = signatureToSha256(signature);
                        if (!TextUtils.isEmpty(strSignatureToSha256)) {
                            IAffordanceAppData appDataByPkgName = getAppDataByPkgName(str);
                            List<ResolveInfo> listQueryIntentActivities = null;
                            if (Intrinsics.areEqual(strSignatureToSha256, appDataByPkgName != null ? ((SnapchatAppData) appDataByPkgName).getSignature(str) : null)) {
                                if (!((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardVerifyManager().isSystemReboot() && !KeyguardUtils.Companion.isSystemFbeMode(context)) {
                                    if (!TextUtils.isEmpty(str)) {
                                        String lockStartAction = getLockStartAction(str);
                                        String unlockStartAction = getUnlockStartAction(str);
                                        if (!TextUtils.isEmpty(lockStartAction) && !TextUtils.isEmpty(unlockStartAction)) {
                                            Intent intentAddCategory = new Intent(lockStartAction).setPackage(str).addCategory("android.intent.category.DEFAULT");
                                            Intent intentAddCategory2 = new Intent(unlockStartAction).setPackage(str).addCategory("android.intent.category.DEFAULT");
                                            List<ResolveInfo> listQueryIntentActivities2 = (context == null || (packageManager2 = context.getPackageManager()) == null) ? null : packageManager2.queryIntentActivities(intentAddCategory, 128);
                                            if (context != null && (packageManager = context.getPackageManager()) != null) {
                                                listQueryIntentActivities = packageManager.queryIntentActivities(intentAddCategory2, 128);
                                            }
                                            if (isSupportShortCutMetaData(listQueryIntentActivities2) && isSupportShortCutMetaData(listQueryIntentActivities)) {
                                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                                    Log.d("SystemUi--Keyguard", "AppInfoUtil-->The app is valid");
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                        Log.d("SystemUi--Keyguard", "AppInfoUtil-->Don't has the intent action");
                                        return false;
                                    }
                                } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                    Log.d("SystemUi--Keyguard", "AppInfoUtil-->Is system reboot or in FBE mode");
                                }
                            }
                        }
                    }
                    if (LogUtil.getNormalDebug()) {
                        Log.d("SystemUi--Keyguard", "AppInfoUtil-->The signature of the app is invalid");
                        return false;
                    }
                } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "AppInfoUtil-->The signature of the app is invalid");
                    return false;
                }
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "AppInfoUtil-->The app is not in white list");
            }
            return true;
        }
        return false;
    }

    public static final String signatureToSha256(Signature signature) throws CertificateException {
        CertificateFactory certificateFactory;
        if (signature != null) {
            X509Certificate x509Certificate = null;
            try {
                certificateFactory = CertificateFactory.getInstance("X509");
            } catch (CertificateException e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("signatureToSha256 CertificateFactory CertificateException: ", e.getMessage(), "AppInfoUtil-->", "SystemUi--Keyguard");
                }
                certificateFactory = null;
            }
            if (certificateFactory != null) {
                try {
                    x509Certificate = (X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(signature.toByteArray()));
                } catch (CertificateException e2) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("signatureToSha1 X509Certificate CertificateException: ", e2.getMessage(), "AppInfoUtil-->", "SystemUi--Keyguard");
                    }
                }
                try {
                    return x509Certificate != null ? byte2HexFormatted(MessageDigest.getInstance("SHA256").digest(x509Certificate.getEncoded())) : "";
                } catch (NoSuchAlgorithmException e3) {
                    if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid("Keyguard")) {
                        return "";
                    }
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("signatureToSha1 NoSuchAlgorithmException : ", e3.getMessage(), "AppInfoUtil-->", "SystemUi--Keyguard");
                    return "";
                } catch (CertificateEncodingException e4) {
                    if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid("Keyguard")) {
                        return "";
                    }
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("signatureToSha1 CertificateEncodingException : ", e4.getMessage(), "AppInfoUtil-->", "SystemUi--Keyguard");
                    return "";
                }
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "AppInfoUtil-->signatureToSha256 CertificateFactory is null!");
            }
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "AppInfoUtil-->signatureToSha256 signature is null!");
            return "";
        }
        return "";
    }
}
