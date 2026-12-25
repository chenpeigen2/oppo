package com.android.mechanics.spec;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt__CharJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BreakpointKey {
    public static final Companion Companion = new Companion();
    private static final BreakpointKey MaxLimit;
    private static final BreakpointKey MinLimit;
    private final String debugLabel;
    private final Object identity;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final BreakpointKey getMaxLimit() {
            return BreakpointKey.MaxLimit;
        }

        public final BreakpointKey getMinLimit() {
            return BreakpointKey.MinLimit;
        }
    }

    static {
        int i = 2;
        MinLimit = new BreakpointKey("built-in::min", i);
        MaxLimit = new BreakpointKey("built-in::max", i);
    }

    public /* synthetic */ BreakpointKey(String str, int i) {
        this((i & 1) != 0 ? null : str, new Object());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BreakpointKey) {
            return Intrinsics.areEqual(this.identity, ((BreakpointKey) obj).identity);
        }
        return false;
    }

    public final String getDebugLabel() {
        return this.debugLabel;
    }

    public final Object getIdentity() {
        return this.identity;
    }

    public final int hashCode() {
        return this.identity.hashCode();
    }

    public String toString() {
        String str = this.debugLabel;
        if (str == null) {
            str = "";
        }
        int iHashCode = this.identity.hashCode();
        CharsKt__CharJVMKt.checkRadix(16);
        return CarZone$$ExternalSyntheticOutline0.m("BreakpointKey(", str, "@", StringsKt__StringsKt.padStart(Integer.toString(iHashCode, 16), 8, '0'), ")");
    }

    public BreakpointKey(String str, Object obj) {
        this.debugLabel = str;
        this.identity = obj;
    }
}
