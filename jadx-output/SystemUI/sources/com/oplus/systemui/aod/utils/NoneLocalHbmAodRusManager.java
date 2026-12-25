package com.oplus.systemui.aod.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.util.Log;
import com.oplus.systemui.aod.sensor.backlight.OplusPanoramicAODLightController;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import kotlin.Pair;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NoneLocalHbmAodRusManager {
    private static final String COLUMN_NAME_XML = "xml";
    public static final String DISPLAY_BRIGHTNESS_APP_LIST = "display_brightness_app_list";
    private static final String DISPLAY_FILE_PATH = "/my_product/vendor/etc/display_brightness_app_list.xml";
    private static final String KEY_ENTER_PANORAMIC_AOD_NON_LOCAL_HBM_LIMIT_NIT = "panoramic_aod_non_local_hbm_limit_nit_enter";
    private static final String KEY_LEAVE_PANORAMIC_AOD_NON_LOCAL_HBM_LIMIT_NIT = "panoramic_aod_non_local_hbm_limit_nit_leave";
    private static final String KEY_PANORAMIC_AOD_NON_LOCAL_HBM_LIMIT_VERSION = "panoramic_aod_non_local_hbm_limit_version";
    private static final String SP_NON_LOCAL_HBM = "aod_non_local_hbm";
    private static final String TAG = "NoneLocalHbmAodRusManager";
    private static final String TAG_NIT = "nit";
    private static final String TAG_PANORAMIC_AOD_LIMIT_NIT = "Panoramic_AOD_limit_nit";
    private static final String TAG_VERSION = "version";
    private static volatile NoneLocalHbmAodRusManager sInstance;
    public volatile long currentVersion;
    public static final Companion Companion = new Companion();
    public static final Uri ROM_UPDATE_CONTENT_URI = Uri.parse("content://com.oplus.romupdate.provider.db/update_list");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final NoneLocalHbmAodRusManager getInstance() {
            if (NoneLocalHbmAodRusManager.sInstance == null) {
                synchronized (NoneLocalHbmAodRusManager.class) {
                    if (NoneLocalHbmAodRusManager.sInstance == null) {
                        NoneLocalHbmAodRusManager noneLocalHbmAodRusManager = new NoneLocalHbmAodRusManager();
                        noneLocalHbmAodRusManager.currentVersion = -1L;
                        NoneLocalHbmAodRusManager.sInstance = noneLocalHbmAodRusManager;
                    }
                }
            }
            return NoneLocalHbmAodRusManager.sInstance;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008a A[Catch: all -> 0x0070, SQLException -> 0x0076, IllegalArgumentException -> 0x007b, SecurityException -> 0x0080, RemoteException -> 0x0085, TRY_LEAVE, TryCatch #16 {SQLException -> 0x0076, RemoteException -> 0x0085, IllegalArgumentException -> 0x007b, SecurityException -> 0x0080, all -> 0x0070, blocks: (B:21:0x005d, B:23:0x0063, B:34:0x008a), top: B:128:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e1 A[Catch: IllegalStateException -> 0x009f, PHI: r5 r6 r9
  0x00e1: PHI (r5v15 ??) = (r5v12 ??), (r5v13 ??), (r5v16 ??) binds: [B:73:0x0105, B:92:0x014f, B:62:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00e1: PHI (r6v12 ??) = (r6v9 ??), (r6v10 ??), (r6v13 ??) binds: [B:73:0x0105, B:92:0x014f, B:62:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00e1: PHI (r9v15 android.database.Cursor) = (r9v12 android.database.Cursor), (r9v13 android.database.Cursor), (r9v16 android.database.Cursor) binds: [B:73:0x0105, B:92:0x014f, B:62:0x00df] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #14 {IllegalStateException -> 0x009f, blocks: (B:41:0x009b, B:63:0x00e1, B:82:0x0127), top: B:118:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0127 A[Catch: IllegalStateException -> 0x009f, TRY_ENTER, TRY_LEAVE, TryCatch #14 {IllegalStateException -> 0x009f, blocks: (B:41:0x009b, B:63:0x00e1, B:82:0x0127), top: B:118:0x0022 }] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [com.oplus.systemui.common.appsettings.OplusAbstractAppSettingsHandler$start$1$1] */
    /* JADX WARN: Type inference failed for: r5v12, types: [com.oplus.systemui.common.appsettings.OplusAbstractAppSettingsHandler$start$1$1] */
    /* JADX WARN: Type inference failed for: r5v13, types: [com.oplus.systemui.common.appsettings.OplusAbstractAppSettingsHandler$start$1$1] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [com.oplus.systemui.common.appsettings.OplusAbstractAppSettingsHandler$start$1$1] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [com.oplus.systemui.statusbar.phone.OplusOnePartProvider$failedBundle$1] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [android.content.ContentProviderClient] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getDataFromProvider(android.content.Context r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.utils.NoneLocalHbmAodRusManager.getDataFromProvider(android.content.Context):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair parseNit(java.lang.String r15) {
        /*
            java.lang.String r0 = "parseNit got exception:"
            java.lang.String r1 = "NoneLocalHbmAodRusManager"
            r2 = 0
            java.lang.Float r3 = java.lang.Float.valueOf(r2)
            java.lang.String r4 = "SystemUi--Aod"
            java.lang.String r5 = "Aod"
            if (r15 == 0) goto Lce
            int r6 = r15.length()
            if (r6 != 0) goto L18
            goto Lce
        L18:
            long r6 = android.os.SystemClock.elapsedRealtime()
            java.io.StringReader r3 = new java.io.StringReader     // Catch: java.io.IOException -> L8d org.xmlpull.v1.XmlPullParserException -> L8f
            r3.<init>(r15)     // Catch: java.io.IOException -> L8d org.xmlpull.v1.XmlPullParserException -> L8f
            org.xmlpull.v1.XmlPullParserFactory r15 = org.xmlpull.v1.XmlPullParserFactory.newInstance()     // Catch: java.lang.Throwable -> L85
            org.xmlpull.v1.XmlPullParser r15 = r15.newPullParser()     // Catch: java.lang.Throwable -> L85
            r15.setInput(r3)     // Catch: java.lang.Throwable -> L85
            java.lang.String r8 = "Panoramic_AOD_limit_nit"
            int r9 = r15.getEventType()     // Catch: java.lang.Throwable -> L85
            r10 = 0
            r11 = r10
        L34:
            r12 = 0
            r13 = 1
            if (r9 == r13) goto L77
            r14 = 2
            if (r9 == r14) goto L4b
            r12 = 3
            if (r9 == r12) goto L3f
            goto L79
        L3f:
            java.lang.String r9 = r15.getName()     // Catch: java.lang.Throwable -> L85
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r8)     // Catch: java.lang.Throwable -> L85
            if (r9 == 0) goto L79
            r11 = r10
            goto L79
        L4b:
            java.lang.String r9 = r15.getName()     // Catch: java.lang.Throwable -> L85
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r8)     // Catch: java.lang.Throwable -> L85
            if (r14 == 0) goto L57
            r11 = r13
            goto L79
        L57:
            if (r11 == 0) goto L79
            java.lang.String r13 = "nit"
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r13)     // Catch: java.lang.Throwable -> L85
            if (r9 == 0) goto L79
            java.lang.String r15 = r15.nextText()     // Catch: java.lang.Throwable -> L85
            if (r15 == 0) goto L77
            java.lang.CharSequence r15 = kotlin.text.StringsKt__StringsKt.trim(r15)     // Catch: java.lang.Throwable -> L85
            java.lang.String r15 = r15.toString()     // Catch: java.lang.Throwable -> L85
            if (r15 == 0) goto L77
            java.lang.Float r15 = kotlin.text.StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(r15)     // Catch: java.lang.Throwable -> L85
            goto L7e
        L77:
            r15 = r12
            goto L7e
        L79:
            int r9 = r15.next()     // Catch: java.lang.Throwable -> L85
            goto L34
        L7e:
            if (r15 == 0) goto L87
            float r15 = r15.floatValue()     // Catch: java.lang.Throwable -> L85
            goto L88
        L85:
            r15 = move-exception
            goto L91
        L87:
            r15 = r2
        L88:
            kotlin.io.CloseableKt.closeFinally(r3, r12)     // Catch: java.io.IOException -> L8d org.xmlpull.v1.XmlPullParserException -> L8f
            r2 = r15
            goto La0
        L8d:
            r15 = move-exception
            goto L97
        L8f:
            r15 = move-exception
            goto L9c
        L91:
            throw r15     // Catch: java.lang.Throwable -> L92
        L92:
            r8 = move-exception
            kotlin.io.CloseableKt.closeFinally(r3, r15)     // Catch: java.io.IOException -> L8d org.xmlpull.v1.XmlPullParserException -> L8f
            throw r8     // Catch: java.io.IOException -> L8d org.xmlpull.v1.XmlPullParserException -> L8f
        L97:
            com.oplusos.systemui.common.util.LogUtil.e(r5, r1, r0, r15)
        L9a:
            r15 = r2
            goto La0
        L9c:
            com.oplusos.systemui.common.util.LogUtil.e(r5, r1, r0, r15)
            goto L9a
        La0:
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto Lc0
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r5)
            if (r0 == 0) goto Lc0
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r0 = r0 - r6
            java.lang.String r3 = "ms"
            java.lang.String r5 = "NoneLocalHbmAodRusManager-->"
            java.lang.String r6 = "parseNit duration = "
            java.lang.String r0 = com.oplus.systemui.aod.utils.NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(r0, r6, r3, r5)
            android.util.Log.d(r4, r0)
        Lc0:
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.Float r1 = java.lang.Float.valueOf(r2)
            java.lang.Float r15 = java.lang.Float.valueOf(r15)
            r0.<init>(r1, r15)
            return r0
        Lce:
            boolean r15 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r15 == 0) goto Ldf
            boolean r15 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r5)
            if (r15 == 0) goto Ldf
            java.lang.String r15 = "NoneLocalHbmAodRusManager-->parseNit content is null or empty"
            android.util.Log.d(r4, r15)
        Ldf:
            kotlin.Pair r15 = new kotlin.Pair
            r15.<init>(r3, r3)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.utils.NoneLocalHbmAodRusManager.parseNit(java.lang.String):kotlin.Pair");
    }

    public static long parseVersion(String str) {
        if (str == null || str.length() == 0) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "NoneLocalHbmAodRusManager-->parseVersion content is null or empty");
            }
            return 0L;
        }
        StringReader stringReader = new StringReader(str);
        try {
            try {
                try {
                    XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                    xmlPullParserNewPullParser.setInput(stringReader);
                    for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                        if (eventType == 2 && Intrinsics.areEqual(xmlPullParserNewPullParser.getName(), TAG_VERSION)) {
                            xmlPullParserNewPullParser.next();
                            String text = xmlPullParserNewPullParser.getText();
                            if (text != null) {
                                long j = Long.parseLong(text);
                                CloseableKt.closeFinally(stringReader, null);
                                return j;
                            }
                        }
                    }
                } finally {
                }
            } catch (NumberFormatException e) {
                LogUtil.e(LogUtil.TAG_AOD, TAG, "parseVersion Got NumberFormatException.", e);
            }
        } catch (IOException e2) {
            LogUtil.e(LogUtil.TAG_AOD, TAG, "parseVersion Got IOException.", e2);
        } catch (XmlPullParserException e3) {
            LogUtil.e(LogUtil.TAG_AOD, TAG, "parseVersion Got XmlPullParserException.", e3);
        }
        CloseableKt.closeFinally(stringReader, null);
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ae A[Catch: IOException -> 0x00a5, PHI: r6
  0x00ae: PHI (r6v6 java.io.BufferedReader) = (r6v5 java.io.BufferedReader), (r6v7 java.io.BufferedReader) binds: [B:50:0x00ac, B:59:0x00d9] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #6 {IOException -> 0x00a5, blocks: (B:45:0x00a1, B:49:0x00a9, B:51:0x00ae, B:56:0x00d1, B:58:0x00d6), top: B:73:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e7 A[Catch: IOException -> 0x00e3, TryCatch #8 {IOException -> 0x00e3, blocks: (B:63:0x00df, B:67:0x00e7, B:69:0x00ec), top: B:75:0x00df }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ec A[Catch: IOException -> 0x00e3, TRY_LEAVE, TryCatch #8 {IOException -> 0x00e3, blocks: (B:63:0x00df, B:67:0x00e7, B:69:0x00ec), top: B:75:0x00df }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.StringBuffer] */
    /* JADX WARN: Type inference failed for: r9v2, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String readFromFile(java.io.File r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.utils.NoneLocalHbmAodRusManager.readFromFile(java.io.File):java.lang.String");
    }

    public static void saveData(SharedPreferences sharedPreferences, long j, Pair pair) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "NoneLocalHbmAodRusManager-->".concat("saveData version = " + j + ", limitNit = " + pair));
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong(KEY_PANORAMIC_AOD_NON_LOCAL_HBM_LIMIT_VERSION, j);
        editorEdit.putFloat(KEY_ENTER_PANORAMIC_AOD_NON_LOCAL_HBM_LIMIT_NIT, ((Number) pair.getFirst()).floatValue());
        editorEdit.putFloat(KEY_LEAVE_PANORAMIC_AOD_NON_LOCAL_HBM_LIMIT_NIT, ((Number) pair.getSecond()).floatValue());
        editorEdit.apply();
    }

    private final void setLimitNit(Pair<Float, Float> pair) {
        OplusPanoramicAODLightController.Companion companion = OplusPanoramicAODLightController.Companion;
        companion.setLimitNitWhenEnterNonLocalHbmPanoramicAod(pair.getFirst().floatValue());
        companion.setLimitNitWhenLeaveNonLocalHbmPanoramicAod(pair.getSecond().floatValue());
    }

    public final synchronized void checkRemoteData(Context context) {
        try {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp()) {
                String dataFromProvider = getDataFromProvider(context);
                long version = parseVersion(dataFromProvider);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "NoneLocalHbmAodRusManager-->".concat("checkRemoteData remoteVersion = " + version + ", currentVersion = " + this.currentVersion));
                }
                if (version > 0 && version > this.currentVersion) {
                    this.currentVersion = version;
                    Pair<Float, Float> nit = parseNit(dataFromProvider);
                    saveData(context.getSharedPreferences(SP_NON_LOCAL_HBM, 0), this.currentVersion, nit);
                    setLimitNit(nit);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "NoneLocalHbmAodRusManager-->".concat("checkRemoteData to nit " + nit));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void initNonLocalHbmPanoramicAodLimit(Context context) {
        long j;
        Pair<Float, Float> pair;
        Float fValueOf = Float.valueOf(0.0f);
        synchronized (this) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (!KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp()) {
                LogUtil.i$default(LogUtil.TAG_AOD, TAG, "initNonLocalHbmPanoramicAodLimit not support", null, 8);
                return;
            }
            String fromFile = readFromFile(new File(DISPLAY_FILE_PATH));
            long version = parseVersion(fromFile);
            SharedPreferences sharedPreferences = context.getSharedPreferences(SP_NON_LOCAL_HBM, 0);
            long j2 = sharedPreferences.getLong(KEY_PANORAMIC_AOD_NON_LOCAL_HBM_LIMIT_VERSION, 0L);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                j = 0;
                Log.d("SystemUi--Aod", "NoneLocalHbmAodRusManager-->".concat("initNonLocalHbmPanoramicAodLimit spVersion = " + j2 + ", localVersion = " + version));
            } else {
                j = 0;
            }
            if (j2 == j || version > j2) {
                this.currentVersion = version;
                Pair<Float, Float> nit = parseNit(fromFile);
                pair = nit.getFirst().floatValue() <= 0.0f ? new Pair<>(fValueOf, fValueOf) : nit;
                saveData(sharedPreferences, this.currentVersion, pair);
            } else {
                this.currentVersion = j2;
                pair = new Pair<>(Float.valueOf(sharedPreferences.getFloat(KEY_ENTER_PANORAMIC_AOD_NON_LOCAL_HBM_LIMIT_NIT, 0.0f)), Float.valueOf(sharedPreferences.getFloat(KEY_LEAVE_PANORAMIC_AOD_NON_LOCAL_HBM_LIMIT_NIT, 0.0f)));
            }
            setLimitNit(pair);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "NoneLocalHbmAodRusManager-->".concat("initNonLocalHbmPanoramicAodLimit  currentVersion = " + this.currentVersion + ", limitNit = " + pair));
            }
        }
    }
}
