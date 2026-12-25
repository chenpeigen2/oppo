package com.oplus.vfxsdk.common.perf;

import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EngineStat {
    public int destroyEngineTime;
    public long engineHandle;
    public int fps;
    public int initEngineTime;
    public int initViewTime;
    public int loopAllTime;
    public float loopAvgUpdateTime;
    public float loopLastestUpdateTime;
    public int loopUpdateCount;
    public int startEngineTime;
    public int stopEngineTime;
    public int surfaceAvailableTime;
    public long viewStartTimestamp;
    private String threadName = "";
    private String effectStartTimestamp = "";

    public final int getDestroyEngineTime() {
        return this.destroyEngineTime;
    }

    public final String getEffectStartTimestamp() {
        return this.effectStartTimestamp;
    }

    public final long getEngineHandle() {
        return this.engineHandle;
    }

    public final int getFps() {
        return this.fps;
    }

    public final int getInitEngineTime() {
        return this.initEngineTime;
    }

    public final int getInitViewTime() {
        return this.initViewTime;
    }

    public final int getLoopAllTime() {
        return this.loopAllTime;
    }

    public final float getLoopAvgUpdateTime() {
        return this.loopAvgUpdateTime;
    }

    public final float getLoopLastestUpdateTime() {
        return this.loopLastestUpdateTime;
    }

    public final int getLoopUpdateCount() {
        return this.loopUpdateCount;
    }

    public final int getStartEngineTime() {
        return this.startEngineTime;
    }

    public final int getStopEngineTime() {
        return this.stopEngineTime;
    }

    public final int getSurfaceAvailableTime() {
        return this.surfaceAvailableTime;
    }

    public final String getThreadName() {
        return this.threadName;
    }

    public final long getViewStartTimestamp() {
        return this.viewStartTimestamp;
    }

    public final void setDestroyEngineTime(int i) {
        this.destroyEngineTime = i;
    }

    public final void setEffectStartTimestamp(String str) {
        this.effectStartTimestamp = str;
    }

    public final void setEngineHandle(long j) {
        this.engineHandle = j;
    }

    public final void setFps(int i) {
        this.fps = i;
    }

    public final void setInitEngineTime(int i) {
        this.initEngineTime = i;
    }

    public final void setInitViewTime(int i) {
        this.initViewTime = i;
    }

    public final void setLoopAllTime(int i) {
        this.loopAllTime = i;
    }

    public final void setLoopAvgUpdateTime(float f) {
        this.loopAvgUpdateTime = f;
    }

    public final void setLoopLastestUpdateTime(float f) {
        this.loopLastestUpdateTime = f;
    }

    public final void setLoopUpdateCount(int i) {
        this.loopUpdateCount = i;
    }

    public final void setStartEngineTime(int i) {
        this.startEngineTime = i;
    }

    public final void setStopEngineTime(int i) {
        this.stopEngineTime = i;
    }

    public final void setSurfaceAvailableTime(int i) {
        this.surfaceAvailableTime = i;
    }

    public final void setThreadName(String str) {
        this.threadName = str;
    }

    public final void setViewStartTimestamp(long j) {
        this.viewStartTimestamp = j;
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("engineHandle", this.engineHandle);
        jSONObject.put("surfaceAvailableTime", this.surfaceAvailableTime);
        jSONObject.put("initViewTime", this.initViewTime);
        jSONObject.put("initEngineTime", this.initEngineTime);
        jSONObject.put("startEngineTime", this.startEngineTime);
        jSONObject.put("stopEngineTime", this.stopEngineTime);
        jSONObject.put("threadName", this.threadName);
        jSONObject.put("loopAllTime", this.loopAllTime);
        jSONObject.put("loopAvgTickTime", Float.valueOf(this.loopAvgUpdateTime));
        jSONObject.put("loopTickCount", this.loopUpdateCount);
        jSONObject.put("loopLastestUpdateTime", Float.valueOf(this.loopLastestUpdateTime));
        jSONObject.put("fps", this.fps);
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(this.effectStartTimestamp);
        jSONObject.put("effectStartTime", longOrNull != null ? longOrNull.longValue() - this.viewStartTimestamp : 0L);
        return jSONObject;
    }
}
