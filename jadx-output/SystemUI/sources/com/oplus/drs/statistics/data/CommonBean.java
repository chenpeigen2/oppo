package com.oplus.drs.statistics.data;

import android.content.Context;
import com.oplus.drs.statistics.util.CastUtil;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class CommonBean extends TrackEvent {
    protected static final String EVENT_ID = "eventID";
    protected static final String LOG_MAP = "logMap";
    protected static final String LOG_TAG = "logTag";
    private int mAppId;
    private String mEventId;
    protected String mLogMap;
    private String mLogTag;

    public CommonBean(Context context, String str, String str2, String str3) {
        super(context);
        this.mLogMap = "";
        this.mAppId = 0;
        this.mLogTag = str2;
        this.mEventId = str3;
        setAppId(str);
        addTrackInfo(LOG_TAG, this.mLogTag);
        addTrackInfo(EVENT_ID, this.mEventId);
    }

    public int getAppID() {
        return this.mAppId;
    }

    public String getEventID() {
        return this.mEventId;
    }

    @Override // com.oplus.drs.statistics.data.TrackEvent
    public int getEventType() {
        return 1006;
    }

    public String getLogMap() {
        return this.mLogMap;
    }

    public String getLogTag() {
        return this.mLogTag;
    }

    public void setAppId(int i) {
        this.mAppId = i;
        addTrackInfo("appId", i);
    }

    public void setEventID(String str) {
        this.mEventId = str;
        addTrackInfo(EVENT_ID, str);
    }

    public void setLogMap(Map<String, String> map) {
        String string = CastUtil.map2JsonObject(map).toString();
        this.mLogMap = string;
        addTrackInfo(LOG_MAP, string);
    }

    public void setLogTag(String str) {
        this.mLogTag = str;
        addTrackInfo(LOG_TAG, str);
    }

    public String toString() {
        return " type is :" + getEventType() + ", tag is :" + getLogTag() + ", eventID is :" + getEventID() + ", map is :" + getLogMap();
    }

    public void setLogMap(String str) {
        if (str == null) {
            str = "";
        }
        this.mLogMap = str;
        addTrackInfo(LOG_MAP, str);
    }

    public CommonBean(Context context, String str, String str2) {
        super(context);
        this.mLogMap = "";
        this.mAppId = 0;
        this.mLogTag = str;
        this.mEventId = str2;
        addTrackInfo(LOG_TAG, str);
        addTrackInfo(EVENT_ID, this.mEventId);
    }

    public CommonBean(Context context) {
        super(context);
        this.mLogMap = "";
        this.mLogTag = "";
        this.mEventId = "";
        this.mAppId = 0;
    }
}
