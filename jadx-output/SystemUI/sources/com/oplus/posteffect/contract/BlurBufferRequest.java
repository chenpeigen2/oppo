package com.oplus.posteffect.contract;

import android.hardware.HardwareBuffer;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BlurBufferRequest {
    private final HardwareBuffer inputBuffer;
    public final float radius;

    public BlurBufferRequest(HardwareBuffer hardwareBuffer, float f) {
        this.inputBuffer = hardwareBuffer;
        this.radius = f;
    }

    public final HardwareBuffer component1() {
        return this.inputBuffer;
    }

    public final BlurBufferRequest copy(HardwareBuffer hardwareBuffer, float f) {
        return new BlurBufferRequest(hardwareBuffer, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlurBufferRequest)) {
            return false;
        }
        BlurBufferRequest blurBufferRequest = (BlurBufferRequest) obj;
        return Intrinsics.areEqual(this.inputBuffer, blurBufferRequest.inputBuffer) && Float.compare(this.radius, blurBufferRequest.radius) == 0;
    }

    public final HardwareBuffer getInputBuffer() {
        return this.inputBuffer;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final int hashCode() {
        return Float.hashCode(this.radius) + (this.inputBuffer.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BlurBufferRequest(inputBuffer=");
        sb.append(this.inputBuffer);
        sb.append(", radius=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.radius, ')');
    }
}
