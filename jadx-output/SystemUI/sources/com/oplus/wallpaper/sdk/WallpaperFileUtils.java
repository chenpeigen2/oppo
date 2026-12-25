package com.oplus.wallpaper.sdk;

import android.content.Context;
import android.os.OplusBaseEnvironment;
import android.os.OplusPropertyList;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
class WallpaperFileUtils {
    private static final String CUSTOM_WALLPAPER_FILE_DIR = "/media/wallpaper/customize";
    private static final String KEY_ONLY_LOAD_CURR_DIR_WALLPAPER = "key_only_load_curr_dir_wallpaper";
    protected static final String KEY_VERSION_CODE = "version_code";
    protected static final String KEY_WALLPAPER_FILE_NAME_ARRAY = "key_wallpaper_file_name_array";
    private static final String KEY_WALLPAPER_FILE_NAME_ARRAY_OPERATOR = "key_wallpaper_file_name_array_operator";
    private static final String KEY_WALLPAPER_FILE_NAME_ARRAY_REGION = "key_wallpaper_file_name_array_region";
    protected static final String KEY_WALLPAPER_FILE_PATH = "key_wallpaper_file_path";
    private static final String TAG = "FileUtils";
    private static final String TAG_DEFAULT_LOCK_WALLPAPER_NAME = "default_lock_wallpaper_name";
    private static final String TAG_ITEM = "item";
    private static final String TAG_ONLY_LOAD_CURR_DIR_WALLPAPER = "only_load_curr_dir_wallpaper";
    private static final String TAG_VERSION_CODE = "versionCode";
    private static final String TAG_WALLPAPER_FILE_NAME_ARRAY = "wallpaper_file_name_array";
    private static final String WALLPAPER_FILE_DIR = "/decouping_wallpaper";
    private static final String WALLPAPER_IMG_FILE = "common";
    private static final String WALLPAPER_XML_FILE = "wallpaper_info.xml";
    private static boolean sIsReadProductCustomizeWallpaper = true;

    private static HashMap<String, List<String>> getAllDirMap(List<String> list, List<String> list2, List<String> list3, int i) {
        if (list.size() == 0 || list2.size() == 0) {
            LogUtils.debugE(TAG, "getAllDirectoryWallpaperResource wallpaper allFileNameList or allFilePathList null");
            return null;
        }
        List<String> listSortList = sortList(list2, list);
        if (listSortList.size() == 0) {
            LogUtils.debugE(TAG, "getAllDirectoryWallpaperResource sort sortPathList null");
            return null;
        }
        HashMap<String, List<String>> map = new HashMap<>();
        map.put(KEY_WALLPAPER_FILE_PATH, listSortList);
        map.put(KEY_WALLPAPER_FILE_NAME_ARRAY, list);
        list3.add(String.valueOf(i));
        LogUtils.debugE(TAG, "getAllDirectoryWallpaperResource allDirectoryVersionCode = " + i);
        map.put(KEY_VERSION_CODE, list3);
        return map;
    }

