package com.oplus.coreapp.appfeature;

import android.content.ContentResolver;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AppFeatureCache {
    public static AppFeatureProviderUtils.CACHE_MODE sCachedModeDefault;
    public static AppFeatureProviderUtils.CACHE_MODE sCachedModeFirst;
    public static AppFeatureProviderUtils.CACHE_MODE sCachedModeSecond;
    public static final List mAppFeatureCacheList = new ArrayList();
    public static final List mAppFeatureCacheFirstList = new ArrayList();
    public static final List mAppFeatureCacheSecondList = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class AppFeatureCacheHolder {
        public static final AppFeatureCache INSTANCE = new AppFeatureCache();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppFeatureData {
        public String mFeatureName;
        public Integer mId;
        public String mJasonStr;
        public String mParameters;

        public String getFeatureName() {
            return this.mFeatureName;
        }

        public Integer getId() {
            return this.mId;
        }

        public String getJasonStr() {
            return this.mJasonStr;
        }

        public String getParameters() {
            return this.mParameters;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AppFeatureData{_id='");
            sb.append(this.mId);
            sb.append("'featureName='");
            sb.append(this.mFeatureName);
            sb.append("', parameters='");
            sb.append(this.mParameters);
            sb.append("', jasonStr='");
            return DebugInfo$$ExternalSyntheticOutline0.m(sb, this.mJasonStr, "'}");
        }
    }

    static {
        AppFeatureProviderUtils.CACHE_MODE cache_mode = AppFeatureProviderUtils.CACHE_MODE.CACHE_AND_DB;
        sCachedModeDefault = cache_mode;
        sCachedModeFirst = cache_mode;
        sCachedModeSecond = cache_mode;
    }

    public static void clearCursorInCache(List list) {
        synchronized (AppFeatureCache.class) {
            Log.i("AppFeatureCache", "clearCursorInCache");
            list.clear();
        }
    }

    public static AppFeatureCache getInstance() {
        return AppFeatureCacheHolder.INSTANCE;
    }

    private MatrixCursor getMatrixCursor() {
        return new MatrixCursor(new String[]{"_id", "featurename", "parameters", "lists"});
    }

    public static void invalidateAppFeatureCache(ContentResolver contentResolver, AppFeatureProviderUtils.FeatureID featureID, List list, List list2) {
        Cursor cursorQuery;
        Log.i("AppFeatureCache", "invalidateAppFeatureCache run in");
        Uri uriForFeatureID = AppFeatureProviderUtils.getUriForFeatureID(featureID);
        if (list2 == null || list2.size() != 0) {
            cursorQuery = contentResolver.query(uriForFeatureID, null, "featurename in('" + TextUtils.join("','", list2) + "')", null, null);
        } else {
            cursorQuery = contentResolver.query(uriForFeatureID, null, null, null, null);
        }
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            do {
                Integer numValueOf = Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("_id")));
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("featurename"));
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("parameters"));
                String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("lists"));
                synchronized (AppFeatureCache.class) {
                    AppFeatureData appFeatureData = new AppFeatureData();
                    appFeatureData.mId = numValueOf;
                    appFeatureData.mFeatureName = string;
                    appFeatureData.mParameters = string2;
                    appFeatureData.mJasonStr = string3;
                    VarHandle.storeStoreFence();
                    list.add(appFeatureData);
                }
            } while (cursorQuery.moveToNext());
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        Log.i("AppFeatureCache", "invalidateAppFeatureCache size: " + ((ArrayList) mAppFeatureCacheList).size());
    }

    public final Cursor getCursorFromCache(AppFeatureProviderUtils.FeatureID featureID, String str) {
        List<AppFeatureData> list;
        int iOrdinal = featureID.ordinal();
        if (iOrdinal == 0) {
            list = mAppFeatureCacheList;
        } else if (iOrdinal == 1) {
            list = mAppFeatureCacheFirstList;
        } else {
            if (iOrdinal != 2) {
                Path$$ExternalSyntheticBUOutline0.m("getCacheList FeatureID is not supported");
                return null;
            }
            list = mAppFeatureCacheSecondList;
        }
        if (list != null && list.size() == 0) {
            return null;
        }
        MatrixCursor matrixCursor = getMatrixCursor();
        synchronized (AppFeatureCache.class) {
            try {
                for (AppFeatureData appFeatureData : list) {
                    if (appFeatureData != null && appFeatureData.getFeatureName() != null && appFeatureData.getFeatureName().equals(str)) {
                        matrixCursor.addRow(new Object[]{appFeatureData.getId(), appFeatureData.getFeatureName(), appFeatureData.getParameters(), appFeatureData.getJasonStr()});
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (matrixCursor.getCount() != 0) {
            return matrixCursor;
        }
        matrixCursor.close();
        return null;
    }
}
