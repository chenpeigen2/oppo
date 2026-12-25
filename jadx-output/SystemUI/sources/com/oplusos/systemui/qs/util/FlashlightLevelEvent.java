package com.oplusos.systemui.qs.util;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FlashlightLevelEvent {
    public long duration;

    @SerializedName("end_time")
    private long endTime;

    @SerializedName("foreground_app")
    private final String foregroundApp;
    public int level;

    @SerializedName("start_time")
    private long startTime;

    @SerializedName("trigger_method")
    private final int triggerMethod;

    public FlashlightLevelEvent(long j, long j2, long j3, int i, int i2, String str) {
        this.startTime = j;
        this.endTime = j2;
        this.duration = j3;
        this.level = i;
        this.triggerMethod = i2;
        this.foregroundApp = str;
    }

    public final String component6() {
        return this.foregroundApp;
    }

    public final FlashlightLevelEvent copy(long j, long j2, long j3, int i, int i2, String str) {
        return new FlashlightLevelEvent(j, j2, j3, i, i2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashlightLevelEvent)) {
            return false;
        }
        FlashlightLevelEvent flashlightLevelEvent = (FlashlightLevelEvent) obj;
        return this.startTime == flashlightLevelEvent.startTime && this.endTime == flashlightLevelEvent.endTime && this.duration == flashlightLevelEvent.duration && this.level == flashlightLevelEvent.level && this.triggerMethod == flashlightLevelEvent.triggerMethod && Intrinsics.areEqual(this.foregroundApp, flashlightLevelEvent.foregroundApp);
    }

    public final long getDuration() {
        return this.duration;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getForegroundApp() {
        return this.foregroundApp;
    }

    public final int getLevel() {
        return this.level;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getTriggerMethod() {
        return this.triggerMethod;
    }

    public final int hashCode() {
        return this.foregroundApp.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.triggerMethod, MonoSpline$$ExternalSyntheticOutline0.m(this.level, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.startTime) * 31, 31, this.endTime), 31, this.duration), 31), 31);
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public String toString() {
        long j = this.startTime;
        long j2 = this.endTime;
        long j3 = this.duration;
        int i = this.level;
        int i2 = this.triggerMethod;
        String str = this.foregroundApp;
        StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "FlashlightLevelEvent(startTime=", ", endTime=");
        sbM.append(j2);
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ", duration=", j3, ", level=");
        RectList$$ExternalSyntheticOutline0.m(i, i2, ", triggerMethod=", ", foregroundApp=", sbM);
        return DebugInfo$$ExternalSyntheticOutline0.m(sbM, str, ")");
    }
}
