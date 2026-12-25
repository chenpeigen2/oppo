package com.heytap.accessory.utils;

import android.content.Context;
import com.heytap.accessory.logging.SdkLog;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ServiceXmlReader {
    public static ServiceXmlReader c;
    public Context a;

    public static synchronized ServiceXmlReader getInstance(Context context) {
        try {
            if (c == null) {
                Context applicationContext = context.getApplicationContext();
                ServiceXmlReader serviceXmlReader = new ServiceXmlReader();
                if (applicationContext == null) {
                    throw new IllegalArgumentException("Invalid context:null");
                }
                serviceXmlReader.a = applicationContext;
                VarHandle.storeStoreFence();
                c = serviceXmlReader;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[Catch: all -> 0x0035, DONT_GENERATE, TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:10:0x0017, B:11:0x001e, B:13:0x002c, B:18:0x003a, B:21:0x003d, B:22:0x0049, B:26:0x0052, B:28:0x0058, B:34:0x006d, B:33:0x006a, B:36:0x0072, B:45:0x009b, B:46:0x00a0, B:47:0x00a1, B:48:0x00a8), top: B:56:0x0017, outer: #0, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d A[Catch: all -> 0x0035, TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:10:0x0017, B:11:0x001e, B:13:0x002c, B:18:0x003a, B:21:0x003d, B:22:0x0049, B:26:0x0052, B:28:0x0058, B:34:0x006d, B:33:0x006a, B:36:0x0072, B:45:0x009b, B:46:0x00a0, B:47:0x00a1, B:48:0x00a8), top: B:56:0x0017, outer: #0, inners: #1, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.util.List parseServicesXML(byte[] r7) {
        /*
            java.lang.Class<com.heytap.accessory.utils.ServiceXmlReader> r0 = com.heytap.accessory.utils.ServiceXmlReader.class
            monitor-enter(r0)
            r1 = 0
            if (r7 != 0) goto L8
            monitor-exit(r0)
            return r1
        L8:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L81
            r2.<init>()     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = "ServiceXmlReader"
            java.lang.String r4 = "Start parseServicesXML"
            com.heytap.accessory.logging.SdkLog.d(r3, r4)     // Catch: java.lang.Throwable -> L81
            java.lang.Class<com.heytap.accessory.utils.ServiceXmlReader> r3 = com.heytap.accessory.utils.ServiceXmlReader.class
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L81
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Throwable -> L35
            int r5 = r7.length     // Catch: java.lang.Throwable -> L35
            r6 = 0
            r4.<init>(r7, r6, r5)     // Catch: java.lang.Throwable -> L35
            org.xmlpull.v1.XmlPullParserFactory r7 = org.xmlpull.v1.XmlPullParserFactory.newInstance()     // Catch: java.lang.Throwable -> L35 org.xmlpull.v1.XmlPullParserException -> La1
            r5 = 1
            r7.setNamespaceAware(r5)     // Catch: java.lang.Throwable -> L35 org.xmlpull.v1.XmlPullParserException -> La1
            org.xmlpull.v1.XmlPullParser r7 = r7.newPullParser()     // Catch: java.lang.Throwable -> L35 org.xmlpull.v1.XmlPullParserException -> La1
            if (r7 == 0) goto L38
            java.io.StringReader r6 = new java.io.StringReader     // Catch: java.lang.Throwable -> L35 org.xmlpull.v1.XmlPullParserException -> La1
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L35 org.xmlpull.v1.XmlPullParserException -> La1
            r7.setInput(r6)     // Catch: java.lang.Throwable -> L35 org.xmlpull.v1.XmlPullParserException -> La1
            goto L38
        L35:
            r7 = move-exception
            goto La9
        L38:
            if (r7 != 0) goto L3d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            monitor-exit(r0)
            return r1
        L3d:
            com.heytap.accessory.utils.parser.ServiceProfileBuilder r1 = new com.heytap.accessory.utils.parser.ServiceProfileBuilder     // Catch: java.lang.Throwable -> L35
            r1.<init>()     // Catch: java.lang.Throwable -> L35
            com.heytap.accessory.bean.ServiceProfile r4 = new com.heytap.accessory.bean.ServiceProfile     // Catch: java.lang.Throwable -> L35
            r4.<init>()     // Catch: java.lang.Throwable -> L35
            r1.a = r4     // Catch: java.lang.Throwable -> L35
            int r4 = r7.getEventType()     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L65
        L4d:
            if (r4 == r5) goto L72
            r6 = 3
            if (r4 != r6) goto L67
            boolean r4 = com.heytap.accessory.utils.parser.ServiceProfileBuilder.isEnd(r7)     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L65
            if (r4 == 0) goto L6d
            com.heytap.accessory.bean.ServiceProfile r4 = r1.a     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L65
            r2.add(r4)     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L65
            com.heytap.accessory.bean.ServiceProfile r4 = new com.heytap.accessory.bean.ServiceProfile     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L65
            r4.<init>()     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L65
            r1.a = r4     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L65
            goto L6d
        L65:
            r7 = move-exception
            goto L9b
        L67:
            r6 = 2
            if (r4 != r6) goto L6d
            r1.parse(r7)     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L65
        L6d:
            int r4 = r7.next()     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L65
            goto L4d
        L72:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            boolean r7 = r2.isEmpty()     // Catch: java.lang.Throwable -> L81
            if (r7 == 0) goto L83
            java.lang.String r7 = "ServiceXmlReader"
            java.lang.String r1 = "End parse profile: Unable to parse the accessory services configuration file"
            com.heytap.accessory.logging.SdkLog.w(r7, r1)     // Catch: java.lang.Throwable -> L81
            goto L99
        L81:
            r7 = move-exception
            goto Lab
        L83:
            java.lang.String r7 = "ServiceXmlReader"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L81
            r1.<init>()     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = "End parse profile:"
            r1.append(r3)     // Catch: java.lang.Throwable -> L81
            r1.append(r2)     // Catch: java.lang.Throwable -> L81
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L81
            com.heytap.accessory.logging.SdkLog.d(r7, r1)     // Catch: java.lang.Throwable -> L81
        L99:
            monitor-exit(r0)
            return r2
        L9b:
            com.heytap.accessory.utils.ResourceParserException r1 = new com.heytap.accessory.utils.ResourceParserException     // Catch: java.lang.Throwable -> L35
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L35
            throw r1     // Catch: java.lang.Throwable -> L35
        La1:
            com.heytap.accessory.utils.ResourceParserException r7 = new com.heytap.accessory.utils.ResourceParserException     // Catch: java.lang.Throwable -> L35
            java.lang.String r1 = "XmlPullParserFactory Exception for Accssory Service profile XML file"
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L35
            throw r7     // Catch: java.lang.Throwable -> L35
        La9:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            throw r7     // Catch: java.lang.Throwable -> L81
        Lab:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L81
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.accessory.utils.ServiceXmlReader.parseServicesXML(byte[]):java.util.List");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(1:14)(5:33|10|31|16|(2:23|(1:(2:28|37)(2:29|30))(2:26|36))(2:22|35))|15|31|16|(0)|23|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        com.heytap.accessory.logging.SdkLog.e("ServiceXmlReader", "get serviceConfig failed", r5);
        r5 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String[] a(java.lang.String r6) {
        /*
            r5 = this;
            boolean r0 = com.heytap.accessory.Initializer.useOAFApp()
            java.lang.String r1 = "ServiceXmlReader"
            r2 = 0
            if (r0 == 0) goto L11
            java.lang.String r0 = "com.heytap.accessory"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L23
        L11:
            boolean r0 = com.heytap.accessory.Initializer.useOAFApp()
            if (r0 == 0) goto L33
            android.content.Context r0 = r5.a
            java.lang.String r0 = r0.getPackageName()
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L33
        L23:
            android.content.Context r0 = r5.a     // Catch: com.heytap.accessory.utils.ResourceParserException -> L2c
            java.lang.String r3 = "InternalAccessoryServicesLocation"
            java.lang.String r0 = com.heytap.accessory.utils.XmlReader.getMetaDataLocation(r0, r6, r3)     // Catch: com.heytap.accessory.utils.ResourceParserException -> L2c
            goto L39
        L2c:
            r0 = move-exception
            java.lang.String r3 = "get internalServiceConfig failed"
            com.heytap.accessory.logging.SdkLog.e(r1, r3, r0)
            goto L38
        L33:
            java.lang.String r0 = "no need to get internal config in third app"
            com.heytap.accessory.logging.SdkLog.w(r1, r0)
        L38:
            r0 = r2
        L39:
            android.content.Context r5 = r5.a     // Catch: com.heytap.accessory.utils.ResourceParserException -> L42
            java.lang.String r3 = "AccessoryServicesLocation"
            java.lang.String r5 = com.heytap.accessory.utils.XmlReader.getMetaDataLocation(r5, r6, r3)     // Catch: com.heytap.accessory.utils.ResourceParserException -> L42
            goto L49
        L42:
            r5 = move-exception
            java.lang.String r6 = "get serviceConfig failed"
            com.heytap.accessory.logging.SdkLog.e(r1, r6, r5)
            r5 = r2
        L49:
            if (r0 != 0) goto L53
            if (r5 != 0) goto L53
            java.lang.String r5 = "No meta data found with key:AccessoryServicesLocation"
            com.heytap.accessory.logging.SdkLog.e(r1, r5)
            goto La0
        L53:
            java.lang.String r6 = "internalServiceConfig : "
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L68
            if (r5 != 0) goto L68
            java.lang.String[] r5 = new java.lang.String[r3]
            r5[r2] = r0
            java.lang.String r6 = r6.concat(r0)
            com.heytap.accessory.logging.SdkLog.i(r1, r6)
            r2 = r5
            goto La0
        L68:
            if (r0 != 0) goto L81
            java.lang.String[] r6 = new java.lang.String[r3]
            r6[r2] = r5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "serviceConfig : "
            r0.<init>(r2)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            com.heytap.accessory.logging.SdkLog.i(r1, r5)
            r2 = r6
            goto La0
        L81:
            r4 = 2
            java.lang.String[] r4 = new java.lang.String[r4]
            r4[r2] = r5
            r4[r3] = r0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r6)
            r2.append(r0)
            java.lang.String r6 = " serviceConfig : "
            r2.append(r6)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            com.heytap.accessory.logging.SdkLog.i(r1, r5)
            r2 = r4
        La0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.accessory.utils.ServiceXmlReader.a(java.lang.String):java.lang.String[]");
    }

    public final synchronized byte[][] readXml(String str) {
        String[] strArrA = a(str);
        if (strArrA == null) {
            SdkLog.w("ServiceXmlReader", "configFileLocationGroup is empty,config error with " + str);
            return null;
        }
        byte[][] bArr = new byte[strArrA.length][];
        for (int i = 0; i < strArrA.length; i++) {
            String str2 = strArrA[i];
            if (str2 != null) {
                bArr[i] = XmlReader.readResOrAssertXml(this.a, str, str2);
            }
        }
        return bArr;
    }
}
