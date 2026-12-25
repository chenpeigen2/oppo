package androidx.appcompat.app;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AppCompatDelegate$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Context f$0;

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        r3 = r5.getAttributeValue(null, "application_locales");
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r10 = this;
            android.content.Context r10 = r10.f$0
            android.content.ComponentName r0 = new android.content.ComponentName
            java.lang.String r1 = "androidx.appcompat.app.AppLocalesMetadataHolderService"
            r0.<init>(r10, r1)
            android.content.pm.PackageManager r1 = r10.getPackageManager()
            int r1 = r1.getComponentEnabledSetting(r0)
            r2 = 1
            if (r1 == r2) goto La7
            androidx.core.os.LocaleListCompat r1 = androidx.appcompat.app.AppCompatDelegate.getApplicationLocales()
            androidx.core.os.LocaleListPlatformWrapper r1 = r1.mImpl
            android.os.LocaleList r1 = r1.mLocaleList
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto La0
            java.lang.Object r1 = androidx.core.app.AppLocalesStorageHelper.sAppLocaleStorageSync
            monitor-enter(r1)
            java.lang.String r3 = ""
            java.lang.String r4 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            java.io.FileInputStream r4 = r10.openFileInput(r4)     // Catch: java.lang.Throwable -> L6b java.io.FileNotFoundException -> L8b
            org.xmlpull.v1.XmlPullParser r5 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L4a java.lang.Throwable -> L6d
            java.lang.String r6 = "UTF-8"
            r5.setInput(r4, r6)     // Catch: java.lang.Throwable -> L4a java.lang.Throwable -> L6d
            int r6 = r5.getDepth()     // Catch: java.lang.Throwable -> L4a java.lang.Throwable -> L6d
        L3a:
            int r7 = r5.next()     // Catch: java.lang.Throwable -> L4a java.lang.Throwable -> L6d
            if (r7 == r2) goto L65
            r8 = 3
            if (r7 != r8) goto L4c
            int r9 = r5.getDepth()     // Catch: java.lang.Throwable -> L4a java.lang.Throwable -> L6d
            if (r9 <= r6) goto L65
            goto L4c
        L4a:
            r10 = move-exception
            goto L85
        L4c:
            if (r7 == r8) goto L3a
            r8 = 4
            if (r7 != r8) goto L52
            goto L3a
        L52:
            java.lang.String r7 = r5.getName()     // Catch: java.lang.Throwable -> L4a java.lang.Throwable -> L6d
            java.lang.String r8 = "locales"
            boolean r7 = r7.equals(r8)     // Catch: java.lang.Throwable -> L4a java.lang.Throwable -> L6d
            if (r7 == 0) goto L3a
            java.lang.String r6 = "application_locales"
            r7 = 0
            java.lang.String r3 = r5.getAttributeValue(r7, r6)     // Catch: java.lang.Throwable -> L4a java.lang.Throwable -> L6d
        L65:
            if (r4 == 0) goto L77
        L67:
            r4.close()     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L77
            goto L77
        L6b:
            r10 = move-exception
            goto L9e
        L6d:
            java.lang.String r5 = "AppLocalesStorageHelper"
            java.lang.String r6 = "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            android.util.Log.w(r5, r6)     // Catch: java.lang.Throwable -> L4a
            if (r4 == 0) goto L77
            goto L67
        L77:
            boolean r4 = r3.isEmpty()     // Catch: java.lang.Throwable -> L6b
            if (r4 != 0) goto L7e
            goto L83
        L7e:
            java.lang.String r4 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r10.deleteFile(r4)     // Catch: java.lang.Throwable -> L6b
        L83:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L6b
            goto L8c
        L85:
            if (r4 == 0) goto L8a
            r4.close()     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L8a
        L8a:
            throw r10     // Catch: java.lang.Throwable -> L6b
        L8b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L6b
        L8c:
            java.lang.String r1 = "locale"
            java.lang.Object r1 = r10.getSystemService(r1)
            if (r1 == 0) goto La0
            android.os.LocaleList r3 = android.os.LocaleList.forLanguageTags(r3)
            android.app.LocaleManager r1 = (android.app.LocaleManager) r1
            r1.setApplicationLocales(r3)
            goto La0
        L9e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L6b
            throw r10
        La0:
            android.content.pm.PackageManager r10 = r10.getPackageManager()
            r10.setComponentEnabledSetting(r0, r2, r2)
        La7:
            androidx.appcompat.app.AppCompatDelegate.sIsFrameworkSyncChecked = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegate$$ExternalSyntheticLambda0.run():void");
    }
}
