package com.oplus.vfxsdk.common.perf;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AnimStat {
    public final long duration;
    public final long endTime;
    private final String name;
    public final long startTime;

    public AnimStat(String str, long j, long j2, long j3) {
        this.name = str;
        this.startTime = j;
        this.endTime = j2;
        this.duration = j3;
    }

    public final String component1() {
        return this.name;
    }

    public final AnimStat copy(String str, long j, long j2, long j3) {
        return new AnimStat(str, j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimStat)) {
            return false;
        }
        AnimStat animStat = (AnimStat) obj;
        return Intrinsics.areEqual(this.name, animStat.name) && this.startTime == animStat.startTime && this.endTime == animStat.endTime && this.duration == animStat.duration;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getName() {
        return this.name;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int hashCode() {
        return Long.hashCode(this.duration) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.startTime), 31, this.endTime);
    }

    public String toString() {
        StringBuilder sbM = SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(this.startTime, "AnimStat(name=", this.name, ", startTime=");
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ", endTime=", this.endTime, ", duration=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.duration, ")", sbM);
    }
}