    private static HashMap<String, List<String>> getAllDirectoryWallpaperResource(int i, int i2) throws Throwable {
        int i3;
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        HashMap<String, List<String>> wallpaperResource = getWallpaperResource(OplusBaseEnvironment.getMyCompanyDirectory(), i, i2);
        HashMap<String, List<String>> wallpaperResource2 = getWallpaperResource(OplusBaseEnvironment.getMyOperatorDirectory(), i, i2);
        HashMap<String, List<String>> wallpaperResource3 = getWallpaperResource(Utils.getBigBallDirectory(), i, i2);
        LogUtils.debugD(TAG, "getAllDirectoryWallpaperResource companyMap = " + wallpaperResource + " carrierMap = " + wallpaperResource2 + " bigballMap = " + wallpaperResource3);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (wallpaperResource != null) {
            List<String> list = wallpaperResource.get(KEY_ONLY_LOAD_CURR_DIR_WALLPAPER);
            zEquals = (list == null || list.size() <= 0) ? false : TextUtils.equals(list.get(0), "true");
            List<String> list2 = wallpaperResource.get(KEY_WALLPAPER_FILE_PATH);
            List<String> list3 = wallpaperResource.get(KEY_WALLPAPER_FILE_NAME_ARRAY);
            if (list2 != null && list3 != null) {
                arrayList2.addAll(list2);
                arrayList.addAll(list3);
                sIsReadProductCustomizeWallpaper = false;
            }
            List<String> list4 = wallpaperResource.get(KEY_VERSION_CODE);
            i3 = (list4 == null || list4.size() <= 0) ? 0 : Integer.parseInt(list4.get(0));
        } else {
            i3 = 0;
            zEquals = false;
        }
        LogUtils.debugD(TAG, "getAllDirectoryWallpaperResource onlyLoadCompanyWallpaper = " + zEquals);
        if (zEquals) {
            return getAllDirMap(arrayList, arrayList2, arrayList3, i3);
        }
        if (wallpaperResource2 != null) {
            List<String> list5 = wallpaperResource2.get(KEY_ONLY_LOAD_CURR_DIR_WALLPAPER);
            zEquals2 = (list5 == null || list5.size() <= 0) ? false : TextUtils.equals(list5.get(0), "true");
            List<String> list6 = wallpaperResource2.get(KEY_WALLPAPER_FILE_PATH);
            List<String> list7 = wallpaperResource2.get(KEY_WALLPAPER_FILE_NAME_ARRAY);
            if (list6 != null && list7 != null) {
                arrayList2.addAll(list6);
                arrayList.addAll(list7);
                sIsReadProductCustomizeWallpaper = false;
            }
            List<String> list8 = wallpaperResource2.get(KEY_VERSION_CODE);
            if (list8 != null && list8.size() > 0) {
                i3 += Integer.parseInt(list8.get(0));
            }
        } else {
            zEquals2 = false;
        }
        LogUtils.debugD(TAG, "getAllDirectoryWallpaperResource onlyLoadCarrierWallpaper = " + zEquals2 + ", allDirectoryVersionCode = " + i3);
        if (zEquals2) {
            return getAllDirMap(arrayList, arrayList2, arrayList3, i3);
        }
        if (wallpaperResource3 != null) {
            List<String> list9 = wallpaperResource3.get(KEY_ONLY_LOAD_CURR_DIR_WALLPAPER);
            zEquals3 = (list9 == null || list9.size() <= 0) ? false : TextUtils.equals(list9.get(0), "true");
            List<String> list10 = wallpaperResource3.get(KEY_WALLPAPER_FILE_PATH);
            List<String> list11 = wallpaperResource3.get(KEY_WALLPAPER_FILE_NAME_ARRAY);
            if (list10 != null && list11 != null) {
                arrayList2.addAll(list10);
                arrayList.addAll(list11);
                sIsReadProductCustomizeWallpaper = false;
            }
            List<String> list12 = wallpaperResource3.get(KEY_VERSION_CODE);
            if (list12 != null && list12.size() > 0) {
                i3 += Integer.parseInt(list12.get(0));
            }
        } else {
            zEquals3 = false;
        }
        LogUtils.debugD(TAG, "getAllDirectoryWallpaperResource onlyLoadBigBallWallpaper = " + zEquals3 + ", allDirectoryVersionCode = " + i3);
        if (zEquals3) {
            return getAllDirMap(arrayList, arrayList2, arrayList3, i3);
        }
        HashMap map = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        OplusBaseEnvironment.getOplusCustomDirectory();
        File myCompanyDirectory = OplusBaseEnvironment.getMyCompanyDirectory();
        if (myCompanyDirectory != null && myCompanyDirectory.exists()) {
            File file = new File(myCompanyDirectory.getAbsolutePath() + CUSTOM_WALLPAPER_FILE_DIR);
            if (file.exists()) {
                traversWallpaperFile(new File(file.getAbsolutePath(), "common"), arrayList4);
                map.put(KEY_WALLPAPER_FILE_PATH, arrayList4);
                parseWallpaperXml(new File(file.getAbsolutePath(), WALLPAPER_XML_FILE), map);
            }
            List list13 = (List) map.get(KEY_WALLPAPER_FILE_PATH);
            List list14 = (List) map.get(KEY_WALLPAPER_FILE_NAME_ARRAY);
            if (list13 != null && list14 != null) {
                arrayList2.addAll(list13);
                arrayList.addAll(list14);
            }
            List list15 = (List) map.get(KEY_VERSION_CODE);
            if (list15 != null && list15.size() > 0) {
                i3 += Integer.parseInt((String) list15.get(0));
            }
        }
        HashMap map2 = new HashMap();
        ArrayList arrayList5 = new ArrayList();
        File myProductDirectory = OplusBaseEnvironment.getMyProductDirectory();
        if (myProductDirectory != null && myProductDirectory.exists()) {
            File file2 = new File(myProductDirectory.getAbsolutePath() + WALLPAPER_FILE_DIR);
            if (file2.exists()) {
                traversWallpaperFile(new File(file2.getAbsolutePath(), "common"), arrayList5);
                map2.put(KEY_WALLPAPER_FILE_PATH, arrayList5);
                parseWallpaperXml(new File(file2.getAbsolutePath(), WALLPAPER_XML_FILE), map2);
            }
        }
        if (arrayList5.size() > 0) {
            arrayList2.addAll(arrayList5);
            List list16 = (List) map2.get(KEY_WALLPAPER_FILE_NAME_ARRAY);
            List list17 = (List) map2.get(KEY_WALLPAPER_FILE_NAME_ARRAY_REGION);
            List list18 = (List) map2.get(KEY_WALLPAPER_FILE_NAME_ARRAY_OPERATOR);
            if (list18 != null) {
                arrayList.addAll(list18);
            } else if (list17 != null) {
                arrayList.addAll(list17);
            } else if (list16 != null) {
                arrayList.addAll(list16);
            }
            List list19 = (List) map2.get(KEY_VERSION_CODE);
            if (list19 != null && list19.size() > 0) {
                i3 += Integer.parseInt((String) list19.get(0));
            }
        }
        LogUtils.debugD(TAG, "getAllDirectoryWallpaperResource allFileNameList size:" + arrayList.size() + ", allFilePathList size:" + arrayList2.size() + ", allDirectoryVersionCode = " + i3);
        return getAllDirMap(arrayList, arrayList2, arrayList3, i3);
    }

