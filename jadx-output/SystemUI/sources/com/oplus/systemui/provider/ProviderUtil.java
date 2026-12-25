package com.oplus.systemui.provider;

import android.content.Context;
import android.util.Log;
import com.oplus.systemui.qs.utils.AppQsTileBlackList;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ProviderUtil {
    public static final String AIR_VIEW_CONFIGS_KEY = "apps_airview_configs";
    public static final String DISABLE_STAT_ANIM_NAME = "disable_status_bar_anim";
    public static final ProviderUtil INSTANCE = new ProviderUtil();
    public static final String LIST_ENABLE_TOGGLE = "isOpen";
    public static final String OPLUS_COMPONENT_SAFE = "oplus.permission.OPLUS_COMPONENT_SAFE";
    public static final String PKG_NAME = "pkg";
    public static final String QUICK_SETTINGS_TILE_KEY = "sys_systemui_quicksettingstile_blacklist";
    public static final String QUICK_SETTINGS_TILE_NAME = "sys_systemui_quicksettingstile_blacklist.xml";
    public static final String TAG = "SystemUI.ProviderUtil";

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void downloadDataFromFile(android.content.Context r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.provider.ProviderUtil.downloadDataFromFile(android.content.Context, java.lang.String):void");
    }

    public static final synchronized List<String> getListFromLocalRomUpdateFile(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        if (!Intrinsics.areEqual(str, QUICK_SETTINGS_TILE_KEY)) {
            return arrayList;
        }
        File file = new File(context.getFilesDir(), QUICK_SETTINGS_TILE_NAME);
        if (!file.exists()) {
            return AppQsTileBlackList.getDefaultQuickSettingsBlackList();
        }
        try {
            getServicesList(arrayList, new InputStreamReader(new FileInputStream(file), Charset.defaultCharset()));
            return arrayList;
        } catch (FileNotFoundException unused) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, "Couldn't find or open alarm_filter_packages file " + file, null, 8);
            return null;
        }
    }

    public static final void getServicesList(List list, InputStreamReader inputStreamReader) throws IOException {
        String message;
        StringBuilder sb;
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                xmlPullParserNewPullParser.setInput(inputStreamReader);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                    if (eventType == 2) {
                        if (Intrinsics.areEqual(xmlPullParserNewPullParser.getName(), LIST_ENABLE_TOGGLE)) {
                            String strNextText = xmlPullParserNewPullParser.nextText();
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                                String str = LogUtil.TAG + LogUtil.TAG_COMMON;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(TAG);
                                sb2.append(LogUtil.SEPARATOR);
                                sb2.append("isOpen = " + strNextText);
                                Log.d(str, sb2.toString());
                            }
                        } else if (Intrinsics.areEqual(xmlPullParserNewPullParser.getName(), "pkg") || Intrinsics.areEqual(xmlPullParserNewPullParser.getName(), DISABLE_STAT_ANIM_NAME)) {
                            xmlPullParserNewPullParser.next();
                            String attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "value");
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                                String str2 = LogUtil.TAG + LogUtil.TAG_COMMON;
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(TAG);
                                sb3.append(LogUtil.SEPARATOR);
                                sb3.append("getListFromLocalRomUpdateFile_value = " + attributeValue);
                                Log.d(str2, sb3.toString());
                            }
                            if (attributeValue != null && !attributeValue.equals("")) {
                                list.add(attributeValue);
                            }
                        }
                    }
                }
                try {
                    inputStreamReader.close();
                } catch (IOException e) {
                    e = e;
                    message = e.getMessage();
                    sb = new StringBuilder("Got execption close permReader.");
                    sb.append(message);
                    LogUtil.e(LogUtil.TAG_COMMON, TAG, sb.toString(), e);
                }
            } catch (Throwable th) {
                try {
                    inputStreamReader.close();
                } catch (IOException e2) {
                    LogUtil.e(LogUtil.TAG_COMMON, TAG, "Got execption close permReader." + e2.getMessage(), e2);
                }
                throw th;
            }
        } catch (XmlPullParserException e3) {
            LogUtil.e(LogUtil.TAG_COMMON, TAG, "Got execption parsing permissions." + e3.getMessage(), e3);
            try {
                inputStreamReader.close();
            } catch (IOException e4) {
                e = e4;
                message = e.getMessage();
                sb = new StringBuilder("Got execption close permReader.");
                sb.append(message);
                LogUtil.e(LogUtil.TAG_COMMON, TAG, sb.toString(), e);
            }
        }
    }
}
