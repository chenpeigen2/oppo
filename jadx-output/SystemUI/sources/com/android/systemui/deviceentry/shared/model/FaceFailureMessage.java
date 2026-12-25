package com.android.systemui.deviceentry.shared.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FaceFailureMessage extends FaceMessage {
    private final String msg;

    public FaceFailureMessage(String str) {
        super(str);
        this.msg = str;
    }

    public final FaceFailureMessage copy(String str) {
        return new FaceFailureMessage(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FaceFailureMessage) && Intrinsics.areEqual(this.msg, ((FaceFailureMessage) obj).msg);
    }

    public final int hashCode() {
        return this.msg.hashCode();
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("FaceFailureMessage(msg=", this.msg, ")");
    }
}
