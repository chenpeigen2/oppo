package com.oplus.systemui.aod.bitmoji;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.UserHandle;
import android.text.TextUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusBitmojiAodProvider extends ContentProvider {
    private static final String AUTHORITY = "com.oplusos.systemui.aod.bitmoji.ContentProvider";
    private static final int BITMOJI_AVATAR = 2;
    private static final int BITMOJI_DOWNLOAD_SETTINGS = 8;
    private static final int BITMOJI_DOWNLOAD_STATUS = 5;
    private static final int BITMOJI_IS_APPLY_FIRST_TIME = 4;
    private static final int BITMOJI_MDM = 6;
    private static final int BITMOJI_PACKAGE_STATUS = 3;
    private static final int BITMOJI_STATUS = 1;
    private static final int BITMOJI_STICKER = 7;
    private static final String KEY_ACTIVE_PACK = "activePack";
    private static final String KEY_BITMOJI_APPLY_FIRST_TIME = "bitmojiApplyFirstTime";
    private static final String KEY_BITMOJI_AVATAR = "bitmojiAvatar";
    private static final String KEY_BITMOJI_DOWNLOAD = "bitmojiDownload";
    private static final String KEY_BITMOJI_DOWNLOAD_SETTINGS = "bitmojiDownloadSettings";
    private static final String KEY_BITMOJI_DOWNLOAD_STATUS = "bitmojiDownloadStatus";
    private static final String KEY_BITMOJI_MDM = "bitmojiMDM";
    private static final String KEY_BITMOJI_PACKAGE_INSTALL = "bitmojiPackageInstall";
    private static final String KEY_BITMOJI_STATUS = "bitmojiStatus";
    private static final String KEY_BITMOJI_STICKER = "bitmojiSticker";
    private static final String KEY_COLUMN_RESULT = "result";
    private static final String KEY_COLUMN_STATUS = "status";
    private static final String KEY_IMAGE = "image";
    private static final String KEY_MDM_LABEL = "mdmLabel";
    private static final String KEY_MDM_VALUE = "mdmValue";
    private static final String KEY_TRIGGER_CHANGED = "triggerChanged";
    private static final String MIME_TYPE_PNG = "image/png";
    private static final String TAG = "OplusBitmojiAodProvider";
    private static final int VIA_MOBILE = 1;
    private static final int VIA_UNSET = 0;
    private static final int VIA_WIFI = 2;
    private static final UriMatcher sUriMatcher;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        sUriMatcher = uriMatcher;
        uriMatcher.addURI(AUTHORITY, KEY_BITMOJI_STATUS, 1);
        uriMatcher.addURI(AUTHORITY, KEY_BITMOJI_AVATAR, 2);
        uriMatcher.addURI(AUTHORITY, KEY_BITMOJI_PACKAGE_INSTALL, 3);
        uriMatcher.addURI(AUTHORITY, KEY_BITMOJI_APPLY_FIRST_TIME, 4);
        uriMatcher.addURI(AUTHORITY, KEY_BITMOJI_DOWNLOAD_STATUS, 5);
        uriMatcher.addURI(AUTHORITY, KEY_BITMOJI_MDM, 6);
        uriMatcher.addURI(AUTHORITY, KEY_BITMOJI_STICKER, 7);
        uriMatcher.addURI(AUTHORITY, KEY_BITMOJI_DOWNLOAD_SETTINGS, 8);
    }

    private void checkPermissionInner(Uri uri) {
        int callingAppId = UserHandle.getCallingAppId();
        if (callingAppId == 0 || callingAppId == 1000 || hasPermissionForCallingPackage()) {
            return;
        }
        throw new SecurityException("Permission Denial: not support for " + getCallingPackage());
    }

    private void checkReadPermission(String str) {
        int callingAppId = UserHandle.getCallingAppId();
        if (callingAppId == 0 || callingAppId == 1000 || hasPermissionForCallingPackage()) {
            return;
        }
        throw new SecurityException("Permission Denial: not support for " + getCallingPackage());
    }

    private void checkWritePermission(Uri uri) {
        checkPermissionInner(uri);
    }

    private static Uri getBitmojiAvatarUri() {
        return new Uri.Builder().scheme("content").authority(AUTHORITY).appendPath(KEY_BITMOJI_AVATAR).build();
    }

    private static Uri getDownloadStatusUri() {
        return new Uri.Builder().scheme("content").authority(AUTHORITY).appendPath(KEY_BITMOJI_DOWNLOAD_STATUS).build();
    }

    private static Uri getPlayStoreStatusChangedUri() {
        return new Uri.Builder().scheme("content").authority(AUTHORITY).appendPath(KEY_BITMOJI_PACKAGE_INSTALL).build();
    }

    private static Uri getTriggerChangedUri() {
        return new Uri.Builder().scheme("content").authority(AUTHORITY).appendPath(KEY_TRIGGER_CHANGED).build();
    }

    private boolean hasPermissionForCallingPackage() {
        String callingPackage = getCallingPackage();
        if (TextUtils.isEmpty(callingPackage)) {
            return false;
        }
        callingPackage.hashCode();
        return callingPackage.equals("com.oplus.aod") || callingPackage.equals("com.android.systemui");
    }

    public static void notifyAvatarUpdate(Context context) {
        context.getContentResolver().notifyChange(getBitmojiAvatarUri(), null);
    }

    public static void notifyDownloadStatusUpdate(Context context) {
        context.getContentResolver().notifyChange(getDownloadStatusUri(), null);
    }

    public static void notifyPlayStoreStatusChanged(Context context) {
        context.getContentResolver().notifyChange(getPlayStoreStatusChangedUri(), null);
    }

    public static void notifyTriggerChanged(Context context) {
        try {
            context.getContentResolver().notifyChange(getTriggerChangedUri(), null);
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_AOD, TAG, "notifyTriggerChanged e = " + e);
        }
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        Object[] aodImage;
        Bundle bundle2;
        checkReadPermission(str);
        if (UserHandle.getCallingUserId() != 0) {
            return null;
        }
        str.hashCode();
        switch (str) {
            case "bitmojiDownloadSettings":
                OplusBitmojiHelper.getInstance().setDownloadViaMobile("true".equals(str2));
                if (OplusBitmojiHelper.getInstance().isApplyFirstTime()) {
                    OplusBitmojiHelper oplusBitmojiHelper = OplusBitmojiHelper.getInstance();
                    oplusBitmojiHelper.mContext.getSharedPreferences("bitmoji_info_prefs", 0).edit().putBoolean("apply_first_time", false).commit();
                    oplusBitmojiHelper.registerCheckUpdateStickerAlarm();
                    break;
                }
                break;
            case "bitmojiMDM":
                if (bundle != null) {
                    String string = bundle.getString(KEY_MDM_LABEL);
                    String string2 = bundle.getString(KEY_MDM_VALUE);
                    if (!TextUtils.isEmpty(string)) {
                        MdmLogger.getInstance(getContext()).trackFromSettings(string, string2);
                        break;
                    }
                }
                break;
            case "bitmojiSticker":
                OplusBitmojiManager bitmojiManager = OplusBitmojiHelper.getInstance().getBitmojiManager();
                if (bitmojiManager != null && (aodImage = bitmojiManager.getAodImage()) != null) {
                    bundle2 = new Bundle();
                    bundle2.putString(KEY_ACTIVE_PACK, (String) aodImage[0]);
                    Object obj = aodImage[1];
                    if (!(obj instanceof String)) {
                        bundle2.putInt(KEY_IMAGE, ((Integer) obj).intValue());
                        break;
                    } else {
                        bundle2.putString(KEY_IMAGE, (String) obj);
                        break;
                    }
                }
                break;
            case "bitmojiDownload":
                OplusBitmojiHelper.getInstance().mDownloadManager.startDownloadAll("start downloading", "force".equals(str2));
                break;
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        int iMatch = sUriMatcher.match(uri);
        if (iMatch == 1) {
            return "vnd.android.cursor.item/status";
        }
        if (iMatch != 2) {
            return null;
        }
        return MIME_TYPE_PNG;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        int userIdFromUri = ContentProvider.getUserIdFromUri(uri, UserHandle.getCallingUserId());
        checkReadPermission(uri);
        if (sUriMatcher.match(uri) != 2 || userIdFromUri != 0) {
            return null;
        }
        File avatarFile = OplusBitmojiHelper.getInstance().getAvatarFile();
        if (avatarFile.exists()) {
            return ParcelFileDescriptor.open(avatarFile, ParcelFileDescriptor.parseMode(str));
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) throws JSONException {
        int userIdFromUri = ContentProvider.getUserIdFromUri(uri, UserHandle.getCallingUserId());
        LogUtil.i(LogUtil.TAG_AOD, TAG, "query: uri= " + uri + ", callingPackage= " + getCallingPackage() + ", userId= " + userIdFromUri);
        checkReadPermission(uri);
        int iMatch = sUriMatcher.match(uri);
        int i = 1;
        if (iMatch == 1) {
            if (userIdFromUri != 0) {
                return null;
            }
            MatrixCursor matrixCursor = new MatrixCursor(new String[]{"status"});
            matrixCursor.newRow().add("status", Integer.valueOf(OplusBitmojiHelper.getInstance().getOpBitmojiStatus()));
            return matrixCursor;
        }
        if (iMatch == 8) {
            if (userIdFromUri != 0) {
                return null;
            }
            MatrixCursor matrixCursor2 = new MatrixCursor(new String[]{"result"});
            if (OplusBitmojiHelper.getInstance().isApplyFirstTime()) {
                i = 0;
            } else if (!OplusBitmojiHelper.isDownloadViaMobile(getContext())) {
                i = 2;
            }
            matrixCursor2.newRow().add("result", Integer.valueOf(i));
            return matrixCursor2;
        }
        if (iMatch == 4) {
            if (userIdFromUri != 0) {
                return null;
            }
            MatrixCursor matrixCursor3 = new MatrixCursor(new String[]{"result"});
            matrixCursor3.newRow().add("result", Integer.valueOf(OplusBitmojiHelper.getInstance().isApplyFirstTime() ? 1 : 0));
            return matrixCursor3;
        }
        if (iMatch != 5 || userIdFromUri != 0) {
            return null;
        }
        MatrixCursor matrixCursor4 = new MatrixCursor(new String[]{"status"});
        matrixCursor4.newRow().add("status", Integer.valueOf(OplusBitmojiHelper.getInstance().getBitmojiDownloadStatus()));
        return matrixCursor4;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) throws JSONException {
        int userIdFromUri = ContentProvider.getUserIdFromUri(uri, UserHandle.getCallingUserId());
        checkWritePermission(uri);
        if (sUriMatcher.match(uri) == 3 && userIdFromUri == 0) {
            OplusBitmojiHelper oplusBitmojiHelper = OplusBitmojiHelper.getInstance();
            oplusBitmojiHelper.getClass();
            if (contentValues == null || contentValues.isEmpty()) {
                LogUtil.w(LogUtil.TAG_AOD, "OplusBitmojiHelper", "updateStatusFromStore values null or empty");
            } else {
                String asString = contentValues.getAsString("action");
                boolean zBooleanValue = contentValues.containsKey("success") ? contentValues.getAsBoolean("success").booleanValue() : false;
                if ("com.android.launcher.action.ACTION_PACKAGE_DEQUEUED".equals(asString) && zBooleanValue) {
                    oplusBitmojiHelper.clearStatusFromStore();
                } else {
                    SharedPreferences sharedPreferences = oplusBitmojiHelper.mContext.getSharedPreferences("bitmoji_info_prefs", 0);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("action", asString);
                        if (contentValues.containsKey("success")) {
                            jSONObject.put("success", zBooleanValue);
                        }
                        if (contentValues.containsKey("timestemp")) {
                            jSONObject.put("timestemp", contentValues.getAsLong("timestemp"));
                        }
                    } catch (JSONException unused) {
                        LogUtil.e(LogUtil.TAG_AOD, "OplusBitmojiHelper", "updateStatusFromStore occur error : JSONException");
                    }
                    sharedPreferences.edit().putString("status_from_store", jSONObject.toString()).commit();
                }
            }
            getContext().getContentResolver().notifyChange(uri, null);
        }
        return 0;
    }

    private void checkReadPermission(Uri uri) {
        checkPermissionInner(uri);
    }
}
