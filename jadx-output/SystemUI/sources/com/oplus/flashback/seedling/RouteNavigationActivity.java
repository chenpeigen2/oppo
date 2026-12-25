package com.oplus.flashback.seedling;

import androidx.appcompat.app.AppCompatActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class RouteNavigationActivity extends AppCompatActivity {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0057 A[Catch: Exception -> 0x0055, TRY_LEAVE, TryCatch #0 {Exception -> 0x0055, blocks: (B:8:0x0047, B:10:0x0051, B:13:0x0057), top: B:19:0x0047 }] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r4) {
        /*
            r3 = this;
            super.onCreate(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "onCreate intent : "
            r4.<init>(r0)
            android.content.Intent r0 = r3.getIntent()
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.String r0 = "RouteNavigation"
            com.oplus.flashback.utils.LogUtils.d(r0, r4)
            android.content.Intent r4 = r3.getIntent()
            if (r4 == 0) goto L6e
            java.lang.String r1 = "flashPackageName"
            java.lang.String r4 = r4.getStringExtra(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "onCreate targetPkg : "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            com.oplus.flashback.utils.LogUtils.d(r0, r1)
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 != 0) goto L6e
            android.content.pm.PackageManager r1 = r3.getPackageManager()
            android.content.Intent r4 = r1.getLaunchIntentForPackage(r4)
            if (r4 == 0) goto L57
            android.content.pm.PackageManager r1 = r3.getPackageManager()     // Catch: java.lang.Exception -> L55
            android.content.ComponentName r1 = r4.resolveActivity(r1)     // Catch: java.lang.Exception -> L55
            if (r1 == 0) goto L57
            r3.startActivity(r4)     // Catch: java.lang.Exception -> L55
            goto L6e
        L55:
            r4 = move-exception
            goto L5d
        L57:
            java.lang.String r4 = "can not start Activity"
            com.oplus.flashback.utils.LogUtils.d(r0, r4)     // Catch: java.lang.Exception -> L55
            goto L6e
        L5d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "forward error, the exception is: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            com.oplus.flashback.utils.LogUtils.e(r0, r4)
        L6e:
            r3.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.seedling.RouteNavigationActivity.onCreate(android.os.Bundle):void");
    }
}
