package com.oplus.drs.core.model;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.heytap.accessory.bean.Message;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.DiscoveryServiceConstants;
import com.oplus.drs.core.util.OTrackEventUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes2.dex */
public class OTrackEvent {
    public static final int LOCAL_TIME = 2;
    public static final int NTP_TIME = 1;
    public String app_id;
    public String app_key;
    public String app_secret;
    public String app_uuid;
    public String channel;
    public String client_id;
    public int client_type;
    public String custom_client_id;
    public JSONObject custom_header;
    public String duid;
    public String event_access;
    public final String event_group;
    public final String event_id;
    public final Map<String, Object> event_info;
    public long event_time;
    public int event_time_type;
    private final Map<String, Object> extra_data;
    public String feedback_region;
    public String ouid;
    public String pkgName;
    public int pkgVersionCode;
    public String pkgVersionName;
    public String region;
    public final int sdk_version;
    public final String sequence_id;
    public final String session_id;
    public final TrackType source_sdk;
    public String user_id;
    public String user_token;
    public String uuid;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public final String app_id;
        public String app_key;
        public String app_secret;
        public String app_uuid;
        public String channel;
        public String client_id;
        public int client_type;
        public String custom_client_id;
        public JSONObject custom_header;
        public String duid;
        public String event_access;
        public final String event_group;
        public final String event_id;
        public final Map event_info;
        public String feedback_region;
        public String ouid;
        public String pkgName;
        public int pkgVersionCode;
        public String pkgVersionName;
        public String region;
        public final int sdk_version;
        public final TrackType source_sdk;
        public String user_id;
        public String user_token;
        public String uuid;
        public long event_time = System.currentTimeMillis();
        public int event_time_type = 2;
        public String session_id = "";
        public String sequence_id = UUID.randomUUID().toString();
        public Map extra_data = new HashMap();

        public Builder(String str, String str2, Map map, String str3, TrackType trackType, int i) {
            this.event_group = str;
            this.event_id = str2;
            this.event_info = new HashMap(map);
            this.app_id = str3;
            this.source_sdk = trackType;
            this.sdk_version = i;
        }

        public Builder setAppKey(String str) {
            this.app_key = str;
            return this;
        }

        public Builder setAppSecret(String str) {
            this.app_secret = str;
            return this;
        }

        public Builder setAppUuid(String str) {
            this.app_uuid = str;
            return this;
        }

        public Builder setChannel(String str) {
            this.channel = str;
            return this;
        }

        public Builder setClientId(String str) {
            this.client_id = str;
            return this;
        }

        public Builder setClientType(int i) {
            this.client_type = i;
            return this;
        }

        public Builder setCustomClientId(String str) {
            this.custom_client_id = str;
            return this;
        }

        public Builder setCustomHeader(JSONObject jSONObject) {
            this.custom_header = jSONObject;
            return this;
        }

        public Builder setDuid(String str) {
            this.duid = str;
            return this;
        }

        public Builder setEventAccess(String str) {
            this.event_access = str;
            return this;
        }

        public Builder setEventTime(long j) {
            this.event_time = j;
            return this;
        }

        public Builder setEventTimeType(int i) {
            this.event_time_type = i;
            return this;
        }

        public Builder setExtraData(Map<String, Object> map) {
            this.extra_data = new HashMap(map);
            return this;
        }

        public Builder setFeedbackRegion(String str) {
            this.feedback_region = str;
            return this;
        }

        public Builder setOuid(String str) {
            this.ouid = str;
            return this;
        }

        public Builder setPkgName(String str) {
            this.pkgName = str;
            return this;
        }

        public Builder setPkgVersionCode(int i) {
            this.pkgVersionCode = i;
            return this;
        }

        public Builder setPkgVersionName(String str) {
            this.pkgVersionName = str;
            return this;
        }

        public Builder setRegion(String str) {
            this.region = str;
            return this;
        }

        public Builder setSequenceId(String str) {
            this.sequence_id = str;
            return this;
        }

        public Builder setSessionId(String str) {
            this.session_id = str;
            return this;
        }

        public Builder setUserId(String str) {
            this.user_id = str;
            return this;
        }

        public Builder setUserToken(String str) {
            this.user_token = str;
            return this;
        }

