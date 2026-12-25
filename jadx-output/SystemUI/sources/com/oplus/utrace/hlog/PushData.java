package com.oplus.utrace.hlog;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PushData {
    public static final Companion Companion = new Companion();
    private static final String KEY_BEGINTIME = "beginTime";
    private static final String KEY_BUSINESS = "business";
    private static final String KEY_ENDTIME = "endTime";
    private static final String KEY_EXTRAS = "extras";
    private static final String KEY_TRACEID = "traceId";
    private static final String KEY_TRACEPKG = "tracePkg";
    private static final String KEY_USEWIFI = "useWifi";
    public final long beginTime;
    private final String business;
    public final long endTime;
    private final Map<String, Object> extras;
    public final long traceId;
    private final String tracePkg;
    public final boolean useWifi;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final PushData fromJsonString(String str) {
            PushData pushData = null;
            if ((!StringsKt__StringsKt.isBlank(str) ? str : null) == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("business");
            long jOptLong = jSONObject.optLong("traceId", 0L);
            long jOptLong2 = jSONObject.optLong(PushData.KEY_BEGINTIME, 0L);
            long jOptLong3 = jSONObject.optLong("endTime", 0L);
            boolean zOptBoolean = jSONObject.optBoolean("useWifi");
            String strOptString2 = jSONObject.optString(PushData.KEY_TRACEPKG);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(PushData.KEY_EXTRAS);
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    PushData pushData2 = pushData;
                    Object objOpt = jSONObjectOptJSONObject.opt(next);
                    if (objOpt != null) {
                        linkedHashMap.put(next, objOpt);
                    }
                    pushData = pushData2;
                }
            }
            return (strOptString == null || StringsKt__StringsKt.isBlank(strOptString) || strOptString2 == null || StringsKt__StringsKt.isBlank(strOptString2) || jOptLong == 0 || jOptLong2 == 0 || jOptLong3 == 0) ? pushData : new PushData(strOptString, jOptLong, jOptLong2, jOptLong3, zOptBoolean, strOptString2, linkedHashMap);
        }
    }

    public PushData(String str, long j, long j2, long j3, boolean z, String str2, Map<String, ? extends Object> map) {
        this.business = str;
        this.traceId = j;
        this.beginTime = j2;
        this.endTime = j3;
        this.useWifi = z;
        this.tracePkg = str2;
        this.extras = map;
    }

    public final String component1() {
        return this.business;
    }

    public final String component6() {
        return this.tracePkg;
    }

    public final Map<String, Object> component7() {
        return this.extras;
    }

    public final PushData copy(String str, long j, long j2, long j3, boolean z, String str2, Map<String, ? extends Object> map) {
        return new PushData(str, j, j2, j3, z, str2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PushData)) {
            return false;
        }
        PushData pushData = (PushData) obj;
        return Intrinsics.areEqual(this.business, pushData.business) && this.traceId == pushData.traceId && this.beginTime == pushData.beginTime && this.endTime == pushData.endTime && this.useWifi == pushData.useWifi && Intrinsics.areEqual(this.tracePkg, pushData.tracePkg) && Intrinsics.areEqual(this.extras, pushData.extras);
    }

    public final long getBeginTime() {
        return this.beginTime;
    }

    public final String getBusiness() {
        return this.business;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final Map<String, Object> getExtras() {
        return this.extras;
    }

    public final long getTraceId() {
        return this.traceId;
    }

    public final String getTracePkg() {
        return this.tracePkg;
    }

    public final boolean getUseWifi() {
        return this.useWifi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.business.hashCode() * 31, 31, this.traceId), 31, this.beginTime), 31, this.endTime);
        boolean z = this.useWifi;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return this.extras.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iM + i) * 31, 31, this.tracePkg);
    }

    public final String toJsonString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("business", getBusiness());
        jSONObject.put("traceId", getTraceId());
        jSONObject.put(KEY_BEGINTIME, getBeginTime());
        jSONObject.put("endTime", getEndTime());
        jSONObject.put("useWifi", getUseWifi());
        jSONObject.put(KEY_TRACEPKG, getTracePkg());
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, Object> entry : getExtras().entrySet()) {
            jSONObject2.put(entry.getKey(), entry.getValue());
        }
        jSONObject.put(KEY_EXTRAS, jSONObject2);
        return jSONObject.toString();
    }

    public String toString() {
        return "PushData(business=" + this.business + ", traceId=" + this.traceId + ", beginTime=" + this.beginTime + ", endTime=" + this.endTime + ", useWifi=" + this.useWifi + ", tracePkg=" + this.tracePkg + ", extras=" + this.extras + ')';
    }
}
