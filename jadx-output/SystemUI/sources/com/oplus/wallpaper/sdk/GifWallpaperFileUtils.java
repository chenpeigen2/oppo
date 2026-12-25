package com.oplus.wallpaper.sdk;

import android.os.OplusBaseEnvironment;
import android.text.TextUtils;
import android.util.Xml;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class GifWallpaperFileUtils {
    private static final String GIF_WALLPAPER_FILE = "gif_wallpaper";
    private static final String GIF_WALLPAPER_XML_FILE = "gif_wallpaper_info.xml";
    protected static final String KEY_GIF_WALLPAPER_FILE_NAME_ARRAY = "key_gif_wallpaper_file_name_array";
    protected static final String KEY_VERSION_CODE = "version_code";
    private static final String TAG = "GifWallpaperFileUtils";
    private static final String TAG_GIF = ".gif";
    private static final String TAG_GIF_WALLPAPER_FILE_NAME_ARRAY = "gif_wallpaper_file_name_array";
    private static final String TAG_VERSION_CODE = "versionCode";
    private static final String WALLPAPER_FILE_DIR = "/decouping_wallpaper";

    private static String getGifFilePath(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = getGifWallpaperDirPath();
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str, Bundler$$ExternalSyntheticOutline0.m(str2, TAG_GIF));
        if (isFileExists(file)) {
            return file.getAbsolutePath();
        }
        LogUtils.debugE(TAG, "getGifFilePath[" + str2 + "] fail. file does not exist.");
        return null;
    }

    public static List<String> getGifFilePaths() throws Throwable {
        LogUtils.debugD(TAG, "getGifFilePaths()");
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        String gifWallpaperDirPath = getGifWallpaperDirPath();
        if (!TextUtils.isEmpty(gifWallpaperDirPath)) {
            File file = new File(gifWallpaperDirPath, GIF_WALLPAPER_XML_FILE);
            if (!isFileExists(file)) {
                LogUtils.debugE(TAG, "getGifFilePaths() fail. File[gif_wallpaper_info.xml] does not exist.");
                return arrayList;
            }
            parseGifWallpaperXml(file, map);
            List list = (List) map.get(KEY_GIF_WALLPAPER_FILE_NAME_ARRAY);
            if (list == null) {
                LogUtils.debugE(TAG, "getGifFilePaths() fail because gifWallpaperNames are null. Please check gif_wallpaper_info.xml");
                return arrayList;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String gifFilePath = getGifFilePath(gifWallpaperDirPath, (String) it.next());
                if (!TextUtils.isEmpty(gifFilePath)) {
                    arrayList.add(gifFilePath);
                }
            }
        }
        return arrayList;
    }

    private static String getGifWallpaperDirPath() {
        File myProductDirectory = OplusBaseEnvironment.getMyProductDirectory();
        if (!isFileExists(myProductDirectory)) {
            LogUtils.debugE(TAG, "getGifWallpaperDirPath() fail. Folder[my_product] does not exist.");
            return null;
        }
        File file = new File(myProductDirectory.getAbsolutePath() + WALLPAPER_FILE_DIR);
        if (!isFileExists(file)) {
            LogUtils.debugE(TAG, "getGifWallpaperDirPath() fail. Folder[decouping_wallpaper] does not exist.");
            return null;
        }
        File file2 = new File(file.getAbsolutePath(), GIF_WALLPAPER_FILE);
        if (isFileExists(file2)) {
            return file2.getAbsolutePath();
        }
        LogUtils.debugE(TAG, "getGifWallpaperDirPath() fail. Folder[gif_wallpaper] does not exist.");
        return null;
    }

    private static boolean isFileExists(File file) {
        return file != null && file.exists();
    }

    private static void parseGifWallpaperXml(File file, HashMap<String, List<String>> map) throws Throwable {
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
                    } else if (TAG_GIF_WALLPAPER_FILE_NAME_ARRAY.equals(name)) {
                        WallpaperFileUtils.parseWallpaperXmlArray(map, xmlPullParserNewPullParser, TAG_GIF_WALLPAPER_FILE_NAME_ARRAY, KEY_GIF_WALLPAPER_FILE_NAME_ARRAY);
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
}
