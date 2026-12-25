package com.android.systemui.biometrics.ui.viewmodel;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemainingAttempts {
    private final String message;
    private final Integer remaining;

    public RemainingAttempts(Integer num, String str) {
        this.remaining = num;
        this.message = str;
    }

    public final Integer component1() {
        return this.remaining;
    }

    public final String component2() {
        return this.message;
    }

    public final RemainingAttempts copy(Integer num, String str) {
        return new RemainingAttempts(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemainingAttempts)) {
            return false;
        }
        RemainingAttempts remainingAttempts = (RemainingAttempts) obj;
        return Intrinsics.areEqual(this.remaining, remainingAttempts.remaining) && Intrinsics.areEqual(this.message, remainingAttempts.message);
    }

    public final String getMessage() {
        return this.message;
    }

    public final Integer getRemaining() {
        return this.remaining;
    }

    public final int hashCode() {
        Integer num = this.remaining;
        return this.message.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public String toString() {
        return "RemainingAttempts(remaining=" + this.remaining + ", message=" + this.message + ")";
    }

    public /* synthetic */ RemainingAttempts() {
        this(null, "");
    }
}
