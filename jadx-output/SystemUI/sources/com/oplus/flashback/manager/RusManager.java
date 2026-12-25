package com.oplus.flashback.manager;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.util.Xml;
import com.oplus.flashback.base.BgHandlerThread;
import com.oplus.flashback.base.Repository;
import com.oplus.flashback.model.bean.RateLimitInfo;
import com.oplus.flashback.model.bean.RusItemInfo;
import com.oplus.flashback.receivers.RusReceiver;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.utils.LogUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RusManager {
    private static final String ATTR_APP_GAME = "game";
    private static final String ATTR_APP_SIGNATURE_DEBUG = "signature_debug";
    private static final String ATTR_APP_SIGNATURE_RELEASE = "signature_release";
    private static final String ATTR_FLAVOR = "flavor";
    private static final String ATTR_MULTI = "multi";
    private static final String ATTR_NAME = "name";
    private static final String ATTR_PERMITS = "permitsPerSecond";
    private static final String ATTR_REGION = "region";
    private static final String ATTR_SECONDS = "maxBurstSeconds";
    private static final String ATTR_USE_WHITE_LIST_RULE = "useWhiteListRule";
    private static final String COLUMN_NAME_1 = "version";
    private static final String COLUMN_NAME_2 = "xml";
    private static final String DATA_FILE_DIR = "data/system/app_flash_back_config.xml";
    public static final String FILTER_NAME = "app_flash_back_config";
    public static final String TAG = "RusManager";
    private static final String TAG_APP = "app";
    private static final String TAG_BLACK_REGION = "blackRegion";
    private static final String TAG_BLACK_VERSION = "blackVersion";
    private static final String TAG_INTERFACE = "interface";
    private static final String TAG_SUPPORT_REGION = "supportRegion";
    private static final String VERSION = "version";
    private static final HashMap<String, RusItemInfo> appInfoList;
    private static RusItemInfo curRusItemInfo;
    private static final String[] mCosaGameList;
    private static final HashMap<String, Function2> mTagMap;
    public static final RusManager INSTANCE = new RusManager();
    public static final Uri CONTENT_URI = Uri.parse("content://com.oplus.romupdate.provider.db/update_list");

    /* renamed from: $r8$lambda$KEwA8Lvb5DQ-BDRCSX1RQkWDTkM, reason: not valid java name */
    public static void m9951$r8$lambda$KEwA8Lvb5DQBDRCSX1RQkWDTkM(Context context) throws Throwable {
        RusManager rusManager = INSTANCE;
        rusManager.getClass();
        rusManager.parseContentFromXMLLocked(context, readFromAssetsFile(context));
        HashMap<String, RusItemInfo> map = appInfoList;
        ConfigurationManager.update(map);
        map.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: $r8$lambda$RITvRsxi-O1KVJXTEAdESzUTu8Q, reason: not valid java name */
    public static void m9952$r8$lambda$RITvRsxiO1KVJXTEAdESzUTu8Q(Context context, Ref$ObjectRef ref$ObjectRef) throws Throwable {
        INSTANCE.parseContentFromXMLLocked(context, (String) ref$ObjectRef.element);
        HashMap<String, RusItemInfo> map = appInfoList;
        ConfigurationManager.update(map);
        map.clear();
    }

    static {
        HashMap<String, Function2> map = new HashMap<>();
        mTagMap = map;
        appInfoList = new HashMap<>();
        mCosaGameList = new String[]{"com.tencent.ig", "com.tencent.igce", "com.pubg.imobile"};
        map.put("app", new Function2() { // from class: com.oplus.flashback.manager.RusManager.1
            @Override // kotlin.jvm.functions.Function2
            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NumberFormatException {
                invoke((Context) obj, (XmlPullParser) obj2);
                return Unit.INSTANCE;
            }

            public final void invoke(Context context, XmlPullParser xmlPullParser) throws NumberFormatException {
                RusManager.access$parseAppLocked(RusManager.INSTANCE, context, xmlPullParser);
            }
        });
        map.put(TAG_BLACK_VERSION, new Function2() { // from class: com.oplus.flashback.manager.RusManager.2
            @Override // kotlin.jvm.functions.Function2
            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws XmlPullParserException, IOException {
                invoke((Context) obj, (XmlPullParser) obj2);
                return Unit.INSTANCE;
            }

            public final void invoke(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
                RusManager.access$parseBlackVersionLocked(RusManager.INSTANCE, xmlPullParser);
            }
        });
        map.put(TAG_BLACK_REGION, new Function2() { // from class: com.oplus.flashback.manager.RusManager.3
            @Override // kotlin.jvm.functions.Function2
            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws XmlPullParserException, IOException {
                invoke((Context) obj, (XmlPullParser) obj2);
                return Unit.INSTANCE;
            }

            public final void invoke(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
                RusManager.access$parseBlackRegionLocked(RusManager.INSTANCE, xmlPullParser);
            }
        });
        map.put(TAG_SUPPORT_REGION, new Function2() { // from class: com.oplus.flashback.manager.RusManager.4
            @Override // kotlin.jvm.functions.Function2
            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws XmlPullParserException, IOException {
                invoke((Context) obj, (XmlPullParser) obj2);
                return Unit.INSTANCE;
            }

            public final void invoke(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
                RusManager.access$parseSupportRegionLocked(RusManager.INSTANCE, xmlPullParser);
            }
        });
        map.put(TAG_INTERFACE, new Function2() { // from class: com.oplus.flashback.manager.RusManager.5
            @Override // kotlin.jvm.functions.Function2
            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NumberFormatException {
                invoke((Context) obj, (XmlPullParser) obj2);
                return Unit.INSTANCE;
            }

            public final void invoke(Context context, XmlPullParser xmlPullParser) throws NumberFormatException {
                RusManager.access$parseInterfaceLocked(RusManager.INSTANCE, xmlPullParser);
            }
        });
    }

    public static final void access$parseAppLocked(RusManager rusManager, Context context, XmlPullParser xmlPullParser) throws NumberFormatException {
        boolean z;
        rusManager.getClass();
        try {
            Unit unit = null;
            String attributeValue = xmlPullParser.getAttributeValue(null, ATTR_FLAVOR);
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "name");
            String attributeValue3 = xmlPullParser.getAttributeValue(null, ATTR_MULTI);
            attributeValue3.getClass();
            boolean z2 = Boolean.parseBoolean(attributeValue3);
            String attributeValue4 = xmlPullParser.getAttributeValue(null, ATTR_REGION);
            String attributeValue5 = xmlPullParser.getAttributeValue(null, ATTR_USE_WHITE_LIST_RULE);
            String attributeValue6 = xmlPullParser.getAttributeValue(null, ATTR_APP_SIGNATURE_DEBUG);
            String attributeValue7 = xmlPullParser.getAttributeValue(null, ATTR_APP_SIGNATURE_RELEASE);
            String attributeValue8 = xmlPullParser.getAttributeValue(null, ATTR_APP_GAME);
            LogUtils.d(TAG, "appName =" + attributeValue2 + " useWhiteListRule =" + attributeValue5);
            if (attributeValue2.equals("com.coloros.alarmclock")) {
                FlavorsHelper.INSTANCE.getClass();
                if (FlavorsHelper.isExpRegion) {
                    LogUtils.d(TAG, "no need to support AlarmClock for ExpRegion in U !");
                    return;
                }
            }
            if (attributeValue != null) {
                FlavorsHelper flavorsHelper = FlavorsHelper.INSTANCE;
                int i = Integer.parseInt(attributeValue);
                flavorsHelper.getClass();
                z = (i & FlavorsHelper.support) != 0;
            }
            if (attributeValue4 != null && !FlavorsHelper.INSTANCE.enableRegion(attributeValue4)) {
                z = false;
            }
            RusItemInfo rusItemInfo = new RusItemInfo(attributeValue2, z2, false, false);
            curRusItemInfo = rusItemInfo;
            rusItemInfo.setUserEnable(ConfigurationManager.getUserEnableFromSharedPreferences(context, attributeValue2));
            if (attributeValue5 != null) {
                LogUtils.d(TAG, "to call setUseWhiteListRule useWhiteListRule =".concat(attributeValue5));
                RusItemInfo rusItemInfo2 = curRusItemInfo;
                rusItemInfo2.getClass();
                rusItemInfo2.setUseWhiteListRule(Boolean.parseBoolean(attributeValue5));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                if (attributeValue2.equals(ConfigurationManager.PACKAGENAME_MEITUAN)) {
                    LogUtils.d(TAG, "to call setUseWhiteListRule for MEITUAN by default");
                    RusItemInfo rusItemInfo3 = curRusItemInfo;
                    rusItemInfo3.getClass();
                    rusItemInfo3.setUseWhiteListRule(true);
                } else {
                    RusItemInfo rusItemInfo4 = curRusItemInfo;
                    rusItemInfo4.getClass();
                    rusItemInfo4.setUseWhiteListRule(false);
                }
            }
            if (LogUtils.DEBUG_ALL) {
                LogUtils.d(TAG, "parseAppLocked signatureDebug : " + attributeValue6 + " , signatureRelease : " + attributeValue7 + ", isGame: " + attributeValue8);
            }
            if (attributeValue6 != null) {
                RusItemInfo rusItemInfo5 = curRusItemInfo;
                rusItemInfo5.getClass();
                rusItemInfo5.setSignatureDebug(attributeValue6);
            }
            if (attributeValue7 != null) {
                RusItemInfo rusItemInfo6 = curRusItemInfo;
                rusItemInfo6.getClass();
                rusItemInfo6.setSignatureRelease(attributeValue7);
            }
            if (attributeValue8 != null) {
                RusItemInfo rusItemInfo7 = curRusItemInfo;
                rusItemInfo7.getClass();
                rusItemInfo7.setIsGame(Boolean.parseBoolean(attributeValue8));
            }
            if (z) {
                RusItemInfo rusItemInfo8 = curRusItemInfo;
                rusItemInfo8.getClass();
                if (modelFilterPass(rusItemInfo8)) {
                    HashMap<String, RusItemInfo> map = appInfoList;
                    RusItemInfo rusItemInfo9 = curRusItemInfo;
                    rusItemInfo9.getClass();
                    map.put(attributeValue2, rusItemInfo9);
                }
            }
        } catch (Exception e) {
            LogUtils.e(TAG, "parseAppLocked " + e);
        }
    }

    public static final void access$parseBlackRegionLocked(RusManager rusManager, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        rusManager.getClass();
        try {
            String strNextText = xmlPullParser.nextText();
            RusItemInfo rusItemInfo = curRusItemInfo;
            if (rusItemInfo != null) {
                rusItemInfo.addBlackRegion(strNextText);
            }
        } catch (Exception e) {
            LogUtils.e(TAG, "parseBlackRegionLocked " + e);
        }
    }

    public static final void access$parseBlackVersionLocked(RusManager rusManager, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        rusManager.getClass();
        try {
            String strNextText = xmlPullParser.nextText();
            RusItemInfo rusItemInfo = curRusItemInfo;
            if (rusItemInfo != null) {
                rusItemInfo.addBlackVersion(strNextText);
            }
        } catch (Exception e) {
            LogUtils.e(TAG, "parseBlackVersionLocked " + e);
        }
    }

    public static final void access$parseInterfaceLocked(RusManager rusManager, XmlPullParser xmlPullParser) throws NumberFormatException {
        rusManager.getClass();
        try {
            String attributeValue = xmlPullParser.getAttributeValue(null, "name");
            if (!Repository.INSTANCE.getFunctionNameList().contains(attributeValue)) {
                LogUtils.i(TAG, "parseInterfaceLocked " + attributeValue + " is not a valid func name!");
                return;
            }
            double d = Double.parseDouble(xmlPullParser.getAttributeValue(null, ATTR_PERMITS));
            double d2 = Double.parseDouble(xmlPullParser.getAttributeValue(null, ATTR_SECONDS));
            RusItemInfo rusItemInfo = curRusItemInfo;
            if (rusItemInfo != null) {
                rusItemInfo.addRateLimitInfo(new RateLimitInfo(attributeValue, d, d2));
            }
        } catch (Exception e) {
            LogUtils.e(TAG, "parseInterfaceLocked " + e);
        }
    }

    public static final void access$parseSupportRegionLocked(RusManager rusManager, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        rusManager.getClass();
        try {
            String strNextText = xmlPullParser.nextText();
            RusItemInfo rusItemInfo = curRusItemInfo;
            if (rusItemInfo != null) {
                rusItemInfo.addSupportRegion(strNextText);
            }
        } catch (Exception e) {
            LogUtils.e(TAG, "parseSupportRegionLocked " + e);
        }
    }

    public static boolean modelFilterPass(RusItemInfo rusItemInfo) {
        LogUtils.d(TAG, "modelFilterPass RusItemInfo : " + rusItemInfo + " , region : " + FlavorsHelper.INSTANCE.getRegionMark());
        if (!FlavorsHelper.isExpRegion || !rusItemInfo.isGame || ArraysKt___ArraysKt.contains(mCosaGameList, rusItemInfo.getPackageName())) {
            return true;
        }
        if (!SettingsUtils.isTabletDevice() && !SettingsUtils.isFoldDevice()) {
            return true;
        }
        LogUtils.d(TAG, "modelFilterPass tablet device filtered !");
        return false;
    }

    public static String readFromAssetsFile(Context context) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open("app_flash_back_config.xml")));
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                return text;
            } finally {
            }
        } catch (Exception e) {
            LogUtils.e(TAG, e.toString());
            return "";
        }
    }

    public final void init(Context context) {
        HashMap<String, RusItemInfo> map = appInfoList;
        synchronized (map) {
            RusManager rusManager = INSTANCE;
            rusManager.getClass();
            rusManager.parseContentFromXMLLocked(context, readFromAssetsFile(context));
            ConfigurationManager.update(map);
            map.clear();
        }
        new RusReceiver(context);
    }

    public final void parseContentFromXMLLocked(Context context, String str) throws Throwable {
        XmlPullParser xmlPullParserNewPullParser;
        StringReader stringReader;
        StringReader stringReader2 = null;
        try {
            try {
                xmlPullParserNewPullParser = Xml.newPullParser();
                stringReader = new StringReader(str);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            xmlPullParserNewPullParser.setInput(stringReader);
            parseXmlLocked(context, xmlPullParserNewPullParser);
            stringReader.close();
        } catch (Exception e2) {
            e = e2;
            stringReader2 = stringReader;
            LogUtils.i(TAG, "parseContentFromXMLLocked: " + e);
            if (stringReader2 != null) {
                stringReader2.close();
            }
        } catch (Throwable th2) {
            th = th2;
            stringReader2 = stringReader;
            if (stringReader2 != null) {
                stringReader2.close();
            }
            throw th;
        }
    }

    public final synchronized void parseXmlLocked(Context context, XmlPullParser xmlPullParser) {
        Function2 function2;
        try {
            try {
                appInfoList.clear();
                int eventType = xmlPullParser.getEventType();
                while (eventType != 1) {
                    if (eventType == 2 && (function2 = mTagMap.get(xmlPullParser.getName())) != null) {
                        function2.invoke(context, xmlPullParser);
                    }
                    eventType = xmlPullParser.next();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void reInit(Context context) {
        synchronized (appInfoList) {
            Handler handler = BgHandlerThread.getInstance().getHandler();
            RusManager$$ExternalSyntheticLambda1 rusManager$$ExternalSyntheticLambda1 = new RusManager$$ExternalSyntheticLambda1();
            rusManager$$ExternalSyntheticLambda1.f$0 = context;
            VarHandle.storeStoreFence();
            handler.post(rusManager$$ExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    public final boolean updateConfigFromProvider(Context context) {
        boolean z;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(CONTENT_URI, new String[]{"version", COLUMN_NAME_2}, "filtername=\"app_flash_back_config\"", null, null);
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    int columnIndex = cursorQuery.getColumnIndex("version");
                    int columnIndex2 = cursorQuery.getColumnIndex(COLUMN_NAME_2);
                    cursorQuery.moveToNext();
                    cursorQuery.getInt(columnIndex);
                    ref$ObjectRef.element = cursorQuery.getString(columnIndex2);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                z = true;
            } catch (Exception e) {
                LogUtils.e(TAG, "getDataFromProvider: Got execption. " + e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                z = false;
            }
            if (ref$ObjectRef.element == 0) {
                LogUtils.e(TAG, "getDataFromProvider: failed");
                return false;
            }
            synchronized (appInfoList) {
                Handler handler = BgHandlerThread.getInstance().getHandler();
                RusManager$$ExternalSyntheticLambda0 rusManager$$ExternalSyntheticLambda0 = new RusManager$$ExternalSyntheticLambda0();
                rusManager$$ExternalSyntheticLambda0.f$0 = context;
                rusManager$$ExternalSyntheticLambda0.f$1 = ref$ObjectRef;
                VarHandle.storeStoreFence();
                handler.post(rusManager$$ExternalSyntheticLambda0);
            }
            return z;
        } finally {
        }
    }
}
