package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.R;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchData;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RomUpdateUtils {
    private static final String TAG = "RomUpdateUtils";
    public static final String TAG_ACTIVITY = "activity";
    public static final String TAG_APP = "app";
    public static final String TAG_PKG = "pkg";
    public static final RomUpdateUtils INSTANCE = new RomUpdateUtils();
    private static final Object lock = new Object();

    public static final void loadLocalXml(Context context) {
        synchronized (lock) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            File file = new File(context.getFilesDir(), QuickLaunchData.KGD_QUICK_LAUNCH_CONFIG_NAME);
            if (file.exists()) {
                FileReader fileReader = new FileReader(file);
                try {
                    XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                    xmlPullParserNewPullParser.setInput(fileReader);
                    parseXml(context, xmlPullParserNewPullParser);
                    CloseableKt.closeFinally(fileReader, null);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "RomUpdateUtils-->".concat("load duration = " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms"));
                    }
                } finally {
                }
            } else {
                XmlResourceParser xml = context.getResources().getXml(R.xml.sys_keyguard_quick_launch_config);
                try {
                    XmlResourceParser xmlResourceParser = xml;
                    xmlResourceParser.getClass();
                    parseXml(context, xmlResourceParser);
                    AutoCloseableKt.closeFinally(xml, null);
                    if (LogUtil.getNormalDebug()) {
                        Log.d("SystemUi--Keyguard", "RomUpdateUtils-->".concat("load duration = " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms"));
                    }
                } finally {
                }
            }
        }
    }

    public static final void parseXml(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int eventType = xmlPullParser.getEventType();
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        String strNextText = "";
        String strNextText2 = strNextText;
        while (eventType != 1) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name != null) {
                    int iHashCode = name.hashCode();
                    if (iHashCode != -1655966961) {
                        if (iHashCode != 96801) {
                            if (iHashCode == 111052 && name.equals("pkg") && z) {
                                strNextText = xmlPullParser.nextText();
                            }
                        } else if (name.equals("app")) {
                            strNextText = "";
                            strNextText2 = strNextText;
                            z = true;
                        }
                    } else if (name.equals("activity") && z) {
                        strNextText2 = xmlPullParser.nextText();
                    }
                }
            } else if (eventType == 3 && Intrinsics.areEqual(xmlPullParser.getName(), "app")) {
                if (z && !TextUtils.isEmpty(strNextText)) {
                    ItemInfo itemInfo = new ItemInfo(0, 0);
                    itemInfo.setPackageName(strNextText);
                    itemInfo.setClassName(strNextText2);
                    arrayList.add(itemInfo);
                }
                z = false;
                strNextText = "";
                strNextText2 = strNextText;
            }
            eventType = xmlPullParser.next();
        }
        FpQLHelper.Companion.getInstance(context).updateAppBlackList(arrayList);
    }

    public final Object getLock() {
        return lock;
    }
}
