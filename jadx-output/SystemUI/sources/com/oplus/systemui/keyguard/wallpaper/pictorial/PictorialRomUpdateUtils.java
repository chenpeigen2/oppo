package com.oplus.systemui.keyguard.wallpaper.pictorial;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.aod.utils.NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PictorialRomUpdateUtils {
    public static final PictorialRomUpdateUtils INSTANCE = new PictorialRomUpdateUtils();
    public static final String KGD_PICTORIAL_CONFIG_LIST = "sys_systemui_pictorial_config_list";
    public static final String KGD_PICTORIAL_CONFIG_NAME = "sys_systemui_pictorial_config_list.xml";
    public static final String TAG = "PictorialRomUpdateUtils";

    public static final List<PictorialAppInfo> loadLocalConfiguration(Context context) throws IOException {
        List<PictorialAppInfo> xml;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(context.getFilesDir(), KGD_PICTORIAL_CONFIG_NAME);
        List<PictorialAppInfo> list = null;
        if (file.exists()) {
            FileReader fileReader = new FileReader(file);
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                xmlPullParserNewPullParser.setInput(fileReader);
                xml = parseXml(context, xmlPullParserNewPullParser);
                CloseableKt.closeFinally(fileReader, null);
            } finally {
            }
        } else {
            try {
                InputStream inputStreamOpen = context.getResources().getAssets().open(KGD_PICTORIAL_CONFIG_NAME);
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen);
                    XmlPullParser xmlPullParserNewPullParser2 = XmlPullParserFactory.newInstance().newPullParser();
                    xmlPullParserNewPullParser2.setInput(inputStreamReader);
                    List<PictorialAppInfo> xml2 = parseXml(context, xmlPullParserNewPullParser2);
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    list = xml2;
                } finally {
                }
            } catch (IOException unused) {
            }
            xml = list;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(SystemClock.elapsedRealtime() - jElapsedRealtime, "load duration = ", "ms", "PictorialRomUpdateUtils-->"));
        }
        return xml;
    }

    public static final void parsePictorialConfiguration(Context context, String str) {
        StringReader stringReader = new StringReader(str);
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                xmlPullParserNewPullParser.setInput(stringReader);
                List<PictorialAppInfo> xml = parseXml(context, xmlPullParserNewPullParser);
                stringReader.close();
                ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).updateRomConfigForRus(xml);
            } catch (Throwable th) {
                try {
                    stringReader.close();
                } catch (IOException e) {
                    LogUtil.e(LogUtil.TAG_AV, TAG, "Got execption parsing permissions:", e);
                }
                throw th;
            }
        } catch (XmlPullParserException e2) {
            LogUtil.e(LogUtil.TAG_AV, TAG, "Got execption parsing permissions:", e2);
        }
        try {
            stringReader.close();
        } catch (IOException e3) {
            LogUtil.e(LogUtil.TAG_AV, TAG, "Got execption parsing permissions:", e3);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final List parseXml(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int eventType = xmlPullParser.getEventType();
        ArrayList arrayList = new ArrayList();
        PictorialAppInfo pictorialAppInfo = null;
        while (eventType != 1) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name != null) {
                    switch (name.hashCode()) {
                        case -1377758231:
                            if (!name.equals(PictorialAppInfo.BURIED) || pictorialAppInfo == null) {
                                break;
                            } else {
                                pictorialAppInfo.setBuried(Boolean.parseBoolean(xmlPullParser.nextText()));
                                break;
                            }
                        case -1298848381:
                            if (!name.equals("enable") || pictorialAppInfo == null) {
                                break;
                            } else {
                                try {
                                    pictorialAppInfo.setEnable(Boolean.parseBoolean(xmlPullParser.nextText()));
                                    break;
                                } catch (IOException unused) {
                                    pictorialAppInfo.setEnable(false);
                                    break;
                                } catch (XmlPullParserException unused2) {
                                    pictorialAppInfo.setEnable(false);
                                    break;
                                }
                            }
                            break;
                        case 3355:
                            if (!name.equals(PictorialAppInfo.ID) || pictorialAppInfo == null) {
                                break;
                            } else {
                                pictorialAppInfo.setId(Integer.parseInt(xmlPullParser.nextText()));
                                break;
                            }
                        case 96801:
                            if (!name.equals("app")) {
                                break;
                            } else {
                                pictorialAppInfo = new PictorialAppInfo("", context);
                                break;
                            }
                        case 111052:
                            if (!name.equals("pkg") || pictorialAppInfo == null) {
                                break;
                            } else {
                                pictorialAppInfo.setPkgName(xmlPullParser.nextText());
                                break;
                            }
                            break;
                        case 3560248:
                            if (!name.equals(PictorialAppInfo.TIPS) || pictorialAppInfo == null) {
                                break;
                            } else {
                                pictorialAppInfo.setShowTipsFeatherSupport(Boolean.parseBoolean(xmlPullParser.nextText()));
                                break;
                            }
                        case 94746189:
                            if (!name.equals("clear") || pictorialAppInfo == null) {
                                break;
                            } else {
                                pictorialAppInfo.setClearable(Boolean.parseBoolean(xmlPullParser.nextText()));
                                break;
                            }
                            break;
                        case 109780401:
                            if (!name.equals(PictorialAppInfo.STYLE) || pictorialAppInfo == null) {
                                break;
                            } else {
                                pictorialAppInfo.setStyle(Integer.parseInt(xmlPullParser.nextText()));
                                break;
                            }
                            break;
                    }
                }
            } else if (eventType == 3 && Intrinsics.areEqual(xmlPullParser.getName(), "app")) {
                if (pictorialAppInfo != null) {
                    arrayList.add(pictorialAppInfo);
                }
                pictorialAppInfo = null;
            }
            eventType = xmlPullParser.next();
        }
        return arrayList;
    }
}
