package com.oplus.drs.statistics.data;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.oplus.drs.statistics.OTrackContext;
import com.oplus.drs.statistics.record.StatIdManager;
import com.oplus.drs.statistics.storage.PreferenceHandler;
import com.oplus.drs.statistics.util.ApkInfoUtil;
import java.util.Map;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class TrackEvent {
    protected static final String APP_ID = "appId";
    protected static final String APP_ID_STR = "appIdStr";
    protected static final String APP_NAME = "appName";
    protected static final String APP_PACKAGE = "appPackage";
    protected static final String APP_SESSION_ID = "statSId";
    protected static final String APP_VERSION = "appVersion";
    public static final String CONTENT_VALUES = "contentValues";
    protected static final String DATA_TYPE = "dataType";
    protected static final String HEADER_FLAG = "headerFlag";
    protected static final String SSOID = "ssoid";
    private static final String TAG = "TrackEvent";
    private final Context mContext;
    private int mHeaderFlag;
    private final ArrayMap<String, Object> mTrackInfo;
    private String mAppId = "";
    private String mPackageName = "";
    private String mVersionName = "";
    private String mAppName = "";

    public TrackEvent(Context context) {
        Objects.requireNonNull(context, "TrackEvent: context is null");
        this.mContext = context;
        this.mTrackInfo = new ArrayMap<>();
    }

    public void addTrackInfo(String str, int i) {
        this.mTrackInfo.put(str, Integer.valueOf(i));
    }

    public String getAppId() {
        return this.mAppId;
    }

    public String getAppName() {
        return this.mAppName;
    }

    public Context getContext() {
        return this.mContext;
    }

    public abstract int getEventType();

    public String getPackageName() {
        return this.mPackageName;
    }

    public Map<String, Object> getTrackInfo() {
        return new ArrayMap(this.mTrackInfo);
    }

    public String getVersionName() {
        return this.mVersionName;
    }

    public void initBaseTrackInfo(Context context, String str) {
        setAppId(str);
        this.mTrackInfo.put(DATA_TYPE, Integer.valueOf(getEventType()));
        this.mTrackInfo.put(SSOID, PreferenceHandler.sMemoryPref.getString(SSOID, "0"));
        ArrayMap<String, Object> arrayMap = this.mTrackInfo;
        StatIdManager statIdManager = StatIdManager.getInstance();
        if (statIdManager.mAppSessionId == null) {
            statIdManager.refreshAppSessionIdIfNeed();
        }
        arrayMap.put(APP_SESSION_ID, statIdManager.mAppSessionId);
        OTrackContext oTrackContext = OTrackContext.get(str);
        if (oTrackContext != null) {
            this.mTrackInfo.put(HEADER_FLAG, Integer.valueOf(oTrackContext.getConfig().getHeaderFlag()));
        }
        this.mTrackInfo.put(APP_VERSION, ApkInfoUtil.getVersionName(context));
        this.mTrackInfo.put(APP_PACKAGE, ApkInfoUtil.getPackageName(context));
        this.mTrackInfo.put(APP_NAME, ApkInfoUtil.getAppName(context));
    }

    public void setAppId(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mAppId = str;
        addTrackInfo(APP_ID_STR, str);
        if (TextUtils.isDigitsOnly(this.mAppId)) {
            addTrackInfo(APP_ID, Integer.parseInt(this.mAppId));
        }
    }

    public void setAppName(String str) {
        this.mAppName = str;
        addTrackInfo(APP_NAME, str);
    }

    public void setHeaderFlag(int i) {
        this.mHeaderFlag = i;
        addTrackInfo(HEADER_FLAG, i);
    }

    public void setPackageName(String str) {
        this.mPackageName = str;
        addTrackInfo(APP_PACKAGE, str);
    }

    public void setVersionName(String str) {
        this.mVersionName = str;
        addTrackInfo(APP_VERSION, str);
    }

    public void addTrackInfo(String str, long j) {
        this.mTrackInfo.put(str, Long.valueOf(j));
    }

    public void addTrackInfo(String str, boolean z) {
        this.mTrackInfo.put(str, Boolean.valueOf(z));
    }

    public void addTrackInfo(String str, String str2) {
        this.mTrackInfo.put(str, str2);
    }

    public void addTrackInfo(String str, Bundle bundle) {
        this.mTrackInfo.put(str, bundle);
    }
}
