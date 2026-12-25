package com.oplus.utrace.utils;

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.utrace.lib.PackageNames;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Providers {
    public static final Providers INSTANCE = new Providers();
    private static String coreAuthority;
    private static Uri coreUri;

    public static String resolveAuthority(Context context, String str) {
        Object obj;
        Object objM10817constructorimpl;
        String[] core_apps = PackageNames.INSTANCE.getCORE_APPS();
        ArrayList arrayList = new ArrayList(core_apps.length);
        int length = core_apps.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            String str2 = core_apps[i2];
            i2++;
            arrayList.add(str2 + '.' + str);
        }
        int size = arrayList.size();
        while (true) {
            obj = null;
            if (i >= size) {
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            String str3 = (String) obj2;
            INSTANCE.getClass();
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(context.getPackageManager().resolveContentProvider(str3, PackageManager.ComponentInfoFlags.of(128L)));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                Logs.INSTANCE.w("UTrace.Lib.Providers", Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "checkAuthority() exception="), thM10818exceptionOrNullimpl);
            }
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = null;
            }
            Object obj3 = (ProviderInfo) objM10817constructorimpl;
            if (obj3 != null) {
                Logs.INSTANCE.d("UTrace.Lib.Providers", "checkAuthority() authority=" + str3 + " result=" + obj3);
                obj = obj3;
            }
            if (obj != null) {
                obj = obj2;
                break;
            }
        }
        return (String) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle callCoreProvider(android.content.Context r10, java.lang.String r11, android.os.Bundle r12) {
        /*
            r9 = this;
            com.oplus.utrace.utils.Logs r0 = com.oplus.utrace.utils.Logs.INSTANCE
            java.lang.String r1 = "queryByProvider, method = "
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.stringPlus(r11, r1)
            java.lang.String r2 = "UTrace.Lib.Providers"
            r0.d(r2, r1)
            r1 = 0
            android.net.Uri r0 = com.oplus.utrace.utils.Providers.coreUri     // Catch: java.lang.Throwable -> L4e
            if (r0 != 0) goto L35
            java.lang.String r0 = "UTraceProvider"
            java.lang.String r3 = com.oplus.utrace.utils.Providers.coreAuthority     // Catch: java.lang.Throwable -> L31
            if (r3 != 0) goto L1e
            java.lang.String r0 = resolveAuthority(r10, r0)     // Catch: java.lang.Throwable -> L31
            com.oplus.utrace.utils.Providers.coreAuthority = r0     // Catch: java.lang.Throwable -> L31
        L1e:
            java.lang.String r0 = com.oplus.utrace.utils.Providers.coreAuthority     // Catch: java.lang.Throwable -> L31
            if (r0 != 0) goto L24
            r0 = r1
            goto L2e
        L24:
            java.lang.String r3 = "content://"
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r3)     // Catch: java.lang.Throwable -> L31
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L31
        L2e:
            com.oplus.utrace.utils.Providers.coreUri = r0     // Catch: java.lang.Throwable -> L31
            goto L35
        L31:
            r0 = move-exception
            r9 = r0
            r6 = r11
            goto L51
        L35:
            android.net.Uri r5 = com.oplus.utrace.utils.Providers.coreUri     // Catch: java.lang.Throwable -> L4e
            if (r5 != 0) goto L3c
            r6 = r11
            r9 = r1
            goto L46
        L3c:
            java.lang.String r7 = ""
            r3 = r9
            r4 = r10
            r6 = r11
            r8 = r12
            android.os.Bundle r9 = r3.unstableProviderCall(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L4b
        L46:
            java.lang.Object r9 = kotlin.Result.m10817constructorimpl(r9)     // Catch: java.lang.Throwable -> L4b
            goto L59
        L4b:
            r0 = move-exception
        L4c:
            r9 = r0
            goto L51
        L4e:
            r0 = move-exception
            r6 = r11
            goto L4c
        L51:
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m10817constructorimpl(r9)
        L59:
            java.lang.Throwable r10 = kotlin.Result.m10818exceptionOrNullimpl(r9)
            if (r10 != 0) goto L60
            goto L78
        L60:
            com.oplus.utrace.utils.Logs r11 = com.oplus.utrace.utils.Logs.INSTANCE
            java.lang.String r12 = "queryByProvider() method="
            java.lang.String r0 = " exception="
            java.lang.StringBuilder r12 = androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0.m(r12, r6, r0)
            java.lang.String r0 = r10.getMessage()
            r12.append(r0)
            java.lang.String r12 = r12.toString()
            r11.w(r2, r12, r10)
        L78:
            boolean r10 = r9 instanceof kotlin.Result.Failure
            if (r10 == 0) goto L7d
            goto L7e
        L7d:
            r1 = r9
        L7e:
            android.os.Bundle r1 = (android.os.Bundle) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.utrace.utils.Providers.callCoreProvider(android.content.Context, java.lang.String, android.os.Bundle):android.os.Bundle");
    }

    public final Uri resolveProviderComponent(Context context, ComponentName componentName, boolean z) {
        Object objM10817constructorimpl;
        String str;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(context.getPackageManager().getProviderInfo(componentName, PackageManager.ComponentInfoFlags.of(128L)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            String str2 = "resolveProviderComponent() name=" + componentName + " exception=" + thM10818exceptionOrNullimpl;
            if (z) {
                Logs.INSTANCE.w("UTrace.Lib.Providers", str2);
            } else {
                Logs.INSTANCE.d("UTrace.Lib.Providers", str2);
            }
        }
        Uri uri = null;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        ProviderInfo providerInfo = (ProviderInfo) objM10817constructorimpl;
        if (providerInfo != null && (str = providerInfo.authority) != null) {
            uri = Uri.parse(Intrinsics.stringPlus(str, "content://"));
        }
        Logs.INSTANCE.d("UTrace.Lib.Providers", "resolveProviderComponent() name=" + componentName + " result=" + uri);
        return uri;
    }

    public final Uri resolveUri(Context context, String str) {
        String strResolveAuthority = resolveAuthority(context, str);
        if (strResolveAuthority == null) {
            return null;
        }
        return Uri.parse(Intrinsics.stringPlus(strResolveAuthority, "content://"));
    }

    public final Bundle unstableProviderCall(Context context, Uri uri, String str, String str2, Bundle bundle) {
        Logs.INSTANCE.d("UTrace.Lib.Providers", "unstableProviderCall(" + uri + ", " + str + ", " + str2 + ", " + bundle + ')');
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
            return null;
        }
        try {
            String authority = uri.getAuthority();
            Bundle bundleCall = authority == null ? null : contentProviderClientAcquireUnstableContentProviderClient.call(authority, str, str2, bundle);
            AutoCloseableKt.closeFinally(contentProviderClientAcquireUnstableContentProviderClient, null);
            return bundleCall;
        } finally {
        }
    }
}