        public Builder setUuid(String str) {
            this.uuid = str;
            return this;
        }
    }

    private OTrackEvent(Builder builder) {
        this.event_group = builder.event_group;
        this.event_id = builder.event_id;
        this.event_info = builder.event_info;
        this.app_id = builder.app_id;
        this.event_time = builder.event_time;
        this.event_time_type = builder.event_time_type;
        this.session_id = builder.session_id;
        this.sequence_id = builder.sequence_id;
        this.source_sdk = builder.source_sdk;
        this.sdk_version = builder.sdk_version;
        this.extra_data = builder.extra_data;
        this.app_key = builder.app_key;
        this.app_secret = builder.app_secret;
        this.custom_header = builder.custom_header;
        this.channel = builder.channel;
        this.pkgName = builder.pkgName;
        this.pkgVersionName = builder.pkgVersionName;
        this.pkgVersionCode = builder.pkgVersionCode;
        this.duid = builder.duid;
        this.ouid = builder.ouid;
        this.uuid = builder.uuid;
        this.client_id = builder.client_id;
        this.client_type = builder.client_type;
        this.app_uuid = builder.app_uuid;
        this.event_access = builder.event_access;
        this.user_id = builder.user_id;
        this.custom_client_id = builder.custom_client_id;
        this.region = builder.region;
        this.feedback_region = builder.feedback_region;
        this.user_token = builder.user_token;
    }

    public static OTrackEvent fromJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = 0;
            Builder builder = new Builder(jSONObject.optString("event_group", ""), jSONObject.optString("event_id", ""), parseEventInfo(jSONObject), jSONObject.optString("app_id", ""), TrackType.valueOf(jSONObject.optString("source_sdk", "UNIFIED")), jSONObject.optInt(Message.SDK_VERSION, 0));
            builder.setEventTime(jSONObject.optLong("event_time", System.currentTimeMillis())).setEventTimeType(jSONObject.optInt("event_time_type", 2)).setSessionId(jSONObject.optString("session_id", "")).setSequenceId(jSONObject.optString("sequence_id", "")).setExtraData(OTrackEventUtil.jsonObjectToMap(jSONObject.optJSONObject("extra_data"))).setAppKey(jSONObject.optString("app_key", null)).setAppSecret(jSONObject.optString("app_secret", null)).setCustomHeader(jSONObject.optJSONObject("custom_header")).setChannel(jSONObject.optString("channel", null)).setPkgName(jSONObject.optString("pkg_name", null)).setPkgVersionName(jSONObject.optString("pkg_version_name", null)).setPkgVersionCode(jSONObject.optInt("pkg_version_code", 0)).setDuid(jSONObject.optString("duid", null)).setOuid(jSONObject.optString("ouid", null)).setClientId(jSONObject.optString(DiscoveryServiceConstants.EXTRA_CLIENT_ID, null)).setClientType(jSONObject.optInt("client_type", 0)).setAppUuid(jSONObject.optString("app_uuid", null)).setEventAccess(jSONObject.optString("event_access", null)).setUserId(jSONObject.optString("user_id", null)).setCustomClientId(jSONObject.optString("custom_client_id", null)).setRegion(jSONObject.optString("region", null)).setFeedbackRegion(jSONObject.optString("feedback_region", null));
            String strOptString = jSONObject.optString(AFConstants.EXTRA_UUID, null);
            if (strOptString != null && !strOptString.isEmpty()) {
                builder.setUuid(strOptString);
            }
            return new OTrackEvent(builder, i);
        } catch (Exception unused) {
            return null;
        }
    }

    public static List<OTrackEvent> fromJsonArray(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                OTrackEvent oTrackEventFromJson = fromJson(jSONArray.getJSONObject(i).toString());
                if (oTrackEventFromJson != null) {
                    arrayList.add(oTrackEventFromJson);
                }
            }
        } catch (JSONException unused) {
        }
        return arrayList;
    }

    public static OTrackEvent fromTrackBeanJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("$event_group", "");
            String strOptString2 = jSONObject.optString("$event_id", "");
            String strOptString3 = jSONObject.optString("$event_info", "{}");
            long jOptLong = jSONObject.optLong("$event_time", System.currentTimeMillis());
            int iOptInt = jSONObject.optInt("$event_time_type", 2);
            String strOptString4 = jSONObject.optString("$session_id", "");
            Builder sequenceId = new Builder(strOptString, strOptString2, OTrackEventUtil.jsonObjectToMap(new JSONObject(strOptString3)), "", TrackType.OBUS, 0).setEventTime(jOptLong).setEventTimeType(iOptInt).setSessionId(strOptString4).setSequenceId(jSONObject.optString("$sequence_id", ""));
            sequenceId.getClass();
            return new OTrackEvent(sequenceId, 0);
        } catch (Exception unused) {
            return null;
        }
    }

    private static Map<String, Object> parseEventInfo(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("event_info");
        if (jSONObjectOptJSONObject != null) {
            return OTrackEventUtil.jsonObjectToMap(jSONObjectOptJSONObject);
        }
        String strOptString = jSONObject.optString("event_info", "");
        if (!strOptString.isEmpty()) {
            try {
                return OTrackEventUtil.jsonObjectToMap(new JSONObject(strOptString));
            } catch (JSONException unused) {
            }
        }
        return new HashMap();
    }

    public int calculateSize() {
        return toJson().getBytes().length;
    }

    public String getAppId() {
        return this.app_id;
    }

    public String getAppKey() {
        return this.app_key;
    }

    public String getEventGroup() {
        return this.event_group;
    }

    public String getEventId() {
        return this.event_id;
    }

    public Map<String, Object> getEventInfo() {
        return this.event_info;
    }

    public String getEventInfoAsString() {
        return OTrackEventUtil.mapToJsonObject(this.event_info).toString();
    }

    public long getEventTime() {
        return this.event_time;
    }

    public int getEventTimeType() {
        return this.event_time_type;
    }

    public Map<String, Object> getExtraData() {
        return this.extra_data;
    }

    public int getSdkVersion() {
        return this.sdk_version;
    }

    public String getSequenceId() {
        return this.sequence_id;
    }

    public String getSessionId() {
        return this.session_id;
    }

    public TrackType getSourceSDK() {
        return this.source_sdk;
    }

    public String toJson() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_group", this.event_group);
            jSONObject.put("event_id", this.event_id);
            jSONObject.put("event_info", OTrackEventUtil.mapToJsonObject(this.event_info));
            jSONObject.put("app_id", this.app_id);
            jSONObject.put("event_time", this.event_time);
            jSONObject.put("event_time_type", this.event_time_type);
            jSONObject.put("session_id", this.session_id);
            jSONObject.put("sequence_id", this.sequence_id);
            jSONObject.put("source_sdk", this.source_sdk.name());
            jSONObject.put(Message.SDK_VERSION, this.sdk_version);
            jSONObject.put("extra_data", OTrackEventUtil.mapToJsonObject(this.extra_data));
            String str = this.app_key;
            if (str != null) {
                jSONObject.put("app_key", str);
            }
            String str2 = this.app_secret;
            if (str2 != null) {
                jSONObject.put("app_secret", str2);
            }
            JSONObject jSONObject2 = this.custom_header;
            if (jSONObject2 != null) {
                jSONObject.put("custom_header", jSONObject2);
            }
            String str3 = this.channel;
            if (str3 != null) {
                jSONObject.put("channel", str3);
            }
            String str4 = this.pkgName;
            if (str4 != null) {
                jSONObject.put("pkg_name", str4);
            }
            String str5 = this.pkgVersionName;
            if (str5 != null) {
                jSONObject.put("pkg_version_name", str5);
            }
            int i = this.pkgVersionCode;
            if (i != 0) {
                jSONObject.put("pkg_version_code", i);
            }
            String str6 = this.uuid;
            if (str6 != null) {
                jSONObject.put(AFConstants.EXTRA_UUID, str6);
            }
            String str7 = this.duid;
            if (str7 != null) {
                jSONObject.put("duid", str7);
            }
            String str8 = this.ouid;
            if (str8 != null) {
                jSONObject.put("ouid", str8);
            }
            String str9 = this.client_id;
            if (str9 != null) {
                jSONObject.put(DiscoveryServiceConstants.EXTRA_CLIENT_ID, str9);
            }
            int i2 = this.client_type;
            if (i2 != 0) {
                jSONObject.put("client_type", i2);
            }
            String str10 = this.app_uuid;
            if (str10 != null) {
                jSONObject.put("app_uuid", str10);
            }
            String str11 = this.event_access;
            if (str11 != null) {
                jSONObject.put("event_access", str11);
            }
            String str12 = this.user_id;
            if (str12 != null) {
                jSONObject.put("user_id", str12);
            }
            String str13 = this.custom_client_id;
            if (str13 != null) {
                jSONObject.put("custom_client_id", str13);
            }
            String str14 = this.region;
            if (str14 != null) {
                jSONObject.put("region", str14);
            }
            String str15 = this.feedback_region;
            if (str15 != null) {
                jSONObject.put("feedback_region", str15);
            }
            String str16 = this.user_token;
            if (str16 != null) {
                jSONObject.put("user_token", str16);
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "{}";
        }
    }

    public String toSimpleString() {
        StringBuilder sb = new StringBuilder("OTrackEvent{appId=");
        sb.append(this.app_id);
        sb.append(", eventGroup='");
        sb.append(this.event_group);
        sb.append("', eventId='");
        sb.append(this.event_id);
        sb.append("', callinPkg='");
        sb.append(this.pkgName);
        sb.append("', eventTime=");
        sb.append(this.event_time);
        sb.append(", timeType=");
        sb.append(this.event_time_type);
        sb.append(", tackInfoId=");
        sb.append(this.uuid);
        sb.append(", sequence_id=");
        sb.append(this.sequence_id);
        sb.append(", session_id=");
        return OpaqueKey$$ExternalSyntheticOutline0.m(sb, this.session_id, '}');
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OTrackEvent{event_group='");
        sb.append(this.event_group);
        sb.append("', event_id='");
        sb.append(this.event_id);
        sb.append("', app_id='");
        sb.append(this.app_id);
        sb.append("', event_time=");
        sb.append(this.event_time);
        sb.append(", event_time_type=");
        sb.append(this.event_time_type);
        sb.append(", session_id='");
        sb.append(this.session_id);
        sb.append("', sequence_id='");
        sb.append(this.sequence_id);
        sb.append("', source_sdk=");
        sb.append(this.source_sdk);
        sb.append(", sdk_version=");
        sb.append(this.sdk_version);
        sb.append(", event_info_size=");
        Map<String, Object> map = this.event_info;
        boolean z = false;
        sb.append(map != null ? map.size() : 0);
        sb.append(", extra_data_size=");
        Map<String, Object> map2 = this.extra_data;
        sb.append(map2 != null ? map2.size() : 0);
        if (this.pkgName != null) {
            sb.append(", pkgName='");
            sb.append(this.pkgName);
            sb.append('\'');
        }
        if (this.channel != null) {
            sb.append(", channel='");
            sb.append(this.channel);
            sb.append('\'');
        }
        if (this.app_key != null) {
            sb.append(", app_key='");
            sb.append(this.app_key);
            sb.append('\'');
        }
        if (this.duid != null) {
            sb.append(", duidValid=");
            String str = this.duid;
            sb.append((str == null || str.isEmpty() || str.length() < 10 || "0000".equals(str)) ? false : true);
        }
        if (this.ouid != null) {
            sb.append(", ouidValid=");
            String str2 = this.ouid;
            if (str2 != null && !str2.isEmpty() && str2.length() >= 10 && !"0000".equals(str2)) {
                z = true;
            }
            sb.append(z);
        }
        if (this.uuid != null) {
            sb.append(", uuid='");
            sb.append(this.uuid);
            sb.append('\'');
        }
        sb.append('}');
        return sb.toString();
    }

    public String toTrackBeanJson() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("$event_group", this.event_group);
            jSONObject.put("$event_id", this.event_id);
            jSONObject.put("$event_time", this.event_time);
            jSONObject.put("$event_time_type", this.event_time_type);
            jSONObject.put("$session_id", this.session_id);
            jSONObject.put("$sequence_id", this.sequence_id);
            jSONObject.put("$event_info", getEventInfoAsString());
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "{}";
        }
    }

    public boolean validate() {
        return (getEventGroup() == null || getEventGroup().isEmpty() || getEventId() == null || getEventId().isEmpty() || TextUtils.isEmpty(getAppId()) || getEventTime() <= 0 || getSequenceId() == null || getSequenceId().isEmpty()) ? false : true;
    }

    public /* synthetic */ OTrackEvent(Builder builder, int i) {
        this(builder);
    }
}
