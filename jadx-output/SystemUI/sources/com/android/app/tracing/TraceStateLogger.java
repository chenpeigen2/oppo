package com.android.app.tracing;

import android.os.Trace;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TraceStateLogger {
    public final boolean instantEvent;
    public final boolean logOnlyIfDifferent;
    public final boolean logcat;
    private String previousValue;
    private final String trackName;

    public /* synthetic */ TraceStateLogger(String str, boolean z, boolean z2, boolean z3, int i) {
        this(str, (i & 2) != 0 ? true : z, (i & 4) != 0 ? true : z2, (i & 8) != 0 ? false : z3);
    }

    public final void log(String str) {
        if (this.instantEvent) {
            Trace.instantForTrack(4096L, this.trackName, str);
        }
        if (this.logOnlyIfDifferent && Intrinsics.areEqual(this.previousValue, str)) {
            return;
        }
        if (this.previousValue != null) {
            Trace.asyncTraceForTrackEnd(4096L, this.trackName, 0);
        }
        Trace.asyncTraceForTrackBegin(4096L, this.trackName, str, 0);
        if (this.logcat) {
            Fragment$5$$ExternalSyntheticOutline0.m("newValue: ", str, this.trackName);
        }
        this.previousValue = str;
    }

    public TraceStateLogger(String str, boolean z) {
        this(str, z, false, false, 12);
    }

    public TraceStateLogger(String str, boolean z, boolean z2) {
        this(str, z, z2, false, 8);
    }

    public TraceStateLogger(String str, boolean z, boolean z2, boolean z3) {
        this.trackName = str;
        this.logOnlyIfDifferent = z;
        this.instantEvent = z2;
        this.logcat = z3;
    }

    public TraceStateLogger(String str) {
        this(str, false, false, false, 14);
    }
}
