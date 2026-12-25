package com.oplus.coreapp.appfeature;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import java.util.ArrayList;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONArray;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class AppFeatureProviderUtils {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class CACHE_MODE {
        public static final /* synthetic */ CACHE_MODE[] $VALUES;
        public static final CACHE_MODE CACHE_AND_DB;
        public static final CACHE_MODE CACHE_ONLY;

        static {
            CACHE_MODE cache_mode = new CACHE_MODE("CACHE_ONLY", 0);
            CACHE_ONLY = cache_mode;
            CACHE_MODE cache_mode2 = new CACHE_MODE("CACHE_AND_DB", 1);
            CACHE_AND_DB = cache_mode2;
            $VALUES = new CACHE_MODE[]{cache_mode, cache_mode2};
        }

        public static CACHE_MODE valueOf(String str) {
            return (CACHE_MODE) Enum.valueOf(CACHE_MODE.class, str);
        }

        public static CACHE_MODE[] values() {
            return (CACHE_MODE[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class FeatureID {
        public static final /* synthetic */ FeatureID[] $VALUES;
        public static final FeatureID DYNAMIC_SIMSLOT_1;
        public static final FeatureID DYNAMIC_SIMSLOT_2;
        public static final FeatureID STATIC_COMPONENT;

        static {
            FeatureID featureID = new FeatureID("STATIC_COMPONENT", 0);
            STATIC_COMPONENT = featureID;
            FeatureID featureID2 = new FeatureID("DYNAMIC_SIMSLOT_1", 1);
            DYNAMIC_SIMSLOT_1 = featureID2;
            FeatureID featureID3 = new FeatureID("DYNAMIC_SIMSLOT_2", 2);
            DYNAMIC_SIMSLOT_2 = featureID3;
            $VALUES = new FeatureID[]{featureID, featureID2, featureID3};
        }

        public static FeatureID valueOf(String str) {
            return (FeatureID) Enum.valueOf(FeatureID.class, str);
        }

        public static FeatureID[] values() {
            return (FeatureID[]) $VALUES.clone();
        }
    }

    public static void enableAppFeatureCache(ContentResolver contentResolver, FeatureID featureID, List list) {
        List list2;
        AppFeatureCache.getInstance().getClass();
        Log.i("AppFeatureCache", "enableAppFeatureCache: " + featureID.name());
        int iOrdinal = featureID.ordinal();
        if (iOrdinal == 0) {
            list2 = AppFeatureCache.mAppFeatureCacheList;
        } else if (iOrdinal == 1) {
            list2 = AppFeatureCache.mAppFeatureCacheFirstList;
        } else {
            if (iOrdinal != 2) {
                Path$$ExternalSyntheticBUOutline0.m("getCacheList FeatureID is not supported");
                return;
            }
            list2 = AppFeatureCache.mAppFeatureCacheSecondList;
        }
        int iOrdinal2 = featureID.ordinal();
        CACHE_MODE cache_mode = CACHE_MODE.CACHE_ONLY;
        if (iOrdinal2 == 0) {
            AppFeatureCache.clearCursorInCache(list2);
            AppFeatureCache.invalidateAppFeatureCache(contentResolver, featureID, list2, list);
            AppFeatureCache.sCachedModeDefault = cache_mode;
        } else {
            if (iOrdinal2 == 1) {
                List list3 = AppFeatureCache.mAppFeatureCacheFirstList;
                AppFeatureCache.clearCursorInCache(list3);
                AppFeatureCache.invalidateAppFeatureCache(contentResolver, featureID, list3, list);
                AppFeatureCache.sCachedModeFirst = cache_mode;
                return;
            }
            if (iOrdinal2 != 2) {
                return;
            }
            List list4 = AppFeatureCache.mAppFeatureCacheSecondList;
            AppFeatureCache.clearCursorInCache(list4);
            AppFeatureCache.invalidateAppFeatureCache(contentResolver, featureID, list4, list);
            AppFeatureCache.sCachedModeSecond = cache_mode;
        }
    }

    public static Cursor getAppFeatureCursor(ContentResolver contentResolver, FeatureID featureID, String str) {
        CACHE_MODE cache_mode;
        Cursor cursorFromCache = AppFeatureCache.getInstance().getCursorFromCache(featureID, str);
        if (cursorFromCache == null) {
            int iOrdinal = featureID.ordinal();
            if (iOrdinal == 0) {
                cache_mode = AppFeatureCache.sCachedModeDefault;
            } else if (iOrdinal == 1) {
                cache_mode = AppFeatureCache.sCachedModeFirst;
            } else {
                if (iOrdinal != 2) {
                    Path$$ExternalSyntheticBUOutline0.m("getCachedMode featureID is not supported");
                    return null;
                }
                cache_mode = AppFeatureCache.sCachedModeSecond;
            }
            if (cache_mode != CACHE_MODE.CACHE_ONLY) {
                return contentResolver.query(getUriForFeatureID(featureID), null, "featurename=?", new String[]{str}, null);
            }
        }
        return cursorFromCache;
    }

    public static boolean getBoolean(ContentResolver contentResolver, String str, boolean z) {
        String stringForFeature = getStringForFeature(contentResolver, FeatureID.STATIC_COMPONENT, str, "boolean");
        if (!TextUtils.isEmpty(stringForFeature)) {
            return Boolean.parseBoolean(stringForFeature);
        }
        Log.e("AppFeatureProviderUtils", "getBoolean: getStringForFeature return null");
        return z;
    }

    public static int getInt(ContentResolver contentResolver, FeatureID featureID, String str, int i) {
        String stringForFeature = getStringForFeature(contentResolver, featureID, str, "int");
        if (!TextUtils.isEmpty(stringForFeature)) {
            return Integer.parseInt(stringForFeature);
        }
        Log.e("AppFeatureProviderUtils", "getInt: getStringForFeature return null");
        return i;
    }

    public static String getString(ContentResolver contentResolver, String str, String str2) {
        String stringForFeature = getStringForFeature(contentResolver, FeatureID.STATIC_COMPONENT, str, "String");
        if (stringForFeature != null) {
            return stringForFeature;
        }
        Log.e("AppFeatureProviderUtils", "getString: getStringForFeature return null");
        return str2;
    }

    public static String getStringForFeature(ContentResolver contentResolver, FeatureID featureID, String str, String str2) {
        int iIndexOf;
        String strSubstring = null;
        if (contentResolver != null && !TextUtils.isEmpty(str)) {
            Cursor appFeatureCursor = getAppFeatureCursor(contentResolver, featureID, str);
            if (appFeatureCursor != null && appFeatureCursor.moveToFirst()) {
                do {
                    String string = appFeatureCursor.getString(appFeatureCursor.getColumnIndexOrThrow("parameters"));
                    if (string != null && !string.isEmpty()) {
                        String[] strArrSplit = string.split(";");
                        if (strArrSplit.length > 0) {
                            int length = strArrSplit.length;
                            int i = 0;
                            while (true) {
                                if (i < length) {
                                    String str3 = strArrSplit[i];
                                    if (str3 != null && !str3.isEmpty() && (iIndexOf = str3.indexOf(UserA11yQsShortcutsRepository.SETTING_SEPARATOR)) > 0 && str3.substring(0, iIndexOf).equals(str2)) {
                                        strSubstring = str3.substring(iIndexOf + 1);
                                        break;
                                    }
                                    i++;
                                } else {
                                    break;
                                }
                            }
                            if (strSubstring == null) {
                                break;
                                break;
                            }
                            break;
                        }
                    } else {
                        strSubstring = "";
                    }
                } while (appFeatureCursor.moveToNext());
            }
            if (appFeatureCursor != null) {
                appFeatureCursor.close();
            }
        }
        return strSubstring;
    }

    public static List getStringList(ContentResolver contentResolver, String str) {
        ArrayList arrayList = new ArrayList();
        if (contentResolver != null && !TextUtils.isEmpty(str)) {
            Cursor appFeatureCursor = getAppFeatureCursor(contentResolver, FeatureID.STATIC_COMPONENT, str);
            if (appFeatureCursor != null && appFeatureCursor.moveToFirst()) {
                String string = appFeatureCursor.getString(appFeatureCursor.getColumnIndexOrThrow("lists"));
                try {
                    ArrayList arrayList2 = new ArrayList();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        arrayList2.add(jSONArray.getString(i));
                    }
                    arrayList = arrayList2;
                } catch (Exception e) {
                    Log.e("AppFeatureProviderUtils", "getStringListForFeature error: " + e.toString());
                }
            }
            if (appFeatureCursor != null) {
                appFeatureCursor.close();
            }
        }
        return arrayList;
    }

    public static Uri getUriForFeatureID(FeatureID featureID) {
        Uri uri = Uri.parse("content://com.oplus.customize.coreapp.configmanager.configprovider.AppFeatureProvider");
        int iOrdinal = featureID.ordinal();
        if (iOrdinal == 0) {
            return uri.buildUpon().appendPath("app_feature").build();
        }
        if (iOrdinal == 1) {
            return uri.buildUpon().appendPath("app_feature_first").build();
        }
        if (iOrdinal == 2) {
            return uri.buildUpon().appendPath("app_feature_second").build();
        }
        Path$$ExternalSyntheticBUOutline0.m("getUriForFeatureID featureID is not support");
        return null;
    }

    public static boolean isFeatureSupport(ContentResolver contentResolver, FeatureID featureID, String str) {
        String stringForFeature = getStringForFeature(contentResolver, featureID, str, "boolean");
        if (stringForFeature == null) {
            return false;
        }
        if ("".equals(stringForFeature)) {
            return true;
        }
        return Boolean.parseBoolean(stringForFeature);
    }

    public static void isFeatureSupport(ContentResolver contentResolver, String str) {
        isFeatureSupport(contentResolver, FeatureID.STATIC_COMPONENT, str);
    }
}
