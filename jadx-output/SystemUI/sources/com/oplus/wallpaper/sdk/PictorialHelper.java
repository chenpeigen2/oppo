package com.oplus.wallpaper.sdk;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.ContentProviderClient;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.heytap.accessory.bean.FlowControlConfig$$ExternalSyntheticOutline0;
import java.io.File;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PictorialHelper {
    private static final boolean DEBUG = LogUtils.DEBUG;
    private static final String PICTORIAL_CONFIG_KEY_APPLY_SWITCH_BASE64_CODE = "b3Bwb19waWN0b3JpYWxfYXBwbHk=";
    private static final int PICTORIAL_CONFIG_KEY_APPLY_SWITCH_DEFAULT_STATE = 1;
    private static final String PICTORIAL_CONFIG_KEY_AUTH_SWITCH_BASE64_CODE = "b3Bwb19jdGFfdXBkYXRlX3BpY3RvcmlhbA==";
    private static final int PICTORIAL_CONFIG_KEY_AUTH_SWITCH_DEFAULT_STATE = 1;
    private static final String PICTORIAL_CONFIG_KEY_AUTO_PLAY_SWITCH_BASE64_CODE = "b3Bwb19waWN0b3JpYWxfYXV0b19wbGF5";
    private static final int PICTORIAL_CONFIG_KEY_AUTO_PLAY_SWITCH_DEFAULT_STATE = 1;
    private static final String PICTORIAL_FAVORITE_ATTR_COLOR = "color";
    private static final String PICTORIAL_FAVORITE_ATTR_PATH = "path";
    private static final String PICTORIAL_FAVORITE_DIR;
    private static final String PICTORIAL_FAVORITE_SHARED_INFO_CONNECTOR = ":";
    private static final String PICTORIAL_FAVORITE_SHARED_PATH_BASE64_CODE = "L2RhdGEvZGF0YS9jb20uY29sb3Jvcy5waWN0b3JpYWwvZmlsZXMvZmF2b3JpdGUuc2hhcmVk";
    private static final String PICTORIAL_FAVORITE_WALLPAPER_MAX_RES_NAME = "favorite_photos_max_limit";
    private static final String PICTORIAL_FAVOURITE_KEY = "favoriteInfo";
    private static final String PICTORIAL_FAVOURITE_STRING_BASE64_CODE = "Y29udGVudDovL2NvbS5jb2xvcm9zLnBpY3RvcmlhbC5kYXRhLnByb3ZpZGVyLlBpY3RvcmlhbEZhdm9yaXRlUHJvdmlkZXIvZmF2b3JpdGU=";
    private static final String PICTORIAL_FILE_PATH_BASE_CEODE = "Q29sb3JPUw==";
    private static final String PICTORIAL_PKG_NAME_BASE64_CODE = "Y29tLmNvbG9yb3MucGljdG9yaWFs";
    private static final String PICTORIAL_PPIC_FILE_EXTENSION = ".ppic";
    private static final String PICTORIAL_SWITCH_SHARED_PATH_BASE64_CODE = "L2RhdGEvZGF0YS9jb20uY29sb3Jvcy5waWN0b3JpYWwvZmlsZXMvc3dpdGNoLnNoYXJlZA==";
    private static final String REGEX_FORMAT_FAVORITE_SHARED_INFO_RULE;
    private static final int SWITCH_STATE_CLOSED = 0;
    private static final int SWITCH_STATE_OPEN = 1;
    private static final String TAG = "WS.PictorialHelper";
    private static PictorialHelper sHelper;
    private Context mContext;

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory());
        String str = File.separator;
        sb.append(str);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, Utils.decodeBase64(PICTORIAL_FILE_PATH_BASE_CEODE), str, "Pictorial", str);
        sb.append(".Favorite");
        String string = sb.toString();
        PICTORIAL_FAVORITE_DIR = string;
        REGEX_FORMAT_FAVORITE_SHARED_INFO_RULE = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(string, str, ".+\\.ppic:[+-]?[0-9]*:[0-9]*");
        sHelper = null;
    }

    private PictorialHelper(Context context) {
        this.mContext = context;
    }

    private void addFavoriteWallpaperToCP(ContentProviderClient contentProviderClient, Map<String, String> map) throws RemoteException {
        if (map == null || map.isEmpty()) {
            Log.w(TAG, "addFavoriteWallpaperToCP, favoriteInfo is null or has noting, so just return.");
            return;
        }
        if (contentProviderClient == null) {
            Log.w(TAG, "addFavoriteWallpaperToCP, client is null, so just return.");
            return;
        }
        String strGenerateFormatString = generateFormatString(map);
        if (TextUtils.isEmpty(strGenerateFormatString)) {
            Log.w(TAG, "addFavoriteWallpaperToCP, can't generate favoriteInfoStrings, so just return.");
            return;
        }
        try {
            contentProviderClient.call("writeFavoriteWallpaper", null, FlowControlConfig$$ExternalSyntheticOutline0.m(PICTORIAL_FAVOURITE_KEY, strGenerateFormatString));
        } catch (RemoteException e) {
            Log.e(TAG, "addFavoriteWallpaperToCP, exception ex = " + e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void addFavoriteWallpaperToFile(java.util.Map<java.lang.String, java.lang.String> r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.wallpaper.sdk.PictorialHelper.addFavoriteWallpaperToFile(java.util.Map):void");
    }

    private String generateFormatString(Map<String, String> map) {
        String str = map.containsKey(PICTORIAL_FAVORITE_ATTR_PATH) ? map.get(PICTORIAL_FAVORITE_ATTR_PATH) : null;
        String str2 = map.containsKey("color") ? map.get("color") : null;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Log.w(TAG, "generateFormatString, color or path can't be null");
            return null;
        }
        return str + ":" + str2 + ":" + new File(str).lastModified();
    }

    private Context getPictorialContext() {
        return Utils.getRemoteContext(this.mContext, Utils.decodeBase64(PICTORIAL_PKG_NAME_BASE64_CODE));
    }

    public static PictorialHelper getPictorialHelper(Context context) {
        if (sHelper == null) {
            sHelper = new PictorialHelper(context);
        }
        return sHelper;
    }

    public int getPictorialIntConfig(String str) {
        if (str.equals(PICTORIAL_CONFIG_KEY_AUTH_SWITCH_BASE64_CODE)) {
            return Utils.getSystemIntSettings(this.mContext, PICTORIAL_CONFIG_KEY_AUTH_SWITCH_BASE64_CODE, 1);
        }
        if (str.equals(PICTORIAL_CONFIG_KEY_APPLY_SWITCH_BASE64_CODE)) {
            return Utils.getSystemIntSettings(this.mContext, PICTORIAL_CONFIG_KEY_APPLY_SWITCH_BASE64_CODE, 1);
        }
        if (str.equals(PICTORIAL_CONFIG_KEY_AUTO_PLAY_SWITCH_BASE64_CODE)) {
            return Utils.getSystemIntSettings(this.mContext, PICTORIAL_CONFIG_KEY_AUTO_PLAY_SWITCH_BASE64_CODE, 1);
        }
        return 0;
    }

    public void putPictorialIntConfig(String str, int i) {
        if (str.equals(PICTORIAL_CONFIG_KEY_AUTH_SWITCH_BASE64_CODE)) {
            Utils.putSystemIntSettings(this.mContext, PICTORIAL_CONFIG_KEY_AUTH_SWITCH_BASE64_CODE, i);
        } else if (str.equals(Utils.decodeBase64(PICTORIAL_CONFIG_KEY_APPLY_SWITCH_BASE64_CODE))) {
            Utils.putSystemIntSettings(this.mContext, Utils.decodeBase64(PICTORIAL_CONFIG_KEY_APPLY_SWITCH_BASE64_CODE), i);
        } else if (str.equals(Utils.decodeBase64(PICTORIAL_CONFIG_KEY_AUTO_PLAY_SWITCH_BASE64_CODE))) {
            Utils.putSystemIntSettings(this.mContext, Utils.decodeBase64(PICTORIAL_CONFIG_KEY_AUTO_PLAY_SWITCH_BASE64_CODE), i);
        }
    }

    public void setPictorialFavoriteWallpaper(String str, Bitmap bitmap, Map<String, String> map) {
        if (bitmap == null) {
            Log.w(TAG, "setPictorialFavoriteWallpaper, bmp is null, just return");
            return;
        }
        if (map == null || map.isEmpty()) {
            Log.w(TAG, "setPictorialFavoriteWallpaper, favoriteInfo is null or has noting, so just return.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        String str2 = PICTORIAL_FAVORITE_DIR;
        sb.append(str2);
        sb.append(File.separator);
        sb.append(System.currentTimeMillis());
        sb.append(PICTORIAL_PPIC_FILE_EXTENSION);
        String string = sb.toString();
        map.put(PICTORIAL_FAVORITE_ATTR_PATH, string);
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        ContentProviderClient contentProviderClientAcquireContentProviderClient = null;
        try {
            try {
                if (ImageProcess.saveBitmap(bitmap, string) && (contentProviderClientAcquireContentProviderClient = this.mContext.getContentResolver().acquireContentProviderClient(Uri.parse(Utils.decodeBase64(PICTORIAL_FAVOURITE_STRING_BASE64_CODE)))) != null) {
                    if (DEBUG) {
                        Log.d(TAG, "setPictorialFavoriteWallpaper, use addFavoriteWallpaperToCP");
                    }
                    addFavoriteWallpaperToCP(contentProviderClientAcquireContentProviderClient, map);
                }
                if (contentProviderClientAcquireContentProviderClient != null) {
                    contentProviderClientAcquireContentProviderClient.close();
                }
            } catch (Exception e) {
                Log.e(TAG, "setPictorialFavoriteWallpaper Exception = " + e);
                if (DEBUG) {
                    e.printStackTrace();
                }
                if (contentProviderClientAcquireContentProviderClient != null) {
                    contentProviderClientAcquireContentProviderClient.close();
                }
            }
        } catch (Throwable th) {
            if (contentProviderClientAcquireContentProviderClient != null) {
                contentProviderClientAcquireContentProviderClient.close();
            }
            throw th;
        }
    }
}
