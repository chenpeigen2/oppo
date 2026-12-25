package com.oplus.splitscreen;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.ComponentName;
import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Xml;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.internal.util.XmlUtils;
import com.oplus.settings.OplusSettings;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.nio.charset.StandardCharsets;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SplitScreenAppConfig {
    public Context mContext;
    public long mCurVersion;
    public boolean mInit;
    public boolean mIsLargeScreenDevice;
    public Object mLock;
    public ArrayMap mMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class LazyHolder {
        public static final SplitScreenAppConfig INSTANCE;

        static {
            SplitScreenAppConfig splitScreenAppConfig = new SplitScreenAppConfig();
            splitScreenAppConfig.mLock = new Object();
            splitScreenAppConfig.mMap = new ArrayMap();
            splitScreenAppConfig.mCurVersion = 1L;
            splitScreenAppConfig.mIsLargeScreenDevice = SplitToggleHelper.getInstance().mHasLargeScreenFeature;
            VarHandle.storeStoreFence();
            INSTANCE = splitScreenAppConfig;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class VerticalSplitItem extends Item {
        public boolean mDisable;

        @Override // com.oplus.splitscreen.SplitScreenAppConfig.Item
        public final String toString() {
            StringBuilder sb = new StringBuilder("VerticalSplitItem{Tag=");
            sb.append(getTag());
            sb.append(", disable=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.mDisable, '}');
        }
    }

    public static void $r8$lambda$que4l5tEd0osFGAfS_KiSyRSvEY(SplitScreenAppConfig splitScreenAppConfig) throws IOException {
        boolean z = true;
        long configVersion = splitScreenAppConfig.getConfigVersion("config/sys_wms_split_app.xml", true);
        long configVersion2 = splitScreenAppConfig.getConfigVersion(splitScreenAppConfig.getDefaultConfigPath(), false);
        if (configVersion < configVersion2) {
            z = false;
            configVersion = configVersion2;
        }
        if (configVersion <= splitScreenAppConfig.mCurVersion) {
            return;
        }
        splitScreenAppConfig.mCurVersion = configVersion;
        InputStream config = null;
        try {
            try {
                config = z ? OplusSettings.readConfig(splitScreenAppConfig.mContext, "config/sys_wms_split_app.xml", 0) : new FileInputStream(splitScreenAppConfig.getDefaultConfigPath());
                splitScreenAppConfig.readConfigsFromXML(config);
                if (config != null) {
                    config.close();
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            if (config != null) {
                config.close();
            }
        } catch (Throwable th) {
            if (config != null) {
                try {
                    config.close();
                } catch (Exception unused3) {
                }
            }
            throw th;
        }
    }

    private String getDefaultConfigPath() {
        return this.mIsLargeScreenDevice ? "/system_ext/oplus/sys_wms_split_app_ps.xml" : "/system_ext/oplus/sys_wms_split_app.xml";
    }

    public static SplitScreenAppConfig getInstance() {
        return LazyHolder.INSTANCE;
    }

    public final long getConfigVersion(String str, boolean z) throws IOException {
        long j = 0;
        if (!TextUtils.isEmpty(str)) {
            InputStream config = null;
            try {
                try {
                    try {
                        config = z ? OplusSettings.readConfig(this.mContext, str, 0) : new FileInputStream(str);
                        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                        xmlPullParserNewPullParser.setInput(config, StandardCharsets.UTF_8.name());
                        for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                            if (eventType == 2) {
                                String strTrim = xmlPullParserNewPullParser.getName().trim();
                                if (ClockSecondsStatisticsUtil.SOURCE_SETTINGS.equals(strTrim)) {
                                    String stringAttribute = XmlUtils.readStringAttribute(xmlPullParserNewPullParser, "type");
                                    if (this.mIsLargeScreenDevice && (TextUtils.isEmpty(stringAttribute) || !"largescreen".equals(stringAttribute))) {
                                        if (config != null) {
                                            try {
                                                config.close();
                                            } catch (Exception unused) {
                                            }
                                            return 0L;
                                        }
                                    }
                                }
                                if ("version".equals(strTrim)) {
                                    xmlPullParserNewPullParser.next();
                                    try {
                                        j = Long.parseLong(xmlPullParserNewPullParser.getText().trim());
                                    } catch (NumberFormatException e) {
                                        Log.e("SplitScreenAppConfig", "parse version error", e);
                                    }
                                    if (config != null) {
                                        try {
                                            config.close();
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    return j;
                                }
                            }
                        }
                        if (config != null) {
                            config.close();
                            return 0L;
                        }
                    } catch (Exception e2) {
                        Log.e("SplitScreenAppConfig", "getConfigVersion error", e2);
                        if (config != null) {
                            config.close();
                        }
                    }
                } catch (Throwable th) {
                    if (config != null) {
                        try {
                            config.close();
                        } catch (Exception unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused4) {
            }
        }
        return 0L;
    }

    public final boolean inDisableFullscreenCaptionList(ComponentName componentName) {
        return this.mMap.containsKey(Item.getTag("disableFullScreenCaption", componentName.getPackageName())) || this.mMap.containsKey(Item.getTag("disableFullScreenCaption", componentName.flattenToShortString()));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void readConfigsFromXML(java.io.InputStream r7) throws org.xmlpull.v1.XmlPullParserException {
        /*
            r6 = this;
            if (r7 != 0) goto L3
            return
        L3:
            org.xmlpull.v1.XmlPullParser r0 = android.util.Xml.newPullParser()     // Catch: java.lang.Exception -> Lb9
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Exception -> Lb9
            java.lang.String r1 = r1.name()     // Catch: java.lang.Exception -> Lb9
            r0.setInput(r7, r1)     // Catch: java.lang.Exception -> Lb9
            java.lang.String r7 = "settings"
            com.android.internal.util.XmlUtils.beginDocument(r0, r7)     // Catch: java.lang.Exception -> Lb9
            android.util.ArrayMap r7 = new android.util.ArrayMap     // Catch: java.lang.Exception -> Lb9
            r7.<init>()     // Catch: java.lang.Exception -> Lb9
            int r1 = r0.getDepth()     // Catch: java.lang.Exception -> Lb9
        L1f:
            boolean r2 = com.android.internal.util.XmlUtils.nextElementWithin(r0, r1)     // Catch: java.lang.Exception -> Lb9
            if (r2 == 0) goto La7
            java.lang.String r2 = r0.getName()     // Catch: java.lang.Exception -> Lb9
            int r3 = r2.hashCode()     // Catch: java.lang.Exception -> Lb9
            switch(r3) {
                case -836631484: goto L6f;
                case 112: goto L56;
                case 3150: goto L4d;
                case 3154575: goto L44;
                case 3450257: goto L3a;
                case 193369987: goto L31;
                default: goto L30;
            }     // Catch: java.lang.Exception -> Lb9
        L30:
            goto L9b
        L31:
            java.lang.String r3 = "disableFullScreenCaption"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lb9
            if (r2 == 0) goto L9b
            goto L5f
        L3a:
            java.lang.String r3 = "psbp"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lb9
            if (r2 == 0) goto L9b
            goto L5f
        L44:
            java.lang.String r3 = "full"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lb9
            if (r2 == 0) goto L9b
            goto L5f
        L4d:
            java.lang.String r3 = "bp"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lb9
            if (r2 == 0) goto L9b
            goto L5f
        L56:
            java.lang.String r3 = "p"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lb9
            if (r2 == 0) goto L9b
        L5f:
            java.lang.String r2 = "attr"
            java.lang.String r2 = com.android.internal.util.XmlUtils.readStringAttribute(r0, r2)     // Catch: java.lang.Exception -> Lb9
            com.oplus.splitscreen.SplitScreenAppConfig$Item r3 = new com.oplus.splitscreen.SplitScreenAppConfig$Item     // Catch: java.lang.Exception -> Lb9
            java.lang.String r4 = r0.getName()     // Catch: java.lang.Exception -> Lb9
            r3.<init>(r4, r2)     // Catch: java.lang.Exception -> Lb9
            goto L9c
        L6f:
            java.lang.String r3 = "vSplit"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lb9
            if (r2 == 0) goto L9b
            java.lang.String r2 = "attr"
            java.lang.String r2 = com.android.internal.util.XmlUtils.readStringAttribute(r0, r2)     // Catch: java.lang.Exception -> Lb9
            java.lang.String r3 = "status"
            java.lang.String r3 = com.android.internal.util.XmlUtils.readStringAttribute(r0, r3)     // Catch: java.lang.Exception -> Lb9
            com.oplus.splitscreen.SplitScreenAppConfig$VerticalSplitItem r4 = new com.oplus.splitscreen.SplitScreenAppConfig$VerticalSplitItem     // Catch: java.lang.Exception -> Lb9
            java.lang.String r5 = r0.getName()     // Catch: java.lang.Exception -> Lb9
            r4.<init>(r5, r2)     // Catch: java.lang.Exception -> Lb9
            java.lang.String r2 = "disable"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lb9
            r4.mDisable = r2     // Catch: java.lang.Exception -> Lb9
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Exception -> Lb9
            r3 = r4
            goto L9c
        L9b:
            r3 = 0
        L9c:
            if (r3 == 0) goto L1f
            java.lang.String r2 = r3.getTag()     // Catch: java.lang.Exception -> Lb9
            r7.put(r2, r3)     // Catch: java.lang.Exception -> Lb9
            goto L1f
        La7:
            java.lang.Object r0 = r6.mLock     // Catch: java.lang.Exception -> Lb9
            monitor-enter(r0)     // Catch: java.lang.Exception -> Lb9
            android.util.ArrayMap r1 = r6.mMap     // Catch: java.lang.Throwable -> Lb6
            r1.clear()     // Catch: java.lang.Throwable -> Lb6
            android.util.ArrayMap r6 = r6.mMap     // Catch: java.lang.Throwable -> Lb6
            r6.putAll(r7)     // Catch: java.lang.Throwable -> Lb6
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb6
            return
        Lb6:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb6
            throw r6     // Catch: java.lang.Exception -> Lb9
        Lb9:
            r6 = move-exception
            java.lang.String r7 = "SplitScreenAppConfig"
            java.lang.String r0 = "readConfigsFromXML error"
            android.util.Log.e(r7, r0, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.splitscreen.SplitScreenAppConfig.readConfigsFromXML(java.io.InputStream):void");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public class Item {
        public final String mAttrPkgName;
        public final String mTagName;

        public Item(String str, String str2) {
            this.mTagName = str;
            this.mAttrPkgName = str2;
        }

        public String getTag() {
            return getTag(this.mTagName, this.mAttrPkgName);
        }

        public String toString() {
            return getTag();
        }

        public static String getTag(String str, String str2) {
            return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str, "/", str2);
        }
    }
}
