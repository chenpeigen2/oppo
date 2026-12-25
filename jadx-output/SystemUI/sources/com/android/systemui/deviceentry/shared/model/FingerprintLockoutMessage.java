package com.android.systemui.deviceentry.shared.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FingerprintLockoutMessage extends FingerprintMessage {
    private final String fingerprintLockoutMessage;

    public FingerprintLockoutMessage(String str) {
        super(str);
        this.fingerprintLockoutMessage = str;
    }

    public final FingerprintLockoutMessage copy(String str) {
        return new FingerprintLockoutMessage(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FingerprintLockoutMessage) && Intrinsics.areEqual(this.fingerprintLockoutMessage, ((FingerprintLockoutMessage) obj).fingerprintLockoutMessage);
    }

    public final int hashCode() {
        String str = this.fingerprintLockoutMessage;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("FingerprintLockoutMessage(fingerprintLockoutMessage=", this.fingerprintLockoutMessage, ")");
    }
}
