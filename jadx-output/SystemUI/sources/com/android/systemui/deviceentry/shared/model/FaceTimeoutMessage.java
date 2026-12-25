package com.android.systemui.deviceentry.shared.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FaceTimeoutMessage extends FaceMessage {
    private final String faceTimeoutMessage;

    public FaceTimeoutMessage(String str) {
        super(str);
        this.faceTimeoutMessage = str;
    }

    public final FaceTimeoutMessage copy(String str) {
        return new FaceTimeoutMessage(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FaceTimeoutMessage) && Intrinsics.areEqual(this.faceTimeoutMessage, ((FaceTimeoutMessage) obj).faceTimeoutMessage);
    }

    public final int hashCode() {
        String str = this.faceTimeoutMessage;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("FaceTimeoutMessage(faceTimeoutMessage=", this.faceTimeoutMessage, ")");
    }
}
