package com.android.systemui.screenshot.policy;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CapturePolicy$PolicyResult$NotMatched {
    private final String policy;
    private final String reason;

    public CapturePolicy$PolicyResult$NotMatched(String str, String str2) {
        this.policy = str;
        this.reason = str2;
    }

    public final String component1() {
        return this.policy;
    }

    public final String component2() {
        return this.reason;
    }

    public final CapturePolicy$PolicyResult$NotMatched copy(String str, String str2) {
        return new CapturePolicy$PolicyResult$NotMatched(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CapturePolicy$PolicyResult$NotMatched)) {
            return false;
        }
        CapturePolicy$PolicyResult$NotMatched capturePolicy$PolicyResult$NotMatched = (CapturePolicy$PolicyResult$NotMatched) obj;
        return Intrinsics.areEqual(this.policy, capturePolicy$PolicyResult$NotMatched.policy) && Intrinsics.areEqual(this.reason, capturePolicy$PolicyResult$NotMatched.reason);
    }

    public final String getPolicy() {
        return this.policy;
    }

    public final String getReason() {
        return this.reason;
    }

    public final int hashCode() {
        return this.reason.hashCode() + (this.policy.hashCode() * 31);
    }

    public String toString() {
        return CarZone$$ExternalSyntheticOutline0.m("NotMatched(policy=", this.policy, ", reason=", this.reason, ")");
    }
}