    public static int getAllDirectoryWallpaperVersionCode() throws Throwable {
        HashMap<String, String> wallpaperVersionCode = getWallpaperVersionCode(OplusBaseEnvironment.getMyCompanyDirectory());
        if (wallpaperVersionCode != null) {
            String str = wallpaperVersionCode.get(KEY_VERSION_CODE);
            i = TextUtils.isEmpty(str) ? 0 : Integer.parseInt(str);
            if (wallpaperVersionCode.get(KEY_ONLY_LOAD_CURR_DIR_WALLPAPER) != null && TextUtils.equals("true", wallpaperVersionCode.get(KEY_ONLY_LOAD_CURR_DIR_WALLPAPER))) {
                return i;
            }
        }
        HashMap<String, String> wallpaperVersionCode2 = getWallpaperVersionCode(OplusBaseEnvironment.getMyOperatorDirectory());
        if (wallpaperVersionCode2 != null) {
            String str2 = wallpaperVersionCode2.get(KEY_VERSION_CODE);
            if (!TextUtils.isEmpty(str2)) {
                i += Integer.parseInt(str2);
            }
            if (wallpaperVersionCode2.get(KEY_ONLY_LOAD_CURR_DIR_WALLPAPER) != null && TextUtils.equals("true", wallpaperVersionCode2.get(KEY_ONLY_LOAD_CURR_DIR_WALLPAPER))) {
                return i;
            }
        }
        HashMap<String, String> wallpaperVersionCode3 = getWallpaperVersionCode(OplusBaseEnvironment.getMyCountryDirectory());
        if (wallpaperVersionCode3 != null) {
            String str3 = wallpaperVersionCode3.get(KEY_VERSION_CODE);
            if (!TextUtils.isEmpty(str3)) {
                i += Integer.parseInt(str3);
            }
            if (wallpaperVersionCode3.get(KEY_ONLY_LOAD_CURR_DIR_WALLPAPER) != null && TextUtils.equals("true", wallpaperVersionCode3.get(KEY_ONLY_LOAD_CURR_DIR_WALLPAPER))) {
                return i;
            }
        }
        HashMap<String, String> wallpaperVersionCode4 = getWallpaperVersionCode(OplusBaseEnvironment.getOplusCustomDirectory());
        if (wallpaperVersionCode4 != null) {
            String str4 = wallpaperVersionCode4.get(KEY_VERSION_CODE);
            if (!TextUtils.isEmpty(str4)) {
                i += Integer.parseInt(str4);
            }
        }
        HashMap<String, String> wallpaperVersionCode5 = getWallpaperVersionCode(OplusBaseEnvironment.getMyProductDirectory());
        if (wallpaperVersionCode5 != null) {
            String str5 = wallpaperVersionCode5.get(KEY_VERSION_CODE);
            if (!TextUtils.isEmpty(str5)) {
                return Integer.parseInt(str5) + i;
            }
        }
        return i;
    }

