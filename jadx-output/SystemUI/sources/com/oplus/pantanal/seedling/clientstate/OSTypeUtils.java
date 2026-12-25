package com.oplus.pantanal.seedling.clientstate;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OSTypeUtils {
    private static final String CONST_TYPE_FULL = "FULL";
    private static final String CONST_TYPE_LIGHT = "LIGHT";
    private static final String CONST_TYPE_LIGHT_H = "LIGHT_H";
    private static final String FEATURE_FULL = "oplus.software.support_gp.product_full";
    private static final String FEATURE_LIGHT = "oplus.software.support_gp.product_light";
    private static final String FEATURE_LIGHT_H = "oplus.software.support_gp.product_light_h";
    public static final OSTypeUtils INSTANCE = new OSTypeUtils();
    private static final String TAG = "OSTypeUtils";
    private static String osType = "";

    /* JADX WARN: Removed duplicated region for block: B:5:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void initOSType(android.content.Context r4) {
        /*
            java.lang.String r0 = "FULL"
            android.content.Context r4 = r4.getApplicationContext()     // Catch: java.lang.Throwable -> L21
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: java.lang.Throwable -> L21
            java.lang.String r1 = "oplus.software.support_gp.product_full"
            boolean r1 = r4.hasSystemFeature(r1)     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L15
        L13:
            r4 = r0
            goto L2e
        L15:
            java.lang.String r1 = "oplus.software.support_gp.product_light_h"
            boolean r1 = r4.hasSystemFeature(r1)     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L23
            java.lang.String r4 = "LIGHT_H"
            goto L2e
        L21:
            r4 = move-exception
            goto L33
        L23:
            java.lang.String r1 = "oplus.software.support_gp.product_light"
            boolean r4 = r4.hasSystemFeature(r1)     // Catch: java.lang.Throwable -> L21
            if (r4 == 0) goto L13
            java.lang.String r4 = "LIGHT"
        L2e:
            java.lang.Object r4 = kotlin.Result.m10817constructorimpl(r4)     // Catch: java.lang.Throwable -> L21
            goto L3b
        L33:
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m10817constructorimpl(r4)
        L3b:
            java.lang.Throwable r1 = kotlin.Result.m10818exceptionOrNullimpl(r4)
            java.lang.String r2 = "OSTypeUtils"
            if (r1 != 0) goto L45
            r0 = r4
            goto L50
        L45:
            com.oplus.pantanal.seedling.util.Logger r4 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            java.lang.String r1 = r1.getMessage()
            java.lang.String r3 = "initOSType fail: "
            com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m(r3, r1, r4, r2)
        L50:
            java.lang.String r0 = (java.lang.String) r0
            com.oplus.pantanal.seedling.clientstate.OSTypeUtils.osType = r0
            com.oplus.pantanal.seedling.util.Logger r4 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            java.lang.String r0 = com.oplus.pantanal.seedling.clientstate.OSTypeUtils.osType
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "getOSType , osType = "
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r4.i(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.clientstate.OSTypeUtils.initOSType(android.content.Context):void");
    }

    public static final boolean isLightLowVersion() {
        return Intrinsics.areEqual(osType, CONST_TYPE_LIGHT);
    }
}
