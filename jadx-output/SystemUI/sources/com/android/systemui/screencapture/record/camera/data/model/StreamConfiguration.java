package com.android.systemui.screencapture.record.camera.data.model;

import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StreamConfiguration {
    private final Size cameraStreamSize;
    private final Size outputStreamSize;

    public StreamConfiguration(Size size, Size size2) {
        this.cameraStreamSize = size;
        this.outputStreamSize = size2;
    }

    public final Size component1() {
        return this.cameraStreamSize;
    }

    public final Size component2() {
        return this.outputStreamSize;
    }

    public final StreamConfiguration copy(Size size, Size size2) {
        return new StreamConfiguration(size, size2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreamConfiguration)) {
            return false;
        }
        StreamConfiguration streamConfiguration = (StreamConfiguration) obj;
        return Intrinsics.areEqual(this.cameraStreamSize, streamConfiguration.cameraStreamSize) && Intrinsics.areEqual(this.outputStreamSize, streamConfiguration.outputStreamSize);
    }

    public final Size getCameraStreamSize() {
        return this.cameraStreamSize;
    }

    public final Size getOutputStreamSize() {
        return this.outputStreamSize;
    }

    public final int hashCode() {
        return this.outputStreamSize.hashCode() + (this.cameraStreamSize.hashCode() * 31);
    }

    public String toString() {
        return "StreamConfiguration(cameraStreamSize=" + this.cameraStreamSize + ", outputStreamSize=" + this.outputStreamSize + ")";
    }
}
