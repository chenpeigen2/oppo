package com.oplus.deviceplugin.sdk.data;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class a implements com.oplus.deviceplugin.sdk.port.a {
    public final Context a;

    public a(Context context) {
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle a(android.net.Uri r7, java.lang.String r8, java.lang.String r9, android.os.Bundle r10) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "safe call error"
            java.lang.String r1 = "error: "
            com.oplus.deviceplugin.sdk.utils.PluginLog r2 = com.oplus.deviceplugin.sdk.utils.PluginLog.INSTANCE
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "safeCall, method:"
            r3.<init>(r4)
            r3.append(r8)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "DataInterfaceImp"
            r2.d(r4, r3)
            r3 = 1
            r5 = 0
            android.content.Context r6 = r6.a     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            android.content.ContentResolver r6 = r6.getContentResolver()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            android.content.ContentProviderClient r6 = r6.acquireUnstableContentProviderClient(r7)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            if (r6 != 0) goto L3c
            java.lang.String r7 = "provider client is null!"
            r2.w(r4, r7)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            java.lang.String r7 = "provider client is null"
            android.os.Bundle r6 = com.oplus.deviceplugin.sdk.utils.PluginUtils.buildIpcResBundle(r3, r7, r5)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            return r6
        L37:
            r7 = move-exception
            r5 = r6
            goto L6d
        L3a:
            r7 = move-exception
            goto L4e
        L3c:
            android.os.Bundle r7 = r6.call(r8, r9, r10)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            if (r7 != 0) goto L46
            android.os.Bundle r7 = com.oplus.deviceplugin.sdk.utils.PluginUtils.buildIpcResBundle(r3, r0, r5)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
        L46:
            r6.close()
            return r7
        L4a:
            r7 = move-exception
            goto L6d
        L4c:
            r7 = move-exception
            r6 = r5
        L4e:
            com.oplus.deviceplugin.sdk.utils.PluginLog r8 = com.oplus.deviceplugin.sdk.utils.PluginLog.INSTANCE     // Catch: java.lang.Throwable -> L37
            java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> L37
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L37
            r9.<init>(r1)     // Catch: java.lang.Throwable -> L37
            r9.append(r7)     // Catch: java.lang.Throwable -> L37
            java.lang.String r7 = r9.toString()     // Catch: java.lang.Throwable -> L37
            r8.e(r4, r7)     // Catch: java.lang.Throwable -> L37
            if (r6 == 0) goto L68
            r6.close()
        L68:
            android.os.Bundle r6 = com.oplus.deviceplugin.sdk.utils.PluginUtils.buildIpcResBundle(r3, r0, r5)
            return r6
        L6d:
            if (r5 == 0) goto L72
            r5.close()
        L72:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.data.a.a(android.net.Uri, java.lang.String, java.lang.String, android.os.Bundle):android.os.Bundle");
    }

    public final Unit a(Uri uri, ContentObserver contentObserver) {
        try {
            this.a.getContentResolver().registerContentObserver(uri, true, contentObserver);
        } catch (Exception e) {
            PluginLog.INSTANCE.e("DataInterfaceImp", "register observer error: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    public final Unit a(ContentObserver contentObserver) {
        try {
            this.a.getContentResolver().unregisterContentObserver(contentObserver);
        } catch (Exception e) {
            PluginLog.INSTANCE.e("DataInterfaceImp", "unregister observer error: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }
}
