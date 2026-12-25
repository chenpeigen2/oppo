package com.oplus.keyguard.security;

import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.Signature;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.UserHandle;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.domain.quickaffordance.util.AppInfoUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.security.cert.CertificateException;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardSecurityProvider extends ContentProvider {
    private static final String CONTENT_RESOLVER_URI = "content://com.oplus.keyguard.security.OplusKeyguardSecurityProvider/";
    public static final Companion Companion = new Companion();
    private static final String METHOD_RESET_PASS = "setResultForResetPassUsingOld";
    private static final String RESPONSE = "response";
    private static final String RESULT_FAIL = "0";
    private static final String RESULT_SUCCESS = "1";
    private static final String SYSTEM_SIGNATURE_SHA256 = "E4:98:02:40:95:84:CE:53:15:2A:90:00:82:0A:51:E4:FA:8A:72:3B:7B:CC:26:3E:33:52:40:AC:F1:00:BF:9E";
    private static final String TAG = "OplusKeyguardSecurityProvider";
    private final HashMap<String, String> whiteHashMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.OplusKeyguardSecurityProvider$call$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $arg;
        public /* synthetic */ String $callPkg;
        public /* synthetic */ String $method;
        public /* synthetic */ OplusKeyguardSecurityProvider this$0;

        @Override // java.lang.Runnable
        public final void run() {
            boolean zIsSystemFbeMode = KeyguardUtils.Companion.isSystemFbeMode(this.this$0.getContext());
            if (zIsSystemFbeMode) {
                ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).getEx().resetPassUsingOldSuccessWhenFbe();
            }
            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).getEx().setPasswordMatchSucceed(true);
            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).getEx().setResetButtonNotCheckFailAttemp(false);
            String str = this.$callPkg;
            String str2 = this.$method;
            String str3 = this.$arg;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("call success callPkg=", str, ", method=", str2, ", arg=");
            sbM.append(str3);
            sbM.append(",isFbe=");
            sbM.append(zIsSystemFbeMode);
            KgdLogUtil.i(OplusKeyguardSecurityProvider.TAG, sbM.toString());
        }
    }

    public OplusKeyguardSecurityProvider() {
        HashMap<String, String> map = new HashMap<>();
        this.whiteHashMap = map;
        map.put(FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS, SYSTEM_SIGNATURE_SHA256);
        map.put("com.android.systemui", SYSTEM_SIGNATURE_SHA256);
    }

    private final String getWhiteListSignature(String str) {
        for (Map.Entry<String, String> entry : this.whiteHashMap.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value) && Intrinsics.areEqual(key, str)) {
                return value;
            }
        }
        return "";
    }

    private final boolean isSignaturesValid(Context context, String str) throws CertificateException {
        Signature[] signaturesByPkgName;
        String whiteListSignature = getWhiteListSignature(str);
        if (!TextUtils.isEmpty(whiteListSignature) && (signaturesByPkgName = AppInfoUtil.getSignaturesByPkgName(context, str)) != null) {
            for (Signature signature : signaturesByPkgName) {
                String strSignatureToSha256 = AppInfoUtil.signatureToSha256(signature);
                if (!TextUtils.isEmpty(strSignatureToSha256) && Intrinsics.areEqual(whiteListSignature, strSignatureToSha256)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        ContentResolver contentResolver;
        String callingPackage = getCallingPackage();
        KeyguardVFXController$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("call come, callPkg=", callingPackage, ", method=", str, ", arg="), str2, TAG);
        if (callingPackage == null) {
            return null;
        }
        if (!this.whiteHashMap.keySet().contains(callingPackage)) {
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("call error,pkg not inWhiteList, callPkg=", callingPackage, ", method=", str, ", arg=");
            sbM.append(str2);
            KgdLogUtil.e(TAG, sbM.toString());
            return null;
        }
        if (!isSignaturesValid(getContext(), callingPackage)) {
            StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("call error,signature not inWhiteList, callPkg=", callingPackage, ", method=", str, ", arg=");
            sbM2.append(str2);
            KgdLogUtil.e(TAG, sbM2.toString());
            return null;
        }
        if (UserHandle.myUserId() != 0 && Intrinsics.areEqual(str, METHOD_RESET_PASS)) {
            KgdLogUtil.i(TAG, "current user is not system user, userId=" + UserHandle.myUserId() + ".call system");
            Context context = getContext();
            Context contextCreateContextAsUser = context != null ? context.createContextAsUser(UserHandle.SYSTEM, 0) : null;
            if (contextCreateContextAsUser != null && (contentResolver = contextCreateContextAsUser.getContentResolver()) != null) {
                contentResolver.call(Uri.parse(CONTENT_RESOLVER_URI), METHOD_RESET_PASS, str2, (Bundle) null);
            }
        }
        if (!Intrinsics.areEqual(str, METHOD_RESET_PASS)) {
            return super.call(str, str2, bundle);
        }
        Bundle bundle2 = new Bundle();
        if (Intrinsics.areEqual(str2, "1")) {
            Handler mainHandler = SystemUIThreadUtil.getMainHandler();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$callPkg = callingPackage;
            anonymousClass1.$method = str;
            anonymousClass1.$arg = str2;
            VarHandle.storeStoreFence();
            mainHandler.post(anonymousClass1);
        } else {
            StringBuilder sbM3 = ExifInterface$$ExternalSyntheticOutline1.m("call fail callPkg=", callingPackage, ", method=", str, ", arg=");
            sbM3.append(str2);
            KgdLogUtil.w(TAG, sbM3.toString());
        }
        bundle2.putString(RESPONSE, "1");
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
