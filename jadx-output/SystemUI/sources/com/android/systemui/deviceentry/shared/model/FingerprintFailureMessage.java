package com.android.systemui.deviceentry.shared.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FingerprintFailureMessage extends FingerprintMessage {
    private final String msg;

    public FingerprintFailureMessage(String str) {
        super(str);
        this.msg = str;
    }

    public final FingerprintFailureMessage copy(String str) {
        return new FingerprintFailureMessage(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FingerprintFailureMessage) && Intrinsics.areEqual(this.msg, ((FingerprintFailureMessage) obj).msg);
    }

    public final int hashCode() {
        String str = this.msg;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("FingerprintFailureMessage(msg=", this.msg, ")");
    }
}
