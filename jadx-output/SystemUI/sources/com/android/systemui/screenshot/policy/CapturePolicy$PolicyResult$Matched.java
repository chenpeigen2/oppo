package com.android.systemui.screenshot.policy;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CapturePolicy$PolicyResult$Matched {
    private final LegacyCaptureParameters parameters;
    private final String policy;
    private final String reason;

    public CapturePolicy$PolicyResult$Matched(String str, String str2, LegacyCaptureParameters legacyCaptureParameters) {
        this.policy = str;
        this.reason = str2;
        this.parameters = legacyCaptureParameters;
    }

    public final String component1() {
        return this.policy;
    }

    public final String component2() {
        return this.reason;
    }

    public final LegacyCaptureParameters component3() {
        return this.parameters;
    }

    public final CapturePolicy$PolicyResult$Matched copy(String str, String str2, LegacyCaptureParameters legacyCaptureParameters) {
        return new CapturePolicy$PolicyResult$Matched(str, str2, legacyCaptureParameters);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CapturePolicy$PolicyResult$Matched)) {
            return false;
        }
        CapturePolicy$PolicyResult$Matched capturePolicy$PolicyResult$Matched = (CapturePolicy$PolicyResult$Matched) obj;
        return Intrinsics.areEqual(this.policy, capturePolicy$PolicyResult$Matched.policy) && Intrinsics.areEqual(this.reason, capturePolicy$PolicyResult$Matched.reason) && Intrinsics.areEqual(this.parameters, capturePolicy$PolicyResult$Matched.parameters);
    }

    public final LegacyCaptureParameters getParameters() {
        return this.parameters;
    }

    public final String getPolicy() {
        return this.policy;
    }

    public final String getReason() {
        return this.reason;
    }

    public final int hashCode() {
        return this.parameters.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.policy.hashCode() * 31, 31, this.reason);
    }

    public String toString() {
        String str = this.policy;
        String str2 = this.reason;
        LegacyCaptureParameters legacyCaptureParameters = this.parameters;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Matched(policy=", str, ", reason=", str2, ", parameters=");
        sbM.append(legacyCaptureParameters);
        sbM.append(")");
        return sbM.toString();
    }
}
