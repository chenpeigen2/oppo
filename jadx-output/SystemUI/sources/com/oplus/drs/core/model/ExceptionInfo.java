package com.oplus.drs.core.model;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ExceptionInfo {
    public String appId;
    public String eventGroup;
    public String eventId;
    public long eventTime;
    public String reason;

    public String getAppId() {
        return this.appId;
    }

    public String getEventGroup() {
        return this.eventGroup;
    }

    public String getEventId() {
        return this.eventId;
    }

    public long getEventTime() {
        return this.eventTime;
    }

    public String getReason() {
        return this.reason;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setEventGroup(String str) {
        this.eventGroup = str;
    }

    public void setEventId(String str) {
        this.eventId = str;
    }

    public void setEventTime(long j) {
        this.eventTime = j;
    }

    public void setReason(String str) {
        this.reason = str;
    }

    public final String toJson() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = this.appId;
            if (str == null) {
                str = "";
            }
            jSONObject.put("app_id", str);
            String str2 = this.eventGroup;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("event_group", str2);
            String str3 = this.eventId;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("event_id", str3);
            jSONObject.put("event_time", this.eventTime);
            String str4 = this.reason;
            jSONObject.put("reason", str4 != null ? str4 : "");
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "{}";
        }
    }
}
