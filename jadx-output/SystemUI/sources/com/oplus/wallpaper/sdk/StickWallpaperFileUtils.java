package com.oplus.wallpaper.sdk;

import android.app.WallpaperInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ServiceInfo;
import android.graphics.Color;
import android.os.Bundle;
import android.os.OplusBaseEnvironment;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Xml;
import com.oplus.wallpaper.sdk.ZipUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.zip.ZipFile;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class StickWallpaperFileUtils {
    private static final String FILE_MANIFEST_XML = "manifest.xml";
    private static final String FILE_SUFFIX_PAG = ".pag";
    private static final String FILE_SUFFIX_WEBP = ".webp";
    private static final String KEY_IS_STICK_WALLPAPER = "isStickWallpaper";
    private static final String KEY_REPEAT_COUNT_MAP = "repeatCountMap";
    private static final String KEY_STICK_BACKGROUND = "background";
    protected static final String KEY_STICK_WALLPAPER_FILE_NAME_ARRAY = "key_stick_wallpaper_file_name_array";
    protected static final String KEY_STICK_WALLPAPER_FILE_PATH = "key_stick_wallpaper_file_path";
    protected static final String KEY_VERSION_CODE = "version_code";
    private static final String LIVE_WALLPAPER_PKG_NAME = "com.heytap.colorfulengine";
    private static final String MANIFEST_XML_ATTR_EXPRESSION = "expression";
    private static final String MANIFEST_XML_ATTR_NAME = "name";
    private static final String MANIFEST_XML_ATTR_VALUE = "value";
    private static final String MANIFEST_XML_TAG_ITEM = "Item";
    private static final String MANIFEST_XML_TAG_VAR = "Var";
    private static final String NAME_AOD_PREVIEW_WEBP = "stick_aod_preview.webp";
    private static final String NAME_LIST_PREVIEW_JPG = "list_preview.jpg";
    private static final String NAME_LOCK_PREVIEW_WEBP = "stick_lock_preview.webp";
    private static final String NAME_PREVIEW_JPG = "preview.jpg";
    private static final String NAME_PREVIEW_LIVE_GIF = "preview_live.gif";
    private static final String NAME_PREVIEW_LIVE_WEBP = "preview_live.webp";
    private static final String NAME_PREVIEW_PNG = "preview.png";
    private static final String NAME_STICK_WALLPAPER_RES_DIR = "wallpaper";
    private static final String NAME_STICK_WALLPAPER_RES_ZIP = "wallpaper.zip";
    private static final String STICK_WALLPAPER_IMG_FILE = "stick_wallpaper";
    private static final String STICK_WALLPAPER_NAME = "oplus_stick_wallpaper_name";
    private static final String STICK_WALLPAPER_XML_FILE = "stick_wallpaper_info.xml";
    private static final String TAG = "StickWallpaperFileUtils";
    private static final String TAG_STICK_WALLPAPER_FILE_NAME_ARRAY = "stick_wallpaper_file_name_array";
    private static final String TAG_VERSION_CODE = "versionCode";
    private static final String WALLPAPER_FILE_DIR = "/decouping_wallpaper";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnLoadStickBackgroundColorListener {
        void onFinish(boolean z, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnLoadStickRepeatCountListener {
        void onFinish(boolean z, ArrayList<Float> arrayList);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    enum StickAnimFileType {
        WEBP,
        PAG
    }

    public static List<String> getAllDefaultStickWallpaperNames() throws Throwable {
        LogUtils.debugD(TAG, "getAllDefaultStickWallpaperNames()");
        HashMap map = new HashMap();
        String stickWallpaperDirPath = getStickWallpaperDirPath();
        if (TextUtils.isEmpty(stickWallpaperDirPath)) {
            return null;
        }
        File file = new File(stickWallpaperDirPath, STICK_WALLPAPER_XML_FILE);
        if (!isFileExists(file)) {
            LogUtils.debugE(TAG, "getAllDefaultStickWallpaperNames() fail. File[stick_wallpaper_info.xml] does not exist.");
            return null;
        }
        parseStickWallpaperXml(file, map);
        List<String> list = (List) map.get(KEY_STICK_WALLPAPER_FILE_NAME_ARRAY);
        if (list == null) {
            LogUtils.debugE(TAG, "getAllDefaultStickWallpaperNames() fail because stickWallpaperNames are null. Please check stick_wallpaper_info.xml");
        }
        return list;
    }

    private static int getAnimFileCount(String str, StickAnimFileType stickAnimFileType) {
        String wallpaperFilePathFromName = getWallpaperFilePathFromName(str);
        if (!TextUtils.isEmpty(wallpaperFilePathFromName)) {
            return ZipUtils.calculateFileCount(wallpaperFilePathFromName, "video", stickAnimFileType == StickAnimFileType.WEBP ? FILE_SUFFIX_WEBP : FILE_SUFFIX_PAG);
        }
        LogUtils.debugE(TAG, "getAnimFileCount() fail. Cannot find WallpaperFile[" + wallpaperFilePathFromName + "].");
        return 0;
    }

    public static void getCurrentStickBackgroundColor(Context context, WallpaperInfo wallpaperInfo, OnLoadStickBackgroundColorListener onLoadStickBackgroundColorListener) throws Throwable {
        getStickBackgroundColor(getCurrentStickWallpaperName(context, wallpaperInfo), onLoadStickBackgroundColorListener);
    }

    public static String getCurrentStickPreviewFilePath(Context context, WallpaperInfo wallpaperInfo) {
        return getStaticPreviewFilePath(getCurrentStickWallpaperName(context, wallpaperInfo));
    }

    public static String getCurrentStickWallpaperName(Context context, WallpaperInfo wallpaperInfo) {
        if (!isStickWallpaperShowing(wallpaperInfo)) {
            return null;
        }
        String stringForUser = Settings.System.getStringForUser(context.getContentResolver(), STICK_WALLPAPER_NAME, UserHandle.myUserId());
        if (TextUtils.isEmpty(stringForUser)) {
            return null;
        }
        return stringForUser;
    }

    public static String getLivePreviewFilePath(String str) {
        String staticPreviewFilePath = getStaticPreviewFilePath(str);
        if (TextUtils.isEmpty(staticPreviewFilePath)) {
            return null;
        }
        return getRelativeLivePreviewFilePath(staticPreviewFilePath);
    }

    public static String getLivePreviewWebpFilePath(String str) {
        String staticPreviewFilePath = getStaticPreviewFilePath(str);
        if (TextUtils.isEmpty(staticPreviewFilePath)) {
            return null;
        }
        return getRelativeLivePreviewWebpFilePath(staticPreviewFilePath);
    }

    public static int getPagAnimFileCount(String str) {
        return getAnimFileCount(str, StickAnimFileType.PAG);
    }

    public static String getRandomStickWallpaperName() throws Throwable {
        List<String> allDefaultStickWallpaperNames = getAllDefaultStickWallpaperNames();
        if (allDefaultStickWallpaperNames != null && allDefaultStickWallpaperNames.size() != 0) {
            return allDefaultStickWallpaperNames.get(new Random().nextInt(allDefaultStickWallpaperNames.size()));
        }
        LogUtils.debugE(TAG, "getRandomStickWallpaperName() fail because stickWallpaperNames are null. Please check stick_wallpaper_info.xml");
        return null;
    }

    public static String getRelativeAodPreviewFilePath(File file) {
        if (!isFileExists(file)) {
            return null;
        }
        File file2 = new File(file.getParentFile(), NAME_AOD_PREVIEW_WEBP);
        if (isFileExists(file2)) {
            return file2.getAbsolutePath();
        }
        return null;
    }

    public static String getRelativeListPreviewFilePath(File file) {
        if (!isFileExists(file)) {
            return null;
        }
        File file2 = new File(file.getParentFile(), NAME_LIST_PREVIEW_JPG);
        if (isFileExists(file2)) {
            return file2.getAbsolutePath();
        }
        return null;
    }

    public static String getRelativeLivePreviewFilePath(File file) {
        if (!isFileExists(file)) {
            return null;
        }
        File file2 = new File(file.getParentFile(), NAME_PREVIEW_LIVE_GIF);
        if (isFileExists(file2)) {
            return file2.getAbsolutePath();
        }
        return null;
    }

    public static String getRelativeLivePreviewWebpFilePath(File file) {
        if (!isFileExists(file)) {
            return null;
        }
        File file2 = new File(file.getParentFile(), NAME_PREVIEW_LIVE_WEBP);
        if (isFileExists(file2)) {
            return file2.getAbsolutePath();
        }
        return null;
    }

    public static String getRelativeLockPreviewFilePath(File file) {
        if (!isFileExists(file)) {
            return null;
        }
        File file2 = new File(file.getParentFile(), NAME_LOCK_PREVIEW_WEBP);
        if (isFileExists(file2)) {
            return file2.getAbsolutePath();
        }
        return null;
    }

    public static String getRelativeStickWallpaperFilePtah(File file) {
        if (!isFileExists(file)) {
            return null;
        }
        File parentFile = file.getParentFile();
        File file2 = new File(parentFile, "wallpaper");
        if (file2.isDirectory()) {
            return file2.getAbsolutePath();
        }
        File file3 = new File(parentFile, NAME_STICK_WALLPAPER_RES_ZIP);
        if (isFileExists(file3)) {
            return file3.getAbsolutePath();
        }
        return null;
    }

    private static String getStaticPreviewFilePath(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = getStickWallpaperDirPath();
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str, str2);
        if (isFileExists(file) && file.isDirectory()) {
            File file2 = new File(file.getAbsolutePath(), NAME_PREVIEW_JPG);
            File file3 = new File(file.getAbsolutePath(), NAME_PREVIEW_PNG);
            if (isFileExists(file2)) {
                return file2.getAbsolutePath();
            }
            if (isFileExists(file3)) {
                return file3.getAbsolutePath();
            }
            LogUtils.debugE(TAG, "getStaticPreviewFilePath[" + str2 + "] fail. No image resources found for " + str2);
        } else {
            LogUtils.debugE(TAG, "getStaticPreviewFilePath[" + str2 + "] fail. Folder does not exist.");
        }
        return null;
    }

    public static List<String> getStaticPreviewFilePaths() throws Throwable {
        LogUtils.debugD(TAG, "getStaticPreviewFilePaths()");
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        String stickWallpaperDirPath = getStickWallpaperDirPath();
        if (!TextUtils.isEmpty(stickWallpaperDirPath)) {
            File file = new File(stickWallpaperDirPath, STICK_WALLPAPER_XML_FILE);
            if (!isFileExists(file)) {
                LogUtils.debugE(TAG, "getStaticPreviewFilePaths() fail. File[stick_wallpaper_info.xml] does not exist.");
                return arrayList;
            }
            parseStickWallpaperXml(file, map);
            List list = (List) map.get(KEY_STICK_WALLPAPER_FILE_NAME_ARRAY);
            if (list == null) {
                LogUtils.debugE(TAG, "getStaticPreviewFilePaths() fail because stickWallpaperNames are null. Please check stick_wallpaper_info.xml");
                return arrayList;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String staticPreviewFilePath = getStaticPreviewFilePath(stickWallpaperDirPath, (String) it.next());
                if (!TextUtils.isEmpty(staticPreviewFilePath)) {
                    arrayList.add(staticPreviewFilePath);
                }
            }
        }
        return arrayList;
    }

    public static void getStickAnimRepeatCount(String str, final OnLoadStickRepeatCountListener onLoadStickRepeatCountListener) throws Throwable {
        String wallpaperFilePathFromName = getWallpaperFilePathFromName(str);
        if (!TextUtils.isEmpty(wallpaperFilePathFromName)) {
            ZipUtils.getZipFileStream(wallpaperFilePathFromName, FILE_MANIFEST_XML, new ZipUtils.OnGetZipWebpDataListener() { // from class: com.oplus.wallpaper.sdk.StickWallpaperFileUtils.2
                @Override // com.oplus.wallpaper.sdk.ZipUtils.OnGetZipWebpDataListener
                public void onGetWebpDataSuccess(ZipFile zipFile, InputStream inputStream) throws IOException {
                    OnLoadStickRepeatCountListener onLoadStickRepeatCountListener2 = onLoadStickRepeatCountListener;
                    if (inputStream == null) {
                        onLoadStickRepeatCountListener2.onFinish(false, null);
                    } else {
                        onLoadStickRepeatCountListener2.onFinish(true, StickWallpaperFileUtils.parseStickManifestXmlToGetRepeatCountList(inputStream));
                    }
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (Exception e) {
                            LogUtils.debugE(StickWallpaperFileUtils.TAG, "getStickBackgroundColor e = " + e.getMessage());
                        }
                    }
                }
            });
        } else {
            LogUtils.debugE(TAG, "getStickAnimRepeatCount() fail. WallpaperFilePath must not be null.");
            onLoadStickRepeatCountListener.onFinish(false, null);
        }
    }

    public static void getStickBackgroundColor(String str, final OnLoadStickBackgroundColorListener onLoadStickBackgroundColorListener) throws Throwable {
        String wallpaperFilePathFromName = getWallpaperFilePathFromName(str);
        if (!TextUtils.isEmpty(wallpaperFilePathFromName)) {
            ZipUtils.getZipFileStream(wallpaperFilePathFromName, FILE_MANIFEST_XML, new ZipUtils.OnGetZipWebpDataListener() { // from class: com.oplus.wallpaper.sdk.StickWallpaperFileUtils.1
                @Override // com.oplus.wallpaper.sdk.ZipUtils.OnGetZipWebpDataListener
                public void onGetWebpDataSuccess(ZipFile zipFile, InputStream inputStream) throws IOException {
                    OnLoadStickBackgroundColorListener onLoadStickBackgroundColorListener2 = onLoadStickBackgroundColorListener;
                    if (inputStream == null) {
                        onLoadStickBackgroundColorListener2.onFinish(false, 0);
                    } else {
                        onLoadStickBackgroundColorListener2.onFinish(true, StickWallpaperFileUtils.parseStickManifestXmlToGetBackgroundValue(inputStream));
                    }
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (Exception e) {
                            LogUtils.debugE(StickWallpaperFileUtils.TAG, "getStickBackgroundColor e = " + e.getMessage());
                        }
                    }
                }
            });
        } else {
            LogUtils.debugE(TAG, "getStickBackgroundColor() fail. WallpaperFilePath must not be null.");
            onLoadStickBackgroundColorListener.onFinish(false, 0);
        }
    }

    private static String getStickWallpaperDirPath() {
        File myProductDirectory = OplusBaseEnvironment.getMyProductDirectory();
        if (!isFileExists(myProductDirectory)) {
            LogUtils.debugE(TAG, "getStickWallpaperDirPath() fail. Folder[my_product] does not exist.");
            return null;
        }
        File file = new File(myProductDirectory.getAbsolutePath() + WALLPAPER_FILE_DIR);
        if (!isFileExists(file)) {
            LogUtils.debugE(TAG, "getStickWallpaperDirPath() fail. Folder[decouping_wallpaper] does not exist.");
            return null;
        }
        File file2 = new File(file.getAbsolutePath(), STICK_WALLPAPER_IMG_FILE);
        if (isFileExists(file2)) {
            return file2.getAbsolutePath();
        }
        LogUtils.debugE(TAG, "getStickWallpaperDirPath() fail. Folder[stick_wallpaper] does not exist.");
        return null;
    }

    private static String getWallpaperFilePathFromName(String str) {
        if (TextUtils.isEmpty(str)) {
            LogUtils.debugE(TAG, "getZipFilePathFromName() fail. Name must not be null.");
            return null;
        }
        String staticPreviewFilePath = getStaticPreviewFilePath(str);
        if (TextUtils.isEmpty(staticPreviewFilePath)) {
            LogUtils.debugE(TAG, "getZipFilePathFromName() fail. Cannot find preview file[" + staticPreviewFilePath + "].");
            return null;
        }
        String relativeStickWallpaperFilePtah = getRelativeStickWallpaperFilePtah(staticPreviewFilePath);
        if (!TextUtils.isEmpty(relativeStickWallpaperFilePtah)) {
            return relativeStickWallpaperFilePtah;
        }
        LogUtils.debugE(TAG, "getZipFilePathFromName() fail. Cannot find zip[" + relativeStickWallpaperFilePtah + "].");
        return null;
    }

    public static int getWebpAnimFileCount(String str) {
        return getAnimFileCount(str, StickAnimFileType.WEBP);
    }

    private static boolean isFileExists(File file) {
        return file != null && file.exists();
    }

    public static boolean isStickWallpaperShowing(WallpaperInfo wallpaperInfo) {
        if (wallpaperInfo == null) {
            LogUtils.debugE(TAG, "isStickWallpaperShowing: WallpaperInfo is null.");
            return false;
        }
        ComponentName component = wallpaperInfo.getComponent();
        LogUtils.debugD(TAG, "isStickWallpaperShowing: componentName = " + component);
        if (component == null || !TextUtils.equals(component.getPackageName(), "com.heytap.colorfulengine")) {
            return false;
        }
        ServiceInfo serviceInfo = wallpaperInfo.getServiceInfo();
        if (serviceInfo == null) {
            LogUtils.debugD(TAG, "isStickWallpaperShowing: ServiceInfo is null.");
            return false;
        }
        Bundle bundle = serviceInfo.metaData;
        if (bundle != null) {
            return bundle.getBoolean(KEY_IS_STICK_WALLPAPER, false);
        }
        LogUtils.debugD(TAG, "isStickWallpaperShowing: metaData is null.");
        return false;
    }

    public static void loadAnimFileInputStream(String str, int i, StickAnimFileType stickAnimFileType, ZipUtils.OnGetZipWebpDataListener onGetZipWebpDataListener) throws Throwable {
        if (i < 0) {
            LogUtils.debugE(TAG, "loadWebpFileInputStream() fail. Index must be greater than 0.");
            return;
        }
        if (onGetZipWebpDataListener == null) {
            LogUtils.debugE(TAG, "loadWebpFileInputStream() fail. OnGetZipWebpDataListener must not be null.");
            return;
        }
        String wallpaperFilePathFromName = getWallpaperFilePathFromName(str);
        if (TextUtils.isEmpty(wallpaperFilePathFromName)) {
            LogUtils.debugE(TAG, "loadWebpFileInputStream() fail. Cannot find wallpaper[" + wallpaperFilePathFromName + "].");
            return;
        }
        if (stickAnimFileType == StickAnimFileType.WEBP) {
            ZipUtils.getZipFileInputStream(wallpaperFilePathFromName, i, FILE_SUFFIX_WEBP, onGetZipWebpDataListener);
        } else {
            ZipUtils.getZipFileInputStream(wallpaperFilePathFromName, i, FILE_SUFFIX_PAG, onGetZipWebpDataListener);
        }
    }

    public static void loadPagFileInputStream(String str, int i, ZipUtils.OnGetZipWebpDataListener onGetZipWebpDataListener) throws Throwable {
        loadAnimFileInputStream(str, i, StickAnimFileType.PAG, onGetZipWebpDataListener);
    }

    public static void loadWebpFileInputStream(String str, int i, ZipUtils.OnGetZipWebpDataListener onGetZipWebpDataListener) throws Throwable {
        loadAnimFileInputStream(str, i, StickAnimFileType.WEBP, onGetZipWebpDataListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int parseStickManifestXmlToGetBackgroundValue(InputStream inputStream) throws IOException {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(inputStream, "utf-8");
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                    if (eventType == 2 && MANIFEST_XML_TAG_VAR.equals(xmlPullParserNewPullParser.getName()) && KEY_STICK_BACKGROUND.equals(xmlPullParserNewPullParser.getAttributeValue(null, "name"))) {
                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, MANIFEST_XML_ATTR_EXPRESSION);
                        if (!TextUtils.isEmpty(attributeValue)) {
                            String strReplaceAll = attributeValue.replaceAll("'", "");
                            LogUtils.debugD(TAG, "parseStickManifestXmlToGetBackground: " + strReplaceAll);
                            return Color.parseColor(strReplaceAll);
                        }
                    }
                }
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
                return 0;
            } finally {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
            }
        } catch (Exception e) {
            LogUtils.debugE(TAG, "parseStickManifestXmlToGetBackgroundValue e = " + e);
            try {
                inputStream.close();
            } catch (IOException unused3) {
            }
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ArrayList<Float> parseStickManifestXmlToGetRepeatCountList(InputStream inputStream) throws IOException {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(inputStream, "utf-8");
                ArrayList<Float> arrayList = new ArrayList<>();
                boolean z = false;
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                    if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "name");
                        if (MANIFEST_XML_TAG_VAR.equals(name) && KEY_REPEAT_COUNT_MAP.equals(attributeValue)) {
                            z = true;
                        } else if (z && MANIFEST_XML_TAG_ITEM.equals(name)) {
                            String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(null, "value");
                            LogUtils.debugD(TAG, "parseRepeatCountList: " + attributeValue2);
                            arrayList.add(Float.valueOf(Float.parseFloat(attributeValue2)));
                        } else if (z && MANIFEST_XML_TAG_VAR.equals(name)) {
                            try {
                                inputStream.close();
                            } catch (IOException unused) {
                            }
                            return arrayList;
                        }
                    }
                }
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
                return null;
            } catch (Exception e) {
                LogUtils.debugE(TAG, "parseStickManifestXmlToGetRepeatCountList e = " + e);
                try {
                    inputStream.close();
                } catch (IOException unused3) {
                }
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException unused4) {
            }
            throw th;
        }
    }

    private static void parseStickWallpaperXml(File file, HashMap<String, List<String>> map) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (IOException unused) {
                    return;
                }
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            xmlPullParserNewPullParser.setInput(fileInputStream, "utf-8");
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType == 2) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (TAG_VERSION_CODE.equals(name)) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(xmlPullParserNewPullParser.nextText());
                        map.put(KEY_VERSION_CODE, arrayList);
                    } else if (TAG_STICK_WALLPAPER_FILE_NAME_ARRAY.equals(name)) {
                        WallpaperFileUtils.parseWallpaperXmlArray(map, xmlPullParserNewPullParser, TAG_STICK_WALLPAPER_FILE_NAME_ARRAY, KEY_STICK_WALLPAPER_FILE_NAME_ARRAY);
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
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    public static String getRelativeListPreviewFilePath(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return getRelativeListPreviewFilePath(new File(str));
    }

    public static String getRelativeLivePreviewFilePath(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return getRelativeLivePreviewFilePath(new File(str));
    }

    public static String getRelativeLivePreviewWebpFilePath(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return getRelativeLivePreviewWebpFilePath(new File(str));
    }

    public static String getRelativeAodPreviewFilePath(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return getRelativeAodPreviewFilePath(new File(str));
    }

    public static String getRelativeLockPreviewFilePath(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return getRelativeLockPreviewFilePath(new File(str));
    }

    public static String getRelativeStickWallpaperFilePtah(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return getRelativeStickWallpaperFilePtah(new File(str));
    }

    public static String getStaticPreviewFilePath(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return getStaticPreviewFilePath(null, str);
    }
}