    private static String getOperatorName() {
        String string = Objects.toString(OplusPropertyList.OPLUS_OPERATOR, "");
        if (TextUtils.isEmpty(string)) {
            if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.wallpaper_carrier_tim")) {
                string = "tim";
            } else if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.wallpaper_carrier_claro")) {
                string = "claro";
            } else if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.wallpaper_carrier_telcel")) {
                string = "telcel";
            }
            LogUtils.debugD(TAG, "sysOperatorName is " + string);
        }
        return string;
    }

    private static String getRegionMark() {
        return Objects.toString(OplusPropertyList.OPLUS_REGIONMARK, "");
    }

    private static String getTagWithSuffix(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strM = FileProvider$$ExternalSyntheticOutline0.m("wallpaper_file_name_array_", str.trim().toLowerCase());
        LogUtils.debugD(TAG, "getTagWithSuffix wallpaperArrayName= ".concat(strM));
        return strM;
    }

    private static HashMap<String, List<String>> getWallpaperResource(File file, int i, int i2) throws Throwable {
        if (file == null || !file.exists()) {
            LogUtils.debugE(TAG, "getWallpaperResource. wallpaperDecoupingDirFile = " + file);
            return null;
        }
        File file2 = new File(file.getAbsolutePath() + WALLPAPER_FILE_DIR);
        if (!file2.exists()) {
            LogUtils.debugE(TAG, "getWallpaperResource wallpaperDecoupingDir is not exist ");
            return null;
        }
        HashMap<String, List<String>> map = new HashMap<>();
        ArrayList arrayList = new ArrayList();
        String strM = TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, i, "/common/res_", SurfaceAnimValueHolder.PROPERTY_X);
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("getWallpaperResource. screenHeight = ", i2, i, " screenWidth =", " wallpaperImgFieDirStr =");
        sbM.append(strM);
        LogUtils.debugD(TAG, sbM.toString());
        File file3 = new File(file2.getAbsolutePath() + strM);
        if (!file3.exists()) {
            file3 = new File(file2.getAbsolutePath() + "/common");
        }
        LogUtils.debugD(TAG, "getWallpaperResource. wallpaperImgFieDir path = " + file3.getAbsolutePath() + " wallpaperImgFieDirStr exist" + file3.exists());
        if (file3.exists()) {
            traversWallpaperFile(file3, arrayList);
            LogUtils.debugD(TAG, "getWallpaperResource. wallpaperImgFieDir = " + arrayList.size());
            map.put(KEY_WALLPAPER_FILE_PATH, arrayList);
            File file4 = new File(file2.getAbsolutePath(), WALLPAPER_XML_FILE);
            if (!file4.exists() && file.equals(OplusBaseEnvironment.getMyCompanyDirectory())) {
                file4 = new File(file2.getAbsolutePath(), "common/wallpaper_info.xml");
            }
            parseWallpaperXml(file4, map);
        }
        return map;
    }

    private static HashMap<String, String> getWallpaperVersionCode(File file) throws Throwable {
        HashMap map = null;
        map = null;
        if (file != null && file.exists()) {
            File file2 = new File(file.getAbsolutePath() + WALLPAPER_FILE_DIR);
            if (!file2.exists()) {
                return null;
            }
            File file3 = new File(file2.getAbsolutePath(), WALLPAPER_XML_FILE);
            if (!file3.exists() && file.equals(OplusBaseEnvironment.getMyCompanyDirectory())) {
                file3 = new File(file.getAbsolutePath(), "common/wallpaper_info.xml");
            }
            if (!file3.exists() && file.equals(OplusBaseEnvironment.getOplusCustomDirectory())) {
                file3 = new File(file.getAbsolutePath(), "/media/wallpaper/customize/wallpaper_info.xml");
            }
            if (!file3.exists()) {
                return null;
            }
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            parseWallpaperXml(file3, map3);
            List list = (List) map3.get(KEY_ONLY_LOAD_CURR_DIR_WALLPAPER);
            if (list != null && list.size() > 0) {
                map2.put(KEY_ONLY_LOAD_CURR_DIR_WALLPAPER, list.get(0));
                LogUtils.debugD(TAG, "getWallpaperVersionCode wallpaperRootDirectory = " + file + "wallpaperVersionCode " + ((String) list.get(0)));
            }
            List list2 = (List) map3.get(KEY_VERSION_CODE);
            map = map2;
            if (list2 != null) {
                map = map2;
                if (list2.size() > 0) {
                    map2.put(KEY_VERSION_CODE, list2.get(0));
                    map = map2;
                }
            }
        }
        return map;
    }

    private static void parseWallpaperXml(File file, HashMap<String, List<String>> map) throws Throwable {
        FileInputStream fileInputStream;
        if (file == null || !file.exists()) {
            LogUtils.debugE(TAG, "parseWallpaperXml wallpaper xml file not exist!!");
            return;
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(fileInputStream, "utf-8");
                String regionMark = getRegionMark();
                String operatorName = getOperatorName();
                LogUtils.debugD(TAG, "parseWallpaperXml. regionMark = " + regionMark + " , operator = " + operatorName);
                String tagWithSuffix = getTagWithSuffix(regionMark);
                String tagWithSuffix2 = getTagWithSuffix(operatorName);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                    if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (TAG_DEFAULT_LOCK_WALLPAPER_NAME.equals(name)) {
                            Log.i(TAG, "name: " + name + ",text: " + xmlPullParserNewPullParser.nextText());
                        } else if (TAG_ONLY_LOAD_CURR_DIR_WALLPAPER.equals(name)) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(xmlPullParserNewPullParser.nextText());
                            map.put(KEY_ONLY_LOAD_CURR_DIR_WALLPAPER, arrayList);
                        } else if (TAG_VERSION_CODE.equals(name)) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(xmlPullParserNewPullParser.nextText());
                            map.put(KEY_VERSION_CODE, arrayList2);
                        } else if (TAG_WALLPAPER_FILE_NAME_ARRAY.equals(name)) {
                            parseWallpaperXmlArray(map, xmlPullParserNewPullParser, TAG_WALLPAPER_FILE_NAME_ARRAY, KEY_WALLPAPER_FILE_NAME_ARRAY);
                        } else if (tagWithSuffix.equals(name) && sIsReadProductCustomizeWallpaper) {
                            Log.i(TAG, "name: " + name + ",wallpaperArrayRegion: " + tagWithSuffix);
                            parseWallpaperXmlArray(map, xmlPullParserNewPullParser, tagWithSuffix, KEY_WALLPAPER_FILE_NAME_ARRAY_REGION);
                        }
                        if (tagWithSuffix2.equals(name) && sIsReadProductCustomizeWallpaper && !Utils.isAboveOS121()) {
                            Log.i(TAG, "name: " + name + ",wallpaperArrayOperator: " + tagWithSuffix2);
                            parseWallpaperXmlArray(map, xmlPullParserNewPullParser, tagWithSuffix2, KEY_WALLPAPER_FILE_NAME_ARRAY_OPERATOR);
                        }
                    }
                }
                fileInputStream.close();
            } catch (Exception e2) {
                e = e2;
                fileInputStream2 = fileInputStream;
                LogUtils.debugE(TAG, "getWallpaperFileArray e = " + e);
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
        }
    }

    public static void parseWallpaperXmlArray(HashMap<String, List<String>> map, XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        String name;
        ArrayList arrayList = new ArrayList();
        do {
            int next = xmlPullParser.next();
            name = xmlPullParser.getName();
            if (next == 2 && "item".equals(name)) {
                arrayList.add(xmlPullParser.nextText());
            }
            if (next == 3) {
                break;
            }
        } while (!str.equals(name));
        if (arrayList.size() > 0) {
            map.put(str2, arrayList);
        } else {
            LogUtils.debugW(TAG, "parseWallpaperXmlArray list.size = 0.");
        }
    }

    private static List<String> sortList(List<String> list, List<String> list2) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap(50);
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            if (!TextUtils.isEmpty(str) && str.lastIndexOf("/") != -1 && str.lastIndexOf(".") != -1) {
                map.put(str.substring(str.lastIndexOf("/") + 1, str.lastIndexOf(".")), str);
            }
        }
        for (int i2 = 0; i2 < list2.size(); i2++) {
            String str2 = (String) map.get(list2.get(i2));
            if (TextUtils.isEmpty(str2)) {
                LogUtils.debugD(TAG, "sortList filePath is null");
            } else {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    private static void traversWallpaperFile(File file, List<String> list) {
        if (file == null || !file.exists()) {
            LogUtils.debugE(TAG, "traversWallpaperFile target not exist");
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            LogUtils.debugE(TAG, "traversWallpaperFile target is empty");
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (!file2.getName().contains("preview") && !file2.getName().contains("thumb")) {
                list.add(file2.getAbsolutePath());
            }
        }
    }

    public static HashMap<String, List<String>> getWallpaperResource(Context context, int i, int i2) {
        return getAllDirectoryWallpaperResource(i, i2);
    }
}
